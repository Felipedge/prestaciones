package com.prestaciones.service;

import com.prestaciones.model.Comuna;
import com.prestaciones.repository.ComunaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ComunaService {

    private final ComunaRepository comunaRepository;

    public ComunaService(ComunaRepository comunaRepository) {
        this.comunaRepository = comunaRepository;
    }

    public List<Comuna> listarTodas() {
        return comunaRepository.findAll();
    }

    public List<Comuna> listarPorCiudad(Long idCiudad) {
        return comunaRepository.findByCiudadIdCiudad(idCiudad);
    }

    public Comuna buscarPorId(Long id) {
        return comunaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comuna no encontrada: " + id));
    }

    @Transactional
    public Comuna guardar(Comuna comuna) {
        return comunaRepository.save(comuna);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        comunaRepository.deleteById(id);
    }
}
