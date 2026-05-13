package com.prestaciones.repository;

import com.prestaciones.model.PolizaSeguro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface PolizaSeguroRepository extends JpaRepository<PolizaSeguro, Long> {
    List<PolizaSeguro> findByPacienteIdPaciente(Long idPaciente);
    List<PolizaSeguro> findByPacienteIdPacienteAndEstado(Long idPaciente, String estado);
}
