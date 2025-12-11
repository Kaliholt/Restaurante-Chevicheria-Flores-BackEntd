package com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.web.controlador;

import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.dto.UsuarioDTO;
import com.cevicheria_restaurante_flores.cevicheria_restaurante_flores.dominio.servicio.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@CrossOrigin
public class UsuarioControlador {

    @Autowired
    private UsuarioServicio servicio;

    @GetMapping("/{username}")
    public ResponseEntity<UsuarioDTO> getUsuario(@PathVariable String username) {
        return servicio.getUsuario(username)
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
