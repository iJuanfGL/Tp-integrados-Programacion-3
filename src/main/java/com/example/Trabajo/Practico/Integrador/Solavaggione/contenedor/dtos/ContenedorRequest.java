package com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContenedorRequest
{
    @NotBlank(message = "El codigo de identificacion es obligatorio")
    @Pattern(regexp = "^[A-Z]{3}[0-9]{5}$", message = "El código debe tener 3 letras mayúsculas seguidas de 5 números.")
    private String codigoIdentificacion;

    @NotNull(message = "El peso no puede ser nulo")
    @Positive(message = "El peso no puede ser negativo")
    private Double pesoToneladas;

    @NotNull(message = "Es obligatorio saber si el contenido es peligroso")
    private boolean esPeligroso;

    @NotNull(message = "El id del cliente no puede ser nulo")
    private Long idCliente;

    @NotNull(message = "El id del puerto no puede ser nulo")
    private Long idPuerto;



}
