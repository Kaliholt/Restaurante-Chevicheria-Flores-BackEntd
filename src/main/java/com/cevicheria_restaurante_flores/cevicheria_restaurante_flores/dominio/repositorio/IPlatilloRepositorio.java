package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.PlatilloDto;

import java.util.List;
import java.util.Optional;

public interface IPlatilloRepositorio {

    List<PlatilloDto> getAll();
    Optional<List<PlatilloDto>> getByCategoriaId(int idCategoria);
    Optional<PlatilloDto> getPlatillo(int id);
    PlatilloDto save(PlatilloDto platilloDto);
    void delete(int id);
    PlatilloDto update(PlatilloDto platilloDto);
}
