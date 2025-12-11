package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Pago;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface IPagoJPA extends CrudRepository<Pago, Integer> {
    Optional<Pago> findByIdReservacion(int idReservacion);
}
