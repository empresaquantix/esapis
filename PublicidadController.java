package com.example.EASYSPORTS.controller;

import com.example.EASYSPORTS.dto.PublicidadDto;
import com.example.EASYSPORTS.model.Publicidad;
import com.example.EASYSPORTS.service.PublicidadService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Easysports/api")
@RestController
@AllArgsConstructor
public class PublicidadController {

    private final PublicidadService publicidadService;

    @GetMapping("/publicidad")
    public ResponseEntity<List<PublicidadDto>> lista() {
        List<Publicidad> lista = publicidadService.getAll();
        if (lista == null || lista.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                lista.stream()
                        .map(p -> PublicidadDto.builder()
                                .idPublicidad(p.getIdPublicidad())
                                .titulo(p.getTitulo())
                                .contenido(p.getContenido())
                                .urlImagen(p.getUrlImagen())
                                .urlDestino(p.getUrlDestino())
                                .fechaInicio(p.getFechaInicio() != null ? p.getFechaInicio().toString() : null)
                                .fechaFin(p.getFechaFin() != null ? p.getFechaFin().toString() : null)
                                .activa(p.getActiva())
                                .build())
                        .collect(Collectors.toList())
        );
    }

    @PostMapping("/publicidad")
    public ResponseEntity<PublicidadDto> save(@RequestBody PublicidadDto dto) {
        Publicidad p = Publicidad.builder()
                .titulo(dto.getTitulo())
                .contenido(dto.getContenido())
                .urlImagen(dto.getUrlImagen())
                .urlDestino(dto.getUrlDestino())
                .fechaInicio(dto.getFechaInicio() != null ? Timestamp.valueOf(dto.getFechaInicio()).toLocalDateTime() : null)
                .fechaFin(dto.getFechaFin() != null ? Timestamp.valueOf(dto.getFechaFin()).toLocalDateTime() : null)
                .activa(dto.getActiva())
                .build();

        p = publicidadService.save(p);

        return ResponseEntity.ok(
                PublicidadDto.builder()
                        .idPublicidad(p.getIdPublicidad())
                        .titulo(p.getTitulo())
                        .contenido(p.getContenido())
                        .urlImagen(p.getUrlImagen())
                        .urlDestino(p.getUrlDestino())
                        .fechaInicio(p.getFechaInicio() != null ? p.getFechaInicio().toString() : null)
                        .fechaFin(p.getFechaFin() != null ? p.getFechaFin().toString() : null)
                        .activa(p.getActiva())
                        .build()
        );
    }

    @DeleteMapping("/publicidad/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        publicidadService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
