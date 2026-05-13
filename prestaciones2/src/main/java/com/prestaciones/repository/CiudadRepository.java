package com.prestaciones.repository;

import com.prestaciones.model.Ciudad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface CiudadRepository extends JpaRepository<Ciudad, Long> {
    List<Ciudad> findByRegionIdRegion(Long idRegion);
}
