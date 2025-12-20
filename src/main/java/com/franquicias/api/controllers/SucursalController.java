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

import com.franquicias.api.models.Sucursal;
import com.franquicias.api.models.dto.Sucursaldto;
import com.franquicias.api.services.SucursalService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/api/sucursales")
@RequiredArgsConstructor
@RestController
public class SucursalController {

    private final SucursalService sucursalService;

    @GetMapping
    public List<?> listar() {
        return sucursalService.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        sucursalService.eliminar(id);
    }

    @PostMapping
    public Sucursal crear(@Valid @RequestBody Sucursaldto sucursal) {
        return sucursalService.crear(sucursal);
    }

    @PutMapping("/{id}")
    public Sucursal actualizar(@PathVariable Long id, @RequestBody Sucursaldto sucursal) {
        return sucursalService.actualizar(id, sucursal);
    }

    @GetMapping("/{id}")
    public Sucursal obtenerPorId(@PathVariable Long id) {
        return sucursalService.obtenerPorId(id);
    }

}
