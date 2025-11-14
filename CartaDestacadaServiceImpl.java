package com.example.EASYSPORTS.service.impl;

import com.example.EASYSPORTS.model.CartaDestacada;
import com.example.EASYSPORTS.repository.CartaDestacadaRepository;
import com.example.EASYSPORTS.service.CartaDestacadaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class CartaDestacadaServiceImpl implements CartaDestacadaService {

    private final CartaDestacadaRepository cartaDestacadaRepository;

    @Override
    public List<CartaDestacada> getAll() {
        return cartaDestacadaRepository.findAll();
    }

    @Override
    public CartaDestacada getById(Integer id) {
        return cartaDestacadaRepository.findById(id).orElse(null);
    }

    @Override
    public CartaDestacada save(CartaDestacada carta) {
        return cartaDestacadaRepository.save(carta);
    }

    @Override
    public void delete(Integer id) {
        cartaDestacadaRepository.deleteById(id);
    }

    @Override
    public CartaDestacada update(Integer id, CartaDestacada carta) {
        CartaDestacada aux = cartaDestacadaRepository.getById(id);
        if (aux == null) {
            return null;
        }

        aux.setUsuario(carta.getUsuario());
        aux.setTitulo(carta.getTitulo());
        aux.setContenido(carta.getContenido());
        // fecha_creacion no se modifica

        cartaDestacadaRepository.save(aux);
        return aux;
    }
}
