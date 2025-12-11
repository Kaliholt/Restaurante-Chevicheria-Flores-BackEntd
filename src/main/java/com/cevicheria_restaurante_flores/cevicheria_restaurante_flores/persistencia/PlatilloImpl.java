package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.PlatilloDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IPlatilloRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud.IPlatilloJPA;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Platillo;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper.IPlatilloMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PlatilloImpl implements IPlatilloRepositorio {

    @Autowired
    private IPlatilloMapper mapper;
    @Autowired
    private IPlatilloJPA platilloJPA;

    @Override
    public List<PlatilloDto> getAll() {
        return mapper.toDtos((List<Platillo>) platilloJPA.findAll());
    }

    @Override
    public Optional<List<PlatilloDto>> getByCategoriaId(int idCategoria) {
        Optional<List<Platillo>> platillos = platilloJPA.findByIdCategoria(idCategoria);

        return platillos.map(mapper::toDtos);
    }

    @Override
    public Optional<PlatilloDto> getPlatillo(int id) {
        Optional<Platillo> platillo = platilloJPA.findById(id);

        return platillo.map(mapper::toDto);
    }

    @Override
    public PlatilloDto save(PlatilloDto platilloDto) {
        Platillo platillo = mapper.toEntity(platilloDto);

        return mapper.toDto(platilloJPA.save(platillo));
    }

    @Override
    public void delete(int id) {
        platilloJPA.deleteById(id);
    }

    @Override
    public PlatilloDto update(PlatilloDto platilloDto) {

        Platillo platilloExistente = platilloJPA.findById(platilloDto.getId())
                .orElseThrow(() -> new RuntimeException("Platillo no existe"));

        mapper.updateEntityFromDto(platilloDto, platilloExistente);

        Platillo platilloActualizado = platilloJPA.save(platilloExistente);

        return mapper.toDto(platilloActualizado);
    }
}
