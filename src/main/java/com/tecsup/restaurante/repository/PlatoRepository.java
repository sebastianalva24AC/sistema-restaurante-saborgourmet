package com.tecsup.restaurante.repository;

import com.tecsup.restaurante.entity.Plato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlatoRepository extends JpaRepository<Plato, Long> {
    List<Plato> findByEstadoTrue();
    List<Plato> findByTipo(Plato.TipoPlato tipo);
}