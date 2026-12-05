package com.sigcom.controller;

import com.sigcom.dto.*;
import com.sigcom.service.SaludComedorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/salud-comedor")
@RequiredArgsConstructor
public class SaludComedorController {

    private final SaludComedorService saludComedorService;

    @PostMapping("/fichas-salud")
    public ResponseEntity<FichaSaludResponse> guardarFichaSalud(@Valid @RequestBody FichaSaludRequest request) {
        return new ResponseEntity<>(saludComedorService.guardarOActualizarFichaSalud(request), HttpStatus.CREATED);
    }

    @GetMapping("/fichas-salud/nino/{ninoId}")
    public ResponseEntity<FichaSaludResponse> obtenerFichaPorNino(@PathVariable Long ninoId) {
        return ResponseEntity.ok(saludComedorService.obtenerFichaPorNino(ninoId));
    }

    @GetMapping("/fichas-salud/clasificacion")
    public ResponseEntity<List<FichaSaludResponse>> clasificarNinos(@RequestParam boolean requiereEspecial) {
        return ResponseEntity.ok(saludComedorService.listarNinosPorRequerimientoEspecial(requiereEspecial));
    }

    @DeleteMapping("/fichas-salud/{id}")
    public ResponseEntity<Void> eliminarFichaSalud(@PathVariable Long id) {
        saludComedorService.eliminarFichaSalud(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/consumos")
    public ResponseEntity<ConsumoDiarioResponse> registrarConsumo(@Valid @RequestBody ConsumoDiarioRequest request) {
        return new ResponseEntity<>(saludComedorService.registrarConsumo(request), HttpStatus.CREATED);
    }

    @GetMapping("/consumos/nino/{ninoId}")
    public ResponseEntity<List<ConsumoDiarioResponse>> listarConsumosPorNino(@PathVariable Long ninoId) {
        return ResponseEntity.ok(saludComedorService.listarConsumosPorNino(ninoId));
    }

    @GetMapping("/facturacion/nino/{ninoId}")
    public ResponseEntity<FacturacionMensualResponse> obtenerFacturacionMensual(
            @PathVariable Long ninoId,
            @RequestParam int mes,
            @RequestParam int anio,
            @RequestParam(defaultValue = "100000") BigDecimal costoFijo) {
        return ResponseEntity.ok(saludComedorService.calcularFacturacionMensual(ninoId, mes, anio, costoFijo));
    }
}