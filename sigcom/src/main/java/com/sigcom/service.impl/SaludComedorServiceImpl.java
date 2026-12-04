package com.sigcom.service.impl;

import com.sigcom.Calculadores.CalculadorCosto;
import com.sigcom.Validadores.ValidadorAlergia;
import com.sigcom.dto.*;
import com.sigcom.model.*;
import com.sigcom.repository.*;
import com.sigcom.service.SaludComedorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SaludComedorServiceImpl implements SaludComedorService {

    private final IngredienteRepository ingredienteRepository;
    private final FichaSaludRepository fichaSaludRepository;
    private final MenuRepository menuRepository;
    private final ConsumoDiarioRepository consumoDiarioRepository;
    private final NinoRepository ninoRepository;

    private final ValidadorAlergia validadorAlergia = new ValidadorAlergia();
    private final CalculadorCosto calculadorCosto = new CalculadorCosto();

    @Override
    @Transactional
    public IngredienteResponse crearIngrediente(IngredienteRequest request) {
        Ingrediente ingrediente = new Ingrediente();
        ingrediente.setNombre(request.getNombre());
        ingrediente.setAlergenoComun(request.isAlergenoComun());
        return mapToIngredienteResponse(ingredienteRepository.save(ingrediente));
    }

    @Override
    public IngredienteResponse obtenerIngredientePorId(Long id) {
        Ingrediente ingrediente = ingredienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingrediente no encontrado con ID: " + id));
        return mapToIngredienteResponse(ingrediente);
    }

    @Override
    public List<IngredienteResponse> listarIngredientes() {
        return ingredienteRepository.findAll().stream()
                .map(this::mapToIngredienteResponse)
                .toList();
    }

    @Override
    @Transactional
    public IngredienteResponse actualizarIngrediente(Long id, IngredienteRequest request) {
        Ingrediente ingrediente = ingredienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingrediente no encontrado con ID: " + id));
        ingrediente.setNombre(request.getNombre());
        ingrediente.setAlergenoComun(request.isAlergenoComun());
        return mapToIngredienteResponse(ingredienteRepository.save(ingrediente));
    }

    @Override
    @Transactional
    public void eliminarIngrediente(Long id) {
        if (!ingredienteRepository.existsById(id)) {
            throw new RuntimeException("Ingrediente no encontrado con ID: " + id);
        }
        ingredienteRepository.deleteById(id);
    }

    @Override
    @Transactional
    public MenuResponse crearMenu(MenuRequest request) {
        Menu menu = new Menu();
        menu.setNombre(request.getNombre());
        menu.setDescripcion(request.getDescripcion());
        menu.setTipoComida(request.getTipoComida());
        menu.setEsEspecialAlergia(request.isEsEspecialAlergia());
        menu.setPrecio(request.getPrecio());

        if (request.getIngredientesIds() != null && !request.getIngredientesIds().isEmpty()) {
            menu.setIngredientes(ingredienteRepository.findAllById(request.getIngredientesIds()));
        }

        return mapToMenuResponse(menuRepository.save(menu));
    }

    @Override
    public MenuResponse obtenerMenuPorId(Long id) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menú no encontrado con ID: " + id));
        return mapToMenuResponse(menu);
    }

    @Override
    public List<MenuResponse> listarMenus() {
        return menuRepository.findAll().stream()
                .map(this::mapToMenuResponse)
                .toList();
    }

    @Override
    @Transactional
    public MenuResponse actualizarMenu(Long id, MenuRequest request) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menú no encontrado con ID: " + id));

        menu.setNombre(request.getNombre());
        menu.setDescripcion(request.getDescripcion());
        menu.setTipoComida(request.getTipoComida());
        menu.setEsEspecialAlergia(request.isEsEspecialAlergia());
        menu.setPrecio(request.getPrecio());

        if (request.getIngredientesIds() != null) {
            menu.setIngredientes(ingredienteRepository.findAllById(request.getIngredientesIds()));
        }

        return mapToMenuResponse(menuRepository.save(menu));
    }

    @Override
    @Transactional
    public void eliminarMenu(Long id) {
        if (!menuRepository.existsById(id)) {
            throw new RuntimeException("Menú no encontrado con ID: " + id);
        }
        menuRepository.deleteById(id);
    }

    @Override
    public List<MenuResponse> consultarMenusSegurosParaNino(Long ninoId) {
        FichaSalud ficha = fichaSaludRepository.findByNinoId(ninoId)
                .orElseThrow(() -> new RuntimeException("Ficha de salud no encontrada para el niño ID: " + ninoId));

        return menuRepository.findAll().stream()
                .filter(menu -> validadorAlergia.obtenerAlergenosPresentes(ficha, menu).isEmpty())
                .map(this::mapToMenuResponse)
                .toList();
    }

    @Override
    @Transactional
    public FichaSaludResponse guardarOActualizarFichaSalud(FichaSaludRequest request) {
        Nino nino = ninoRepository.findById(request.getNinoId())
                .orElseThrow(() -> new RuntimeException("Niño no encontrado con ID: " + request.getNinoId()));

        FichaSalud ficha = fichaSaludRepository.findByNinoId(nino.getId())
                .orElse(new FichaSalud());

        ficha.setNino(nino);
        if (request.getIngredientesProhibidosIds() != null) {
            List<Ingrediente> prohibidos = ingredienteRepository.findAllById(request.getIngredientesProhibidosIds());
            ficha.setIngredientesProhibidos(prohibidos);
        }

        return mapToFichaResponse(fichaSaludRepository.save(ficha));
    }

    @Override
    public FichaSaludResponse obtenerFichaPorNino(Long ninoId) {
        FichaSalud ficha = fichaSaludRepository.findByNinoId(ninoId)
                .orElseThrow(() -> new RuntimeException("Ficha de salud no encontrada para el niño ID: " + ninoId));
        return mapToFichaResponse(ficha);
    }

    @Override
    public List<FichaSaludResponse> listarNinosPorRequerimientoEspecial(boolean requiereEspecial) {
        return fichaSaludRepository.findAll().stream()
                .filter(ficha -> validadorAlergia.requiereMenuEspecial(ficha) == requiereEspecial)
                .map(this::mapToFichaResponse)
                .toList();
    }

    @Override
    @Transactional
    public void eliminarFichaSalud(Long id) {
        if (!fichaSaludRepository.existsById(id)) {
            throw new RuntimeException("Ficha de salud no encontrada con ID: " + id);
        }
        fichaSaludRepository.deleteById(id);
    }

    @Override
    @Transactional
    public ConsumoDiarioResponse registrarConsumo(ConsumoDiarioRequest request) {
        FichaSalud ficha = fichaSaludRepository.findById(request.getFichaSaludId())
                .orElseThrow(() -> new RuntimeException("Ficha de salud no encontrada"));
        Menu menu = menuRepository.findById(request.getMenuId())
                .orElseThrow(() -> new RuntimeException("Menú no encontrado"));

        ConsumoDiario consumo = new ConsumoDiario();
        consumo.setFichaSalud(ficha);
        consumo.setMenu(menu);
        consumo.setFechaConsumo(request.getFechaConsumo() != null ? request.getFechaConsumo() : LocalDate.now());
        consumo.setFrecuencia(request.getFrecuencia());

        validadorAlergia.validarConsumo(consumo);

        ConsumoDiario guardado = consumoDiarioRepository.save(consumo);
        return mapToConsumoResponse(guardado);
    }

    @Override
    public List<ConsumoDiarioResponse> listarConsumosPorNino(Long ninoId) {
        return consumoDiarioRepository.findAll().stream()
                .filter(c -> c.getFichaSalud().getNino().getId().equals(ninoId))
                .map(this::mapToConsumoResponse)
                .toList();
    }

    @Override
    public FacturacionMensualResponse calcularFacturacionMensual(Long ninoId, int mes, int anio, BigDecimal costoFijoMensual) {
        Nino nino = ninoRepository.findById(ninoId)
                .orElseThrow(() -> new RuntimeException("Niño no encontrado"));

        YearMonth yearMonth = YearMonth.of(anio, mes);
        LocalDate inicio = yearMonth.atDay(1);
        LocalDate fin = yearMonth.atEndOfMonth();

        List<ConsumoDiario> consumosMes = consumoDiarioRepository
                .findByFichaSaludNinoIdAndFechaConsumoBetween(ninoId, inicio, fin);

        FacturacionMensualResponse factura = new FacturacionMensualResponse();
        factura.setNinoId(nino.getId());
        factura.setNombreNino(nino.getNombreCompleto());
        factura.setMes(mes);
        factura.setAnio(anio);
        factura.setCostoFijoMensual(costoFijoMensual);
        factura.setCantidadMenusOrdinarios(calculadorCosto.contarMenusPorTipo(consumosMes, false));
        factura.setCostoMenusOrdinarios(calculadorCosto.calcularCostoMenusOrdinarios(consumosMes));
        factura.setCantidadMenusEspeciales(calculadorCosto.contarMenusPorTipo(consumosMes, true));
        factura.setCostoMenusEspeciales(calculadorCosto.calcularCostoMenusEspeciales(consumosMes));
        factura.setTotalComidas(calculadorCosto.calcularCostoComidas(consumosMes));
        factura.setTotalPagar(calculadorCosto.calcularCostoMensualTotal(costoFijoMensual, consumosMes));

        return factura;
    }

    private IngredienteResponse mapToIngredienteResponse(Ingrediente i) {
        IngredienteResponse res = new IngredienteResponse();
        res.setId(i.getId());
        res.setNombre(i.getNombre());
        res.setAlergenoComun(i.isAlergenoComun());
        return res;
    }

    private FichaSaludResponse mapToFichaResponse(FichaSalud f) {
        FichaSaludResponse res = new FichaSaludResponse();
        res.setId(f.getId());
        res.setNinoId(f.getNino().getId());
        res.setNombreNino(f.getNino().getNombreCompleto());
        res.setRequiereMenuEspecial(validadorAlergia.requiereMenuEspecial(f));
        res.setIngredientesProhibidos(f.getIngredientesProhibidos().stream()
                .map(this::mapToIngredienteResponse)
                .toList());
        return res;
    }

    private MenuResponse mapToMenuResponse(Menu m) {
        MenuResponse res = new MenuResponse();
        res.setId(m.getId());
        res.setNombre(m.getNombre());
        res.setDescripcion(m.getDescripcion());
        res.setTipoComida(m.getTipoComida());
        res.setEsEspecialAlergia(m.isEsEspecialAlergia());
        res.setPrecio(m.getPrecio());
        res.setIngredientes(m.getIngredientes().stream()
                .map(this::mapToIngredienteResponse)
                .toList());
        return res;
    }

    private ConsumoDiarioResponse mapToConsumoResponse(ConsumoDiario c) {
        ConsumoDiarioResponse res = new ConsumoDiarioResponse();
        res.setId(c.getId());
        res.setNinoId(c.getFichaSalud().getNino().getId());
        res.setNombreNino(c.getFichaSalud().getNino().getNombreCompleto());
        res.setNombreMenu(c.getMenu().getNombre());
        res.setFechaConsumo(c.getFechaConsumo());
        res.setFrecuencia(c.getFrecuencia());
        res.setNivelRiesgo(c.getNivelRiesgo());
        res.setAutorizado(c.isAutorizado());
        res.setAlergenosDetectados(
                validadorAlergia.obtenerAlergenosPresentes(c.getFichaSalud(), c.getMenu())
                        .stream()
                        .map(Ingrediente::getNombre)
                        .toList()
        );
        return res;
    }
}