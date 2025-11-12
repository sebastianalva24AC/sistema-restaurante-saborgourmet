package com.tecsup.restaurante.service;

import com.tecsup.restaurante.entity.Mesa;
import com.tecsup.restaurante.repository.MesaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MesaService {

    private final MesaRepository mesaRepository;

    @Transactional(readOnly = true)
    public List<Mesa> listarTodas() {
        return mesaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Mesa> listarDisponibles() {
        return mesaRepository.findByEstado(Mesa.EstadoMesa.DISPONIBLE);
    }

    @Transactional(readOnly = true)
    public Mesa buscarPorId(Long id) {
        return mesaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada con ID: " + id));
    }

    @Transactional
    public Mesa registrarMesa(Mesa mesa) {
        if (mesaRepository.existsByNumero(mesa.getNumero())) {
            throw new RuntimeException("Ya existe una mesa con el número: " + mesa.getNumero());
        }
        return mesaRepository.save(mesa);
    }

    @Transactional
    public Mesa actualizarMesa(Long id, Mesa mesaActualizada) {
        Mesa mesa = buscarPorId(id);

        if (!mesa.getNumero().equals(mesaActualizada.getNumero()) &&
                mesaRepository.existsByNumero(mesaActualizada.getNumero())) {
            throw new RuntimeException("Ya existe una mesa con el número: " + mesaActualizada.getNumero());
        }

        mesa.setNumero(mesaActualizada.getNumero());
        mesa.setCapacidad(mesaActualizada.getCapacidad());
        mesa.setEstado(mesaActualizada.getEstado());

        return mesaRepository.save(mesa);
    }

    @Transactional
    public Mesa cambiarEstado(Long id, Mesa.EstadoMesa nuevoEstado) {
        Mesa mesa = buscarPorId(id);
        mesa.setEstado(nuevoEstado);
        return mesaRepository.save(mesa);
    }

    @Transactional
    public void eliminarMesa(Long id) {
        mesaRepository.deleteById(id);
    }
}