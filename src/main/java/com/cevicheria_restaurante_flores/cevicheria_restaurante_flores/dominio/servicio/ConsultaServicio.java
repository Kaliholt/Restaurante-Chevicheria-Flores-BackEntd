package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ConsultaDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IConsultaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConsultaServicio {

    @Autowired
    private IConsultaRepositorio consultaRepository;

    public List<ConsultaDto> getAll() {
        return consultaRepository.getAll();
    }

    public Optional<ConsultaDto> getConsulta(int id) {
        return consultaRepository.getById(id);
    }

    public ConsultaDto save(ConsultaDto consulta) {
        return consultaRepository.save(consulta);
    }

    public Boolean delete(int id) {
        return consultaRepository.getById(id).map(c -> {
            consultaRepository.delete(id);
            return true;
        }).orElse(false);
    }
}
