package com.franquicias.api.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.franquicias.api.models.Producto;
import com.franquicias.api.models.dto.Productodto;
import com.franquicias.api.repositories.ProductoRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public Producto crear(Productodto producto) {
        Producto nuevo = new Producto();
        nuevo.setNombre(producto.getNombre());
        nuevo.setCantidad(producto.getCantidad());
        return productoRepository.save(nuevo);
    }

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }

    public Producto actualizar(Long id, Producto producto) {
        producto.setId(id);
        return productoRepository.save(producto);
    }

    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

}
