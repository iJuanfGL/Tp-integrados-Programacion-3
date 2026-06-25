package com.example.Trabajo.Practico.Integrador.Solavaggione.buque;


import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.dtos.BuqueRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.dtos.BuqueResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/buques")
@RequiredArgsConstructor
public class BuqueController
{
    private final BuqueService buqueService;

    // 1. Alta de Buque
    @PostMapping
    public ResponseEntity<BuqueResponse> crearBuque(@Valid @RequestBody BuqueRequest dto)
    {
        BuqueResponse nuevoBuque = buqueService.crearBuque(dto);
        return new ResponseEntity<>(nuevoBuque, HttpStatus.CREATED);
    }

    // 2. Actualización de Buque
    @PutMapping("/{id}")
    public ResponseEntity<BuqueResponse> actualizarBuque(@PathVariable Long id, @Valid @RequestBody BuqueRequest dto)
    {
        BuqueResponse buqueActualizado = buqueService.actualizarBuque(id, dto);
        return ResponseEntity.ok(buqueActualizado);
    }

    // 3. Buscar Buque por ID (Solo activos)
    @GetMapping("/{id}")
    public ResponseEntity<BuqueResponse> obtenerPorId(@PathVariable Long id)
    {
        BuqueResponse buque = buqueService.obtenerBuquePorId(id);
        return ResponseEntity.ok(buque);
    }

    // 4. Listar solo Buques Activos (GET general)
    @GetMapping
    public ResponseEntity<List<BuqueResponse>> listarActivos()
    {
        List<BuqueResponse> activos = buqueService.obtenerTodosLosBuquesActivos();
        return ResponseEntity.ok(activos);
    }

    // 5. Listar TODOS los Buques (Historial completo)
    @GetMapping("/todos")
    public ResponseEntity<List<BuqueResponse>> listarTodos()
    {
        List<BuqueResponse> todos = buqueService.obtenerTodosLosBuques();
        return ResponseEntity.ok(todos);
    }

    // 6. Baja Lógica de Buque
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLogico(@PathVariable Long id)
    {
        buqueService.eliminarBuque(id);
        return ResponseEntity.noContent().build(); // Devuelve 204 No Content
    }

    // 7. AGREGAR PUERTO A LA RUTA COMERCIAL del Buque
    // Ejemplo de URL: POST /buques/1/puertos/3
    @PostMapping("/{buqueId}/puertos/{puertoId}")
    public ResponseEntity<BuqueResponse> agregarPuertoARuta(@PathVariable Long buqueId, @PathVariable Long puertoId)
    {
        BuqueResponse buqueActualizado = buqueService.agregarPuertoARuta(buqueId, puertoId);
        return ResponseEntity.ok(buqueActualizado);
    }


}
