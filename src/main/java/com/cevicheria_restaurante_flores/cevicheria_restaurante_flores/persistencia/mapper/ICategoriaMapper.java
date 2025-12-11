package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.CategoriaDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Categoria;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ICategoriaMapper {


    CategoriaDto toDto(Categoria categoria);
    List<CategoriaDto> toDtos(List<Categoria> categorias);

    @InheritInverseConfiguration
    @Mapping(target = "platillos", ignore = true)
    Categoria toEntity(CategoriaDto categoriaDto);
}
