package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.web.controlador;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.PlatilloDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio.PlatilloServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/platillos")
@CrossOrigin
public class PlatilloControlador {

    @Autowired
    private PlatilloServicio servicio;

    @GetMapping
    public ResponseEntity<List<PlatilloDto>> getAll() {
        return new ResponseEntity<>(servicio.getAll(), HttpStatus.OK);
    }

    @GetMapping("/categoria/{idCategoria}")
    public ResponseEntity<List<PlatilloDto>> getByCategoriaId(@PathVariable int idCategoria) {
        return servicio.getByCategoriaId(idCategoria)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlatilloDto> getPlatillo(@PathVariable int id) {
        return servicio.getPlatillo(id)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.OK));
    }

    @PostMapping
    public ResponseEntity<PlatilloDto> save(@RequestBody PlatilloDto platilloDto) {
        return new ResponseEntity<>(servicio.save(platilloDto), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        servicio.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlatilloDto> update(@PathVariable int id, @RequestBody PlatilloDto platilloDto) {

        platilloDto.setId(id);

        return new ResponseEntity<>(servicio.update(platilloDto), HttpStatus.OK);
    }
}
