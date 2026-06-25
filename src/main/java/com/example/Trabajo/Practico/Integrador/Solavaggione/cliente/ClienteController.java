package com.example.Trabajo.Practico.Integrador.Solavaggione.cliente;

import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.dtos.ClienteRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.dtos.ClienteResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController
{
    private final ClienteService clienteService;

    // 1. Alta de Cliente
    @PostMapping
    public ResponseEntity<ClienteResponse> crearCliente(@Valid @RequestBody ClienteRequest dto) {
        ClienteResponse nuevoCliente = clienteService.crearCliente(dto);
        return new ResponseEntity<>(nuevoCliente, HttpStatus.CREATED);
    }

    // 2. Actualización de Cliente
    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponse> actualizarCliente(@PathVariable Long id, @Valid @RequestBody ClienteRequest dto) {
        ClienteResponse clienteActualizado = clienteService.actualizarCliente(id, dto);
        return ResponseEntity.ok(clienteActualizado);
    }

    // 3. Buscar Cliente por ID (Solo activos)
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> obtenerPorId(@PathVariable Long id) {
        ClienteResponse cliente = clienteService.obtenerClientePorId(id);
        return ResponseEntity.ok(cliente);
    }

    // 4. Listar solo Clientes Activos (Suele ser el GET general que usa el Front)
    @GetMapping
    public ResponseEntity<List<ClienteResponse>> listarActivos() {
        List<ClienteResponse> activos = clienteService.obtenerClientesActivos();
        return ResponseEntity.ok(activos);
    }

    // 5. Listar TODOS los Clientes (Historial completo de la Base de Datos)
    @GetMapping("/todos")
    public ResponseEntity<List<ClienteResponse>> listarTodos() {
        List<ClienteResponse> todos = clienteService.listarTodosLosClientes();
        return ResponseEntity.ok(todos);
    }

    // 6. Baja Lógica de Cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLogico(@PathVariable Long id) {
        clienteService.eliminarCliente(id);
        return ResponseEntity.noContent().build(); // Devuelve 204 No Content (Éxito sin cuerpo)
    }

}
