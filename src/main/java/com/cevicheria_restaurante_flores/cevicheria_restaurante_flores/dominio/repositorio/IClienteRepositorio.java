package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.repositorio;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ClienteDto;

import java.util.List;
import java.util.Optional;

public interface IClienteRepositorio {
    List<ClienteDto> getAll();
    Optional<ClienteDto> getCliente(String id);
    ClienteDto save(ClienteDto clienteDto);
    void delete(String id);
    ClienteDto update(ClienteDto clienteDto);
}
