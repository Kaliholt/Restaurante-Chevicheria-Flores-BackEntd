package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.web.controlador;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.ReservacionDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio.ReservacionServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/reservaciones")
public class ReservacionControlador {

    @Autowired
    private ReservacionServicio servicio;

    @GetMapping
    public ResponseEntity<List<ReservacionDto>> getAll() {
        return new ResponseEntity<>(servicio.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservacionDto> getReservacion(@PathVariable int id) {
        return servicio.getReservacion(id)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/cliente/{idCliente}")
    public  ResponseEntity<Optional<List<ReservacionDto>>> getByIdCliente(@PathVariable String idCliente) {
        return new ResponseEntity<>(servicio.getByIdCliente(idCliente), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ReservacionDto> save(@RequestBody ReservacionDto reservacionDto) {
        return new ResponseEntity<>(servicio.save(reservacionDto), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        servicio.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservacionDto> update(@PathVariable int id, @RequestBody ReservacionDto reservacionDto){
        reservacionDto.setId(id);

        return new ResponseEntity<>(servicio.update(reservacionDto), HttpStatus.OK);
    }
}