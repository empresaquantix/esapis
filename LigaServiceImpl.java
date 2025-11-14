package com.example.EASYSPORTS.service.impl;

import com.example.EASYSPORTS.model.Liga;
import com.example.EASYSPORTS.repository.LigaRepository;
import com.example.EASYSPORTS.service.LigaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class LigaServiceImpl implements LigaService {

    private final LigaRepository ligaRepository;

    @Override
    public List<Liga> getAll() {
        return ligaRepository.findAll();
    }

    @Override
    public Liga getById(Integer id) {
        return ligaRepository.findById(id).orElse(null);
    }

    @Override
    public Liga save(Liga liga) {
        return ligaRepository.save(liga);
    }

    @Override
    public void delete(Integer id) {
        ligaRepository.deleteById(id);
    }

    @Override
    public Liga update(Integer id, Liga liga) {
        Liga aux = ligaRepository.getById(id);
        if (aux == null) {
            return null;
        }

        aux.setNombre(liga.getNombre());
        aux.setDescripcion(liga.getDescripcion());
        aux.setAdmin(liga.getAdmin());

        ligaRepository.save(aux);
        return aux;
    }
}
