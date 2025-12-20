package com.franquicias.api.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.franquicias.api.models.Franquicia;
import com.franquicias.api.models.Producto;
import com.franquicias.api.models.dto.Franquiciadto;
import com.franquicias.api.repositories.FranquiciaRepository;
import com.franquicias.api.repositories.ProductoRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class FranquiciaService {

    private final FranquiciaRepository franquiciaRepository;
    private final ProductoRepository productoRepository;

    public Franquicia crear(Franquiciadto franquicia) {
        Franquicia nueva = new Franquicia();
        nueva.setNombre(franquicia.getNombre());
        return franquiciaRepository.save(nueva);
    }

    public List<Franquicia> listar() {
        return franquiciaRepository.findAll();
    }

    public void eliminar(Long id) {
        franquiciaRepository.deleteById(id);
    }

    public Franquicia actualizar(Long id, Franquiciadto franquicia) {
        Franquicia existingFranquicia = franquiciaRepository.findById(id).orElse(null);
        if (existingFranquicia == null) {
            throw new IllegalArgumentException("Franquicia no encontrada con ID: " + id);
        }
        existingFranquicia.setNombre(franquicia.getNombre());
        return franquiciaRepository.save(existingFranquicia);
    }

    public Franquicia obtenerPorId(Long id) {
        return franquiciaRepository.findById(id).orElse(null);
    }

    public List<Producto> obtenerProductosPorFranquicia(Long franquiciaId) {
        return productoRepository.productoPorSucursal(franquiciaId);
    }

}
