package com.example.EASYSPORTS.service.impl;

import com.example.EASYSPORTS.model.Cancha;
import com.example.EASYSPORTS.repository.CanchaRepository;
import com.example.EASYSPORTS.service.CanchaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class CanchaServiceImpl implements CanchaService {

    private final CanchaRepository canchaRepository;

    @Override
    public List<Cancha> getAll() {
        return canchaRepository.findAll();
    }

    @Override
    public Cancha getById(Integer id) {
        return canchaRepository.findById(id).orElse(null);
    }

    @Override
    public Cancha save(Cancha cancha) {
        return canchaRepository.save(cancha);
    }

    @Override
    public void delete(Integer id) {
        canchaRepository.deleteById(id);
    }

    @Override
    public Cancha update(Integer id, Cancha cancha) {
        Cancha aux = canchaRepository.getById(id);
        if (aux == null) {
            return null;
        }

        aux.setNombre(cancha.getNombre());
        aux.setDireccion(cancha.getDireccion());
        aux.setCiudad(cancha.getCiudad());
        aux.setTipo(cancha.getTipo());
        aux.setTelefono(cancha.getTelefono());

        canchaRepository.save(aux);
        return aux;
    }
}
