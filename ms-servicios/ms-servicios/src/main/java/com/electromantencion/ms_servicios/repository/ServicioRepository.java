package com.electromantencion.ms_servicios.repository;

import com.electromantencion.ms_servicios.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
import java.util.Optional;

@Repository
public interface ServicioRepository extends JpaRepository<Servicio, UUID> {

    Optional<Servicio> findByCodigo(String codigo);

    boolean existsByCodigo(String codigo);
}