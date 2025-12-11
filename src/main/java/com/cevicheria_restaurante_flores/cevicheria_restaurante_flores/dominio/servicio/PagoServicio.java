package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.PagoDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IPagoRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Pago;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PagoServicio {

    @Autowired
    private IPagoRepositorio repositorio;


    public List<PagoDto> getAll() {
        return repositorio.getAll();
    }


    public Optional<PagoDto> getPago(int id) {
        return repositorio.getPago(id);
    }


    public Optional<PagoDto> getByIdReservacion(int idReservacion) {
        return repositorio.getByIdReservacion(idReservacion);
    }


    public PagoDto save(PagoDto pagoDto) {
        return repositorio.save(pagoDto);
    }


    public Boolean delete(int id) {
        return repositorio.getPago(id).map(p -> {
            repositorio.delete(id);
            return true;
        }).orElse(false);
    }
}
