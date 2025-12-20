package com.franquicias.api.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.franquicias.api.models.Franquicia;
import com.franquicias.api.models.dto.Franquiciadto;
import com.franquicias.api.repositories.FranquiciaRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class FranquiciaService {

    private final FranquiciaRepository franquiciaRepository;

    public Franquicia guardar(Franquiciadto franquicia) {
        Franquicia nueva = new Franquicia();
        nueva.setNombre(franquicia.getNombre());
        return franquiciaRepository.save(nueva);
    }

    public List<Franquicia> obtenerTodas() {
        return franquiciaRepository.findAll();
    }

    public void eliminar(Long id) {
        franquiciaRepository.deleteById(id);
    }

    public Franquicia actualizar(Long id, Franquicia franquicia) {
        franquicia.setId(id);
        return franquiciaRepository.save(franquicia);
    }

    public Franquicia obtenerPorId(Long id) {
        return franquiciaRepository.findById(id).orElse(null);
    }

}
