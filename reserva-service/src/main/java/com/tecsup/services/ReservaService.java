package com.tecsup.services;

import com.tecsup.dto.ClienteDTO;
import com.tecsup.dto.ReservaDTO;
import com.tecsup.dto.ServicioDTO;
import com.tecsup.exception.ResourceNotFoundException;
import com.tecsup.model.Reserva;
import com.tecsup.repository.ReservaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {

    private static final Logger log = LoggerFactory.getLogger(ReservaService.class);

    @Autowired
    private ReservaRepository repository;

    @Autowired
    private ClienteCircuitService clienteCircuitService;

    @Autowired
    private ServicioCircuitService servicioCircuitService;

    public List<Reserva> listar() {
        log.info("Listando historial de reservas");
        List<Reserva> reservas = repository.findAll();
        reservas.forEach(this::completarInformacion);
        return reservas;
    }

    public Reserva obtener(Long id) {
        Reserva reserva = repository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Reserva no encontrado con id: " + id)
        );
        completarInformacion(reserva);
        return reserva;
    }

    public Reserva registrar(ReservaDTO dto) {
        Reserva reserva = new Reserva();
        reserva.setClienteId(dto.getClienteId());
        reserva.setServicioId(dto.getServicioId());
        reserva.setCantidad(dto.getCantidad());
        reserva.setEstado("PENDIENTE");

        Reserva guardado = repository.save(reserva);
        log.info("Reserva registrada id={} clienteId={} servicioId={} estado=PENDIENTE",
                guardado.getId(), guardado.getClienteId(), guardado.getServicioId());
        completarInformacion(guardado);
        return guardado;
    }

    /**
     * Cambia el estado del reserva. No se elimina fisicamente: para "cancelar"
     * un reserva se utiliza el estado ANULADO.
     */
    public Reserva cambiarEstado(Long id, String estado) {
        Reserva reserva = repository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Reserva no encontrado con id: " + id)
        );
        reserva.setEstado(estado.toUpperCase());
        Reserva actualizado = repository.save(reserva);
        log.info("Reserva id={} cambio de estado a {}", id, actualizado.getEstado());
        completarInformacion(actualizado);
        return actualizado;
    }

    /**
     * Completa los datos de cliente y servicio consultando los otros
     * microservicios a traves de los servicios de resiliencia:
     * - cliente-service: CircuitBreaker + Retry
     * - servicio-service: CircuitBreaker + Bulkhead
     * Si alguno falla, el fallback devuelve datos temporales sin romper
     * la respuesta del reserva.
     */
    private void completarInformacion(Reserva reserva) {
        if (reserva.getClienteId() != null) {
            ClienteDTO cliente =
                    clienteCircuitService.obtenerCliente(reserva.getClienteId());
            reserva.setCliente(cliente);
        }
        if (reserva.getServicioId() != null) {
            ServicioDTO servicio =
                    servicioCircuitService.obtenerServicio(reserva.getServicioId());
            reserva.setServicio(servicio);
        }
    }
}
