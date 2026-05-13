package com.prestaciones.repository;

import com.prestaciones.model.Prestacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public interface PrestacionRepository extends JpaRepository<Prestacion, Long> {
    Optional<Prestacion> findByCodigoFonasa(String codigoFonasa);
    List<Prestacion> findByEspecialidad(String especialidad);
}
