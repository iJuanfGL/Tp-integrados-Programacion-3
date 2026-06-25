package com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor;


import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos.ContenedorEnbarqueDTO;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos.ContenedorRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos.ContenedorResponse;

import java.util.List;

public interface ContenedorService
{
    ContenedorResponse crearContenedor (ContenedorRequest dto);
    ContenedorResponse embarcarContenedor(Long idContenedor, ContenedorEnbarqueDTO dto);
    ContenedorResponse actualizarContenedor (Long id, ContenedorRequest dto);
    void eliminarContenedor(Long id);
    ContenedorResponse obtenerContenedorPorId(Long id);
    List<ContenedorResponse> obtenerTodosLosContenedores();
    List<ContenedorResponse>obtenerTodosLosContenedoresActivos();


}
