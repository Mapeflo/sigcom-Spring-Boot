package com.sigcom.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class IngredienteRequest {
    @NotBlank(message = "El nombre del ingrediente es obligatorio")
    private String nombre;
    private boolean alergenoComun;
}