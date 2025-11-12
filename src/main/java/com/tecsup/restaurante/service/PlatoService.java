package com.tecsup.restaurante.service;

import com.tecsup.restaurante.entity.Plato;
import com.tecsup.restaurante.repository.PlatoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlatoService {

    private final PlatoRepository platoRepository;

    @Transactional(readOnly = true)
    public List<Plato> listarTodos() {
        return platoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Plato> listarActivos() {
        return platoRepository.findByEstadoTrue();
    }

    @Transactional(readOnly = true)
    public List<Plato> listarPorTipo(Plato.TipoPlato tipo) {
        return platoRepository.findByTipo(tipo);
    }

    @Transactional(readOnly = true)
    public Plato buscarPorId(Long id) {
        return platoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plato no encontrado con ID: " + id));
    }

    @Transactional
    public Plato registrarPlato(Plato plato) {
        return platoRepository.save(plato);
    }

    @Transactional
    public Plato actualizarPlato(Long id, Plato platoActualizado) {
        Plato plato = buscarPorId(id);

        plato.setNombre(platoActualizado.getNombre());
        plato.setTipo(platoActualizado.getTipo());
        plato.setPrecio(platoActualizado.getPrecio());
        plato.setDescripcion(platoActualizado.getDescripcion());
        plato.setEstado(platoActualizado.getEstado());

        return platoRepository.save(plato);
    }

    @Transactional
    public void eliminarPlato(Long id) {
        Plato plato = buscarPorId(id);
        plato.setEstado(false); // Eliminación lógica
        platoRepository.save(plato);
    }

    @Transactional
    public void eliminarPlatoFisico(Long id) {
        platoRepository.deleteById(id);
    }
}