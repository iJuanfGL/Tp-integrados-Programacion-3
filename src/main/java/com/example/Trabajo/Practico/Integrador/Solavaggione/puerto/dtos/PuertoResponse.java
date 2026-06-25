package com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.dtos;


import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.BuqueEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.dtos.BuqueResponse;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.ContenedorEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos.ContenedorResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PuertoResponse
{
    private Long idPuerto;
    private String nombrePuerto;
    private String pais;
    private boolean esActivo;
    private List<BuqueResponse> buques;
    private List<ContenedorResponse> contenedores;
}
