package com.prestaciones.repository;

import com.prestaciones.model.Hospitalizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface HospitalizacionRepository extends JpaRepository<Hospitalizacion, Long> {
    List<Hospitalizacion> findByPacienteIdPaciente(Long idPaciente);
    List<Hospitalizacion> findByEstado(String estado);

    @Query("SELECT h FROM Hospitalizacion h WHERE h.paciente.idPaciente = :idPaciente AND h.estado = 'EN_CURSO'")
    List<Hospitalizacion> findActivasByPaciente(@Param("idPaciente") Long idPaciente);
}
