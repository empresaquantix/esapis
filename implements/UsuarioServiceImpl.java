package com.example.EASYSPORTS.service.impl;

import com.example.EASYSPORTS.model.Usuario;
import com.example.EASYSPORTS.repository.UsuarioRepository;
import com.example.EASYSPORTS.service.UsuarioService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public List<Usuario> getAll() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario getById(Integer id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    @Override
    public Usuario save(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public void delete(Integer id) {
        usuarioRepository.deleteById(id);
    }

    @Override
    public Usuario update(Integer id, Usuario usuario) {
        Usuario aux = usuarioRepository.getById(id);
        if (aux == null) {
            return null;
        }

        aux.setNombre(usuario.getNombre());
        aux.setApellido(usuario.getApellido());
        aux.setEdad(usuario.getEdad());
        aux.setSexo(usuario.getSexo());
        aux.setCorreoElectronico(usuario.getCorreoElectronico());
        aux.setContrasena(usuario.getContrasena());

        usuarioRepository.save(aux);
        return aux;
    }
}
