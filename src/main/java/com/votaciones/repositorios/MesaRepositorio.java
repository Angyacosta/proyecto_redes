package com.votaciones.repositorios;

import com.votaciones.modelos.MesaVotacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface MesaRepositorio extends JpaRepository<MesaVotacion, Integer> {
}
