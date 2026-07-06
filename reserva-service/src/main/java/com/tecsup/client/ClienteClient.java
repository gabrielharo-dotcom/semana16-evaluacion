package com.tecsup.client;

import com.tecsup.dto.ClienteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Cliente Feign hacia cliente-service. El "name" coincide con el nombre
 * registrado en Eureka, de modo que la ubicacion del servicio se resuelve
 * por descubrimiento y no por una URL fija.
 */
@FeignClient(name = "cliente-service")
public interface ClienteClient {

    @GetMapping("/api/clientes/{id}")
    ClienteDTO obtenerCliente(@PathVariable("id") Long id);
}
