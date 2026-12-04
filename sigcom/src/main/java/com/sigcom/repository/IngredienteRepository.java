package com.sigcom.repository;

import com.sigcom.model.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface IngredienteRepository extends JpaRepository<Ingrediente, Long> {
    Optional<Ingrediente> findByNombreIgnoreCase(String nombre);
}