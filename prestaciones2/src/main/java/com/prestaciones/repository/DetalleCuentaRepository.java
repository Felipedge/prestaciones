package com.prestaciones.repository;

import com.prestaciones.model.DetalleCuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleCuentaRepository extends JpaRepository<DetalleCuenta, Long> {
    Optional<DetalleCuenta> findByHospitalizacionIdHospitalizacion(Long idHospitalizacion);
    List<DetalleCuenta> findByEstado(String estado);
}
