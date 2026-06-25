package com.example.Trabajo.Practico.Integrador.Solavaggione.cliente;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteEntity, Long>
{
    boolean existsByDni(String dni);

    Optional<ClienteEntity> findByIdClienteAndEsActivoTrue(Long idCliente);

    List<ClienteEntity> findByEsActivoTrue();
}
