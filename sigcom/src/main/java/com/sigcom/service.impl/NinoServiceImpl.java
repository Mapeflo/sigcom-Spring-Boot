package com.sigcom.service.impl;

import com.sigcom.exception.RecursoNoEncontradoException;
import com.sigcom.model.Nino;
import com.sigcom.repository.NinoRepository;
import com.sigcom.service.NinoService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class NinoServiceImpl implements NinoService {

    private final NinoRepository ninoRepository;

    public NinoServiceImpl(NinoRepository ninoRepository) {
        this.ninoRepository = ninoRepository;
    }

    @Override
    public Nino guardar(Nino nino) {
        return ninoRepository.save(nino);
    }

    @Override
    public List<Nino> listarTodos() {
        return ninoRepository.findAll();
    }

    @Override
    public Optional<Nino> buscarPorId(Long id) {
        return ninoRepository.findById(id);
    }

    @Override
    public Nino actualizar(Long id, Nino nino) {
        return ninoRepository.findById(id)
                .map(ninoExistente -> {
                    ninoExistente.setNombreCompleto(nino.getNombreCompleto());
                    ninoExistente.setDocumentoIdentidad(nino.getDocumentoIdentidad());
                    ninoExistente.setFechaNacimiento(nino.getFechaNacimiento());
                    ninoExistente.setDireccion(nino.getDireccion());
                    ninoExistente.setTelefonoContacto(nino.getTelefonoContacto());
                    ninoExistente.setInformacionMedica(nino.getInformacionMedica());
                    ninoExistente.setObservaciones(nino.getObservaciones());
                    return ninoRepository.save(ninoExistente);
                })
                .orElseThrow(() -> new RecursoNoEncontradoException("Niño", id));
    }

    @Override
    public void eliminar(Long id) {
        if (!ninoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Niño", id);
        }
        ninoRepository.deleteById(id);
    }
}