package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.UsuarioDTO;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IUsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioServicio {

    @Autowired
    private IUsuarioRepositorio repositorio;

    public Optional<UsuarioDTO> getUsuario(String username) {
        return repositorio.getUsuario(username);
    }
}
