package com.prestaciones.repository;

import com.prestaciones.model.AfiliacionIsapre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public interface AfiliacionIsapreRepository extends JpaRepository<AfiliacionIsapre, Long> {
    List<AfiliacionIsapre> findByPacienteIdPaciente(Long idPaciente);
    Optional<AfiliacionIsapre> findByNumeroContrato(String numeroContrato);
}
