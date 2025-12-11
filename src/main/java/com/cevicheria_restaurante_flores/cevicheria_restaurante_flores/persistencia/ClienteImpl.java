package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ClienteDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio.IClienteRepositorio;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.crud.IClienteJPA;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.entidad.Cliente;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.persistencia.mapper.IClienteMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ClienteImpl implements IClienteRepositorio {

    @Autowired
    private IClienteMapper mapper;
    @Autowired
    private IClienteJPA clienteJPA;


    @Override
    public List<ClienteDto> getAll() {
        return mapper.toDtos((List<Cliente>) clienteJPA.findAll());
    }

    @Override
    public Optional<ClienteDto> getCliente(String id) {
        Optional<Cliente> cliente = clienteJPA.findById(id);
        return cliente.map(mapper::toDto);
    }

    @Override
    public ClienteDto save(ClienteDto clienteDto) {
        Cliente cliente = mapper.toEntity(clienteDto);
        return mapper.toDto(clienteJPA.save(cliente));
    }

    @Override
    public void delete(String id) {
        clienteJPA.deleteById(id);
    }

    @Override
    public ClienteDto update(ClienteDto clienteDto) {

        Cliente clienteExistente = clienteJPA.findById(clienteDto.getId())
                .orElseThrow(() -> new RuntimeException("Cliente no existe"));

        mapper.updateEntityFromDto(clienteDto, clienteExistente);

        Cliente clienteActualizado = clienteJPA.save(clienteExistente);

        return mapper.toDto(clienteActualizado);
    }
}
