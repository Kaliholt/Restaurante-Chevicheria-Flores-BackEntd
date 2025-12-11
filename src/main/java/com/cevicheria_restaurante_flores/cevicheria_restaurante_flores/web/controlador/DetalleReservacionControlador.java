package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.web.controlador;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.DetalleReservacionDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio.DetalleReservacionServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/detalle-reservaciones")
public class DetalleReservacionControlador {

    @Autowired
    private DetalleReservacionServicio servicio;

    @GetMapping
    public ResponseEntity<List<DetalleReservacionDto>> getAll() {
        return new ResponseEntity<>(servicio.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleReservacionDto> getDetalle(@PathVariable int id) {
        return servicio.getDetalle(id)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/platillo/{idPlatillo}")
    public ResponseEntity<List<DetalleReservacionDto>> getByIdPlatillo(@PathVariable int idPlatillo) {
        return servicio.getByIdPlatillo(idPlatillo)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/reservacion/{idReservacion}")
    public ResponseEntity<List<DetalleReservacionDto>> getByIdReservacion(@PathVariable int idReservacion) {
        return servicio.getByIdReservacion(idReservacion)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<DetalleReservacionDto> save(@RequestBody DetalleReservacionDto detalleReservacionDto) {
        return new ResponseEntity<>(servicio.save(detalleReservacionDto), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        servicio.delete(id);
        return ResponseEntity.noContent().build();
    }
}
