package com.example.EASYSPORTS.service.impl;

import com.example.EASYSPORTS.model.Publicidad;
import com.example.EASYSPORTS.repository.PublicidadRepository;
import com.example.EASYSPORTS.service.PublicidadService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class PublicidadServiceImpl implements PublicidadService {

    private final PublicidadRepository publicidadRepository;

    @Override
    public List<Publicidad> getAll() {
        return publicidadRepository.findAll();
    }

    @Override
    public Publicidad getById(Integer id) {
        return publicidadRepository.findById(id).orElse(null);
    }

    @Override
    public Publicidad save(Publicidad publicidad) {
        return publicidadRepository.save(publicidad);
    }

    @Override
    public void delete(Integer id) {
        publicidadRepository.deleteById(id);
    }

    @Override
    public Publicidad update(Integer id, Publicidad publicidad) {
        Publicidad aux = publicidadRepository.getById(id);
        if (aux == null) {
            return null;
        }

        aux.setTitulo(publicidad.getTitulo());
        aux.setContenido(publicidad.getContenido());
        aux.setUrlImagen(publicidad.getUrlImagen());
        aux.setUrlDestino(publicidad.getUrlDestino());
        aux.setFechaInicio(publicidad.getFechaInicio());
        aux.setFechaFin(publicidad.getFechaFin());
        aux.setActiva(publicidad.getActiva());

        publicidadRepository.save(aux);
        return aux;
    }
}
