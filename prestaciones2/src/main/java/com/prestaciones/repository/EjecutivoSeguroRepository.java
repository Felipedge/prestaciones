package com.prestaciones.repository;

import com.prestaciones.model.EjecutivoSeguro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface EjecutivoSeguroRepository extends JpaRepository<EjecutivoSeguro, Long> {
    List<EjecutivoSeguro> findBySeguroIdSeguroAndEstado(Long idSeguro, String estado);
}
