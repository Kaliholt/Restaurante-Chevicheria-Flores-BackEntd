package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ReservacionDto;

import java.util.List;
import java.util.Optional;

public interface IReservacionRepositorio {
    List<ReservacionDto> getAll();
    Optional<ReservacionDto> getReservacion(int id);
    Optional<List<ReservacionDto>> getByIdCliente(String idCliente);
    ReservacionDto save(ReservacionDto reservacionDto);
    void delete(int id);
    ReservacionDto update(ReservacionDto reservacionDto);
}
