package com.sigcom.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "personas_autorizadas")
public class PersonaAutorizada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombreCompleto;

    @Column(nullable = false)
    private String documentoIdentidad;

    private String telefono;

    private String parentesco; // Abuelo, Tío, Vecino, etc.

    @ManyToOne
    @JoinColumn(name = "nino_id", nullable = false)
    private Nino nino;
}