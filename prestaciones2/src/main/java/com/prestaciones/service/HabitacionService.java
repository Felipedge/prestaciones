package com.prestaciones.service;

import com.prestaciones.model.Habitacion;
import com.prestaciones.repository.HabitacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class HabitacionService {

    private final HabitacionRepository habitacionRepository;

    public HabitacionService(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    public List<Habitacion> listarTodas() {
        return habitacionRepository.findAll();
    }

    public Habitacion buscarPorId(Long id) {
        return habitacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habitación no encontrada: " + id));
    }

    public List<Habitacion> listarDisponiblesPorClinica(Long idClinica) {
        return habitacionRepository.findByClinicaIdClinicaAndEstado(idClinica, "DISPONIBLE");
    }

    @Transactional
    public Habitacion guardar(Habitacion habitacion) {
        return habitacionRepository.save(habitacion);
    }

    @Transactional
    public Habitacion cambiarEstado(Long id, String estado) {
        Habitacion habitacion = buscarPorId(id);
        habitacion.setEstado(estado);
        return habitacionRepository.save(habitacion);
    }
}
