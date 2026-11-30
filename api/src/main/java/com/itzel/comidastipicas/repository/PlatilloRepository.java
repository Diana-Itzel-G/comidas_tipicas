package com.itzel.comidastipicas.repository;

import com.itzel.comidastipicas.model.Platillo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlatilloRepository extends JpaRepository<Platillo, Integer> {

    List<Platillo> findAllByOrderByIdAsc();

    List<Platillo> findByEstadoIgnoreCaseOrderByIdAsc(String estado);

    List<Platillo> findByCategoriaIgnoreCaseOrderByIdAsc(String categoria);

    List<Platillo> findByDestacadoTrueOrderByIdAsc();
}
