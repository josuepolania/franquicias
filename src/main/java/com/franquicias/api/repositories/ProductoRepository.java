package com.franquicias.api.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.franquicias.api.models.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    @Query("SELECT p FROM Producto p WHERE p.sucursal.franquicia.id = :franquiciaId " +
            "AND p.cantidad = (SELECT MAX(p2.cantidad) FROM Producto p2 WHERE p2.sucursal = p.sucursal)")
    List<Producto> productoPorSucursal(@Param("franquiciaId") Long franquiciaId);

}
