package com.example.EASYSPORTS.controller;

import com.example.EASYSPORTS.dto.CartaDestacadaDto;
import com.example.EASYSPORTS.model.CartaDestacada;
import com.example.EASYSPORTS.model.Usuario;
import com.example.EASYSPORTS.service.CartaDestacadaService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Easysports/api")
@RestController
@AllArgsConstructor
public class CartaDestacadaController {

    private final CartaDestacadaService cartaDestacadaService;

    @GetMapping("/carta-destacada")
    public ResponseEntity<List<CartaDestacadaDto>> lista() {
        List<CartaDestacada> lista = cartaDestacadaService.getAll();
        if (lista == null || lista.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                lista.stream()
                        .map(c -> CartaDestacadaDto.builder()
                                .idCarta(c.getIdCarta())
                                .idUsuario(c.getUsuario().getIdUsuario())
                                .titulo(c.getTitulo())
                                .contenido(c.getContenido())
                                .fechaCreacion(c.getFechaCreacion().toString())
                                .build())
                        .collect(Collectors.toList())
        );
    }

    @PostMapping("/carta-destacada")
    public ResponseEntity<CartaDestacadaDto> save(@RequestBody CartaDestacadaDto dto) {
        CartaDestacada c = CartaDestacada.builder()
                .usuario(Usuario.builder().idUsuario(dto.getIdUsuario()).build())
                .titulo(dto.getTitulo())
                .contenido(dto.getContenido())
                .build();

        c = cartaDestacadaService.save(c);

        return ResponseEntity.ok(
                CartaDestacadaDto.builder()
                        .idCarta(c.getIdCarta())
                        .idUsuario(c.getUsuario().getIdUsuario())
                        .titulo(c.getTitulo())
                        .contenido(c.getContenido())
                        .fechaCreacion(c.getFechaCreacion().toString())
                        .build()
        );
    }

    @DeleteMapping("/carta-destacada/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        cartaDestacadaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
