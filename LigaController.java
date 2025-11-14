package com.example.EASYSPORTS.controller;

import com.example.EASYSPORTS.dto.LigaDto;
import com.example.EASYSPORTS.model.Liga;
import com.example.EASYSPORTS.model.Usuario;
import com.example.EASYSPORTS.service.LigaService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Easysports/api")
@RestController
@AllArgsConstructor
public class LigaController {

    private final LigaService ligaService;

    @GetMapping("/liga")
    public ResponseEntity<List<LigaDto>> lista() {
        List<Liga> ligas = ligaService.getAll();
        if (ligas == null || ligas.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                ligas.stream()
                        .map(l -> LigaDto.builder()
                                .idLiga(l.getIdLiga())
                                .nombre(l.getNombre())
                                .descripcion(l.getDescripcion())
                                .idAdmin(l.getAdmin().getIdUsuario())
                                .nombreAdmin(l.getAdmin().getNombre())
                                .build())
                        .collect(Collectors.toList())
        );
    }

    @GetMapping("/liga/{id}")
    public ResponseEntity<LigaDto> getById(@PathVariable Integer id) {
        Liga l = ligaService.getById(id);
        if (l == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                LigaDto.builder()
                        .idLiga(l.getIdLiga())
                        .nombre(l.getNombre())
                        .descripcion(l.getDescripcion())
                        .idAdmin(l.getAdmin().getIdUsuario())
                        .nombreAdmin(l.getAdmin().getNombre())
                        .build()
        );
    }

    @PostMapping("/liga")
    public ResponseEntity<LigaDto> save(@RequestBody LigaDto dto) {
        Liga l = Liga.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .admin(Usuario.builder().idUsuario(dto.getIdAdmin()).build())
                .build();

        l = ligaService.save(l);

        return ResponseEntity.ok(
                LigaDto.builder()
                        .idLiga(l.getIdLiga())
                        .nombre(l.getNombre())
                        .descripcion(l.getDescripcion())
                        .idAdmin(l.getAdmin().getIdUsuario())
                        .nombreAdmin(l.getAdmin().getNombre())
                        .build()
        );
    }

    @PutMapping("/liga/{id}")
    public ResponseEntity<LigaDto> update(@PathVariable Integer id,
                                          @RequestBody LigaDto dto) {
        Liga aux = ligaService.update(id,
                Liga.builder()
                        .nombre(dto.getNombre())
                        .descripcion(dto.getDescripcion())
                        .admin(Usuario.builder().idUsuario(dto.getIdAdmin()).build())
                        .build()
        );
        if (aux == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                LigaDto.builder()
                        .idLiga(aux.getIdLiga())
                        .nombre(aux.getNombre())
                        .descripcion(aux.getDescripcion())
                        .idAdmin(aux.getAdmin().getIdUsuario())
                        .nombreAdmin(aux.getAdmin().getNombre())
                        .build()
        );
    }

    @DeleteMapping("/liga/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        ligaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
