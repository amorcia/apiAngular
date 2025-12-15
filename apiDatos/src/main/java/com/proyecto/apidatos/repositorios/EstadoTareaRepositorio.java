package com.proyecto.apidatos.repositorios;

import com.proyecto.apidatos.entidades.EstadoTareaEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadoTareaRepositorio extends JpaRepository<EstadoTareaEntidad, Integer> {
}
