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
import com.franquicias.api.models.Producto;
import com.franquicias.api.models.dto.Franquiciadto;
import com.franquicias.api.services.FranquiciaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/api/franquicias")
@RequiredArgsConstructor
@RestController
public class FranquiciaController {

    private final FranquiciaService franquiciaService;

    @GetMapping
    public List<Franquicia> listar() {
        return franquiciaService.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        franquiciaService.eliminar(id);
    }

    @PostMapping
    public Franquicia crear(@Valid @RequestBody Franquiciadto franquicia) {
        return franquiciaService.crear(franquicia);
    }

    @PutMapping("/{id}")
    public Franquicia actualizar(@PathVariable Long id, @RequestBody Franquiciadto franquicia) {
        return franquiciaService.actualizar(id, franquicia);
    }

    @GetMapping("/{id}")
    public Franquicia obtenerPorId(@PathVariable Long id) {
        return franquiciaService.obtenerPorId(id);
    }

    @GetMapping("/{id}/productos")
    public List<Producto> obtenerProductosPorFranquicia(@PathVariable Long id) {
        return franquiciaService.obtenerProductosPorFranquicia(id);
    }

}
