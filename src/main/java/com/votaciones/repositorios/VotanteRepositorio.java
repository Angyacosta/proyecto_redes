package com.votaciones.repositorios;

import com.votaciones.modelos.Votante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VotanteRepositorio extends JpaRepository<Votante, Integer> {

    // Buscar un votante por su cédula
    Optional<Votante> findByCedulaDni(String cedulaDni);

    // Verificar si ya existe un votante con esa cédula
    boolean existsByCedulaDni(String cedulaDni);
}
