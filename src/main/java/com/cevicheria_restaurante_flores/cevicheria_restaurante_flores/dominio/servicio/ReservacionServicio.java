package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ReservacionDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IReservacionRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Reservacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservacionServicio {

    @Autowired
    private IReservacionRepositorio repositorio;


    public List<ReservacionDto> getAll() {
        return repositorio.getAll();
    }


    public Optional<ReservacionDto> getReservacion(int id) {
        return repositorio.getReservacion(id);
    }


    public Optional<List<ReservacionDto>> getByIdCliente(String idCliente) {
        return repositorio.getByIdCliente(idCliente);
    }


    public ReservacionDto save(ReservacionDto reservacionDto) {
        return repositorio.save(reservacionDto);
    }


    public Boolean delete(int id) {
        return repositorio.getReservacion(id).map(r -> {
            repositorio.delete(id);
            return true;
        }).orElse(false);
    }

    public ReservacionDto update(ReservacionDto reservacionDto) {
        return repositorio.update(reservacionDto);
    }
}
