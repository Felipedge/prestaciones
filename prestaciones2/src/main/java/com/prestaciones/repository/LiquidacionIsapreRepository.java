package com.prestaciones.repository;

import com.prestaciones.model.LiquidacionIsapre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface LiquidacionIsapreRepository extends JpaRepository<LiquidacionIsapre, Long> {
    List<LiquidacionIsapre> findByDetalleCuentaIdCuenta(Long idCuenta);
}
