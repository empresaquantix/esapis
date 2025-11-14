package com.example.EASYSPORTS.service;

import com.example.EASYSPORTS.model.Equipo;
import java.util.List;

public interface EquipoService {

    List<Equipo> getAll();

    Equipo getById(Integer id);

    Equipo save(Equipo equipo);

    void delete(Integer id);

    Equipo update(Integer id, Equipo equipo);
}

