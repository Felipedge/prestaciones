package com.prestaciones.service;

import com.prestaciones.model.*;
import com.prestaciones.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class HospitalizacionService {

    private final HospitalizacionRepository hospitalizacionRepository;
    private final DetalleCuentaRepository detalleCuentaRepository;
    private final DetallePrestacionHospRepository detallePrestacionRepository;

    public HospitalizacionService(HospitalizacionRepository hospitalizacionRepository,
                                  DetalleCuentaRepository detalleCuentaRepository,
                                  DetallePrestacionHospRepository detallePrestacionRepository) {
        this.hospitalizacionRepository   = hospitalizacionRepository;
        this.detalleCuentaRepository     = detalleCuentaRepository;
        this.detallePrestacionRepository = detallePrestacionRepository;
    }

    public List<Hospitalizacion> listarTodas() {
        return hospitalizacionRepository.findAll();
    }

    public Hospitalizacion buscarPorId(Long id) {
        return hospitalizacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hospitalización no encontrada: " + id));
    }

    public List<Hospitalizacion> listarPorPaciente(Long idPaciente) {
        return hospitalizacionRepository.findByPacienteIdPaciente(idPaciente);
    }

    public List<Hospitalizacion> listarPorEstado(String estado) {
        return hospitalizacionRepository.findByEstado(estado);
    }

    @Transactional
    public Hospitalizacion ingresar(Hospitalizacion hosp) {
        hosp.setEstado("EN_CURSO");
        hosp.setFechaIngreso(LocalDate.now());
        return hospitalizacionRepository.save(hosp);
    }

    /**
     * Da de alta al paciente, calcula días cama y genera el DetalleCuenta.
     * total_bruto = subtotal_prestaciones + (dias_cama * valor_dia) + valor_habitacion_dia
     */
    @Transactional
    public Hospitalizacion darAlta(Long id, LocalDate fechaAlta) {
        Hospitalizacion hosp = buscarPorId(id);

        if (!"EN_CURSO".equals(hosp.getEstado())) {
            throw new RuntimeException("La hospitalización no está en curso");
        }

        hosp.setFechaAlta(fechaAlta);
        hosp.setEstado("FINALIZADA");

        long dias = fechaAlta.toEpochDay() - hosp.getFechaIngreso().toEpochDay();
        hosp.setDiasCama((int) Math.max(1, dias));
        hospitalizacionRepository.save(hosp);

        generarDetalleCuenta(hosp);
        return hosp;
    }

    private void generarDetalleCuenta(Hospitalizacion hosp) {
        List<DetallePrestacionHosp> detalles =
                detallePrestacionRepository.findByHospitalizacionIdHospitalizacion(hosp.getIdHospitalizacion());

        BigDecimal subtotalPrestaciones = detalles.stream()
                .map(DetallePrestacionHosp::getValorTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal valorDia      = hosp.getHabitacion().getTipoHabitacion().getValorDia();
        BigDecimal diasCama      = BigDecimal.valueOf(hosp.getDiasCama());
        BigDecimal subtotalCama  = valorDia.multiply(diasCama);
        BigDecimal subtotalHab   = valorDia;
        BigDecimal totalBruto    = subtotalPrestaciones.add(subtotalCama).add(subtotalHab);

        DetalleCuenta cuenta = new DetalleCuenta();
        cuenta.setHospitalizacion(hosp);
        cuenta.setSubtotalPrestaciones(subtotalPrestaciones);
        cuenta.setSubtotalDiasCama(subtotalCama);
        cuenta.setSubtotalHabitacion(subtotalHab);
        cuenta.setTotalBruto(totalBruto);
        cuenta.setCoberturaIsapre(BigDecimal.ZERO);
        cuenta.setCoberturaSeguro(BigDecimal.ZERO);
        cuenta.setTotalPaciente(totalBruto);
        cuenta.setFechaEmision(LocalDate.now());
        cuenta.setEstado("PENDIENTE");

        detalleCuentaRepository.save(cuenta);
    }
}
