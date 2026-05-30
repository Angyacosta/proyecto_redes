package com.votaciones.controladores;

import com.votaciones.servicios.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

// ══════════════════════════════════════════════════════════════
//  VotacionControlador — el flujo principal de votación
//  URL base: http://localhost:8080/api/votacion
// ══════════════════════════════════════════════════════════════
@RestController
@RequestMapping("/api/votacion")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VotacionControlador {

    private final VotacionServicio votacionServicio;

    // GET http://localhost:8080/api/votacion/ya-voto/1/1
    // Verifica si el votante con id=1 ya votó en la elección con id=1
    @GetMapping("/ya-voto/{idVotante}/{idEleccion}")
    public boolean yaVoto(@PathVariable Integer idVotante,
                          @PathVariable Integer idEleccion) {
        return votacionServicio.yaVoto(idVotante, idEleccion);
    }

    // POST http://localhost:8080/api/votacion/votar
    // Registra el voto. El frontend envía todos los IDs en el cuerpo JSON.
    // Ejemplo de cuerpo JSON:
    // {
    //   "idVotante": 1,
    //   "idEleccion": 1,
    //   "idCandidato": 2,
    //   "idMesa": 1,
    //   "idDispositivo": 1
    // }
    @PostMapping("/votar")
    public ResponseEntity<String> votar(@RequestBody Map<String, Integer> datos) {
        String mensaje = votacionServicio.registrarVoto(
                datos.get("idVotante"),
                datos.get("idEleccion"),
                datos.get("idCandidato"),
                datos.get("idMesa"),
                datos.get("idDispositivo")
        );
        return ResponseEntity.ok(mensaje);
    }
}
