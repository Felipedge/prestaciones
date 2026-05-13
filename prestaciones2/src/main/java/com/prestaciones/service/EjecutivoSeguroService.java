package com.prestaciones.service;

import com.prestaciones.model.EjecutivoSeguro;
import com.prestaciones.repository.EjecutivoSeguroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EjecutivoSeguroService {

    private final EjecutivoSeguroRepository ejecutivoSeguroRepository;

    public EjecutivoSeguroService(EjecutivoSeguroRepository ejecutivoSeguroRepository) {
        this.ejecutivoSeguroRepository = ejecutivoSeguroRepository;
    }

    public List<EjecutivoSeguro> listarActivosPorSeguro(Long idSeguro) {
        return ejecutivoSeguroRepository.findBySeguroIdSeguroAndEstado(idSeguro, "ACTIVO");
    }

    public EjecutivoSeguro buscarPorId(Long id) {
        return ejecutivoSeguroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("EjecutivoSeguro no encontrado: " + id));
    }

    @Transactional
    public EjecutivoSeguro guardar(EjecutivoSeguro ejecutivoSeguro) {
        return ejecutivoSeguroRepository.save(ejecutivoSeguro);
    }
}
