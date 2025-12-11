package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.PagoDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IPagoRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud.IPagoJPA;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Pago;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper.IPagoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PagoImpl implements IPagoRepositorio {

    @Autowired
    private IPagoMapper mapper;
    @Autowired
    private IPagoJPA pagoJPA;


    @Override
    public List<PagoDto> getAll() {
        return mapper.toDtos((List<Pago>) pagoJPA.findAll());
    }

    @Override
    public Optional<PagoDto> getPago(int id) {
        Optional<Pago> pago = pagoJPA.findById(id);
        return pago.map(mapper::toDto);
    }

    @Override
    public Optional<PagoDto> getByIdReservacion(int idReservacion) {
        Optional<Pago> pago = pagoJPA.findByIdReservacion(idReservacion);
        return pago.map(mapper::toDto);
    }

    @Override
    public PagoDto save(PagoDto pagoDto) {
        Pago pago = mapper.toEntity(pagoDto);
        return mapper.toDto(pagoJPA.save(pago));
    }

    @Override
    public void delete(int id) {
        pagoJPA.deleteById(id);
    }
}
