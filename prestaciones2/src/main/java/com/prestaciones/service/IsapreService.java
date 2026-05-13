package com.prestaciones.service;

import com.prestaciones.model.Isapre;
import com.prestaciones.repository.IsapreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class IsapreService {

    private final IsapreRepository isapreRepository;

    public IsapreService(IsapreRepository isapreRepository) {
        this.isapreRepository = isapreRepository;
    }

    public List<Isapre> listarTodas() {
        return isapreRepository.findAll();
    }

    public Isapre buscarPorId(Long id) {
        return isapreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Isapre no encontrada: " + id));
    }

    @Transactional
    public Isapre guardar(Isapre isapre) {
        return isapreRepository.save(isapre);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        isapreRepository.deleteById(id);
    }
}
