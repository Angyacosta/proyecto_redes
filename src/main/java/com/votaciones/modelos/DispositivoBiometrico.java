package com.votaciones.modelos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "dispositivos_biometricos")
public class DispositivoBiometrico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_dispositivo")
    private Integer idDispositivo;

    @Column(nullable = false)
    private String modelo;

    @Column(name = "numero_serie", nullable = false, unique = true)
    private String numeroSerie;

    @Column(nullable = false)
    private String fabricante;

    // A qué mesa pertenece este lector de huella
    @ManyToOne
    @JoinColumn(name = "id_mesa", nullable = false)
    private MesaVotacion mesa;

    @Column(nullable = false)
    private Boolean activo;
}
