package com.prestaciones.service;

import com.prestaciones.model.AfiliacionIsapre;
import com.prestaciones.repository.AfiliacionIsapreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AfiliacionIsapreService {

    private final AfiliacionIsapreRepository afiliacionRepository;

    public AfiliacionIsapreService(AfiliacionIsapreRepository afiliacionRepository) {
        this.afiliacionRepository = afiliacionRepository;
    }

    public List<AfiliacionIsapre> listarPorPaciente(Long idPaciente) {
        return afiliacionRepository.findByPacienteIdPaciente(idPaciente);
    }

    public AfiliacionIsapre buscarPorId(Long id) {
        return afiliacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Afiliación no encontrada: " + id));
    }

    @Transactional
    public AfiliacionIsapre guardar(AfiliacionIsapre afiliacion) {
        return afiliacionRepository.save(afiliacion);
    }
}
