package com.votaciones.repositorios;

import com.votaciones.modelos.RegistroParticipacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroRepositorio extends JpaRepository<RegistroParticipacion, Integer> {

    // Verificar si un votante ya participó en una elección (evita doble voto)
    boolean existsByVotanteIdVotanteAndEleccionIdEleccion(Integer idVotante, Integer idEleccion);

    // Contar cuántas personas han votado en una elección
    long countByEleccionIdEleccion(Integer idEleccion);
}
