package com.proyecto.apidatos.controladores;

import com.proyecto.apidatos.entidades.EstadoTareaEntidad;
import com.proyecto.apidatos.repositorios.EstadoTareaRepositorio;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/estados")
@CrossOrigin(origins = "*")
public class EstadoTareaControlador {

    private final EstadoTareaRepositorio repo;

    public EstadoTareaControlador(EstadoTareaRepositorio repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<EstadoTareaEntidad> listar() {
        return repo.findAll();
    }
}
