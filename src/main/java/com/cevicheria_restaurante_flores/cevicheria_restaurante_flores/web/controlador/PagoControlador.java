package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.web.controlador;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.PagoDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio.PagoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pagos")
@CrossOrigin
public class PagoControlador {

    @Autowired
    private PagoServicio servicio;

    @GetMapping
    public ResponseEntity<List<PagoDto>> getAll() {
        return new ResponseEntity<>(servicio.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PagoDto> getPago(@PathVariable int id) {
        return servicio.getPago(id)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/reservacion/{idReservacion}")
    public ResponseEntity<PagoDto> getByIdReservacion(@PathVariable int idReservacion) {
        return servicio.getByIdReservacion(idReservacion)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


    @PostMapping
    public ResponseEntity<PagoDto> save(@RequestBody PagoDto pagoDto) {
        return new ResponseEntity<>(servicio.save(pagoDto), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        servicio.delete(id);
        return ResponseEntity.noContent().build();
    }

}
