package com.tecsup.client;

import com.tecsup.dto.ServicioDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Cliente Feign hacia servicio-service. El "name" coincide con el nombre
 * registrado en Eureka.
 */
@FeignClient(name = "servicio-service")
public interface ServicioClient {

    @GetMapping("/api/servicios/{id}")
    ServicioDTO obtenerServicio(@PathVariable("id") Long id);
}
