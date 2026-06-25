package com.example.Trabajo.Practico.Integrador.Solavaggione.puerto;

import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.dtos.PuertoRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.dtos.PuertoResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/puertos")
@RequiredArgsConstructor
public class PuertoController
{
    private final PuertoService puertoService;

    // 1. Alta de Puerto
    @PostMapping
    public ResponseEntity<PuertoResponse> crearPuerto(@Valid @RequestBody PuertoRequest dto)
    {
        PuertoResponse nuevoPuerto = puertoService.crearPuerto(dto);
        return new ResponseEntity<>(nuevoPuerto, HttpStatus.CREATED);
    }

    // 2. Actualización de Puerto
    @PutMapping("/{id}")
    public ResponseEntity<PuertoResponse> actualizarPuerto(@PathVariable Long id, @Valid @RequestBody PuertoRequest dto)
    {
        PuertoResponse puertoActualizado = puertoService.actualizarPuerto(id, dto);
        return ResponseEntity.ok(puertoActualizado);
    }

    // 3. Buscar Puerto por ID (Solo activos)
    @GetMapping("/{id}")
    public ResponseEntity<PuertoResponse> obtenerPorId(@PathVariable Long id)
    {
        PuertoResponse puerto = puertoService.obtenerPuertoPorId(id);
        return ResponseEntity.ok(puerto);
    }

    // 4. Listar solo Puertos Activos (GET general)
    @GetMapping
    public ResponseEntity<List<PuertoResponse>> listarActivos()
    {
        List<PuertoResponse> activos = puertoService.listarTodosLosPuertosActivos();
        return ResponseEntity.ok(activos);
    }

    // 5. Listar TODOS los Puertos (Historial completo de la Base de Datos)
    @GetMapping("/todos")
    public ResponseEntity<List<PuertoResponse>> listarTodos()
    {
        List<PuertoResponse> todos = puertoService.listarTodosLosPuertos();
        return ResponseEntity.ok(todos);
    }

    // 6. Baja Lógica de Puerto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLogico(@PathVariable Long id)
    {
        puertoService.eliminarPuerto(id);
        return ResponseEntity.noContent().build(); // Devuelve 204 No Content
    }
}
