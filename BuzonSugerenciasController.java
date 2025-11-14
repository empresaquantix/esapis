package com.example.EASYSPORTS.controller;

import com.example.EASYSPORTS.dto.BuzonSugerenciasDto;
import com.example.EASYSPORTS.model.BuzonSugerencias;
import com.example.EASYSPORTS.model.Usuario;
import com.example.EASYSPORTS.service.BuzonSugerenciasService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Easysports/api")
@RestController
@AllArgsConstructor
public class BuzonSugerenciasController {

    private final BuzonSugerenciasService buzonSugerenciasService;

    @GetMapping("/buzon-sugerencias")
    public ResponseEntity<List<BuzonSugerenciasDto>> lista() {
        List<BuzonSugerencias> lista = buzonSugerenciasService.getAll();
        if (lista == null || lista.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                lista.stream()
                        .map(b -> BuzonSugerenciasDto.builder()
                                .idMensaje(b.getIdMensaje())
                                .idUsuario(b.getUsuario().getIdUsuario())
                                .mensaje(b.getMensaje())
                                .fechaEnvio(b.getFechaEnvio().toString())
                                .estado(b.getEstado())
                                .build())
                        .collect(Collectors.toList())
        );
    }

    @PostMapping("/buzon-sugerencias")
    public ResponseEntity<BuzonSugerenciasDto> save(@RequestBody BuzonSugerenciasDto dto) {
        BuzonSugerencias b = BuzonSugerencias.builder()
                .usuario(Usuario.builder().idUsuario(dto.getIdUsuario()).build())
                .mensaje(dto.getMensaje())
                .estado(dto.getEstado())
                .build();

        b = buzonSugerenciasService.save(b);

        return ResponseEntity.ok(
                BuzonSugerenciasDto.builder()
                        .idMensaje(b.getIdMensaje())
                        .idUsuario(b.getUsuario().getIdUsuario())
                        .mensaje(b.getMensaje())
                        .fechaEnvio(b.getFechaEnvio().toString())
                        .estado(b.getEstado())
                        .build()
        );
    }

    @DeleteMapping("/buzon-sugerencias/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        buzonSugerenciasService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
