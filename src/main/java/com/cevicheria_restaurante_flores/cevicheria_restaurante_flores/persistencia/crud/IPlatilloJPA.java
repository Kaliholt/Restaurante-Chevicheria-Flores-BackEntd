package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Platillo;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface IPlatilloJPA extends CrudRepository<Platillo, Integer> {
    Optional<List<Platillo>> findByIdCategoria(int idCategoria);
}
