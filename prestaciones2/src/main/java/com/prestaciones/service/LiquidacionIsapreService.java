package com.prestaciones.service;

import com.prestaciones.model.LiquidacionIsapre;
import com.prestaciones.repository.LiquidacionIsapreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LiquidacionIsapreService {

    private final LiquidacionIsapreRepository liquidacionRepository;
    private final DetalleCuentaService detalleCuentaService;

    public LiquidacionIsapreService(LiquidacionIsapreRepository liquidacionRepository,
                                    DetalleCuentaService detalleCuentaService) {
        this.liquidacionRepository = liquidacionRepository;
        this.detalleCuentaService  = detalleCuentaService;
    }

    public List<LiquidacionIsapre> listarPorCuenta(Long idCuenta) {
        return liquidacionRepository.findByDetalleCuentaIdCuenta(idCuenta);
    }

    @Transactional
    public LiquidacionIsapre ejecutar(LiquidacionIsapre liquidacion) {
        LiquidacionIsapre saved = liquidacionRepository.save(liquidacion);
        detalleCuentaService.aplicarCoberturaIsapre(
                liquidacion.getDetalleCuenta().getIdCuenta(),
                liquidacion.getMontoCubierto());
        return saved;
    }
}
