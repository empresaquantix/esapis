package com.example.EASYSPORTS.service;

import com.example.EASYSPORTS.model.CartaDestacada;
import java.util.List;

public interface CartaDestacadaService {

    List<CartaDestacada> getAll();

    CartaDestacada getById(Integer id);

    CartaDestacada save(CartaDestacada cartadestacada);

    void delete(Integer id);

    CartaDestacada update(Integer id, CartaDestacada cartaDestacada);
}

