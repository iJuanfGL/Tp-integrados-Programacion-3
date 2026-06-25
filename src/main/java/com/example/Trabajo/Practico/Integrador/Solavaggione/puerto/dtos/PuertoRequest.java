package com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.dtos;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PuertoRequest
{
    @NotBlank(message = "El nombre del puesto es obligatorio")
    private String nombrePuerto;

    @NotBlank(message = "El pais del puerto es obligatorio")
    private String pais;

}
