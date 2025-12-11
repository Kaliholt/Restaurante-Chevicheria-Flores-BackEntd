package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.PlatilloDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IPlatilloRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Platillo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlatilloServicio {

    @Autowired
    private IPlatilloRepositorio repositorio;

    public List<PlatilloDto> getAll() {
        return repositorio.getAll();
    }


    public Optional<List<PlatilloDto>> getByCategoriaId(int idCategoria) {
        return repositorio.getByCategoriaId(idCategoria);
    }


    public Optional<PlatilloDto> getPlatillo(int id) {
        return repositorio.getPlatillo(id);
    }


    public PlatilloDto save(PlatilloDto platilloDto) {
        return repositorio.save(platilloDto);
    }


    public Boolean delete(int id) {
        return repositorio.getPlatillo(id).map(p -> {
            repositorio.delete(id);
            return true;
        }).orElse(false);
    }

    public PlatilloDto update(PlatilloDto platilloDto) {
        return repositorio.update(platilloDto);
    }
}
