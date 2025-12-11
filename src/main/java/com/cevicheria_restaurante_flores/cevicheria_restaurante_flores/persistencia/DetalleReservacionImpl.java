package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.DetalleReservacionDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IDetalleReservacionRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud.IDetalleReservacionJPA;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.DetalleReservacion;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper.IDetalleReservacionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DetalleReservacionImpl implements IDetalleReservacionRepositorio {

    @Autowired
    private IDetalleReservacionMapper mapper;
    @Autowired
    private IDetalleReservacionJPA detalleReservacionJPA;


    @Override
    public List<DetalleReservacionDto> getAll() {
        return mapper.toDtos((List<DetalleReservacion>) detalleReservacionJPA.findAll());
    }

    @Override
    public Optional<DetalleReservacionDto> getDetalle(int id) {
        Optional<DetalleReservacion> detalleReservacion = detalleReservacionJPA.findById(id);
        return detalleReservacion.map(mapper::toDto);
    }

    @Override
    public Optional<List<DetalleReservacionDto>> getByIdPlatillo(int idPlatillo) {
        Optional<List<DetalleReservacion>> detalleReservaciones = detalleReservacionJPA.findByIdPlatillo(idPlatillo);
        return detalleReservaciones.map(mapper::toDtos);
    }

    @Override
    public Optional<List<DetalleReservacionDto>> getByIdReservacion(int idReservacion) {
        Optional<List<DetalleReservacion>> detalleReservaciones = detalleReservacionJPA.findByIdReservacion(idReservacion);
        return detalleReservaciones.map(mapper::toDtos);
    }

    @Override
    public DetalleReservacionDto save(DetalleReservacionDto detalleReservacionDto) {
        DetalleReservacion detalleReservacion = mapper.toEntity(detalleReservacionDto);
        return mapper.toDto(detalleReservacionJPA.save(detalleReservacion));
    }

    @Override
    public void delete(int id) {
        detalleReservacionJPA.deleteById(id);
    }
}
