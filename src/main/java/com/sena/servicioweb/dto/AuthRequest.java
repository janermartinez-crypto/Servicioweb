package com.sena.servicioweb.dto;

/**
 * DTO para recibir username y password desde la petición.
 */
public class AuthRequest {

    private String username;
    private String password;

    public AuthRequest() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}