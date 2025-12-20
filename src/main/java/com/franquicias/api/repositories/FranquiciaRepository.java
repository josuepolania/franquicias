package com.franquicias.api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.franquicias.api.models.Franquicia;

@Repository
public interface FranquiciaRepository extends JpaRepository<Franquicia, Long> {

}
