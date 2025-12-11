package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.web.controlador;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ClienteDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio.ClienteServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/clientes")
public class ClienteControlador {

    @Autowired
    private ClienteServicio servicio;

    @GetMapping
    public ResponseEntity<List<ClienteDto>> getAll() {
        return new ResponseEntity<>(servicio.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDto> getClientLe(@PathVariable String id) {
        return servicio.getCliente(id)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


    @PostMapping
    public ResponseEntity<ClienteDto> save(@RequestBody ClienteDto clienteDto) {

        return new ResponseEntity<>(servicio.save(clienteDto), HttpStatus.CREATED);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        servicio.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDto> update(@PathVariable String id, @RequestBody ClienteDto clienteDto) {

        clienteDto.setId(id);
        return new ResponseEntity<>(servicio.update(clienteDto), HttpStatus.OK);
    }
}
