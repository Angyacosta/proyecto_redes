package com.votaciones.controladores;

import com.votaciones.servicios.HuellaServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

// ══════════════════════════════════════════════════════════════
//  HuellaControlador
//  URL base: http://localhost:8080/api/huella
// ══════════════════════════════════════════════════════════════
@RestController
@RequestMapping("/api/huella")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class HuellaControlador {

    private final HuellaServicio huellaServicio;

    // GET http://localhost:8080/api/huella/estado
    // Indica si el lector de huellas está conectado al servidor
    @GetMapping("/estado")
    public ResponseEntity<Map<String, Object>> estado() {
        boolean disponible = huellaServicio.lectorDisponible();
        return ResponseEntity.ok(Map.of(
                "disponible", disponible,
                "mensaje", disponible
                        ? "Lector de huellas conectado y listo."
                        : "No hay lector de huellas conectado."
        ));
    }

    // POST http://localhost:8080/api/huella/registrar/{idVotante}
    // Captura la huella del lector y la guarda para ese votante
    @PostMapping("/registrar/{idVotante}")
    public ResponseEntity<Map<String, Object>> registrar(@PathVariable Integer idVotante) {
        try {
            huellaServicio.registrarHuella(idVotante);
            return ResponseEntity.ok(Map.of(
                    "ok", true,
                    "mensaje", "Huella registrada correctamente."
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "ok", false,
                    "mensaje", e.getMessage()
            ));
        }
    }

    // POST http://localhost:8080/api/huella/verificar/{idVotante}
    // Captura la huella y la compara (1:1) contra la del votante almacenada en BD
    @PostMapping("/verificar/{idVotante}")
    public ResponseEntity<Map<String, Object>> verificar(@PathVariable Integer idVotante) {
        try {
            boolean coincide = huellaServicio.verificarHuella(idVotante);
            return ResponseEntity.ok(Map.of(
                    "ok", coincide,
                    "mensaje", coincide
                            ? "Identidad verificada correctamente."
                            : "La huella no coincide. Intente de nuevo."
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "ok", false,
                    "mensaje", e.getMessage()
            ));
        }
    }
}
