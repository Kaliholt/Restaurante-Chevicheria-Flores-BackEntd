package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto;

public class DetalleReservacionDto {
    private Integer id;
    private Integer idPlatillo;
    private PlatilloDto platillo;
    private Integer idReservacion;

    private Integer cantidad;




    public PlatilloDto getPlatillo() {
        return platillo;
    }

    public void setPlatillo(PlatilloDto platillo) {
        this.platillo = platillo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdPlatillo() {
        return idPlatillo;
    }

    public void setIdPlatillo(Integer idPlatillo) {
        this.idPlatillo = idPlatillo;
    }

    public Integer getIdReservacion() {
        return idReservacion;
    }

    public void setIdReservacion(Integer idReservacion) {
        this.idReservacion = idReservacion;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
}
