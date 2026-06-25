package com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor;


import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos.ContenedorEnbarqueDTO;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos.ContenedorRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos.ContenedorResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contenedores")
@RequiredArgsConstructor
public class ContenedorController
{
    private final ContenedorService contenedorService;

    // 1. Alta de Contenedor
    @PostMapping
    public ResponseEntity<ContenedorResponse> crearContenedor(@Valid @RequestBody ContenedorRequest dto)
    {
        ContenedorResponse nuevoContenedor = contenedorService.crearContenedor(dto);
        return new ResponseEntity<>(nuevoContenedor, HttpStatus.CREATED);
    }

    // 2. Actualización de Contenedor
    @PutMapping("/{id}")
    public ResponseEntity<ContenedorResponse> actualizarContenedor(@PathVariable Long id, @Valid @RequestBody ContenedorRequest dto)
    {
        ContenedorResponse contenedorActualizado = contenedorService.actualizarContenedor(id, dto);
        return ResponseEntity.ok(contenedorActualizado);
    }

    // 3. Buscar Contenedor por ID (Solo activos)
    @GetMapping("/{id}")
    public ResponseEntity<ContenedorResponse> obtenerPorId(@PathVariable Long id)
    {
        ContenedorResponse contenedor = contenedorService.obtenerContenedorPorId(id);
        return ResponseEntity.ok(contenedor);
    }

    // 4. Listar solo Contenedores Activos (GET general)
    @GetMapping
    public ResponseEntity<List<ContenedorResponse>> listarActivos()
    {
        List<ContenedorResponse> activos = contenedorService.obtenerTodosLosContenedoresActivos();
        return ResponseEntity.ok(activos);
    }

    // 5. Listar TODOS los Contenedores (Historial completo de la Base de Datos)
    @GetMapping("/todos")
    public ResponseEntity<List<ContenedorResponse>> listarTodos()
    {
        List<ContenedorResponse> todos = contenedorService.obtenerTodosLosContenedores();
        return ResponseEntity.ok(todos);
    }

    // 6. Baja Lógica de Contenedor
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLogico(@PathVariable Long id)
    {
        contenedorService.eliminarContenedor(id);
        return ResponseEntity.noContent().build(); // Devuelve 204 No Content
    }

    // 7. PROCESO DE EMBARQUE (Operación crítica con PATCH)
    // Ejemplo de URL: PATCH /api/contenedores/5/embarcar
    @PatchMapping("/{id}/embarcar")
    public ResponseEntity<ContenedorResponse> embarcarContenedor(@PathVariable Long id, @Valid @RequestBody ContenedorEnbarqueDTO dto)
    {
        ContenedorResponse contenedorEmbarcado = contenedorService.embarcarContenedor(id, dto);
        return ResponseEntity.ok(contenedorEmbarcado);
    }

}
