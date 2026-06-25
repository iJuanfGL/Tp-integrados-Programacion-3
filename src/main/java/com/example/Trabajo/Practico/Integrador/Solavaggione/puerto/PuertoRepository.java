package com.example.Trabajo.Practico.Integrador.Solavaggione.puerto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PuertoRepository extends JpaRepository<PuertoEntity, Long>
{
    Optional<PuertoEntity> findByIdPuertoAndEsActivoTrue(Long idPuerto);

    List<PuertoEntity> findByEsActivoTrue();
}
