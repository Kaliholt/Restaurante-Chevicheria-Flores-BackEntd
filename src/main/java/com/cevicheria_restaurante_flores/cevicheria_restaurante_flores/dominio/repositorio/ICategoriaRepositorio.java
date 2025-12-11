package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.CategoriaDto;

import java.util.List;
import java.util.Optional;

public interface ICategoriaRepositorio {
    List<CategoriaDto> getAll();
    Optional<CategoriaDto> getCategoria(int id);
    CategoriaDto save(CategoriaDto categoriaDto);
    void delete(int id);
}
