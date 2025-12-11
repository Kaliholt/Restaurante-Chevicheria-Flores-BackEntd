package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.DetalleReservacion;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface IDetalleReservacionJPA extends CrudRepository<DetalleReservacion, Integer> {
    Optional<List<DetalleReservacion>> findByIdPlatillo(int id);
    Optional<List<DetalleReservacion>> findByIdReservacion(int id);
}
