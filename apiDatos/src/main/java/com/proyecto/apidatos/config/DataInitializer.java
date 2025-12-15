package com.proyecto.apidatos.config;

import com.proyecto.apidatos.entidades.EstadoTareaEntidad;
import com.proyecto.apidatos.entidades.ProyectoEntidad;
import com.proyecto.apidatos.entidades.RolEntidad;
import com.proyecto.apidatos.entidades.UsuarioEntidad;
import com.proyecto.apidatos.repositorios.EstadoTareaRepositorio;
import com.proyecto.apidatos.repositorios.ProyectoRepositorio;
import com.proyecto.apidatos.repositorios.RolRepositorio;
import com.proyecto.apidatos.repositorios.UsuarioRepositorio;
import org.springframework.boot.CommandLineRunner;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RolRepositorio rolRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;
    private final ProyectoRepositorio proyectoRepositorio;
    private final EstadoTareaRepositorio estadoRepositorio;

    public DataInitializer(RolRepositorio rolRepositorio, UsuarioRepositorio usuarioRepositorio,
            ProyectoRepositorio proyectoRepositorio, EstadoTareaRepositorio estadoRepositorio) {
        this.rolRepositorio = rolRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
        this.proyectoRepositorio = proyectoRepositorio;
        this.estadoRepositorio = estadoRepositorio;
    }

    @Override
    public void run(String... args) throws Exception {
        // Roles
        RolEntidad adminRol = crearRol("ADMIN");
        RolEntidad userRol = crearRol("USER");

        // Usuarios
        // Usuarios
        UsuarioEntidad adminUser = crearUsuario("Admin", "admin@test.com", "admin123", adminRol);
        crearUsuario("User", "user@test.com", "user123", userRol);
        crearUsuario("Manual User", "manual@test.com", "password", userRol); // Fix: Ensure this user always exists with
                                                                             // valid hash

        // Proyecto Mock
        ProyectoEntidad proyecto = crearProyecto("Proyecto Demo", "Proyecto inicial de prueba", adminUser);

        // Estados Mock
        crearEstado("Pendiente", "#FF0000", 1, false, proyecto);
        crearEstado("En Progreso", "#FFFF00", 2, false, proyecto);
        crearEstado("Completado", "#00FF00", 3, true, proyecto);
    }

    private RolEntidad crearRol(String nombre) {
        // Simple check por nombre si existiera metodo, como no, asumimos vacio o
        // manejamos excepcion si unique.
        // Como es H2/Postgres vacio al incio, creamos.
        // Mejor verificar si existe iterando (ineficiente pero seguro para init)
        return rolRepositorio.findAll().stream()
                .filter(r -> r.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElseGet(() -> {
                    RolEntidad r = new RolEntidad();
                    r.setNombre(nombre);
                    return rolRepositorio.save(r);
                });
    }

    private UsuarioEntidad crearUsuario(String nombre, String email, String pass, RolEntidad rol) {
        if (usuarioRepositorio.findByEmail(email) != null)
            return usuarioRepositorio.findByEmail(email);
        UsuarioEntidad u = new UsuarioEntidad();
        u.setNombre(nombre);
        u.setEmail(email);
        u.setPassword(pass);
        u.setRol(rol);
        u.setActivo(true);
        u.setFechaCreacion(LocalDateTime.now());
        return usuarioRepositorio.save(u);
    }

    private ProyectoEntidad crearProyecto(String nombre, String des, UsuarioEntidad creador) {
        // Check simple
        if (proyectoRepositorio.count() > 0)
            return proyectoRepositorio.findAll().get(0);
        ProyectoEntidad p = new ProyectoEntidad();
        p.setNombre(nombre);
        p.setDescripcion(des);
        p.setCreador(creador);
        p.setFechaInicio(java.time.LocalDate.now());
        return proyectoRepositorio.save(p);
    }

    private EstadoTareaEntidad crearEstado(String nombre, String color, Integer orden, Boolean fin, ProyectoEntidad p) {
        // Check simple
        return estadoRepositorio.findAll().stream()
                .filter(e -> e.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElseGet(() -> {
                    EstadoTareaEntidad e = new EstadoTareaEntidad();
                    e.setNombre(nombre);
                    e.setColor(color);
                    e.setOrden(orden);
                    e.setEsEstadoFinal(fin);
                    e.setProyecto(p); // Asignamos al primer proyecto
                    return estadoRepositorio.save(e);
                });
    }
}
