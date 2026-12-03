package com.sigcom.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "acudientes")
public class Acudiente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombreCompleto;

    @Column(unique = true)
    private String documentoIdentidad;

    private String telefono;

    private String correo;

    private String parentesco; // Padre, Madre, Tutor, etc.

    @OneToMany(mappedBy = "acudiente")
    private List<Nino> ninos = new ArrayList<>();
}