package com.sigcom.dto;

import lombok.Data;

@Data
public class IngredienteRequest {
    private String nombre;
    private boolean alergenoComun;
}