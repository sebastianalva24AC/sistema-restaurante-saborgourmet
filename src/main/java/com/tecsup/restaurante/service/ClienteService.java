package com.tecsup.restaurante.service;

import com.tecsup.restaurante.entity.Cliente;
import com.tecsup.restaurante.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    @Transactional(readOnly = true)
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Cliente> listarActivos() {
        return clienteRepository.findByEstadoTrue();
    }

    @Transactional(readOnly = true)
    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));
    }

    @Transactional(readOnly = true)
    public Cliente buscarPorDni(String dni) {
        return clienteRepository.findByDni(dni)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con DNI: " + dni));
    }

    @Transactional
    public Cliente registrarCliente(Cliente cliente) {
        if (clienteRepository.existsByDni(cliente.getDni())) {
            throw new RuntimeException("Ya existe un cliente con el DNI: " + cliente.getDni());
        }
        return clienteRepository.save(cliente);
    }

    @Transactional
    public Cliente actualizarCliente(Long id, Cliente clienteActualizado) {
        Cliente cliente = buscarPorId(id);

        // Verificar si el DNI ya existe en otro cliente
        if (!cliente.getDni().equals(clienteActualizado.getDni()) &&
                clienteRepository.existsByDni(clienteActualizado.getDni())) {
            throw new RuntimeException("Ya existe un cliente con el DNI: " + clienteActualizado.getDni());
        }

        cliente.setDni(clienteActualizado.getDni());
        cliente.setNombres(clienteActualizado.getNombres());
        cliente.setApellidos(clienteActualizado.getApellidos());
        cliente.setTelefono(clienteActualizado.getTelefono());
        cliente.setCorreo(clienteActualizado.getCorreo());
        cliente.setEstado(clienteActualizado.getEstado());

        return clienteRepository.save(cliente);
    }

    @Transactional
    public void eliminarCliente(Long id) {
        Cliente cliente = buscarPorId(id);
        cliente.setEstado(false); // Eliminación lógica
        clienteRepository.save(cliente);
    }

    @Transactional
    public void eliminarClienteFisico(Long id) {
        clienteRepository.deleteById(id); // Eliminación física
    }
}