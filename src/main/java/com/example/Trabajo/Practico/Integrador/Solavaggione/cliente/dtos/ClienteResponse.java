package com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.dtos;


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
public class ClienteResponse
{
    private Long idCliente;
    private String razonSocial;
    private String dni;
    private boolean esVIP;
    private boolean esActivo;
    private List<ContenedorResponse> contenedores;
}
