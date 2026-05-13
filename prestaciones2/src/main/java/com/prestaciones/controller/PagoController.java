package com.prestaciones.controller;

import com.prestaciones.model.Pago;
import com.prestaciones.service.DetalleCuentaService;
import com.prestaciones.service.PagoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagos")
public class PagoController {

    private final PagoService pagoService;
    private final DetalleCuentaService cuentaService;

    public PagoController(PagoService pagoService, DetalleCuentaService cuentaService) {
        this.pagoService   = pagoService;
        this.cuentaService = cuentaService;
    }

    @GetMapping("/cuenta/{idCuenta}")
    public List<Pago> listarPorCuenta(@PathVariable Long idCuenta) {
        return pagoService.listarPorCuenta(idCuenta);
    }

    @PostMapping("/cuenta/{idCuenta}")
    public ResponseEntity<Pago> registrar(@PathVariable Long idCuenta, @RequestBody Pago pago) {
        pago.setDetalleCuenta(cuentaService.buscarPorId(idCuenta));
        return ResponseEntity.status(HttpStatus.CREATED).body(pagoService.registrar(pago));
    }
}
