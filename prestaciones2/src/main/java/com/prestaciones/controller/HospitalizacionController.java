package com.prestaciones.controller;

import com.prestaciones.model.DetallePrestacionHosp;
import com.prestaciones.model.Hospitalizacion;
import com.prestaciones.service.DetallePrestacionHospService;
import com.prestaciones.service.HospitalizacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/hospitalizaciones")
public class HospitalizacionController {

    private final HospitalizacionService hospitalizacionService;
    private final DetallePrestacionHospService detallePrestacionService;

    public HospitalizacionController(HospitalizacionService hospitalizacionService,
                                      DetallePrestacionHospService detallePrestacionService) {
        this.hospitalizacionService  = hospitalizacionService;
        this.detallePrestacionService = detallePrestacionService;
    }

    @GetMapping
    public List<Hospitalizacion> listar() {
        return hospitalizacionService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Hospitalizacion> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(hospitalizacionService.buscarPorId(id));
    }

    @GetMapping("/paciente/{idPaciente}")
    public List<Hospitalizacion> listarPorPaciente(@PathVariable Long idPaciente) {
        return hospitalizacionService.listarPorPaciente(idPaciente);
    }

    @GetMapping("/estado/{estado}")
    public List<Hospitalizacion> listarPorEstado(@PathVariable String estado) {
        return hospitalizacionService.listarPorEstado(estado);
    }

    @GetMapping("/{id}/prestaciones")
    public List<DetallePrestacionHosp> listarPrestaciones(@PathVariable Long id) {
        return detallePrestacionService.listarPorHospitalizacion(id);
    }

    @PostMapping
    public ResponseEntity<Hospitalizacion> ingresar(@RequestBody Hospitalizacion hospitalizacion) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(hospitalizacionService.ingresar(hospitalizacion));
    }

    @PostMapping("/{id}/prestaciones")
    public ResponseEntity<DetallePrestacionHosp> agregarPrestacion(
            @PathVariable Long id,
            @RequestBody DetallePrestacionHosp detalle) {
        Hospitalizacion hosp = hospitalizacionService.buscarPorId(id);
        detalle.setHospitalizacion(hosp);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(detallePrestacionService.guardar(detalle));
    }

    @PatchMapping("/{id}/alta")
    public ResponseEntity<Hospitalizacion> darAlta(@PathVariable Long id,
                                                    @RequestParam String fechaAlta) {
        return ResponseEntity.ok(
                hospitalizacionService.darAlta(id, LocalDate.parse(fechaAlta)));
    }
}
