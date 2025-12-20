package com.franquicias.api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.franquicias.api.models.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

}
