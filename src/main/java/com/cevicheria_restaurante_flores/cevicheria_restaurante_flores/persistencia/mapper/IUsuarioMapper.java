package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.UsuarioDTO;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Usuario;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IUsuarioMapper {

    UsuarioDTO toDto(Usuario usuario);

    @InheritInverseConfiguration
    Usuario toEntity(UsuarioDTO usuarioDTO);
}
