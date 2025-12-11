package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ClienteDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.PlatilloDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Cliente;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Platillo;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ICategoriaMapper.class})
public interface IPlatilloMapper {

    @Mappings({
            @Mapping(source = "imagenUrl", target = "url"),
            @Mapping(source = "disponible", target = "estaDisponible")
    })
    PlatilloDto toDto(Platillo platillo);
    List<PlatilloDto> toDtos(List<Platillo> platillos);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "categoria", ignore = true),
            @Mapping(target = "detalleReservaciones", ignore = true)
    })
    Platillo toEntity(PlatilloDto platilloDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mappings({
            @Mapping(source = "url", target = "imagenUrl"),
            @Mapping(source = "estaDisponible", target = "disponible"),
            @Mapping(target = "categoria", ignore = true),
            @Mapping(target = "detalleReservaciones", ignore = true)
    })
    void updateEntityFromDto(PlatilloDto platilloDto, @MappingTarget Platillo platillo);
}
