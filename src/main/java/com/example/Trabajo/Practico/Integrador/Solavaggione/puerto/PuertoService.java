package com.example.Trabajo.Practico.Integrador.Solavaggione.puerto;


import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.dtos.PuertoRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.dtos.PuertoResponse;

import java.util.List;

public interface PuertoService
{
     PuertoResponse crearPuerto (PuertoRequest dto);
     PuertoResponse actualizarPuerto (Long id,  PuertoRequest dto);
     void eliminarPuerto(Long id);
     PuertoResponse obtenerPuertoPorId(Long id);
     List<PuertoResponse> listarTodosLosPuertos();
     List<PuertoResponse> listarTodosLosPuertosActivos();
}
