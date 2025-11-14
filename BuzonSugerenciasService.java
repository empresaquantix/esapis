package com.example.EASYSPORTS.service;

import com.example.EASYSPORTS.model.BuzonSugerencias;

import java.util.List;

public interface BuzonSugerenciasService {

    List<BuzonSugerencias> getAll();

    BuzonSugerencias getById(Integer id);

    BuzonSugerencias save(BuzonSugerencias buzonSugerencias);

    void delete(Integer id);

    BuzonSugerencias update(Integer id, BuzonSugerencias buzonSugerencias);
}

