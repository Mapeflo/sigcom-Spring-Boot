package com.sigcom.repository;

import com.sigcom.model.PersonaAutorizada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonaAutorizadaRepository extends JpaRepository<PersonaAutorizada, Long> {
}