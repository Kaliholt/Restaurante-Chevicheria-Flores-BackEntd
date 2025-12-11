package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.UsuarioDTO;

import java.util.Optional;

public interface IUsuarioRepositorio {
    Optional<UsuarioDTO> getUsuario(String username);
}
