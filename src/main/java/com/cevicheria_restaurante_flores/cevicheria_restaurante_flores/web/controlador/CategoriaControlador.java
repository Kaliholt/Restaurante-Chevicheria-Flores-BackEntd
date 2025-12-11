package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.web.controlador;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.CategoriaDto;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio.CategoriaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/categorias")
public class CategoriaControlador {

    @Autowired
    private CategoriaServicio servicio;

    @GetMapping
    public ResponseEntity<List<CategoriaDto>> getAll() {
        return new ResponseEntity<>(servicio.getAll(), HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDto> getCategoria(@PathVariable int id) {
        return servicio.getCategoria(id)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


    @PostMapping
    public ResponseEntity<CategoriaDto> save(@RequestBody CategoriaDto categoriaDto) {
        return new ResponseEntity<>(servicio.save(categoriaDto), HttpStatus.CREATED);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        servicio.delete(id);
        return ResponseEntity.noContent().build();
    }
}
