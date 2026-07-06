package com.tecsup.model;

import com.tecsup.dto.ClienteDTO;
import com.tecsup.dto.ServicioDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

/**
 * Un reserva solo guarda los identificadores del cliente y del servicio.
 * No mantiene relaciones JPA con otros microservicios ni duplica su
 * informacion: los datos completos de cliente y servicio se obtienen en
 * tiempo de ejecucion mediante OpenFeign y se exponen en los campos
 * marcados como @Transient (no se persisten en la base de datos).
 */
@Entity
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clienteId;
    private Long servicioId;
    private Integer cantidad;

    // PENDIENTE | ATENDIDO | ANULADO. Nunca se elimina un reserva fisicamente.
    private String estado;

    @Transient
    private ClienteDTO cliente;

    @Transient
    private ServicioDTO servicio;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getServicioId() {
        return servicioId;
    }

    public void setServicioId(Long servicioId) {
        this.servicioId = servicioId;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public ClienteDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    public ServicioDTO getServicio() {
        return servicio;
    }

    public void setServicio(ServicioDTO servicio) {
        this.servicio = servicio;
    }
}
