package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia;


import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ConsultaDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IConsultaRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud.IConsultaJPA;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Consulta;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper.IConsultaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ConsultaImpl implements IConsultaRepositorio {

    @Autowired
    private IConsultaJPA consultaJPA;

    @Autowired
    private IConsultaMapper mapper;

    @Override
    public List<ConsultaDto> getAll() {
        return mapper.toDtos((List<Consulta>) consultaJPA.findAll());
    }

    @Override
    public Optional<ConsultaDto> getById(int id) {
        Optional<Consulta> consulta = consultaJPA.findById(id);
        return consulta.map(mapper::toDto);
    }

    @Override
    public ConsultaDto save(ConsultaDto consultaDto) {
        Consulta consulta = mapper.toEntity(consultaDto);
        return mapper.toDto(consultaJPA.save(consulta));
    }

    @Override
    public void delete(int id) {
        consultaJPA.deleteById(id);
    }
}
