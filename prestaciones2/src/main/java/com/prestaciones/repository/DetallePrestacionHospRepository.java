package com.prestaciones.repository;

import com.prestaciones.model.DetallePrestacionHosp;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface DetallePrestacionHospRepository extends JpaRepository<DetallePrestacionHosp, Long> {
    List<DetallePrestacionHosp> findByHospitalizacionIdHospitalizacion(Long idHospitalizacion);
}
