package com.example.EASYSPORTS.service;

import com.example.EASYSPORTS.model.Publicidad;
import java.util.List;

public interface PublicidadService {

    List<Publicidad> getAll();

    Publicidad getById(Integer id);

    Publicidad save(Publicidad publicidad);

    void delete(Integer id);

    Publicidad update(Integer id, Publicidad publicidad);
}

