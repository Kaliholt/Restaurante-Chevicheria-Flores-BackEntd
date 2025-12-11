package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.DetalleReservacionDto;

import java.util.List;
import java.util.Optional;

public interface IDetalleReservacionRepositorio {
    List<DetalleReservacionDto> getAll();
    Optional<DetalleReservacionDto> getDetalle(int id);
    Optional<List<DetalleReservacionDto>> getByIdPlatillo(int idPlatillo);
    Optional<List<DetalleReservacionDto>> getByIdReservacion(int idReservacion);
    DetalleReservacionDto save(DetalleReservacionDto detalleReservacionDto);
    void delete(int id);
}
