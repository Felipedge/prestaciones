package com.prestaciones.controller;

import com.prestaciones.model.EjecutivoIsapre;
import com.prestaciones.model.LiquidacionIsapre;
import com.prestaciones.service.EjecutivoIsapreService;
import com.prestaciones.service.LiquidacionIsapreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ejecutivos-isapre")
public class EjecutivoIsapreController {

    private final EjecutivoIsapreService ejecutivoIsapreService;
    private final LiquidacionIsapreService liquidacionIsapreService;

    public EjecutivoIsapreController(EjecutivoIsapreService ejecutivoIsapreService,
                                      LiquidacionIsapreService liquidacionIsapreService) {
        this.ejecutivoIsapreService   = ejecutivoIsapreService;
        this.liquidacionIsapreService = liquidacionIsapreService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<EjecutivoIsapre> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(ejecutivoIsapreService.buscarPorId(id));
    }

    @GetMapping("/isapre/{idIsapre}/activos")
    public List<EjecutivoIsapre> activosPorIsapre(@PathVariable Long idIsapre) {
        return ejecutivoIsapreService.listarActivosPorIsapre(idIsapre);
    }

    @PostMapping
    public ResponseEntity<EjecutivoIsapre> crear(@RequestBody EjecutivoIsapre ejecutivoIsapre) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ejecutivoIsapreService.guardar(ejecutivoIsapre));
    }

    @PostMapping("/liquidar")
    public ResponseEntity<LiquidacionIsapre> liquidar(@RequestBody LiquidacionIsapre liquidacion) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(liquidacionIsapreService.ejecutar(liquidacion));
    }
}
