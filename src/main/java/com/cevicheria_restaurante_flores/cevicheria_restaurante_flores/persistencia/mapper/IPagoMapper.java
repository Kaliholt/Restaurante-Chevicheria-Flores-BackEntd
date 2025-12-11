package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.PagoDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Pago;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {IReservacionMapper.class})
public interface IPagoMapper {

    PagoDto toDto(Pago pago);
    List<PagoDto> toDtos(List<Pago> pagos);

    @InheritInverseConfiguration
    @Mapping(target = "reservacion", ignore = true)
    Pago toEntity(PagoDto pagoDto);
}
