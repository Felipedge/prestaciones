package com.prestaciones.controller;

import com.prestaciones.model.AfiliacionIsapre;
import com.prestaciones.model.Paciente;
import com.prestaciones.model.PolizaSeguro;
import com.prestaciones.service.AfiliacionIsapreService;
import com.prestaciones.service.HospitalizacionService;
import com.prestaciones.service.PacienteService;
import com.prestaciones.service.PolizaSeguroService;
import com.prestaciones.model.Hospitalizacion;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService pacienteService;
    private final AfiliacionIsapreService afiliacionService;
    private final PolizaSeguroService polizaService;
    private final HospitalizacionService hospitalizacionService;

    public PacienteController(PacienteService pacienteService,
                               AfiliacionIsapreService afiliacionService,
                               PolizaSeguroService polizaService,
                               HospitalizacionService hospitalizacionService) {
        this.pacienteService       = pacienteService;
        this.afiliacionService     = afiliacionService;
        this.polizaService         = polizaService;
        this.hospitalizacionService = hospitalizacionService;
    }

    @GetMapping
    public List<Paciente> listar() {
        return pacienteService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paciente> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(pacienteService.buscarPorId(id));
    }

    @GetMapping("/rut/{rut}")
    public ResponseEntity<Paciente> buscarPorRut(@PathVariable String rut) {
        return ResponseEntity.ok(pacienteService.buscarPorRut(rut));
    }

    @GetMapping("/{id}/afiliaciones")
    public List<AfiliacionIsapre> afiliaciones(@PathVariable Long id) {
        return afiliacionService.listarPorPaciente(id);
    }

    @GetMapping("/{id}/polizas")
    public List<PolizaSeguro> polizas(@PathVariable Long id) {
        return polizaService.listarPorPaciente(id);
    }

    @GetMapping("/{id}/hospitalizaciones")
    public List<Hospitalizacion> hospitalizaciones(@PathVariable Long id) {
        return hospitalizacionService.listarPorPaciente(id);
    }

    @PostMapping
    public ResponseEntity<Paciente> crear(@RequestBody Paciente paciente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pacienteService.guardar(paciente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Paciente> actualizar(@PathVariable Long id, @RequestBody Paciente paciente) {
        pacienteService.buscarPorId(id);
        paciente.setIdPaciente(id);
        return ResponseEntity.ok(pacienteService.guardar(paciente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pacienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
