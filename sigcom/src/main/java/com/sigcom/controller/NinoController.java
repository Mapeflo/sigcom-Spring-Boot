package com.sigcom.controller;

import com.sigcom.dto.NinoRequest;
import com.sigcom.dto.NinoResponse;
import com.sigcom.exception.RecursoNoEncontradoException;
import com.sigcom.model.Nino;
import com.sigcom.service.NinoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ninos")
public class NinoController {

    private final NinoService ninoService;

    public NinoController(NinoService ninoService) {
        this.ninoService = ninoService;
    }

    @PostMapping
    public ResponseEntity<NinoResponse> crear(@Valid @RequestBody NinoRequest request) {
        Nino nino = new Nino();
        nino.setNombreCompleto(request.getNombreCompleto());
        nino.setDocumentoIdentidad(request.getDocumentoIdentidad());
        nino.setFechaNacimiento(request.getFechaNacimiento());
        nino.setDireccion(request.getDireccion());
        nino.setTelefonoContacto(request.getTelefonoContacto());
        nino.setInformacionMedica(request.getInformacionMedica());
        nino.setObservaciones(request.getObservaciones());

        Nino guardado = ninoService.guardar(nino);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(guardado));
    }

    @GetMapping
    public List<NinoResponse> listar() {
        return ninoService.listarTodos().stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<NinoResponse> buscarPorId(@PathVariable Long id) {
        return ninoService.buscarPorId(id)
                .map(nino -> ResponseEntity.ok(toResponse(nino)))
                .orElseThrow(() -> new RecursoNoEncontradoException("Niño", id));
    }

    private NinoResponse toResponse(Nino nino) {
        NinoResponse response = new NinoResponse();
        response.setId(nino.getId());
        response.setNombreCompleto(nino.getNombreCompleto());
        response.setDocumentoIdentidad(nino.getDocumentoIdentidad());
        response.setFechaNacimiento(nino.getFechaNacimiento());
        response.setDireccion(nino.getDireccion());
        response.setTelefonoContacto(nino.getTelefonoContacto());
        response.setInformacionMedica(nino.getInformacionMedica());
        response.setObservaciones(nino.getObservaciones());
        return response;
    }
}