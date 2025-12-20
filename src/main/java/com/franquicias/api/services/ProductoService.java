package com.franquicias.api.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.franquicias.api.models.Producto;
import com.franquicias.api.models.Sucursal;
import com.franquicias.api.models.dto.Productodto;
import com.franquicias.api.repositories.ProductoRepository;
import com.franquicias.api.repositories.SucursalRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    private final SucursalRepository sucursalRepository;

    public Producto crear(Productodto producto) {

        Sucursal sucursal = sucursalRepository.findById(producto.getSucursalId()).orElse(null);
        if (sucursal == null) {
            throw new IllegalArgumentException("Sucursal no encontrada con ID: " + producto.getSucursalId());
        }

        Producto nuevo = new Producto();
        nuevo.setNombre(producto.getNombre());
        nuevo.setCantidad(producto.getCantidad());
        nuevo.setSucursal(sucursal);
        return productoRepository.save(nuevo);
    }

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }

    public Producto actualizar(Long id, Productodto producto) {
        Producto existingProducto = productoRepository.findById(id).orElse(null);
        if (existingProducto == null) {
            throw new IllegalArgumentException("Producto no encontrado con ID: " + id);
        }
        existingProducto.setNombre(producto.getNombre());
        existingProducto.setCantidad(producto.getCantidad());
        return productoRepository.save(existingProducto);
    }

    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

}
