package com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ExcepcionesGenerales;

public class BadRequestException extends RuntimeException
{
    public BadRequestException(String message) {
        super(message);
    }
}
