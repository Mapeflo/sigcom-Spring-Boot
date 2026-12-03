package com.sigcom.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "ninos")
public class Nino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombreCompleto;

    @Column(unique = true, nullable = false)
    private String documentoIdentidad;

    private LocalDate fechaNacimiento;

    private String direccion;

    private String telefonoContacto;

    private String informacionMedica; // alergias, enfermedades, RH, etc.

    private String observaciones;

    @ManyToOne
    @JoinColumn(name = "acudiente_id")
    private Acudiente acudiente;

    @OneToMany(mappedBy = "nino", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PersonaAutorizada> personasAutorizadas = new ArrayList<>();
}