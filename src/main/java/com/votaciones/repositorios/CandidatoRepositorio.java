package com.votaciones.repositorios;

import com.votaciones.modelos.Candidato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidatoRepositorio extends JpaRepository<Candidato, Integer> {

    // Listar candidatos de una elección específica
    List<Candidato> findByEleccionIdEleccion(Integer idEleccion);
}
