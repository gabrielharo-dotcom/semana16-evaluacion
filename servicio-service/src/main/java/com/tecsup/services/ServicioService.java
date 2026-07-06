package com.tecsup.services;

import com.tecsup.exception.ResourceNotFoundException;
import com.tecsup.model.Servicio;
import com.tecsup.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioService {

    @Autowired
    private ServicioRepository repo;

    public List<Servicio> listar() {
        return repo.findAll();
    }

    public Servicio guardar(Servicio p) {
        return repo.save(p);
    }

    public Servicio obtener(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        "Servicio no encontrada con id: " + id
                ));
    }

    public void eliminar(Long id) {
        Servicio servicio =
                repo.findById(id)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Servicio no encontrada con id: " + id)
                        );
        repo.delete(servicio);
    }
}
