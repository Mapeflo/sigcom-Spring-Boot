
package com.sigcom.service;

import com.sigcom.dto.*;
import com.sigcom.enums.NivelRiesgo;
import com.sigcom.enums.TipoComida;
import com.sigcom.model.*;
import com.sigcom.repository.*;
import com.sigcom.service.impl.SaludComedorServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SaludComedorServiceImplTest {

    @Mock
    private IngredienteRepository ingredienteRepository;
    @Mock
    private FichaSaludRepository fichaSaludRepository;
    @Mock
    private MenuRepository menuRepository;
    @Mock
    private ConsumoDiarioRepository consumoDiarioRepository;
    @Mock
    private NinoRepository ninoRepository;

    @InjectMocks
    private SaludComedorServiceImpl saludComedorService;

    @Test
    void crearIngrediente_DebeGuardarYRetornarResponse() {
        IngredienteRequest request = new IngredienteRequest();
        request.setNombre("Huevo");
        request.setAlergenoComun(true);

        Ingrediente guardado = new Ingrediente();
        guardado.setId(1L);
        guardado.setNombre("Huevo");
        guardado.setAlergenoComun(true);

        when(ingredienteRepository.save(any(Ingrediente.class))).thenReturn(guardado);

        IngredienteResponse response = saludComedorService.crearIngrediente(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Huevo", response.getNombre());
        assertTrue(response.isAlergenoComun());
        verify(ingredienteRepository, times(1)).save(any(Ingrediente.class));
    }

    @Test
    void consultarMenusSegurosParaNino_DebeFiltrarMenusConAlergenos() {
        Ingrediente mani = new Ingrediente();
        mani.setId(1L);
        mani.setNombre("Maní");

        Ingrediente arroz = new Ingrediente();
        arroz.setId(2L);
        arroz.setNombre("Arroz");

        Nino nino = new Nino();
        nino.setId(10L);
        nino.setNombreCompleto("Sofía López");

        FichaSalud ficha = new FichaSalud();
        ficha.setId(1L);
        ficha.setNino(nino);
        ficha.setIngredientesProhibidos(List.of(mani));

        Menu menuPeligroso = new Menu();
        menuPeligroso.setId(1L);
        menuPeligroso.setNombre("Postre de Maní");
        menuPeligroso.setTipoComida(TipoComida.MERIENDA);
        menuPeligroso.setPrecio(new BigDecimal("4000"));
        menuPeligroso.setIngredientes(List.of(mani));

        Menu menuSeguro = new Menu();
        menuSeguro.setId(2L);
        menuSeguro.setNombre("Arroz con verduras");
        menuSeguro.setTipoComida(TipoComida.ALMUERZO);
        menuSeguro.setPrecio(new BigDecimal("11000"));
        menuSeguro.setIngredientes(List.of(arroz));

        when(fichaSaludRepository.findByNinoId(10L)).thenReturn(Optional.of(ficha));
        when(menuRepository.findAll()).thenReturn(List.of(menuPeligroso, menuSeguro));

        List<MenuResponse> seguros = saludComedorService.consultarMenusSegurosParaNino(10L);

        assertEquals(1, seguros.size());
        assertEquals("Arroz con verduras", seguros.get(0).getNombre());
    }

    @Test
    void registrarConsumo_CuandoEsSeguro_DebeAutorizarYGuardar() {
        Nino nino = new Nino();
        nino.setId(1L);
        nino.setNombreCompleto("Carlos Ruiz");

        FichaSalud ficha = new FichaSalud();
        ficha.setId(1L);
        ficha.setNino(nino);
        ficha.setIngredientesProhibidos(List.of());

        Menu menu = new Menu();
        menu.setId(1L);
        menu.setNombre("Desayuno Saludable");
        menu.setIngredientes(List.of());

        ConsumoDiarioRequest request = new ConsumoDiarioRequest();
        request.setFichaSaludId(1L);
        request.setMenuId(1L);
        request.setFechaConsumo(LocalDate.of(2026, 12, 4));
        request.setFrecuencia(1);

        when(fichaSaludRepository.findById(1L)).thenReturn(Optional.of(ficha));
        when(menuRepository.findById(1L)).thenReturn(Optional.of(menu));
        when(consumoDiarioRepository.save(any(ConsumoDiario.class))).thenAnswer(inv -> {
            ConsumoDiario c = inv.getArgument(0);
            c.setId(50L);
            return c;
        });

        ConsumoDiarioResponse response = saludComedorService.registrarConsumo(request);

        assertEquals(50L, response.getId());
        assertEquals(NivelRiesgo.SANO, response.getNivelRiesgo());
        assertTrue(response.isAutorizado());
    }

    @Test
    void calcularFacturacionMensual_DebeCalcularTotalesCorrectamente() {
        Nino nino = new Nino();
        nino.setId(1L);
        nino.setNombreCompleto("Ana Torres");

        Menu menuOrdinario = new Menu();
        menuOrdinario.setEsEspecialAlergia(false);
        menuOrdinario.setPrecio(new BigDecimal("8000"));

        ConsumoDiario consumo = new ConsumoDiario();
        consumo.setMenu(menuOrdinario);
        consumo.setFrecuencia(3);
        consumo.setAutorizado(true);

        when(ninoRepository.findById(1L)).thenReturn(Optional.of(nino));
        when(consumoDiarioRepository.findByFichaSaludNinoIdAndFechaConsumoBetween(anyLong(), any(), any()))
                .thenReturn(List.of(consumo));

        FacturacionMensualResponse factura = saludComedorService.calcularFacturacionMensual(
                1L, 12, 2026, new BigDecimal("50000")
        );

        assertEquals(3, factura.getCantidadMenusOrdinarios());
        assertEquals(new BigDecimal("24000"), factura.getCostoMenusOrdinarios());
        assertEquals(new BigDecimal("74000"), factura.getTotalPagar());
    }
}