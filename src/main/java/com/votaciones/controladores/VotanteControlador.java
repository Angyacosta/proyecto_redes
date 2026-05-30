package com.votaciones.controladores;

import com.votaciones.modelos.*;
import com.votaciones.servicios.*;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ══════════════════════════════════════════════════════════════
//  VotanteControlador
//  URL base: http://localhost:8080/api/votantes
// ══════════════════════════════════════════════════════════════
@RestController
@RequestMapping("/api/votantes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Permite peticiones desde el frontend React
public class VotanteControlador {

    private final VotanteServicio votanteServicio;

    // GET http://localhost:8080/api/votantes
    // Devuelve la lista de todos los votantes
    @GetMapping
    public List<Votante> listarTodos() {
        return votanteServicio.listarTodos();
    }

    // GET http://localhost:8080/api/votantes/1
    // Devuelve un votante por su ID
    @GetMapping("/{id}")
    public Votante buscarPorId(@PathVariable Integer id) {
        return votanteServicio.buscarPorId(id);
    }

    // GET http://localhost:8080/api/votantes/cedula/1234567890
    // Devuelve un votante buscando por su cédula
    @GetMapping("/cedula/{cedula}")
    public Votante buscarPorCedula(@PathVariable String cedula) {
        return votanteServicio.buscarPorCedula(cedula);
    }

    // POST http://localhost:8080/api/votantes
    // Registra un nuevo votante (el cuerpo viene en JSON)
    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Votante votante) {
        try {
            Votante guardado = votanteServicio.guardar(votante);
            return ResponseEntity.ok(guardado);
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(409)
                    .body("Registro denegado: ya existe un votante con esa cédula en la base de datos.");
        } catch (RuntimeException e) {
            String msg = e.getMessage();
            if (msg != null && msg.contains("Ya existe")) {
                return ResponseEntity.status(409)
                        .body("Registro denegado: ya existe un votante registrado con esa cédula.");
            }
            return ResponseEntity.status(400)
                    .body("Registro denegado: " + msg);
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Registro denegado: error inesperado al guardar el votante.");
        }
    }

    // PUT http://localhost:8080/api/votantes/1
    // Actualiza los datos de un votante existente
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Votante votanteActualizado) {
        try {
            Votante actualizado = votanteServicio.actualizar(id, votanteActualizado);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404)
                    .body("Error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Error inesperado al actualizar el votante.");
        }
    }

    // DELETE http://localhost:8080/api/votantes/1
    // Elimina un votante y su huella asociada
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        try {
            votanteServicio.eliminar(id);
            return ResponseEntity.ok("Votante eliminado correctamente");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404)
                    .body("Error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Error inesperado al eliminar el votante.");
        }
    }
}
