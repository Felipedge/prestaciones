package com.prestaciones.service;

import com.prestaciones.model.Prestacion;
import com.prestaciones.repository.PrestacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PrestacionService {

    private final PrestacionRepository prestacionRepository;

    public PrestacionService(PrestacionRepository prestacionRepository) {
        this.prestacionRepository = prestacionRepository;
    }

    public List<Prestacion> listarTodas() {
        return prestacionRepository.findAll();
    }

    public Prestacion buscarPorId(Long id) {
        return prestacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prestación no encontrada: " + id));
    }

    public List<Prestacion> listarPorEspecialidad(String especialidad) {
        return prestacionRepository.findByEspecialidad(especialidad);
    }

    @Transactional
    public Prestacion guardar(Prestacion prestacion) {
        return prestacionRepository.save(prestacion);
    }
}
