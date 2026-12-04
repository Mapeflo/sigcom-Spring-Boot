package com.sigcom.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "fichas_salud")
public class FichaSalud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "nino_id", unique = true)
    private Nino nino;

    @ManyToMany
    @JoinTable(
        name = "ficha_salud_alergias",
        joinColumns = @JoinColumn(name = "ficha_salud_id"),
        inverseJoinColumns = @JoinColumn(name = "ingrediente_id")
    )
    private List<Ingrediente> ingredientesProhibidos = new ArrayList<>();
}