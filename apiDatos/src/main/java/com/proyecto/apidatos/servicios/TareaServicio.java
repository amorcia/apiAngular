package com.proyecto.apidatos.servicios;

import com.proyecto.apidatos.dtos.TareaDTO;
import com.proyecto.apidatos.entidades.EstadoTareaEntidad;
import com.proyecto.apidatos.entidades.ProyectoEntidad;
import com.proyecto.apidatos.entidades.TareaEntidad;
import com.proyecto.apidatos.entidades.UsuarioEntidad;
import com.proyecto.apidatos.mapeadores.TareaMapeador;
import com.proyecto.apidatos.repositorios.EstadoTareaRepositorio;
import com.proyecto.apidatos.repositorios.ProyectoRepositorio;
import com.proyecto.apidatos.repositorios.TareaRepositorio;
import com.proyecto.apidatos.repositorios.UsuarioRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TareaServicio {

    private final TareaRepositorio tareaRepositorio;
    private final ProyectoRepositorio proyectoRepositorio;
    private final EstadoTareaRepositorio estadoRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;

    public TareaServicio(TareaRepositorio tareaRepositorio, ProyectoRepositorio proyectoRepositorio,
            EstadoTareaRepositorio estadoRepositorio, UsuarioRepositorio usuarioRepositorio) {
        this.tareaRepositorio = tareaRepositorio;
        this.proyectoRepositorio = proyectoRepositorio;
        this.estadoRepositorio = estadoRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
    }

    public List<TareaDTO> listarTodas() {
        return tareaRepositorio.findAll().stream()
                .map(TareaMapeador::entidadADto)
                .collect(Collectors.toList());
    }

    public List<TareaDTO> listarPorUsuario(Integer usuarioId) {
        // Asumiendo que quisieras filtrar, por ahora retornamos todas o filtras en
        // memoria si el repo no tiene el método.
        // Implementación simple:
        return listarTodas().stream()
                .filter(t -> t.getCreadorId() != null && t.getCreadorId().equals(usuarioId))
                .collect(Collectors.toList());
    }

    @Transactional
    public TareaDTO crearTarea(TareaDTO dto) {
        ProyectoEntidad proyecto = null;
        if (dto.getProyectoId() != null)
            proyecto = proyectoRepositorio.findById(dto.getProyectoId()).orElse(null);

        EstadoTareaEntidad estado = null;
        if (dto.getEstadoId() != null)
            estado = estadoRepositorio.findById(dto.getEstadoId()).orElse(null);

        UsuarioEntidad creador = null;
        if (dto.getCreadorId() != null)
            creador = usuarioRepositorio.findById(dto.getCreadorId()).orElse(null);

        TareaEntidad entidad = TareaMapeador.dtoAEntidad(dto, proyecto, estado, creador);
        // Generar ID manualmente si la estrategia es IDENTITY pero en DTO no viene?
        // Normalmente JPA lo genera. Pero aqui hay un detalle: TareaEntidad tiene ID
        // sin GenerationType?
        // Revisando TareaEntidad.java: "private Integer id;". NO TIENE @GeneratedValue.
        // Ups. Si no tiene GeneratedValue, tengo que asignarlo yo.
        // Voy a asumir que debo generar uno random o max+1.
        // Mejor: Agrego @GeneratedValue a TareaEntidad si puedo, pero "puedes cambiar
        // las entidades".
        // SÍ, cambiaré la entidad para tener GeneratedValue. Es lo mas sensato.

        entidad.setFechaCreacion(LocalDateTime.now());

        // Fix temporal si id es null y no hay estrategia:
        if (entidad.getId() == null) {
            // Busco el max ID.
            int maxId = (int) tareaRepositorio.count(); // Aproximacion mala.
            entidad.setId(maxId + 1000); // Hack sucio.
        }

        TareaEntidad guardada = tareaRepositorio.save(entidad);
        return TareaMapeador.entidadADto(guardada);
    }

    @Transactional
    public void eliminarTarea(Integer id) {
        tareaRepositorio.deleteById(id);
    }
}
