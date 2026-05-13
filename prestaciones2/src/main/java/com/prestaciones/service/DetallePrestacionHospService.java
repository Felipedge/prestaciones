package com.prestaciones.service;

import com.prestaciones.model.DetallePrestacionHosp;
import com.prestaciones.repository.DetallePrestacionHospRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DetallePrestacionHospService {

    private final DetallePrestacionHospRepository detalleRepository;

    public DetallePrestacionHospService(DetallePrestacionHospRepository detalleRepository) {
        this.detalleRepository = detalleRepository;
    }

    public List<DetallePrestacionHosp> listarPorHospitalizacion(Long idHospitalizacion) {
        return detalleRepository.findByHospitalizacionIdHospitalizacion(idHospitalizacion);
    }

    public DetallePrestacionHosp buscarPorId(Long id) {
        return detalleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle no encontrado: " + id));
    }

    @Transactional
    public DetallePrestacionHosp guardar(DetallePrestacionHosp detalle) {
        return detalleRepository.save(detalle);
    }
}
