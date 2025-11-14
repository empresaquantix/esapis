package com.example.EASYSPORTS.service.impl;

import com.example.EASYSPORTS.model.BuzonSugerencias;
import com.example.EASYSPORTS.repository.BuzonSugerenciasRepository;
import com.example.EASYSPORTS.service.BuzonSugerenciasService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class BuzonSugerenciasServiceImpl implements BuzonSugerenciasService {

    private final BuzonSugerenciasRepository buzonSugerenciasRepository;

    @Override
    public List<BuzonSugerencias> getAll() {
        return buzonSugerenciasRepository.findAll();
    }

    @Override
    public BuzonSugerencias getById(Integer id) {
        return buzonSugerenciasRepository.findById(id).orElse(null);
    }

    @Override
    public BuzonSugerencias save(BuzonSugerencias buzon) {
        return buzonSugerenciasRepository.save(buzon);
    }

    @Override
    public void delete(Integer id) {
        buzonSugerenciasRepository.deleteById(id);
    }

    @Override
    public BuzonSugerencias update(Integer id, BuzonSugerencias buzon) {
        BuzonSugerencias aux = buzonSugerenciasRepository.getById(id);
        if (aux == null) {
            return null;
        }

        aux.setUsuario(buzon.getUsuario());
        aux.setMensaje(buzon.getMensaje());
        aux.setEstado(buzon.getEstado());
        // fecha_envio no cambia

        buzonSugerenciasRepository.save(aux);
        return aux;
    }
}
