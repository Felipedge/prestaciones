package com.prestaciones.service;

import com.prestaciones.model.LiquidacionSeguro;
import com.prestaciones.repository.LiquidacionSeguroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LiquidacionSeguroService {

    private final LiquidacionSeguroRepository liquidacionRepository;
    private final DetalleCuentaService detalleCuentaService;

    public LiquidacionSeguroService(LiquidacionSeguroRepository liquidacionRepository,
                                    DetalleCuentaService detalleCuentaService) {
        this.liquidacionRepository = liquidacionRepository;
        this.detalleCuentaService  = detalleCuentaService;
    }

    public List<LiquidacionSeguro> listarPorCuenta(Long idCuenta) {
        return liquidacionRepository.findByDetalleCuentaIdCuenta(idCuenta);
    }

    @Transactional
    public LiquidacionSeguro ejecutar(LiquidacionSeguro liquidacion) {
        LiquidacionSeguro saved = liquidacionRepository.save(liquidacion);
        detalleCuentaService.aplicarCoberturaSeguro(
                liquidacion.getDetalleCuenta().getIdCuenta(),
                liquidacion.getMontoCubierto());
        return saved;
    }
}
