package com.sigcom.controller;

import com.sigcom.dto.IngredienteRequest;
import com.sigcom.dto.IngredienteResponse;
import com.sigcom.service.SaludComedorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredientes")
@RequiredArgsConstructor
public class IngredienteController {

    private final SaludComedorService saludComedorService;

    @PostMapping
    public ResponseEntity<IngredienteResponse> crear(@Valid @RequestBody IngredienteRequest request) {
        return new ResponseEntity<>(saludComedorService.crearIngrediente(request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<IngredienteResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(saludComedorService.obtenerIngredientePorId(id));
    }

    @GetMapping
    public ResponseEntity<List<IngredienteResponse>> listarTodos() {
        return ResponseEntity.ok(saludComedorService.listarIngredientes());
    }

    @PutMapping("/{id}")
    public ResponseEntity<IngredienteResponse> actualizar(@PathVariable Long id, @Valid @RequestBody IngredienteRequest request) {
        return ResponseEntity.ok(saludComedorService.actualizarIngrediente(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        saludComedorService.eliminarIngrediente(id);
        return ResponseEntity.noContent().build();
    }
}