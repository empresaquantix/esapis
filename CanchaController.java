package com.example.EASYSPORTS.controller;

import com.example.EASYSPORTS.dto.CanchaDto;
import com.example.EASYSPORTS.model.Cancha;
import com.example.EASYSPORTS.service.CanchaService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Easysports/api")
@RestController
@AllArgsConstructor
public class CanchaController {

    private final CanchaService canchaService;

    @GetMapping("/cancha")
    public ResponseEntity<List<CanchaDto>> lista() {
        List<Cancha> canchas = canchaService.getAll();
        if (canchas == null || canchas.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                canchas.stream()
                        .map(c -> CanchaDto.builder()
                                .idCancha(c.getIdCancha())
                                .nombre(c.getNombre())
                                .direccion(c.getDireccion())
                                .ciudad(c.getCiudad())
                                .tipo(c.getTipo())
                                .telefono(c.getTelefono())
                                .build())
                        .collect(Collectors.toList())
        );
    }

    @GetMapping("/cancha/{id}")
    public ResponseEntity<CanchaDto> getById(@PathVariable Integer id) {
        Cancha c = canchaService.getById(id);
        if (c == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                CanchaDto.builder()
                        .idCancha(c.getIdCancha())
                        .nombre(c.getNombre())
                        .direccion(c.getDireccion())
                        .ciudad(c.getCiudad())
                        .tipo(c.getTipo())
                        .telefono(c.getTelefono())
                        .build()
        );
    }

    @PostMapping("/cancha")
    public ResponseEntity<CanchaDto> save(@RequestBody CanchaDto dto) {
        Cancha c = Cancha.builder()
                .nombre(dto.getNombre())
                .direccion(dto.getDireccion())
                .ciudad(dto.getCiudad())
                .tipo(dto.getTipo())
                .telefono(dto.getTelefono())
                .build();

        c = canchaService.save(c);

        return ResponseEntity.ok(
                CanchaDto.builder()
                        .idCancha(c.getIdCancha())
                        .nombre(c.getNombre())
                        .direccion(c.getDireccion())
                        .ciudad(c.getCiudad())
                        .tipo(c.getTipo())
                        .telefono(c.getTelefono())
                        .build()
        );
    }

    @PutMapping("/cancha/{id}")
    public ResponseEntity<CanchaDto> update(@PathVariable Integer id,
                                            @RequestBody CanchaDto dto) {
        Cancha aux = canchaService.update(id,
                Cancha.builder()
                        .nombre(dto.getNombre())
                        .direccion(dto.getDireccion())
                        .ciudad(dto.getCiudad())
                        .tipo(dto.getTipo())
                        .telefono(dto.getTelefono())
                        .build()
        );
        if (aux == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                CanchaDto.builder()
                        .idCancha(aux.getIdCancha())
                        .nombre(aux.getNombre())
                        .direccion(aux.getDireccion())
                        .ciudad(aux.getCiudad())
                        .tipo(aux.getTipo())
                        .telefono(aux.getTelefono())
                        .build()
        );
    }

    @DeleteMapping("/cancha/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        canchaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
