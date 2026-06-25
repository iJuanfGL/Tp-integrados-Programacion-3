package com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContenedorResponse
{
    private Long idContenedor;
    private String codigoIdentificacion;
    private Double pesoToneladas;
    private boolean esActivo;
    private boolean esPeligroso;


    // Información resumida del Cliente
    private Long idCliente;
    private String clienteRazonSocial;
    private boolean clienteEsVIP;
    // Información resumida del Puerto
    private Long idPuertoDestino;
    private String puertoNombre;
    // Información resumida del Buque (puede ser nulo si está en tierra)
    private Long idBuque;
    private String buqueNombre;

    //Mejora la seguridad y el rendimiento
}
