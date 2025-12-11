package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Categoria;
import org.springframework.data.repository.CrudRepository;

public interface ICategoriaJPA extends CrudRepository<Categoria, Integer> {
}
