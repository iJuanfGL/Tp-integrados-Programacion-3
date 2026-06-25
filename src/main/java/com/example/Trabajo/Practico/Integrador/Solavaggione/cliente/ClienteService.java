package com.example.Trabajo.Practico.Integrador.Solavaggione.cliente;

import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.dtos.ClienteRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.dtos.ClienteResponse;

import java.util.List;

public interface ClienteService
{
     ClienteResponse crearCliente(ClienteRequest dto);
     ClienteResponse actualizarCliente (Long id,ClienteRequest dto);
     void eliminarCliente (Long id);
     ClienteResponse obtenerClientePorId(Long id);
     List<ClienteResponse> listarTodosLosClientes();
     List<ClienteResponse> obtenerClientesActivos();

}
