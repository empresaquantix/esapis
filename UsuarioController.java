package com.example.EASYSPORTS.controller;

import com.example.EASYSPORTS.dto.UsuarioDto;
import com.example.EASYSPORTS.model.Usuario;
import com.example.EASYSPORTS.service.UsuarioService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Easysports/api")
@RestController
@AllArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping("/usuario")
    public ResponseEntity<List<UsuarioDto>> lista(
            @RequestParam(name = "correo", defaultValue = "", required = false) String correo) {

        List<Usuario> usuarios = usuarioService.getAll();
        if (usuarios == null || usuarios.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                usuarios.stream()
                        .filter(u -> correo == null || correo.isEmpty()
                                || u.getCorreoElectronico().equalsIgnoreCase(correo))
                        .map(u -> UsuarioDto.builder()
                                .idUsuario(u.getIdUsuario())
                                .nombre(u.getNombre())
                                .apellido(u.getApellido())
                                .edad(u.getEdad())
                                .sexo(u.getSexo())
                                .correoElectronico(u.getCorreoElectronico())
                                .contrasena(u.getContrasena())
                                .fechaRegistro(u.getFechaRegistro().toString())
                                .build())
                        .collect(Collectors.toList())
        );
    }

    @GetMapping("/usuario/{id}")
    public ResponseEntity<UsuarioDto> getById(@PathVariable Integer id) {
        Usuario u = usuarioService.getById(id);
        if (u == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                UsuarioDto.builder()
                        .idUsuario(u.getIdUsuario())
                        .nombre(u.getNombre())
                        .apellido(u.getApellido())
                        .edad(u.getEdad())
                        .sexo(u.getSexo())
                        .correoElectronico(u.getCorreoElectronico())
                        .contrasena(u.getContrasena())
                        .fechaRegistro(u.getFechaRegistro().toString())
                        .build()
        );
    }

    @PostMapping("/usuario")
    public ResponseEntity<UsuarioDto> save(@RequestBody UsuarioDto dto) {
        Usuario u = Usuario.builder()
                .nombre(dto.getNombre())
                .apellido(dto.getApellido())
                .edad(dto.getEdad())
                .sexo(dto.getSexo())
                .correoElectronico(dto.getCorreoElectronico())
                .contrasena(dto.getContrasena())
                .build();

        u = usuarioService.save(u);

        return ResponseEntity.ok(
                UsuarioDto.builder()
                        .idUsuario(u.getIdUsuario())
                        .nombre(u.getNombre())
                        .apellido(u.getApellido())
                        .edad(u.getEdad())
                        .sexo(u.getSexo())
                        .correoElectronico(u.getCorreoElectronico())
                        .contrasena(u.getContrasena())
                        .fechaRegistro(u.getFechaRegistro().toString())
                        .build()
        );
    }

    @DeleteMapping("/usuario/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        usuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/usuario/{id}")
    public ResponseEntity<UsuarioDto> update(@PathVariable Integer id,
                                             @RequestBody UsuarioDto dto) {

        Usuario aux = usuarioService.update(id,
                Usuario.builder()
                        .nombre(dto.getNombre())
                        .apellido(dto.getApellido())
                        .edad(dto.getEdad())
                        .sexo(dto.getSexo())
                        .correoElectronico(dto.getCorreoElectronico())
                        .contrasena(dto.getContrasena())
                        .build()
        );

        if (aux == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                UsuarioDto.builder()
                        .idUsuario(aux.getIdUsuario())
                        .nombre(aux.getNombre())
                        .apellido(aux.getApellido())
                        .edad(aux.getEdad())
                        .sexo(aux.getSexo())
                        .correoElectronico(aux.getCorreoElectronico())
                        .contrasena(aux.getContrasena())
                        .fechaRegistro(aux.getFechaRegistro().toString())
                        .build()
        );
    }
}

