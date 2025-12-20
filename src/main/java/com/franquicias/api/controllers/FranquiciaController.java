package com.franquicias.api.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.franquicias.api.models.Franquicia;
import com.franquicias.api.models.dto.Franquiciadto;
import com.franquicias.api.services.FranquiciaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/api/franquicia")
@RequiredArgsConstructor
@RestController
public class FranquiciaController {

    private final FranquiciaService franquiciaService;

    @GetMapping
    public List<Franquicia> listar() {
        return franquiciaService.obtenerTodas();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        franquiciaService.eliminar(id);
    }

    @PostMapping
    public Franquicia guardar(@Valid @RequestBody Franquiciadto franquicia) {
        System.out.println("esta es la franquicia " + franquicia.getNombre());
        return franquiciaService.guardar(franquicia);
    }

    @PutMapping("/{id}")
    public Franquicia actualizar(@PathVariable Long id, @RequestBody Franquicia franquicia) {
        return franquiciaService.actualizar(id, franquicia);
    }

    @GetMapping("/{id}")
    public Franquicia obtenerPorId(@PathVariable Long id) {
        return franquiciaService.obtenerPorId(id);
    }

}
