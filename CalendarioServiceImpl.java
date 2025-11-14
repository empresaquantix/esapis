package com.example.EASYSPORTS.service.impl;

import com.example.EASYSPORTS.model.Calendario;
import com.example.EASYSPORTS.repository.CalendarioRepository;
import com.example.EASYSPORTS.service.CalendarioService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class CalendarioServiceImpl implements CalendarioService {

    private final CalendarioRepository calendarioRepository;

    @Override
    public List<Calendario> getAll() {
        return calendarioRepository.findAll();
    }

    @Override
    public Calendario getById(Integer id) {
        return calendarioRepository.findById(id).orElse(null);
    }

    @Override
    public Calendario save(Calendario calendario) {
        return calendarioRepository.save(calendario);
    }

    @Override
    public void delete(Integer id) {
        calendarioRepository.deleteById(id);
    }

    @Override
    public Calendario update(Integer id, Calendario calendario) {
        Calendario aux = calendarioRepository.getById(id);
        if (aux == null) {
            return null;
        }

        aux.setFechaPartido(calendario.getFechaPartido());
        aux.setEquipoLocal(calendario.getEquipoLocal());
        aux.setEquipoVisitante(calendario.getEquipoVisitante());
        aux.setCancha(calendario.getCancha());
        aux.setLiga(calendario.getLiga());
        aux.setEstado(calendario.getEstado());
        aux.setMarcadorLocal(calendario.getMarcadorLocal());
        aux.setMarcadorVisitante(calendario.getMarcadorVisitante());

        calendarioRepository.save(aux);
        return aux;
    }
}
