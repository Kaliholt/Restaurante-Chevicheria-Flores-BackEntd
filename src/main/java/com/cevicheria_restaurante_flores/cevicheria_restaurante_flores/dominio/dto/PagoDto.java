package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto;

public class PagoDto {

    private Integer id;
    private Integer idReservacion;
    private Double monto;
    private Character metodoPago;
    private String estado;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdReservacion() {
        return idReservacion;
    }

    public void setIdReservacion(Integer idReservacion) {
        this.idReservacion = idReservacion;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public Character getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(Character metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
