package com.sigcom.repository;

import com.sigcom.model.FichaSalud;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FichaSaludRepository extends JpaRepository<FichaSalud, Long> {
    Optional<FichaSalud> findByNinoId(Long ninoId);
}