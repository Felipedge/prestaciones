package com.prestaciones.service;

import com.prestaciones.model.Ejecutivo;
import com.prestaciones.repository.EjecutivoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EjecutivoService {

    private final EjecutivoRepository ejecutivoRepository;

    public EjecutivoService(EjecutivoRepository ejecutivoRepository) {
        this.ejecutivoRepository = ejecutivoRepository;
    }

    public List<Ejecutivo> listarTodos() {
        return ejecutivoRepository.findAll();
    }

    public List<Ejecutivo> listarPorTipo(String tipo) {
        return ejecutivoRepository.findByTipoEjecutivo(tipo);
    }

    public Ejecutivo buscarPorId(Long id) {
        return ejecutivoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ejecutivo no encontrado: " + id));
    }

    @Transactional
    public Ejecutivo guardar(Ejecutivo ejecutivo) {
        return ejecutivoRepository.save(ejecutivo);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        ejecutivoRepository.deleteById(id);
    }
}
