package com.franquicias.api.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.franquicias.api.models.Sucursal;
import com.franquicias.api.models.dto.Sucursaldto;
import com.franquicias.api.repositories.SucursalRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class SucursalService {

    private final SucursalRepository sucursalRepository;

    public Sucursal crear(Sucursaldto sucursal) {
        Sucursal nueva = new Sucursal();
        nueva.setNombre(sucursal.getNombre());
        return sucursalRepository.save(nueva);
    }

    public List<Sucursal> listar() {
        return sucursalRepository.findAll();
    }

    public void eliminar(Long id) {
        sucursalRepository.deleteById(id);
    }

    public Sucursal actualizar(Long id, Sucursal sucursal) {
        sucursal.setId(id);
        return sucursalRepository.save(sucursal);
    }

    public Sucursal obtenerPorId(Long id) {
        return sucursalRepository.findById(id).orElse(null);
    }

}
