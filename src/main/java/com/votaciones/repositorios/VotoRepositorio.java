package com.votaciones.repositorios;

import com.votaciones.modelos.VotoElectronico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VotoRepositorio extends JpaRepository<VotoElectronico, Integer> {

    // Contar votos de un candidato en una elección (para el reporte)
    long countByEleccionIdEleccionAndCandidatoIdCandidato(Integer idEleccion, Integer idCandidato);

    // Total de votos en una elección
    long countByEleccionIdEleccion(Integer idEleccion);
}
