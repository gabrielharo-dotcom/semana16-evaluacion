package com.tecsup.dto;

/**
 * Representacion ligera del servicio que vive en servicio-service.
 * Solo transporta los datos devueltos por el cliente Feign; no es una
 * entidad JPA y reserva-service no almacena servicios.
 */
public class ServicioDTO {

    private Long id;
    private String nombre;
    private String estado;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
