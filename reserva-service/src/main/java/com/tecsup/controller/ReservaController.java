package com.tecsup.controller;

import com.tecsup.dto.ReservaDTO;
import com.tecsup.model.Reserva;
import com.tecsup.services.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    @Autowired
    private ReservaService service;

    @GetMapping
    public ResponseEntity<List<Reserva>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reserva> obtener(@PathVariable Long id) {
        // La respuesta incluye los datos del reserva + cliente + servicio,
        // completados mediante OpenFeign.
        return ResponseEntity.ok(service.obtener(id));
    }

    @PostMapping
    public ResponseEntity<Reserva> registrar(@Valid @RequestBody ReservaDTO dto) {
        return ResponseEntity.status(201).body(service.registrar(dto));
    }

    /**
     * Actualiza el estado del reserva (PENDIENTE, ATENDIDO o ANULADO).
     * Se usa en lugar de eliminar fisicamente un reserva.
     */
    @PutMapping("/{id}/estado")
    public ResponseEntity<Reserva> cambiarEstado(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        String estado = body.get("estado");
        return ResponseEntity.ok(service.cambiarEstado(id, estado));
    }
}
