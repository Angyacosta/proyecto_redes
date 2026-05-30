package com.votaciones.repositorios;

import com.votaciones.modelos.HuellaDactilar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HuellaRepositorio extends JpaRepository<HuellaDactilar, Integer> {
    // Los métodos básicos (guardar, buscar por id, listar) ya vienen incluidos
}
