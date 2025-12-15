package com.proyecto.apidatos.controladores;

import com.proyecto.apidatos.dtos.LoginRequest;
import com.proyecto.apidatos.dtos.LoginResponse;
import com.proyecto.apidatos.dtos.UsuarioDTO;
import com.proyecto.apidatos.servicios.UsuarioServicioDatos;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")

public class AuthControlador {

    private final UsuarioServicioDatos usuarioServicio;

    public AuthControlador(UsuarioServicioDatos usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        UsuarioDTO user = usuarioServicio.buscarPorEmail(request.getEmail());
        if (user == null) {
            return ResponseEntity.status(401).body("Usuario no encontrado");
        }

        // En la entidad real, la password está hasheada. DTO podría tenerla.
        // Pero el método buscarPorEmail retorna DTO con password (hash)
        // Verificamos:
        if (request.getPassword().equals(user.getPassword())) {
            // Limpiamos password del DTO antes de devolver
            user.setPassword(null);
            return ResponseEntity.ok(new LoginResponse("Login exitoso", user, "dummy-token-12345"));
        } else {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UsuarioDTO request) {
        if (usuarioServicio.buscarPorEmail(request.getEmail()) != null) {
            return ResponseEntity.badRequest().body("El email ya está registrado");
        }
        // Force User Role if not present, simplest way for now: assume frontend sends
        // it or default to 2
        if (request.getRolId() == null) {
            request.setRolId(2); // Default to USER
        }
        UsuarioDTO created = usuarioServicio.crearUsuario(request);
        return ResponseEntity.ok(created);
    }
}
