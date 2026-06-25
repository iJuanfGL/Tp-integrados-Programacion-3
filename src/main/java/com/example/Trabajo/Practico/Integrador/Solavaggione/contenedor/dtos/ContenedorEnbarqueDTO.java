package com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContenedorEnbarqueDTO
{
    @NotNull(message = "El id del buque no puede ser nulo a la hora de realizar un embarque")
    private Long idBuque;


}
