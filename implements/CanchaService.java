package com.example.EASYSPORTS.service;

import com.example.EASYSPORTS.model.Cancha;
import java.util.List;

public interface CanchaService {

    List<Cancha> getAll();

    Cancha getById(Integer id);

    Cancha save(Cancha cancha);

    void delete(Integer id);

    Cancha update(Integer id, Cancha cancha);
}
