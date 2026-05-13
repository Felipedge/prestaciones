package com.prestaciones.service;

import com.prestaciones.model.PolizaSeguro;
import com.prestaciones.repository.PolizaSeguroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PolizaSeguroService {

    private final PolizaSeguroRepository polizaRepository;

    public PolizaSeguroService(PolizaSeguroRepository polizaRepository) {
        this.polizaRepository = polizaRepository;
    }

    public List<PolizaSeguro> listarPorPaciente(Long idPaciente) {
        return polizaRepository.findByPacienteIdPaciente(idPaciente);
    }

    public List<PolizaSeguro> listarVigentesPorPaciente(Long idPaciente) {
        return polizaRepository.findByPacienteIdPacienteAndEstado(idPaciente, "VIGENTE");
    }

    public PolizaSeguro buscarPorId(Long id) {
        return polizaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada: " + id));
    }

    @Transactional
    public PolizaSeguro guardar(PolizaSeguro poliza) {
        return polizaRepository.save(poliza);
    }
}
