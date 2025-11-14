package com.example.EASYSPORTS.service.impl;

import com.example.EASYSPORTS.model.UsuLig;
import com.example.EASYSPORTS.repository.UsuLigRepository;
import com.example.EASYSPORTS.service.UsuLigService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class UsuLigServiceImpl implements UsuLigService {

    private final UsuLigRepository usuLigRepository;

    @Override
    public List<UsuLig> getAll() {
        return usuLigRepository.findAll();
    }

    @Override
    public UsuLig getById(Long id) {
        return usuLigRepository.findById(id).orElse(null);
    }

    @Override
    public UsuLig save(UsuLig usuLig) {
        return usuLigRepository.save(usuLig);
    }

    @Override
    public void delete(Long id) {
        usuLigRepository.deleteById(id);
    }

    @Override
    public UsuLig update(Long id, UsuLig usuLig) {
        UsuLig aux = usuLigRepository.getById(id);
        if (aux == null) {
            return null;
        }

        // En tablas de relación normalmente solo cambia el rol
        aux.setRol(usuLig.getRol());

        usuLigRepository.save(aux);
        return aux;
    }
}
