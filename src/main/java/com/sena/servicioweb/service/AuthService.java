package com.sena.servicioweb.service;

import com.sena.servicioweb.dto.AuthRequest;
import com.sena.servicioweb.model.Usuario;
import com.sena.servicioweb.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Servicio con la lógica de registro e inicio de sesión.
 */
@Service
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Registra un usuario nuevo si no existe.
     */
    public String registrar(AuthRequest request) {
        Optional<Usuario> usuarioExistente = usuarioRepository.findByUsername(request.getUsername());

        if (usuarioExistente.isPresent()) {
            return "El usuario ya existe";
        }

        Usuario usuario = new Usuario(request.getUsername(), request.getPassword());
        usuarioRepository.save(usuario);

        return "Usuario registrado correctamente";
    }

    /**
     * Valida las credenciales para el inicio de sesión.
     */
    public String login(AuthRequest request) {
        Optional<Usuario> usuario = usuarioRepository.findByUsername(request.getUsername());

        if (usuario.isPresent() && usuario.get().getPassword().equals(request.getPassword())) {
            return "Autenticación satisfactoria";
        }

        return "Error en la autenticación";
    }
}