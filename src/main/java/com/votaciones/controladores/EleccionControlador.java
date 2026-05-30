package com.votaciones.controladores;

import com.votaciones.modelos.*;
import com.votaciones.servicios.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ══════════════════════════════════════════════════════════════
//  EleccionControlador
//  URL base: http://localhost:8080/api/elecciones
// ══════════════════════════════════════════════════════════════
@RestController
@RequestMapping("/api/elecciones")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EleccionControlador {

    private final EleccionServicio eleccionServicio;

    // GET http://localhost:8080/api/elecciones
    @GetMapping
    public List<Eleccion> listarTodas() {
        return eleccionServicio.listarTodas();
    }

    // GET http://localhost:8080/api/elecciones/abiertas
    @GetMapping("/abiertas")
    public List<Eleccion> listarAbiertas() {
        return eleccionServicio.listarAbiertas();
    }

    // GET http://localhost:8080/api/elecciones/1
    @GetMapping("/{id}")
    public Eleccion buscarPorId(@PathVariable Integer id) {
        return eleccionServicio.buscarPorId(id);
    }

    // POST http://localhost:8080/api/elecciones
    @PostMapping
    public Eleccion guardar(@RequestBody Eleccion eleccion) {
        return eleccionServicio.guardar(eleccion);
    }

    // PATCH http://localhost:8080/api/elecciones/1/estado/ABIERTA
    // Cambia el estado de la elección: PROGRAMADA → ABIERTA → CERRADA
    @PatchMapping("/{id}/estado/{estado}")
    public Eleccion cambiarEstado(@PathVariable Integer id,
                                  @PathVariable String estado) {
        return eleccionServicio.cambiarEstado(id, estado);
    }
}
