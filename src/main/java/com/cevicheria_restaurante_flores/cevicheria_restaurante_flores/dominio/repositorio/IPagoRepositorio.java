package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.PagoDto;

import java.util.List;
import java.util.Optional;

public interface IPagoRepositorio {
    List<PagoDto> getAll();
    Optional<PagoDto> getPago(int id);
    Optional<PagoDto> getByIdReservacion(int idReservacion);
    PagoDto save(PagoDto pagoDto);
    void delete(int id);
}
