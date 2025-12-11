package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.web.controlador;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ConsultaDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio.ConsultaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRange;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/consultas")
public class ConsultaControlador {

    @Autowired
    private ConsultaServicio servicio;

    @GetMapping
    public ResponseEntity<List<ConsultaDto>> getAll() {
        return new ResponseEntity<>(servicio.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConsultaDto> getConsulta(@PathVariable int id) {
        return servicio.getConsulta(id)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<ConsultaDto> save(@RequestBody ConsultaDto consulta) {
        return new ResponseEntity<>(servicio.save(consulta), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        servicio.delete(id);
        return ResponseEntity.noContent().build();
    }
}
