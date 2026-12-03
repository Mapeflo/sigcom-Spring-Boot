package com.sigcom.service;

import com.sigcom.model.Nino;
import com.sigcom.repository.NinoRepository;
import com.sigcom.service.impl.NinoServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NinoServiceImplTest {

    @Mock
    private NinoRepository ninoRepository;

    @InjectMocks
    private NinoServiceImpl ninoService;

    @Test
    void guardar_debeRetornarNinoGuardado() {
        Nino nino = new Nino();
        nino.setNombreCompleto("Ana Pérez");
        nino.setDocumentoIdentidad("123456");

        when(ninoRepository.save(any(Nino.class))).thenReturn(nino);

        Nino resultado = ninoService.guardar(nino);

        assertNotNull(resultado);
        assertEquals("Ana Pérez", resultado.getNombreCompleto());
        verify(ninoRepository).save(nino);
    }

    @Test
    void buscarPorId_cuandoExiste_debeRetornarNino() {
        Nino nino = new Nino();
        nino.setId(1L);
        nino.setNombreCompleto("Ana Pérez");

        when(ninoRepository.findById(1L)).thenReturn(Optional.of(nino));

        Optional<Nino> resultado = ninoService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Ana Pérez", resultado.get().getNombreCompleto());
    }

    @Test
    void buscarPorId_cuandoNoExiste_debeRetornarVacio() {
        when(ninoRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Nino> resultado = ninoService.buscarPorId(99L);

        assertTrue(resultado.isEmpty());
    }
}