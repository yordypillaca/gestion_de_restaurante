package com.ypillaca.gestion_de_restaurante.service;

import com.ypillaca.gestion_de_restaurante.entity.Mesa;
import com.ypillaca.gestion_de_restaurante.entity.Mesa.EstadoMesa;
import com.ypillaca.gestion_de_restaurante.repository.MesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MesaService {
    
    @Autowired
    private MesaRepository mesaRepository;
    
    public List<Mesa> listarTodas() {
        return mesaRepository.findAll();
    }
    
    public List<Mesa> listarPorEstado(EstadoMesa estado) {
        return mesaRepository.findByEstado(estado);
    }
    
    public List<Mesa> listarDisponibles() {
        return mesaRepository.findByEstado(EstadoMesa.DISPONIBLE);
    }
    
    public Optional<Mesa> buscarPorId(Long id) {
        return mesaRepository.findById(id);
    }
    
    public Optional<Mesa> buscarPorNumero(String numero) {
        return mesaRepository.findByNumero(numero);
    }
    
    public Mesa guardar(Mesa mesa) {
        if (mesa.getEstado() == null) {
            mesa.setEstado(EstadoMesa.DISPONIBLE);
        }
        return mesaRepository.save(mesa);
    }
    
    public Mesa actualizar(Long id, Mesa mesaActualizada) {
        Optional<Mesa> mesaExistente = mesaRepository.findById(id);
        if (mesaExistente.isPresent()) {
            Mesa mesa = mesaExistente.get();
            mesa.setNumero(mesaActualizada.getNumero());
            mesa.setCapacidad(mesaActualizada.getCapacidad());
            mesa.setEstado(mesaActualizada.getEstado());
            return mesaRepository.save(mesa);
        }
        throw new RuntimeException("Mesa no encontrada con ID: " + id);
    }
    
    public void eliminar(Long id) {
        mesaRepository.deleteById(id);
    }
    
    public boolean existePorNumero(String numero) {
        return mesaRepository.existsByNumero(numero);
    }
    
    public Mesa cambiarEstado(Long id, EstadoMesa nuevoEstado) {
        Optional<Mesa> mesaOptional = mesaRepository.findById(id);
        if (mesaOptional.isPresent()) {
            Mesa mesa = mesaOptional.get();
            mesa.setEstado(nuevoEstado);
            return mesaRepository.save(mesa);
        }
        throw new RuntimeException("Mesa no encontrada con ID: " + id);
    }
}

