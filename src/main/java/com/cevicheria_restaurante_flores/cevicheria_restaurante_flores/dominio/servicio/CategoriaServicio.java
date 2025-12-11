package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.CategoriaDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.ICategoriaRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Categoria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaServicio {

    @Autowired
    private ICategoriaRepositorio repositorio;


    public List<CategoriaDto> getAll() {
        return  repositorio.getAll();
    }


    public Optional<CategoriaDto> getCategoria(int id) {
        return repositorio.getCategoria(id);
    }


    public CategoriaDto save(CategoriaDto categoriaDto) {
        return repositorio.save(categoriaDto);
    }


    public Boolean delete(int id) {
        return repositorio.getCategoria(id).map(c -> {
            repositorio.delete(id);
            return true;
        }).orElse(false);
    }
}
