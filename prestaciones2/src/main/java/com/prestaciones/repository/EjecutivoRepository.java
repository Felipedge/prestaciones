package com.prestaciones.repository;

import com.prestaciones.model.Ejecutivo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public interface EjecutivoRepository extends JpaRepository<Ejecutivo, Long> {
    Optional<Ejecutivo> findByRutEjecutivo(String rutEjecutivo);
    List<Ejecutivo> findByTipoEjecutivo(String tipoEjecutivo);
}
