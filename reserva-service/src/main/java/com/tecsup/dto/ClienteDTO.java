package com.tecsup.dto;

/**
 * Representacion ligera del cliente que vive en cliente-service.
 * Solo transporta los datos devueltos por el cliente Feign; no es una
 * entidad JPA y reserva-service no almacena clientes.
 */
public class ClienteDTO {

    private Long id;
    private String nombre;
    private String apellidos;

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

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
}
