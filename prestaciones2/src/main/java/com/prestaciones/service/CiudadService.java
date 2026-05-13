package com.prestaciones.service;

import com.prestaciones.model.Ciudad;
import com.prestaciones.repository.CiudadRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CiudadService {

    private final CiudadRepository ciudadRepository;

    public CiudadService(CiudadRepository ciudadRepository) {
        this.ciudadRepository = ciudadRepository;
    }

    public List<Ciudad> listarTodas() {
        return ciudadRepository.findAll();
    }

    public List<Ciudad> listarPorRegion(Long idRegion) {
        return ciudadRepository.findByRegionIdRegion(idRegion);
    }

    public Ciudad buscarPorId(Long id) {
        return ciudadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ciudad no encontrada: " + id));
    }

    @Transactional
    public Ciudad guardar(Ciudad ciudad) {
        return ciudadRepository.save(ciudad);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        ciudadRepository.deleteById(id);
    }
}
