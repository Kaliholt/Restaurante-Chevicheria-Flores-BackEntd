package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad;

import jakarta.persistence.*;

@Entity
@Table(name = "pagos")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "id_reservacion")
    private Integer idReservacion;

    private Double monto;

    @Column(name = "metodo_pago")
    private Character metodoPago;

    private String estado;

    @OneToOne
    @JoinColumn(name = "id_reservacion", insertable = false, updatable = false)
    private Reservacion reservacion;

    public Reservacion getReservacion() {
        return reservacion;
    }

    public void setReservacion(Reservacion reservacion) {
        this.reservacion = reservacion;
    }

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
