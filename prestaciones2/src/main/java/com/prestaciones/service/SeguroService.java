package com.prestaciones.service;

import com.prestaciones.model.Seguro;
import com.prestaciones.repository.SeguroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SeguroService {

    private final SeguroRepository seguroRepository;

    public SeguroService(SeguroRepository seguroRepository) {
        this.seguroRepository = seguroRepository;
    }

    public List<Seguro> listarTodos() {
        return seguroRepository.findAll();
    }

    public Seguro buscarPorId(Long id) {
        return seguroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seguro no encontrado: " + id));
    }

    @Transactional
    public Seguro guardar(Seguro seguro) {
        return seguroRepository.save(seguro);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        seguroRepository.deleteById(id);
    }
}
