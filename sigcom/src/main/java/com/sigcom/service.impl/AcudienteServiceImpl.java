package com.sigcom.service.impl;

import com.sigcom.model.Acudiente;
import com.sigcom.repository.AcudienteRepository;
import com.sigcom.service.AcudienteService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AcudienteServiceImpl implements AcudienteService {

    private final AcudienteRepository acudienteRepository;

    public AcudienteServiceImpl(AcudienteRepository acudienteRepository) {
        this.acudienteRepository = acudienteRepository;
    }

    @Override
    public Acudiente guardar(Acudiente acudiente) {
        return acudienteRepository.save(acudiente);
    }

    @Override
    public List<Acudiente> listarTodos() {
        return acudienteRepository.findAll();
    }

    @Override
    public Optional<Acudiente> buscarPorId(Long id) {
        return acudienteRepository.findById(id);
    }

    @Override
    public void eliminar(Long id) {
        acudienteRepository.deleteById(id);
    }
}