package com.prestaciones.service;

import com.prestaciones.model.Region;
import com.prestaciones.repository.RegionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RegionService {

    private final RegionRepository regionRepository;

    public RegionService(RegionRepository regionRepository) {
        this.regionRepository = regionRepository;
    }

    public List<Region> listarTodas() {
        return regionRepository.findAll();
    }

    public Region buscarPorId(Long id) {
        return regionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Región no encontrada: " + id));
    }

    @Transactional
    public Region guardar(Region region) {
        return regionRepository.save(region);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        regionRepository.deleteById(id);
    }
}
