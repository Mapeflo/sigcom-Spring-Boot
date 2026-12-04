package com.sigcom.repository;

import com.sigcom.enums.TipoComida;
import com.sigcom.model.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MenuRepository extends JpaRepository<Menu, Long> {
    List<Menu> findByTipoComida(TipoComida tipoComida);
    List<Menu> findByEsEspecialAlergia(boolean esEspecialAlergia);
}