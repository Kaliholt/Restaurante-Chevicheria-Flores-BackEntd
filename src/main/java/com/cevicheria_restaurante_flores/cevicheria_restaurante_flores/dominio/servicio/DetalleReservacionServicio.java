package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.DetalleReservacionDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IDetalleReservacionRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.DetalleReservacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DetalleReservacionServicio {

    @Autowired
    private IDetalleReservacionRepositorio repositorio;


    public List<DetalleReservacionDto> getAll() {
        return repositorio.getAll();
    }


    public Optional<DetalleReservacionDto> getDetalle(int id) {
        return repositorio.getDetalle(id);
    }


    public Optional<List<DetalleReservacionDto>> getByIdPlatillo(int idPlatillo) {
        return repositorio.getByIdPlatillo(idPlatillo);
    }


    public Optional<List<DetalleReservacionDto>> getByIdReservacion(int idReservacion) {
        return repositorio.getByIdReservacion(idReservacion);
    }


    public DetalleReservacionDto save(DetalleReservacionDto detalleReservacionDto) {
        return repositorio.save(detalleReservacionDto);
    }


    public Boolean delete(int id) {
        return repositorio.getDetalle(id).map(d -> {
            repositorio.delete(id);
            return true;
        }).orElse(false);
    }
}
