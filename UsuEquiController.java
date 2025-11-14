package com.example.EASYSPORTS.controller;

import com.example.EASYSPORTS.dto.UsuEquiDto;
import com.example.EASYSPORTS.model.Equipo;
import com.example.EASYSPORTS.model.Usuario;
import com.example.EASYSPORTS.model.UsuEqui;
import com.example.EASYSPORTS.service.UsuEquiService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Easysports/api")
@RestController
@AllArgsConstructor
public class UsuEquiController {

    private final UsuEquiService usuEquiService;

    @GetMapping("/usuario-equipo")
    public ResponseEntity<List<UsuEquiDto>> lista() {
        List<UsuEqui> lista = usuEquiService.getAll();
        if (lista == null || lista.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // CONVERTIMOS OBJETOS -> IDs PARA EL DTO
        return ResponseEntity.ok(
                lista.stream()
                        .map(ue -> UsuEquiDto.builder()
                                .idUsuario(ue.getUsuario().getIdUsuario())
                                .idEquipo(ue.getEquipo().getIdEquipo())
                                .build())
                        .collect(Collectors.toList())
        );
    }

    @PostMapping("/usuario-equipo")
    public ResponseEntity<UsuEquiDto> save(@RequestBody UsuEquiDto dto) {
        // CONVERTIMOS IDs DEL DTO -> OBJETOS PARA LA ENTIDAD
        UsuEqui ue = UsuEqui.builder()
                .usuario(Usuario.builder().idUsuario(dto.getIdUsuario()).build())
                .equipo(Equipo.builder().idEquipo(dto.getIdEquipo()).build())
                .build();

        ue = usuEquiService.save(ue);

        return ResponseEntity.ok(
                UsuEquiDto.builder()
                        .idUsuario(ue.getUsuario().getIdUsuario())
                        .idEquipo(ue.getEquipo().getIdEquipo())
                        .build()
        );
    }

    @DeleteMapping("/usuario-equipo/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        usuEquiService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
