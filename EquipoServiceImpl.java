package com.example.EASYSPORTS.service.impl;

import com.example.EASYSPORTS.model.Equipo;
import com.example.EASYSPORTS.repository.EquipoRepository;
import com.example.EASYSPORTS.service.EquipoService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class EquipoServiceImpl implements EquipoService {

    private final EquipoRepository equipoRepository;

    @Override
    public List<Equipo> getAll() {
        return equipoRepository.findAll();
    }

    @Override
    public Equipo getById(Integer id) {
        return equipoRepository.findById(id).orElse(null);
    }

    @Override
    public Equipo save(Equipo equipo) {
        return equipoRepository.save(equipo);
    }

    @Override
    public void delete(Integer id) {
        equipoRepository.deleteById(id);
    }

    @Override
    public Equipo update(Integer id, Equipo equipo) {
        Equipo aux = equipoRepository.getById(id);
        if (aux == null) {
            return null;
        }

        aux.setNombre(equipo.getNombre());
        aux.setDescripcion(equipo.getDescripcion());
        aux.setDueno(equipo.getDueno());
        // fecha_creacion normalmente no se cambia

        equipoRepository.save(aux);
        return aux;
    }
}
