package com.sena.servicioweb.controller;

import com.sena.servicioweb.dto.AuthRequest;
import com.sena.servicioweb.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para registro e inicio de sesión.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * Endpoint para registrar usuarios.
     */
    @PostMapping("/registro")
    public String registrar(@RequestBody AuthRequest request) {
        return authService.registrar(request);
    }

    /**
     * Endpoint para iniciar sesión.
     */
    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {
        return authService.login(request);
    }
}