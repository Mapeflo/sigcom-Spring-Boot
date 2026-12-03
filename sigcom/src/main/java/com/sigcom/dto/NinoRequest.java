package com.sigcom.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class NinoRequest {
    @NotBlank(message = "El nombre completo es obligatorio")
    private String nombreCompleto;

    @NotBlank(message = "El documento de identidad es obligatorio")
    private String documentoIdentidad;

    private LocalDate fechaNacimiento;
    private String direccion;
    private String telefonoContacto;
    private String informacionMedica;
    private String observaciones;
}