package com.votaciones.repositorios;

import com.votaciones.modelos.Eleccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EleccionRepositorio extends JpaRepository<Eleccion, Integer> {

    // Listar elecciones por estado (ej: todas las ABIERTAS)
    List<Eleccion> findByEstado(String estado);
}
