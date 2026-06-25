package com.example.Trabajo.Practico.Integrador.Solavaggione.buque;

import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.dtos.BuqueRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.dtos.BuqueResponse;

import java.util.List;

public interface BuqueService
{
    BuqueResponse crearBuque(BuqueRequest dto);
    BuqueResponse actualizarBuque(Long id, BuqueRequest dto);
    void eliminarBuque(Long id);
    BuqueResponse obtenerBuquePorId(Long id);
    List<BuqueResponse> obtenerTodosLosBuques();
    List<BuqueResponse> obtenerTodosLosBuquesActivos();
    BuqueResponse agregarPuertoARuta(Long buqueId, Long puertoId);
}
