package com.prestaciones.service;

import com.prestaciones.model.Administrador;
import com.prestaciones.repository.AdministradorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdministradorService {

    private final AdministradorRepository administradorRepository;

    public AdministradorService(AdministradorRepository administradorRepository) {
        this.administradorRepository = administradorRepository;
    }

    public List<Administrador> listarTodos() {
        return administradorRepository.findAll();
    }

    public Administrador buscarPorId(Long id) {
        return administradorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Administrador no encontrado: " + id));
    }

    @Transactional
    public Administrador guardar(Administrador administrador) {
        return administradorRepository.save(administrador);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        administradorRepository.deleteById(id);
    }
}
