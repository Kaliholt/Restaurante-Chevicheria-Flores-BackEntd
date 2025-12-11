package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ConsultaDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Consulta;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IConsultaMapper {

    @Mappings({
            @Mapping(source = "nombre", target = "nombres"),
            @Mapping(source = "apellido", target = "apellidos"),
            @Mapping(source = "nroTelefono", target = "celular"),
            @Mapping(source = "mensaje", target = "contenido")
    })
    ConsultaDto toDto(Consulta consulta);
    List<ConsultaDto> toDtos(List<Consulta> consultas);

    @InheritInverseConfiguration
    Consulta toEntity(ConsultaDto consultaDto);
}
