package com.sigcom.repository;

import com.sigcom.model.ConsumoDiario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface ConsumoDiarioRepository extends JpaRepository<ConsumoDiario, Long> {
    List<ConsumoDiario> findByFichaSaludNinoIdAndFechaConsumoBetween(Long ninoId, LocalDate inicio, LocalDate fin);
}