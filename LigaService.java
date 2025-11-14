package com.example.EASYSPORTS.service;

import com.example.EASYSPORTS.model.Liga;
import java.util.List;

public interface LigaService {

    List<Liga> getAll();

    Liga getById(Integer id);

    Liga save(Liga liga);

    void delete(Integer id);

    Liga update(Integer id, Liga liga);
}

