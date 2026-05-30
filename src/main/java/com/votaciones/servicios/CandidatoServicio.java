package com.votaciones.servicios;

import com.votaciones.modelos.Candidato;
import com.votaciones.repositorios.CandidatoRepositorio;
import com.votaciones.repositorios.EleccionRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// ══════════════════════════════════════════════════════════════
//  CandidatoServicio
// ══════════════════════════════════════════════════════════════
@Service
@RequiredArgsConstructor
public class CandidatoServicio {

    private final CandidatoRepositorio candidatoRepositorio;
    private final EleccionRepositorio  eleccionRepositorio;

    public List<Candidato> listarPorEleccion(Integer idEleccion) {
        return candidatoRepositorio.findByEleccionIdEleccion(idEleccion);
    }

    public Candidato buscarPorId(Integer id) {
        return candidatoRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidato no encontrado con id: " + id));
    }

    @Transactional
    public Candidato guardar(Candidato candidato) {
        // Verificar que la elección exista antes de guardar
        eleccionRepositorio.findById(candidato.getEleccion().getIdEleccion())
                .orElseThrow(() -> new RuntimeException("La elección indicada no existe"));
        return candidatoRepositorio.save(candidato);
    }

    // Actualizar un candidato existente
    @Transactional
    public Candidato actualizar(Integer idCandidato, Candidato candidatoActualizado) {
        Candidato candidato = candidatoRepositorio.findById(idCandidato)
                .orElseThrow(() -> new RuntimeException("Candidato no encontrado con id: " + idCandidato));

        candidato.setNombrePolitico(candidatoActualizado.getNombrePolitico());
        candidato.setPartidoCoalicion(candidatoActualizado.getPartidoCoalicion());

        return candidatoRepositorio.save(candidato);
    }

    // Eliminar un candidato
    @Transactional
    public void eliminar(Integer idCandidato) {
        Candidato candidato = candidatoRepositorio.findById(idCandidato)
                .orElseThrow(() -> new RuntimeException("Candidato no encontrado con id: " + idCandidato));
        candidatoRepositorio.delete(candidato);
    }
}
