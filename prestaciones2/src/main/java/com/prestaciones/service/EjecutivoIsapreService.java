package com.prestaciones.service;

import com.prestaciones.model.EjecutivoIsapre;
import com.prestaciones.repository.EjecutivoIsapreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EjecutivoIsapreService {

    private final EjecutivoIsapreRepository ejecutivoIsapreRepository;

    public EjecutivoIsapreService(EjecutivoIsapreRepository ejecutivoIsapreRepository) {
        this.ejecutivoIsapreRepository = ejecutivoIsapreRepository;
    }

    public List<EjecutivoIsapre> listarActivosPorIsapre(Long idIsapre) {
        return ejecutivoIsapreRepository.findByIsapreIdIsapreAndEstado(idIsapre, "ACTIVO");
    }

    public EjecutivoIsapre buscarPorId(Long id) {
        return ejecutivoIsapreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("EjecutivoIsapre no encontrado: " + id));
    }

    @Transactional
    public EjecutivoIsapre guardar(EjecutivoIsapre ejecutivoIsapre) {
        return ejecutivoIsapreRepository.save(ejecutivoIsapre);
    }
}
