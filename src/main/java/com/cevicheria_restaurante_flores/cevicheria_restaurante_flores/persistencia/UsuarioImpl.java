package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.UsuarioDTO;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IUsuarioRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud.IUsuarioJPA;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper.IUsuarioMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UsuarioImpl implements IUsuarioRepositorio {

    @Autowired
    private IUsuarioJPA jpa;
    @Autowired
    private IUsuarioMapper mapper;


    @Override
    public Optional<UsuarioDTO> getUsuario(String username) {
        return jpa.findByUsername(username).map(mapper::toDto);
    }
}
