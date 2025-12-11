package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ClienteDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Cliente;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IClienteMapper {

    @Mapping(source = "nroTelefono", target = "celular")
    ClienteDto toDto(Cliente cliente);
    List<ClienteDto> toDtos(List<Cliente> clientes);

    @InheritInverseConfiguration
    @Mapping(target = "reservaciones", ignore = true)
    Cliente toEntity(ClienteDto clienteDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mappings({
            @Mapping(source = "celular", target = "nroTelefono"),
            @Mapping(target = "reservaciones", ignore = true)
    })
    void updateEntityFromDto(ClienteDto clienteDto, @MappingTarget Cliente cliente);
}
