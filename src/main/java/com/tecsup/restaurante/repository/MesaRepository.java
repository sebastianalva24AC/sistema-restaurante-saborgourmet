package com.tecsup.restaurante.repository;

import com.tecsup.restaurante.entity.Mesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MesaRepository extends JpaRepository<Mesa, Long> {
    List<Mesa> findByEstado(Mesa.EstadoMesa estado);
    boolean existsByNumero(Integer numero);
}