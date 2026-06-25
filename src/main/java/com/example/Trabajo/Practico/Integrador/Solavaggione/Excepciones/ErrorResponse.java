package com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones;


import lombok.*;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse
{
    private LocalDateTime timestamp;
    private int status;
    private String message;
    private String path;
    // Para cuando fallen las validaciones del @Valid (NotBlank, Pattern, etc.)
    private Map<String, String> validaciones;

}
