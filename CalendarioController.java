package com.example.EASYSPORTS.controller;

import com.example.EASYSPORTS.dto.CalendarioDto;
import com.example.EASYSPORTS.model.Calendario;
import com.example.EASYSPORTS.model.Cancha;
import com.example.EASYSPORTS.model.Equipo;
import com.example.EASYSPORTS.model.Liga;
import com.example.EASYSPORTS.service.CalendarioService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Easysports/api")
@RestController
@AllArgsConstructor
public class CalendarioController {

    private final CalendarioService calendarioService;

    @GetMapping("/calendario")
    public ResponseEntity<List<CalendarioDto>> lista() {
        List<Calendario> lista = calendarioService.getAll();
        if (lista == null || lista.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                lista.stream()
                        .map(c -> CalendarioDto.builder()
                                .idFecha(c.getIdFecha())
                                .fechaPartido(c.getFechaPartido().toString())
                                .idEquipoLocal(c.getEquipoLocal().getIdEquipo())
                                .idEquipoVisitante(c.getEquipoVisitante().getIdEquipo())
                                .idCancha(c.getCancha().getIdCancha())
                                .idLiga(c.getLiga() != null ? c.getLiga().getIdLiga() : null)
                                .estado(c.getEstado())
                                .marcadorLocal(c.getMarcadorLocal())
                                .marcadorVisitante(c.getMarcadorVisitante())
                                .build())
                        .collect(Collectors.toList())
        );
    }

    @PostMapping("/calendario")
    public ResponseEntity<CalendarioDto> save(@RequestBody CalendarioDto dto) {
        Calendario c = Calendario.builder()
                .fechaPartido(Timestamp.valueOf(dto.getFechaPartido()).toLocalDateTime())
                .equipoLocal(Equipo.builder().idEquipo(dto.getIdEquipoLocal()).build())
                .equipoVisitante(Equipo.builder().idEquipo(dto.getIdEquipoVisitante()).build())
                .cancha(Cancha.builder().idCancha(dto.getIdCancha()).build())
                .liga(dto.getIdLiga() != null ? Liga.builder().idLiga(dto.getIdLiga()).build() : null)
                .estado(dto.getEstado())
                .marcadorLocal(dto.getMarcadorLocal())
                .marcadorVisitante(dto.getMarcadorVisitante())
                .build();

        c = calendarioService.save(c);

        return ResponseEntity.ok(
                CalendarioDto.builder()
                        .idFecha(c.getIdFecha())
                        .fechaPartido(c.getFechaPartido().toString())
                        .idEquipoLocal(c.getEquipoLocal().getIdEquipo())
                        .idEquipoVisitante(c.getEquipoVisitante().getIdEquipo())
                        .idCancha(c.getCancha().getIdCancha())
                        .idLiga(c.getLiga() != null ? c.getLiga().getIdLiga() : null)
                        .estado(c.getEstado())
                        .marcadorLocal(c.getMarcadorLocal())
                        .marcadorVisitante(c.getMarcadorVisitante())
                        .build()
        );
    }

    @DeleteMapping("/calendario/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        calendarioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
