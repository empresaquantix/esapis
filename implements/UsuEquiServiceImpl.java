package com.example.EASYSPORTS.service.impl;

import com.example.EASYSPORTS.model.UsuEqui;
import com.example.EASYSPORTS.repository.UsuEquiRepository;
import com.example.EASYSPORTS.service.UsuEquiService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class UsuEquiServiceImpl implements UsuEquiService {

    private final UsuEquiRepository usuEquiRepository;

    @Override
    public List<UsuEqui> getAll() {
        return usuEquiRepository.findAll();
    }

    @Override
    public UsuEqui getById(Long id) {
        return usuEquiRepository.findById(id).orElse(null);
    }

    @Override
    public UsuEqui save(UsuEqui usuEqui) {
        return usuEquiRepository.save(usuEqui);
    }

    @Override
    public void delete(Long id) {
        usuEquiRepository.deleteById(id);
    }

    @Override
    public UsuEqui update(Long id, UsuEqui usuEqui) {
        UsuEqui aux = usuEquiRepository.getById(id);
        if (aux == null) {
            return null;
        }

        // aquí usamos los mismos campos que tiene la entidad:
        aux.setUsuario(usuEqui.getUsuario());
        aux.setEquipo(usuEqui.getEquipo());

        usuEquiRepository.save(aux);
        return aux;
    }
}
