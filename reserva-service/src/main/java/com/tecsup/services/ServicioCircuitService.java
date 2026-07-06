package com.tecsup.services;

import com.tecsup.client.ServicioClient;
import com.tecsup.dto.ServicioDTO;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Encapsula la llamada a servicio-service protegida con:
 *
 * - Bulkhead Pattern: limita a 2 las llamadas concurrentes, de modo que si
 *   servicio-service responde lento (demora simulada de 10 segundos) no se
 *   agoten los hilos de reserva-service; las llamadas en exceso reciben el
 *   fallback de inmediato.
 * - CircuitBreaker: si servicio-service acumula fallos, el circuito se abre
 *   y las llamadas van directo al fallback.
 */
@Service
public class ServicioCircuitService {

    @Autowired
    private ServicioClient servicioClient;

    // El orden real de los aspectos es CircuitBreaker -> Bulkhead.
    // El fallback se declara SOLO en el mas externo (CircuitBreaker) para
    // que los rechazos del Bulkhead lleguen a contarse como fallos.
    @Bulkhead(name = "servicioBulkhead")
    @CircuitBreaker(
            name = "servicioService",
            fallbackMethod = "servicioFallback"
    )
    public ServicioDTO obtenerServicio(Long id) {
        System.out.println("Llamando a servicio-service...");
        return servicioClient.obtenerServicio(id);
    }

    public ServicioDTO servicioFallback(Long id, Exception ex) {
        System.out.println("Fallback de servicio ejecutado: " + ex.getMessage());
        ServicioDTO dto = new ServicioDTO();
        dto.setId(id);
        dto.setNombre("Servicio temporal no disponible");
        return dto;
    }
}
