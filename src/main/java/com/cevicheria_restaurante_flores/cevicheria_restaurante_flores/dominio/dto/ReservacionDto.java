package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ReservacionDto {

    private Integer id;
    private String idCliente;
    private String sede;
    private Integer nroPersonas;
    private String estado;
    private String fecha;
    private String hora;

    private ClienteDto cliente;
    private PagoDto pago;
    private List<DetalleReservacionDto> detalles;

    public List<DetalleReservacionDto> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleReservacionDto> detalles) {
        this.detalles = detalles;
    }

    public PagoDto getPago() {
        return pago;
    }

    public void setPago(PagoDto pago) {
        this.pago = pago;
    }

    public ClienteDto getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDto cliente) {
        this.cliente = cliente;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getSede() {
        return sede;
    }

    public void setSede(String sede) {
        this.sede = sede;
    }

    public Integer getNroPersonas() {
        return nroPersonas;
    }

    public void setNroPersonas(Integer nroPersonas) {
        this.nroPersonas = nroPersonas;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }
}
