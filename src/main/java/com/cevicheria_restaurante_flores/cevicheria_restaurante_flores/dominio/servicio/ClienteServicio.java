package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ClienteDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IClienteRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Cliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServicio {

    @Autowired
    private IClienteRepositorio repositorio;


    public List<ClienteDto> getAll() {
        return repositorio.getAll();
    }


    public Optional<ClienteDto> getCliente(String id) {
        return repositorio.getCliente(id);
    }


    public ClienteDto save(ClienteDto clienteDto) {
        return repositorio.save(clienteDto);
    }


    public Boolean delete(String id) {
        return repositorio.getCliente(id).map(c -> {
            repositorio.delete(id);
            return true;
        }).orElse(false);
    }

    public ClienteDto update(ClienteDto clienteDto) {
        return repositorio.update(clienteDto);
    }
}
