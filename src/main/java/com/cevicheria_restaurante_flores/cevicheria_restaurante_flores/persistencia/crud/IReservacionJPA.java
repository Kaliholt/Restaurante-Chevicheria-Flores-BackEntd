package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Reservacion;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface IReservacionJPA extends CrudRepository<Reservacion, Integer> {
    Optional<List<Reservacion>> findByIdCliente(String idCliente);
}
