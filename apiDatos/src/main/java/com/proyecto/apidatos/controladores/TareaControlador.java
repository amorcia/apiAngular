package com.proyecto.apidatos.controladores;

import com.proyecto.apidatos.dtos.TareaDTO;
import com.proyecto.apidatos.servicios.TareaServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tareas")
@CrossOrigin(origins = "*")
public class TareaControlador {

    private final TareaServicio servicio;

    public TareaControlador(TareaServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<List<TareaDTO>> listar() {
        return ResponseEntity.ok(servicio.listarTodas());
    }

    @PostMapping
    public ResponseEntity<TareaDTO> crear(@RequestBody TareaDTO tarea) {
        return ResponseEntity.ok(servicio.crearTarea(tarea));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        servicio.eliminarTarea(id);
        return ResponseEntity.noContent().build();
    }
}
