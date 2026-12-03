package com.sigcom.service;

import com.sigcom.model.PersonaAutorizada;
import java.util.List;
import java.util.Optional;

public interface PersonaAutorizadaService {
    PersonaAutorizada guardar(PersonaAutorizada persona);
    List<PersonaAutorizada> listarTodos();
    Optional<PersonaAutorizada> buscarPorId(Long id);
    void eliminar(Long id);
}