package com.prestaciones.repository;

import com.prestaciones.model.EjecutivoIsapre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface EjecutivoIsapreRepository extends JpaRepository<EjecutivoIsapre, Long> {
    List<EjecutivoIsapre> findByIsapreIdIsapreAndEstado(Long idIsapre, String estado);
}
