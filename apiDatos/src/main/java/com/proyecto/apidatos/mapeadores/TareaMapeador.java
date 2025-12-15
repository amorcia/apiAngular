package com.proyecto.apidatos.mapeadores;

import com.proyecto.apidatos.dtos.TareaDTO;
import com.proyecto.apidatos.entidades.EstadoTareaEntidad;
import com.proyecto.apidatos.entidades.ProyectoEntidad;
import com.proyecto.apidatos.entidades.TareaEntidad;
import com.proyecto.apidatos.entidades.UsuarioEntidad;

public class TareaMapeador {

    public static TareaDTO entidadADto(TareaEntidad entidad) {
        if (entidad == null)
            return null;
        TareaDTO dto = new TareaDTO();
        dto.setId(entidad.getId());
        dto.setTitulo(entidad.getTitulo());
        dto.setDescripcion(entidad.getDescripcion());
        dto.setPrioridad(entidad.getPrioridad());
        dto.setFechaInicio(entidad.getFechaInicio());
        dto.setFechaVencimiento(entidad.getFechaVencimiento());

        if (entidad.getProyecto() != null)
            dto.setProyectoId(entidad.getProyecto().getId());
        if (entidad.getEstado() != null)
            dto.setEstadoId(entidad.getEstado().getId());
        if (entidad.getCreador() != null)
            dto.setCreadorId(entidad.getCreador().getId());

        return dto;
    }

    public static TareaEntidad dtoAEntidad(TareaDTO dto, ProyectoEntidad proyecto, EstadoTareaEntidad estado,
            UsuarioEntidad creador) {
        if (dto == null)
            return null;
        TareaEntidad entidad = new TareaEntidad();
        entidad.setTitulo(dto.getTitulo());
        entidad.setDescripcion(dto.getDescripcion());
        entidad.setPrioridad(dto.getPrioridad());
        entidad.setFechaInicio(dto.getFechaInicio());
        entidad.setFechaVencimiento(dto.getFechaVencimiento());

        entidad.setProyecto(proyecto);
        entidad.setEstado(estado);
        entidad.setCreador(creador);

        return entidad;
    }
}
