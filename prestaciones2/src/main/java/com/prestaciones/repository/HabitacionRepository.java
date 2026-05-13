package com.prestaciones.repository;

import com.prestaciones.model.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface HabitacionRepository extends JpaRepository<Habitacion, Long> {
    List<Habitacion> findByClinicaIdClinicaAndEstado(Long idClinica, String estado);
}
