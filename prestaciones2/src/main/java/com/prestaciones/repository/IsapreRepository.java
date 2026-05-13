package com.prestaciones.repository;

import com.prestaciones.model.Isapre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public interface IsapreRepository extends JpaRepository<Isapre, Long> {
    Optional<Isapre> findByRutIsapre(String rutIsapre);
}
