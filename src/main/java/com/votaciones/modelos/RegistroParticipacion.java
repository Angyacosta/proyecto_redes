package com.votaciones.modelos;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

// Este registro prueba que un votante se autenticó y participó
// NO guarda por quién votó (eso lo garantiza el secreto del voto)
@Data
@Entity
@Table(name = "registro_participacion")
public class RegistroParticipacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_registro")
    private Integer idRegistro;

    @ManyToOne
    @JoinColumn(name = "id_votante", nullable = false)
    private Votante votante;

    @ManyToOne
    @JoinColumn(name = "id_eleccion", nullable = false)
    private Eleccion eleccion;

    @ManyToOne
    @JoinColumn(name = "id_mesa", nullable = false)
    private MesaVotacion mesa;

    @ManyToOne
    @JoinColumn(name = "id_dispositivo", nullable = false)
    private DispositivoBiometrico dispositivo;

    // Fecha y hora exacta en que votó
    @Column(name = "fecha_hora", nullable = false)
    private OffsetDateTime fechaHora;
}
