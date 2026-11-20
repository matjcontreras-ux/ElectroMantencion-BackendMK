
package com.electromantencion.ms_asistencia.repository;

import com.electromantencion.ms_asistencia.model.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AsistenciaRepository extends JpaRepository<Asistencia, UUID> {

    List<Asistencia> findByTecnicoId(UUID tecnicoId);

    List<Asistencia> findByServicioId(UUID servicioId);

    List<Asistencia> findByTecnicoIdAndServicioId(
            UUID tecnicoId,
            UUID servicioId
    );
}
