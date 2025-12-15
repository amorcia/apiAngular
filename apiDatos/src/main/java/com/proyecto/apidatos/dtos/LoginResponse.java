package com.proyecto.apidatos.dtos;

public class LoginResponse {
    private String message;
    private UsuarioDTO usuario;
    private String token; // Falso token o simple session id

    public LoginResponse(String message, UsuarioDTO usuario, String token) {
        this.message = message;
        this.usuario = usuario;
        this.token = token;
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public UsuarioDTO getUsuario() { return usuario; }
    public void setUsuario(UsuarioDTO usuario) { this.usuario = usuario; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
}
