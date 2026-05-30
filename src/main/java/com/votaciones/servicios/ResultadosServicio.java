package com.votaciones.servicios;

import com.votaciones.modelos.Candidato;
import com.votaciones.repositorios.CandidatoRepositorio;
import com.votaciones.repositorios.RegistroRepositorio;
import com.votaciones.repositorios.VotoRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// ══════════════════════════════════════════════════════════════
//  ResultadosServicio — reportes y porcentajes para las gráficas
// ══════════════════════════════════════════════════════════════
@Service
@RequiredArgsConstructor
public class ResultadosServicio {

    private final VotoRepositorio      votoRepositorio;
    private final CandidatoRepositorio candidatoRepositorio;
    private final RegistroRepositorio  registroRepositorio;

    // Devuelve los resultados de una elección con porcentajes
    // El frontend React usa esta información para las gráficas
    public List<Map<String, Object>> obtenerResultados(Integer idEleccion) {

        List<Candidato> candidatos = candidatoRepositorio
                .findByEleccionIdEleccion(idEleccion);

        long totalVotos = votoRepositorio.countByEleccionIdEleccion(idEleccion);

        return candidatos.stream().map(candidato -> {
            long votos = votoRepositorio
                    .countByEleccionIdEleccionAndCandidatoIdCandidato(
                            idEleccion, candidato.getIdCandidato());

            double porcentaje = totalVotos == 0 ? 0.0
                    : Math.round((votos * 100.0 / totalVotos) * 100.0) / 100.0;

            Map<String, Object> resultado = new HashMap<>();
            resultado.put("idCandidato",      candidato.getIdCandidato());
            resultado.put("nombrePolitico",   candidato.getNombrePolitico());
            resultado.put("partidoCoalicion", candidato.getPartidoCoalicion());
            resultado.put("totalVotos",       votos);
            resultado.put("porcentaje",       porcentaje);
            return resultado;

        }).toList();
    }

    // Total de personas que participaron en la elección
    public long totalParticipantes(Integer idEleccion) {
        return registroRepositorio.countByEleccionIdEleccion(idEleccion);
    }
}
