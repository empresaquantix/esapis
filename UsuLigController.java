package com.example.EASYSPORTS.controller;

import com.example.EASYSPORTS.dto.UsuLigDto;
import com.example.EASYSPORTS.model.Liga;
import com.example.EASYSPORTS.model.Usuario;
import com.example.EASYSPORTS.model.UsuLig;
import com.example.EASYSPORTS.service.UsuLigService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Easysports/api")
@RestController
@AllArgsConstructor
public class UsuLigController {

    private final UsuLigService usuLigService;

    @GetMapping("/usuario-liga")
    public ResponseEntity<List<UsuLigDto>> lista() {
        List<UsuLig> lista = usuLigService.getAll();
        if (lista == null || lista.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // ENTIDAD -> DTO (objetos -> IDs)
        return ResponseEntity.ok(
                lista.stream()
                        .map(ul -> UsuLigDto.builder()
                                .idUsuario(ul.getUsuario().getIdUsuario())
                                .idLiga(ul.getLiga().getIdLiga())
                                .rol(ul.getRol())
                                .build())
                        .collect(Collectors.toList())
        );
    }

    @PostMapping("/usuario-liga")
    public ResponseEntity<UsuLigDto> save(@RequestBody UsuLigDto dto) {
        // DTO -> ENTIDAD (IDs -> objetos)
        UsuLig ul = UsuLig.builder()
                .usuario(Usuario.builder().idUsuario(dto.getIdUsuario()).build())
                .liga(Liga.builder().idLiga(dto.getIdLiga()).build())
                .rol(dto.getRol())
                .build();

        ul = usuLigService.save(ul);

        return ResponseEntity.ok(
                UsuLigDto.builder()
                        .idUsuario(ul.getUsuario().getIdUsuario())
                        .idLiga(ul.getLiga().getIdLiga())
                        .rol(ul.getRol())
                        .build()
        );
    }

    @DeleteMapping("/usuario-liga/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        usuLigService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
