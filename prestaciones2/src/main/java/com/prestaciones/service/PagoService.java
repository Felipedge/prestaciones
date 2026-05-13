package com.prestaciones.service;

import com.prestaciones.model.Pago;
import com.prestaciones.model.DetalleCuenta;
import com.prestaciones.repository.PagoRepository;
import com.prestaciones.repository.DetalleCuentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PagoService {

    private final PagoRepository pagoRepository;
    private final DetalleCuentaRepository detalleCuentaRepository;

    public PagoService(PagoRepository pagoRepository,
                       DetalleCuentaRepository detalleCuentaRepository) {
        this.pagoRepository          = pagoRepository;
        this.detalleCuentaRepository = detalleCuentaRepository;
    }

    public List<Pago> listarPorCuenta(Long idCuenta) {
        return pagoRepository.findByDetalleCuentaIdCuenta(idCuenta);
    }

    @Transactional
    public Pago registrar(Pago pago) {
        Pago saved = pagoRepository.save(pago);
        DetalleCuenta cuenta = pago.getDetalleCuenta();
        cuenta.setEstado("PAGADA");
        detalleCuentaRepository.save(cuenta);
        return saved;
    }
}
