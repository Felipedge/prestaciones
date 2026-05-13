package com.prestaciones.controller;

import com.prestaciones.model.Administrador;
import com.prestaciones.model.DetalleCuenta;
import com.prestaciones.service.AdministradorService;
import com.prestaciones.service.DetalleCuentaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/administradores")
public class AdministradorController {

    private final AdministradorService administradorService;
    private final DetalleCuentaService cuentaService;

    public AdministradorController(AdministradorService administradorService,
                                    DetalleCuentaService cuentaService) {
        this.administradorService = administradorService;
        this.cuentaService        = cuentaService;
    }

    @GetMapping
    public List<Administrador> listar() {
        return administradorService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Administrador> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(administradorService.buscarPorId(id));
    }

    @GetMapping("/cuentas/pendientes")
    public List<DetalleCuenta> cuentasPendientes() {
        return cuentaService.listarPendientes();
    }

    @GetMapping("/cuentas/estado/{estado}")
    public List<DetalleCuenta> cuentasPorEstado(@PathVariable String estado) {
        return cuentaService.listarPorEstado(estado);
    }

    @PostMapping
    public ResponseEntity<Administrador> crear(@RequestBody Administrador administrador) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(administradorService.guardar(administrador));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Administrador> actualizar(@PathVariable Long id,
                                                     @RequestBody Administrador administrador) {
        administradorService.buscarPorId(id);
        administrador.setIdAdministrador(id);
        return ResponseEntity.ok(administradorService.guardar(administrador));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        administradorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
