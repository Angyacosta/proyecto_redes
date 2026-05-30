package com.votaciones.modelos;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

// El voto en sí — NO tiene referencia al votante
// Así se garantiza el secreto del voto
@Data
@Entity
@Table(name = "votos_electronicos")
public class VotoElectronico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_voto")
    private Integer idVoto;

    @ManyToOne
    @JoinColumn(name = "id_eleccion", nullable = false)
    private Eleccion eleccion;

    @ManyToOne
    @JoinColumn(name = "id_candidato", nullable = false)
    private Candidato candidato;

    @ManyToOne
    @JoinColumn(name = "id_mesa", nullable = false)
    private MesaVotacion mesa;

    @Column(name = "fecha_voto", nullable = false)
    private LocalDate fechaVoto;
}
