package com.prestaciones.service;

import com.prestaciones.model.DetalleCuenta;
import com.prestaciones.repository.DetalleCuentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DetalleCuentaService {

    private final DetalleCuentaRepository detalleCuentaRepository;

    public DetalleCuentaService(DetalleCuentaRepository detalleCuentaRepository) {
        this.detalleCuentaRepository = detalleCuentaRepository;
    }

    public DetalleCuenta buscarPorId(Long id) {
        return detalleCuentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada: " + id));
    }

    public DetalleCuenta buscarPorHospitalizacion(Long idHospitalizacion) {
        return detalleCuentaRepository.findByHospitalizacionIdHospitalizacion(idHospitalizacion)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada para hospitalización: " + idHospitalizacion));
    }

    public List<DetalleCuenta> listarPendientes() {
        return detalleCuentaRepository.findByEstado("PENDIENTE");
    }

    public List<DetalleCuenta> listarPorEstado(String estado) {
        return detalleCuentaRepository.findByEstado(estado);
    }

    @Transactional
    public DetalleCuenta aplicarCoberturaIsapre(Long idCuenta, BigDecimal montoCubierto) {
        DetalleCuenta cuenta = buscarPorId(idCuenta);
        cuenta.setCoberturaIsapre(montoCubierto);
        recalcularTotalPaciente(cuenta);
        return detalleCuentaRepository.save(cuenta);
    }

    @Transactional
    public DetalleCuenta aplicarCoberturaSeguro(Long idCuenta, BigDecimal montoCubierto) {
        DetalleCuenta cuenta = buscarPorId(idCuenta);
        cuenta.setCoberturaSeguro(montoCubierto);
        recalcularTotalPaciente(cuenta);
        return detalleCuentaRepository.save(cuenta);
    }

    private void recalcularTotalPaciente(DetalleCuenta cuenta) {
        BigDecimal total = cuenta.getTotalBruto()
                .subtract(cuenta.getCoberturaIsapre())
                .subtract(cuenta.getCoberturaSeguro());
        cuenta.setTotalPaciente(total.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : total);
    }
}
