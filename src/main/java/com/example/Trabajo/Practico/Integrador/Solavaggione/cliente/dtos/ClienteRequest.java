package com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.dtos;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClienteRequest
{
    @NotBlank(message = "La razon social no puede estar vacia")
    private String razonSocial;

    //@Pattern sirve para validar que un texto (un String) cumpla estrictamente con un formato específico utilizando una Expresión Regular (RegEx).
    @NotBlank(message = "El dni es obligatorio")
    @Pattern(regexp = "^[0-9]{7,11}$", message = "El DNI/CUIT debe tener entre 7 y 11 dígitos numéricos.")
    private String dni;

    @NotNull(message = "Debe especificar si el cliente es VIP o no")
    private Boolean esVIP;



}
