package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ConsultaDto;

import java.util.List;
import java.util.Optional;

public interface IConsultaRepositorio {

    List<ConsultaDto> getAll();
    Optional<ConsultaDto> getById(int id);
    ConsultaDto save(ConsultaDto consulta);
    void delete(int id);
}
