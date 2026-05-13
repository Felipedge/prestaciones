package com.prestaciones.repository;

import com.prestaciones.model.Seguro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public interface SeguroRepository extends JpaRepository<Seguro, Long> {
    Optional<Seguro> findByRutSeguro(String rutSeguro);
}
