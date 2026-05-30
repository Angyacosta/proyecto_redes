package com.votaciones.modelos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "candidatos")
public class Candidato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_candidato")
    private Integer idCandidato;

    // Un candidato pertenece a una elección
    @ManyToOne
    @JoinColumn(name = "id_eleccion", nullable = false)
    private Eleccion eleccion;

    @Column(name = "nombre_politico", nullable = false)
    private String nombrePolitico;

    @Column(name = "partido_coalicion", nullable = false)
    private String partidoCoalicion;
}
