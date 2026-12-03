package com.sigcom.service;

import com.sigcom.model.Acudiente;
import java.util.List;
import java.util.Optional;

public interface AcudienteService {
    Acudiente guardar(Acudiente acudiente);
    List<Acudiente> listarTodos();
    Optional<Acudiente> buscarPorId(Long id);
    void eliminar(Long id);
}