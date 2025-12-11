package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ReservacionDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IReservacionRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud.IReservacionJPA;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Reservacion;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper.IReservacionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ReservacionImpl implements IReservacionRepositorio {

    @Autowired
    private IReservacionMapper mapper;
    @Autowired
    private IReservacionJPA reservacionJPA;

    @Override
    public List<ReservacionDto> getAll() {
        return mapper.toDtos((List<Reservacion>) reservacionJPA.findAll());
    }

    @Override
    public Optional<ReservacionDto> getReservacion(int id) {
        Optional<Reservacion> reservacion = reservacionJPA.findById(id);
        return reservacion.map(mapper::toDto);
    }

    @Override
    public Optional<List<ReservacionDto>> getByIdCliente(String idCliente) {
        Optional<List<Reservacion>> reservaciones = reservacionJPA.findByIdCliente(idCliente);
        return reservaciones.map(mapper::toDtos);
    }

    @Override
    public ReservacionDto save(ReservacionDto reservacionDto) {
        Reservacion reservacion = mapper.toEntity(reservacionDto);
        return mapper.toDto(reservacionJPA.save(reservacion));
    }

    @Override
    public void delete(int id) {
        reservacionJPA.deleteById(id);
    }

    @Override
    public ReservacionDto update(ReservacionDto reservacionDto) {

        Reservacion reservacionExistente = reservacionJPA.findById(reservacionDto.getId())
                .orElseThrow(() -> new RuntimeException("Reservacion no existe"));

        mapper.updateEntityFromDto(reservacionDto, reservacionExistente);

        Reservacion reservacionActualizada = reservacionJPA.save(reservacionExistente);

        return mapper.toDto(reservacionActualizada);
    }
}
