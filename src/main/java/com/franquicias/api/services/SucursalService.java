package com.franquicias.api.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.franquicias.api.models.Franquicia;
import com.franquicias.api.models.Sucursal;
import com.franquicias.api.models.dto.Sucursaldto;
import com.franquicias.api.repositories.FranquiciaRepository;
import com.franquicias.api.repositories.SucursalRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class SucursalService {

    private final SucursalRepository sucursalRepository;

    private final FranquiciaRepository franquiciaRepository;

    public Sucursal crear(Sucursaldto sucursal) {

        Franquicia franquicia = franquiciaRepository.findById(sucursal.getFranquiciaId()).orElse(null);
        if (franquicia == null) {
            throw new IllegalArgumentException("Franquicia no encontrada con ID: " + sucursal.getFranquiciaId());
        }
        Sucursal nueva = new Sucursal();
        nueva.setNombre(sucursal.getNombre());
        nueva.setFranquicia(franquicia);
        return sucursalRepository.save(nueva);
    }

    public List<Sucursal> listar() {
        return sucursalRepository.findAll();
    }

    public void eliminar(Long id) {
        sucursalRepository.deleteById(id);
    }

    public Sucursal actualizar(Long id, Sucursaldto sucursal) {
        Sucursal existingSucursal = sucursalRepository.findById(id).orElse(null);
        if (existingSucursal == null) {
            throw new IllegalArgumentException("Sucursal no encontrada con ID: " + id);
        }
        existingSucursal.setNombre(sucursal.getNombre());
        return sucursalRepository.save(existingSucursal);
    }

    public Sucursal obtenerPorId(Long id) {
        return sucursalRepository.findById(id).orElse(null);
    }

}
