package com.prestaciones.service;

import com.prestaciones.model.Clinica;
import com.prestaciones.repository.ClinicaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClinicaService {

    private final ClinicaRepository clinicaRepository;

    public ClinicaService(ClinicaRepository clinicaRepository) {
        this.clinicaRepository = clinicaRepository;
    }

    public List<Clinica> listarTodas() {
        return clinicaRepository.findAll();
    }

    public Clinica buscarPorId(Long id) {
        return clinicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Clínica no encontrada: " + id));
    }

    @Transactional
    public Clinica guardar(Clinica clinica) {
        return clinicaRepository.save(clinica);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        clinicaRepository.deleteById(id);
    }
}
