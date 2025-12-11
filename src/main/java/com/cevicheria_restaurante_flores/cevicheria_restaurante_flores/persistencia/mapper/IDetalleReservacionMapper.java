package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.DetalleReservacionDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.DetalleReservacion;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring", uses = { IPlatilloMapper.class})
public interface IDetalleReservacionMapper {


    DetalleReservacionDto toDto(DetalleReservacion detalleReservacion);
    List<DetalleReservacionDto> toDtos(List<DetalleReservacion> detalleReservaciones);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "reservacion", ignore = true),
            @Mapping(target = "platillo", ignore = true)
    })
    DetalleReservacion toEntity(DetalleReservacionDto detalleReservacionDto);
}
