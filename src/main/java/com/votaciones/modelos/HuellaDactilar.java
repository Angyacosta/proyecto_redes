package com.votaciones.modelos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "huellas_dactilares")
public class HuellaDactilar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_huella")
    private Integer idHuella;

    // El patrón biométrico se guarda como bytes (binario) — no se envía en las respuestas JSON
    @JsonIgnore
    @Column(name = "patron_biometrico", nullable = false)
    private byte[] patronBiometrico;

    // Qué tan buena fue la captura de la huella (0 a 100)
    @Column(name = "calidad_muestra")
    private Float calidadMuestra;
}
