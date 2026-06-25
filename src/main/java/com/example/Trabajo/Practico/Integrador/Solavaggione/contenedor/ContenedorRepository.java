package com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContenedorRepository extends JpaRepository<ContenedorEntity, Long>
{
    List<ContenedorEntity> findByEsActivoTrue();

    Optional<ContenedorEntity> findByIdContenedorAndEsActivoTrue(Long idContenedor);

    boolean existsByCodigoIdentificacion(String codigoIdentificacion);
}
