package com.sigcom.service.impl;

import com.sigcom.model.PersonaAutorizada;
import com.sigcom.repository.PersonaAutorizadaRepository;
import com.sigcom.service.PersonaAutorizadaService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PersonaAutorizadaServiceImpl implements PersonaAutorizadaService {

    private final PersonaAutorizadaRepository personaAutorizadaRepository;

    public PersonaAutorizadaServiceImpl(PersonaAutorizadaRepository personaAutorizadaRepository) {
        this.personaAutorizadaRepository = personaAutorizadaRepository;
    }

    @Override
    public PersonaAutorizada guardar(PersonaAutorizada persona) {
        return personaAutorizadaRepository.save(persona);
    }

    @Override
    public List<PersonaAutorizada> listarTodos() {
        return personaAutorizadaRepository.findAll();
    }

    @Override
    public Optional<PersonaAutorizada> buscarPorId(Long id) {
        return personaAutorizadaRepository.findById(id);
    }

    @Override
    public void eliminar(Long id) {
        personaAutorizadaRepository.deleteById(id);
    }
}