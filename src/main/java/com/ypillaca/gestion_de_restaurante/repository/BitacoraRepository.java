package com.ypillaca.gestion_de_restaurante.repository;

import com.ypillaca.gestion_de_restaurante.entity.Bitacora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BitacoraRepository extends JpaRepository<Bitacora, Long> {
    List<Bitacora> findByUsuario_IdUsuarioOrderByFechaHoraDesc(Long idUsuario);
    List<Bitacora> findByEntidadOrderByFechaHoraDesc(String entidad);
    List<Bitacora> findAllByOrderByFechaHoraDesc();
}

