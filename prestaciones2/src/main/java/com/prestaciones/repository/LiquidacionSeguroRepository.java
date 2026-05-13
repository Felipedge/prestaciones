package com.prestaciones.repository;

import com.prestaciones.model.LiquidacionSeguro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface LiquidacionSeguroRepository extends JpaRepository<LiquidacionSeguro, Long> {
    List<LiquidacionSeguro> findByDetalleCuentaIdCuenta(Long idCuenta);
}
