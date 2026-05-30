package com.votaciones.controladores;

import com.votaciones.modelos.*;
import com.votaciones.servicios.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ══════════════════════════════════════════════════════════════
//  CandidatoControlador
//  URL base: http://localhost:8080/api/candidatos
// ══════════════════════════════════════════════════════════════
@RestController
@RequestMapping("/api/candidatos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CandidatoControlador {

    private final CandidatoServicio candidatoServicio;

    // GET http://localhost:8080/api/candidatos/eleccion/1
    // Lista los candidatos de una elección (el frontend los muestra en la boleta)
    @GetMapping("/eleccion/{idEleccion}")
    public List<Candidato> listarPorEleccion(@PathVariable Integer idEleccion) {
        return candidatoServicio.listarPorEleccion(idEleccion);
    }

    // GET http://localhost:8080/api/candidatos/1
    @GetMapping("/{id}")
    public Candidato buscarPorId(@PathVariable Integer id) {
        return candidatoServicio.buscarPorId(id);
    }

    // POST http://localhost:8080/api/candidatos
    @PostMapping
    public Candidato guardar(@RequestBody Candidato candidato) {
        return candidatoServicio.guardar(candidato);
    }

    // PUT http://localhost:8080/api/candidatos/1
    // Actualiza los datos de un candidato existente
    @PutMapping("/{id}")
    public Candidato actualizar(@PathVariable Integer id, @RequestBody Candidato candidatoActualizado) {
        return candidatoServicio.actualizar(id, candidatoActualizado);
    }

    // DELETE http://localhost:8080/api/candidatos/1
    // Elimina un candidato
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {
        candidatoServicio.eliminar(id);
        return "Candidato eliminado correctamente";
    }
}
