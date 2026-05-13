package com.prestaciones.repository;

import com.prestaciones.model.Clinica;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public interface ClinicaRepository extends JpaRepository<Clinica, Long> {
    Optional<Clinica> findByRutClinica(String rutClinica);
}
