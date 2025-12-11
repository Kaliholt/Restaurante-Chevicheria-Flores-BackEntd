package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.CategoriaDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.ICategoriaRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud.ICategoriaJPA;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Categoria;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper.ICategoriaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CategoriaImpl implements ICategoriaRepositorio {

    @Autowired
    private ICategoriaMapper mapper;
    @Autowired
    private ICategoriaJPA categoriaJPA;

    @Override
    public List<CategoriaDto> getAll() {
        return  mapper.toDtos( (List<Categoria>) categoriaJPA.findAll());
    }

    @Override
    public Optional<CategoriaDto> getCategoria(int id) {
        Optional<Categoria> categoria = categoriaJPA.findById(id);

        return categoria.map(mapper::toDto);
    }

    @Override
    public CategoriaDto save(CategoriaDto categoriaDto) {
        Categoria categoria = mapper.toEntity(categoriaDto);
        return mapper.toDto(categoriaJPA.save(categoria));
    }

    @Override
    public void delete(int id) {
        categoriaJPA.deleteById(id);
    }
}
