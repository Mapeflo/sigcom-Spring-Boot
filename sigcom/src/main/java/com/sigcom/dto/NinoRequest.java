package com.sigcom.dto;

import com.sigcom.validation.DocumentoValido;
import com.sigcom.validation.TelefonoValido;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.Data;
import java.time.LocalDate;

@Data
public class NinoRequest {
    @NotBlank(message = "El nombre completo es obligatorio")
    private String nombreCompleto;

    @NotBlank(message = "El documento de identidad es obligatorio")
    @DocumentoValido
    private String documentoIdentidad;

    @Past(message = "La fecha de nacimiento debe ser anterior a la fecha actual")
    private LocalDate fechaNacimiento;
    private String direccion;

    @TelefonoValido
    private String telefonoContacto;
    private String informacionMedica;
    private String observaciones;
}