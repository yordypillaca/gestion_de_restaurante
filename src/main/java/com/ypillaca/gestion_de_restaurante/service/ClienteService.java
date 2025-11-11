package com.ypillaca.gestion_de_restaurante.service;

import com.ypillaca.gestion_de_restaurante.entity.Cliente;
import com.ypillaca.gestion_de_restaurante.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ClienteService {
    
    @Autowired
    private ClienteRepository clienteRepository;
    
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }
    
    public List<Cliente> listarActivos() {
        return clienteRepository.findByEstado(true);
    }
    
    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }
    
    public Optional<Cliente> buscarPorDni(String dni) {
        return clienteRepository.findByDni(dni);
    }
    
    public Cliente guardar(Cliente cliente) {
        if (cliente.getEstado() == null) {
            cliente.setEstado(true);
        }
        return clienteRepository.save(cliente);
    }
    
    public Cliente actualizar(Long id, Cliente clienteActualizado) {
        Optional<Cliente> clienteExistente = clienteRepository.findById(id);
        if (clienteExistente.isPresent()) {
            Cliente cliente = clienteExistente.get();
            cliente.setDni(clienteActualizado.getDni());
            cliente.setNombres(clienteActualizado.getNombres());
            cliente.setApellidos(clienteActualizado.getApellidos());
            cliente.setTelefono(clienteActualizado.getTelefono());
            cliente.setCorreo(clienteActualizado.getCorreo());
            cliente.setEstado(clienteActualizado.getEstado());
            return clienteRepository.save(cliente);
        }
        throw new RuntimeException("Cliente no encontrado con ID: " + id);
    }
    
    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }
    
    public boolean existePorDni(String dni) {
        return clienteRepository.existsByDni(dni);
    }
}

