package com.ypillaca.gestion_de_restaurante.repository;

import com.ypillaca.gestion_de_restaurante.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByDni(String dni);
    boolean existsByDni(String dni);
    List<Cliente> findByEstado(Boolean estado);
}

