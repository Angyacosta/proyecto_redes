package com.votaciones.servicios;

import com.votaciones.modelos.Eleccion;
import com.votaciones.repositorios.EleccionRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

// ══════════════════════════════════════════════════════════════
//  EleccionServicio — gestión de eventos electorales
// ══════════════════════════════════════════════════════════════
@Service
@RequiredArgsConstructor
public class EleccionServicio {

    private final EleccionRepositorio eleccionRepositorio;

    public List<Eleccion> listarTodas() {
        return eleccionRepositorio.findAll();
    }

    public List<Eleccion> listarAbiertas() {
        return eleccionRepositorio.findByEstado("ABIERTA");
    }

    public Eleccion buscarPorId(Integer id) {
        return eleccionRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Elección no encontrada con id: " + id));
    }

    @Transactional
    public Eleccion guardar(Eleccion eleccion) {
        return eleccionRepositorio.save(eleccion);
    }

    // Cambiar el estado de la elección (abrirla, cerrarla, etc.)
    @Transactional
    public Eleccion cambiarEstado(Integer id, String nuevoEstado) {
        Eleccion eleccion = buscarPorId(id);
        eleccion.setEstado(nuevoEstado);
        if ("CERRADA".equals(nuevoEstado)) {
            eleccion.setFechaCierre(LocalDateTime.now());
        }
        return eleccionRepositorio.save(eleccion);
    }
}
