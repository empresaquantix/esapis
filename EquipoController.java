package com.example.EASYSPORTS.controller;

import com.example.EASYSPORTS.dto.EquipoDto;
import com.example.EASYSPORTS.model.Equipo;
import com.example.EASYSPORTS.model.Usuario;
import com.example.EASYSPORTS.service.EquipoService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Easysports/api")
@RestController
@AllArgsConstructor
public class EquipoController {

    private final EquipoService equipoService;

    @GetMapping("/equipo")
    public ResponseEntity<List<EquipoDto>> lista() {
        List<Equipo> equipos = equipoService.getAll();
        if (equipos == null || equipos.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                equipos.stream()
                        .map(e -> EquipoDto.builder()
                                .idEquipo(e.getIdEquipo())
                                .nombre(e.getNombre())
                                .descripcion(e.getDescripcion())
                                .fechaCreacion(e.getFechaCreacion().toString())
                                .idDueno(e.getDueno().getIdUsuario())
                                .nombreDueno(e.getDueno().getNombre())
                                .build())
                        .collect(Collectors.toList())
        );
    }

    @GetMapping("/equipo/{id}")
    public ResponseEntity<EquipoDto> getById(@PathVariable Integer id) {
        Equipo e = equipoService.getById(id);
        if (e == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                EquipoDto.builder()
                        .idEquipo(e.getIdEquipo())
                        .nombre(e.getNombre())
                        .descripcion(e.getDescripcion())
                        .fechaCreacion(e.getFechaCreacion().toString())
                        .idDueno(e.getDueno().getIdUsuario())
                        .nombreDueno(e.getDueno().getNombre())
                        .build()
        );
    }

    @PostMapping("/equipo")
    public ResponseEntity<EquipoDto> save(@RequestBody EquipoDto dto) {
        Equipo e = Equipo.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .dueno(Usuario.builder().idUsuario(dto.getIdDueno()).build())
                .build();

        e = equipoService.save(e);

        return ResponseEntity.ok(
                EquipoDto.builder()
                        .idEquipo(e.getIdEquipo())
                        .nombre(e.getNombre())
                        .descripcion(e.getDescripcion())
                        .fechaCreacion(e.getFechaCreacion().toString())
                        .idDueno(e.getDueno().getIdUsuario())
                        .nombreDueno(e.getDueno().getNombre())
                        .build()
        );
    }

    @PutMapping("/equipo/{id}")
    public ResponseEntity<EquipoDto> update(@PathVariable Integer id,
                                            @RequestBody EquipoDto dto) {
        Equipo aux = equipoService.update(id,
                Equipo.builder()
                        .nombre(dto.getNombre())
                        .descripcion(dto.getDescripcion())
                        .dueno(Usuario.builder().idUsuario(dto.getIdDueno()).build())
                        .build()
        );
        if (aux == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                EquipoDto.builder()
                        .idEquipo(aux.getIdEquipo())
                        .nombre(aux.getNombre())
                        .descripcion(aux.getDescripcion())
                        .fechaCreacion(aux.getFechaCreacion().toString())
                        .idDueno(aux.getDueno().getIdUsuario())
                        .nombreDueno(aux.getDueno().getNombre())
                        .build()
        );
    }

    @DeleteMapping("/equipo/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        equipoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
