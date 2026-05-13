package com.prestaciones.controller;

import com.prestaciones.model.DetalleCuenta;
import com.prestaciones.model.LiquidacionIsapre;
import com.prestaciones.model.LiquidacionSeguro;
import com.prestaciones.model.Pago;
import com.prestaciones.service.DetalleCuentaService;
import com.prestaciones.service.LiquidacionIsapreService;
import com.prestaciones.service.LiquidacionSeguroService;
import com.prestaciones.service.PagoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuentas")
public class DetalleCuentaController {

    private final DetalleCuentaService cuentaService;
    private final LiquidacionIsapreService liquidacionIsapreService;
    private final LiquidacionSeguroService liquidacionSeguroService;
    private final PagoService pagoService;

    public DetalleCuentaController(DetalleCuentaService cuentaService,
                                    LiquidacionIsapreService liquidacionIsapreService,
                                    LiquidacionSeguroService liquidacionSeguroService,
                                    PagoService pagoService) {
        this.cuentaService             = cuentaService;
        this.liquidacionIsapreService  = liquidacionIsapreService;
        this.liquidacionSeguroService  = liquidacionSeguroService;
        this.pagoService               = pagoService;
    }

    @GetMapping
    public List<DetalleCuenta> listarPendientes() {
        return cuentaService.listarPendientes();
    }

    @GetMapping("/estado/{estado}")
    public List<DetalleCuenta> listarPorEstado(@PathVariable String estado) {
        return cuentaService.listarPorEstado(estado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleCuenta> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(cuentaService.buscarPorId(id));
    }

    @GetMapping("/hospitalizacion/{idHospitalizacion}")
    public ResponseEntity<DetalleCuenta> buscarPorHospitalizacion(
            @PathVariable Long idHospitalizacion) {
        return ResponseEntity.ok(cuentaService.buscarPorHospitalizacion(idHospitalizacion));
    }

    @GetMapping("/{id}/liquidaciones-isapre")
    public List<LiquidacionIsapre> liquidacionesIsapre(@PathVariable Long id) {
        return liquidacionIsapreService.listarPorCuenta(id);
    }

    @GetMapping("/{id}/liquidaciones-seguro")
    public List<LiquidacionSeguro> liquidacionesSeguro(@PathVariable Long id) {
        return liquidacionSeguroService.listarPorCuenta(id);
    }

    @GetMapping("/{id}/pagos")
    public List<Pago> pagos(@PathVariable Long id) {
        return pagoService.listarPorCuenta(id);
    }

    @PostMapping("/{id}/pagos")
    public ResponseEntity<Pago> registrarPago(@PathVariable Long id, @RequestBody Pago pago) {
        pago.setDetalleCuenta(cuentaService.buscarPorId(id));
        return ResponseEntity.status(HttpStatus.CREATED).body(pagoService.registrar(pago));
    }
}
