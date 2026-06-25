package com.example.Trabajo.Practico.Integrador.Solavaggione.buque.dtos;

import com.example.Trabajo.Practico.Integrador.Solavaggione.Enums.EstadoOperativo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BuqueRequest
{
    @NotBlank(message = "El nombre del buque es obligatorio")
    private String nombreBuque;

    @NotBlank(message = "La matricula del buque es obligatoria")
    private String matriculaImo;

    @NotNull(message = "La capacidad maxima de toneladas no puede ser nula")
    @Positive(message = "La capacidad maxima de toneladas no puede ser negativa")
    private Double capacidadMaximaToneladas;

    @NotNull(message = "El estado operativo es obligatorio")
    private EstadoOperativo estadoOperativo;

    @NotNull(message = "Es obligatorio saber si permite cargar peligrosas")
    private boolean admiteCargaPeligrosa;

}
