package com.prestaciones.repository;

import com.prestaciones.model.Comuna;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface ComunaRepository extends JpaRepository<Comuna, Long> {
    List<Comuna> findByCiudadIdCiudad(Long idCiudad);
}
