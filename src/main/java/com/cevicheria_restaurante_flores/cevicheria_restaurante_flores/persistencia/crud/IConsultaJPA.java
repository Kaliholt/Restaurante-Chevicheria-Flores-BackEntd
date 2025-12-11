package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Consulta;
import org.springframework.data.repository.CrudRepository;

public interface IConsultaJPA extends CrudRepository<Consulta, Integer> {
}
