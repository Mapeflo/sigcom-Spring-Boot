package com.sigcom.service;

import com.sigcom.model.Nino;
import java.util.List;
import java.util.Optional;

public interface NinoService {
    Nino guardar(Nino nino);
    List<Nino> listarTodos();
    Optional<Nino> buscarPorId(Long id);
    Nino actualizar(Long id, Nino nino);
    void eliminar(Long id);
}