package com.example.Trabajo.Practico.Integrador.Solavaggione.buque.dtos;

import com.example.Trabajo.Practico.Integrador.Solavaggione.Enums.EstadoOperativo;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos.ContenedorResponse;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.dtos.PuertoResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BuqueResponse
{
    private Long idBuque;
    private String nombreBuque;
    private String matriculaImo;
    private Double capacidadMaximaToneladas;
    private EstadoOperativo estadoOperativo;
    private boolean esActivo;
    private boolean admiteCargaPeligrosa;
    private List<PuertoResponse> rutaComercial;
    private List<ContenedorResponse> contenedores;
}
