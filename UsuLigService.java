package com.example.EASYSPORTS.service;

import com.example.EASYSPORTS.model.UsuLig;
import java.util.List;

public interface UsuLigService {

    List<UsuLig> getAll();

    UsuLig getById(Long id);

    UsuLig save(UsuLig usuLig);

    void delete(Long id);

    UsuLig update(Long id, UsuLig usuLig);
}

