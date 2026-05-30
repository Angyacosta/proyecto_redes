package com.votaciones.repositorios;

import com.votaciones.modelos.DispositivoBiometrico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DispositivoRepositorio extends JpaRepository<DispositivoBiometrico, Integer> {
}
