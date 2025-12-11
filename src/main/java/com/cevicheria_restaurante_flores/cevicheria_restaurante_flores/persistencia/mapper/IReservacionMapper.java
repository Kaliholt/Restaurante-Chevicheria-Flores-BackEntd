package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.PlatilloDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ReservacionDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Platillo;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Reservacion;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {IClienteMapper.class, IDetalleReservacionMapper.class})
public interface IReservacionMapper {

    @Mappings({
            @Mapping(source = "fechaReserva", target = "fecha"),
            @Mapping(source = "horaReserva", target = "hora"),
            @Mapping(source = "detalleReservaciones", target = "detalles")
    })
    ReservacionDto toDto(Reservacion reservacion);
    List<ReservacionDto> toDtos(List<Reservacion> reservaciones);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "cliente", ignore = true),
            @Mapping(target = "pago", ignore = true),
            @Mapping(target = "detalleReservaciones", ignore = true),
    })
    Reservacion toEntity(ReservacionDto  reservacionDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mappings({
            @Mapping(source = "fecha", target = "fechaReserva"),
            @Mapping(source = "hora", target = "horaReserva"),
            @Mapping(target = "cliente", ignore = true),
            @Mapping(target = "pago", ignore = true),
            @Mapping(target = "detalleReservaciones", ignore = true)
    })
    void updateEntityFromDto(ReservacionDto reservacionDto, @MappingTarget Reservacion reservacion);
}
