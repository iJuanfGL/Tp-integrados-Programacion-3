package com.example.Trabajo.Practico.Integrador.Solavaggione.buque;

import com.example.Trabajo.Practico.Integrador.Solavaggione.Enums.EstadoOperativo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BuqueRepository extends JpaRepository<BuqueEntity, Long>
{
    List<BuqueEntity> findByEsActivoTrue();
    Optional<BuqueEntity> findByIdBuqueAndEsActivoTrue(Long idBuque);
    boolean existsByMatriculaImo(String matricula);
    boolean existsByEsActivoTrueAndEstadoOperativoAndRutaComercial_IdPuerto(EstadoOperativo estadoOperativo,Long idPuerto);
}
