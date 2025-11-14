package com.example.EASYSPORTS.service;

import com.example.EASYSPORTS.model.UsuEqui;
import java.util.List;

public interface UsuEquiService {

    List<UsuEqui> getAll();

    UsuEqui getById(Long id);

    UsuEqui save(UsuEqui usuEqui);

    void delete(Long id);

    UsuEqui update(Long id, UsuEqui usuEqui);
}

