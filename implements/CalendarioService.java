package com.example.EASYSPORTS.service;

import com.example.EASYSPORTS.model.Calendario;
import java.util.List;

public interface CalendarioService {

    List<Calendario> getAll();

    Calendario getById(Integer id);

    Calendario save(Calendario calendario);

    void delete(Integer id);

    Calendario update(Integer id, Calendario calendario);
}
