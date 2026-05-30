package com.votaciones.controladores;

import com.votaciones.servicios.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

// ══════════════════════════════════════════════════════════════
//  ResultadosControlador — reportes y gráficas
//  URL base: http://localhost:8080/api/resultados
// ══════════════════════════════════════════════════════════════
@RestController
@RequestMapping("/api/resultados")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ResultadosControlador {

    private final ResultadosServicio resultadosServicio;

    // GET http://localhost:8080/api/resultados/1
    // Devuelve votos y porcentaje de cada candidato en la elección 1
    @GetMapping("/{idEleccion}")
    public List<Map<String, Object>> obtenerResultados(@PathVariable Integer idEleccion) {
        return resultadosServicio.obtenerResultados(idEleccion);
    }

    // GET http://localhost:8080/api/resultados/1/participantes
    // Total de personas que votaron en la elección 1
    @GetMapping("/{idEleccion}/participantes")
    public long totalParticipantes(@PathVariable Integer idEleccion) {
        return resultadosServicio.totalParticipantes(idEleccion);
    }
}
