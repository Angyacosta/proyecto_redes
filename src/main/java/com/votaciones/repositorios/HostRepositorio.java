package com.votaciones.repositorios;

import com.votaciones.modelos.Host;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HostRepositorio extends JpaRepository<Host, Integer> {
}
