package com.tecsup.services;

import com.tecsup.client.ClienteClient;
import com.tecsup.dto.ClienteDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Encapsula la llamada a cliente-service protegida con:
 *
 * - Retry Pattern: reintenta hasta 3 veces (útil ante fallos transitorios,
 *   por ejemplo la demora simulada de 5 segundos en cliente-service).
 * - CircuitBreaker: si cliente-service acumula fallos, el circuito se abre
 *   y las llamadas van directo al fallback.
 */
@Service
public class ClienteCircuitService {

    @Autowired
    private ClienteClient clienteClient;

    // El orden real de los aspectos es Retry -> CircuitBreaker.
    // El fallback se declara SOLO en el mas externo (Retry) para que los
    // reintentos se ejecuten y el CircuitBreaker acumule los fallos.
    @Retry(
            name = "clienteRetry",
            fallbackMethod = "clienteFallback"
    )
    @CircuitBreaker(name = "clienteService")
    public ClienteDTO obtenerCliente(Long id) {
        System.out.println("Llamando a cliente-service...");
        return clienteClient.obtenerCliente(id);
    }

    public ClienteDTO clienteFallback(Long id, Exception ex) {
        System.out.println("Fallback de cliente ejecutado: " + ex.getMessage());
        ClienteDTO dto = new ClienteDTO();
        dto.setId(id);
        dto.setNombre("Cliente temporal no disponible");
        return dto;
    }
}
