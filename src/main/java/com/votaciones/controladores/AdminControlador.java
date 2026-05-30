package com.votaciones.controladores;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminControlador {

    @Value("${admin.usuario}")
    private String adminUsuario;

    @Value("${admin.contrasena}")
    private String adminContrasena;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> creds) {
        String usuario   = creds.getOrDefault("usuario", "");
        String contrasena = creds.getOrDefault("contrasena", "");

        if (adminUsuario.equals(usuario) && adminContrasena.equals(contrasena)) {
            return Map.of("ok", true, "mensaje", "Inicio de sesión exitoso.");
        }
        if (!adminUsuario.equals(usuario)) {
            return Map.of("ok", false, "mensaje", "Usuario incorrecto.");
        }
        return Map.of("ok", false, "mensaje", "Contraseña incorrecta.");
    }
}
