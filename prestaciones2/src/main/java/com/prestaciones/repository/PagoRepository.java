package com.prestaciones.repository;

import com.prestaciones.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {
    List<Pago> findByDetalleCuentaIdCuenta(Long idCuenta);
}
