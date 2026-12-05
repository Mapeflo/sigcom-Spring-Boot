package com.sigcom.controller;

import com.sigcom.dto.MenuRequest;
import com.sigcom.dto.MenuResponse;
import com.sigcom.service.SaludComedorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menus")
@RequiredArgsConstructor
public class MenuController {

    private final SaludComedorService saludComedorService;

    @PostMapping
    public ResponseEntity<MenuResponse> crear(@Valid @RequestBody MenuRequest request) {
        return new ResponseEntity<>(saludComedorService.crearMenu(request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(saludComedorService.obtenerMenuPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<MenuResponse>> listarTodos() {
        return ResponseEntity.ok(saludComedorService.listarMenus());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuResponse> actualizar(@PathVariable Long id, @Valid @RequestBody MenuRequest request) {
        return ResponseEntity.ok(saludComedorService.actualizarMenu(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        saludComedorService.eliminarMenu(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/seguros/nino/{ninoId}")
    public ResponseEntity<List<MenuResponse>> consultarMenusSeguros(@PathVariable Long ninoId) {
        return ResponseEntity.ok(saludComedorService.consultarMenusSegurosParaNino(ninoId));
    }
}