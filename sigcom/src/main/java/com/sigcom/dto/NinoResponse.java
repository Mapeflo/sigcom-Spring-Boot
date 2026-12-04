package com.sigcom.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class NinoResponse {
    private Long id;
    private String nombreCompleto;
    private String documentoIdentidad;
    private LocalDate fechaNacimiento;
    private String direccion;
    private String telefonoContacto;
    private String informacionMedica;
    private String observaciones;
}