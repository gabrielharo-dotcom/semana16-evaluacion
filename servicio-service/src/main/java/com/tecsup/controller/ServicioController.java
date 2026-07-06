package com.tecsup.controller;

import com.tecsup.dto.ServicioDTO;
import com.tecsup.model.Servicio;
import com.tecsup.services.ServicioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servicios")
public class ServicioController {

    @Autowired
    private ServicioService service;

    @GetMapping
    public ResponseEntity<List<Servicio>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody ServicioDTO dto) {
        Servicio c = new Servicio();
        c.setNombre(dto.getNombre());
        c.setEstado(dto.getEstado());
        Servicio guardado = service.guardar(c);
        return ResponseEntity.status(201).body(guardado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id)
            throws InterruptedException {
        // Simular que el servicio tarda 10 segundos
        // (descomentar SOLO para la prueba del Bulkhead Pattern)
        // Thread.sleep(10000);
        Servicio c = service.obtener(id);
        if (c == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(c);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id,
                                         @Valid @RequestBody ServicioDTO dto) {
        Servicio existente = service.obtener(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        existente.setNombre(dto.getNombre());
        existente.setEstado(dto.getEstado());
        return ResponseEntity.ok(service.guardar(existente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Servicio c = service.obtener(id);
        if (c == null) {
            return ResponseEntity.status(404).body("No existe");
        }
        service.eliminar(id);
        return ResponseEntity.ok("Eliminado correctamente");
    }
}
