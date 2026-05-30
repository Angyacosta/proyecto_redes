package com.votaciones.modelos;

import jakarta.persistence.*;
import lombok.Data;

// @Data de Lombok genera automáticamente getters, setters,
// toString y constructor vacío — no tienes que escribirlos
@Data
// @Entity le dice a Spring que esta clase es una tabla de la BD
@Entity
// @Table indica el nombre exacto de la tabla en PostgreSQL
@Table(name = "votantes")
public class Votante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_votante")
    private Integer idVotante;

    @Column(name = "cedula_dni", nullable = false, unique = true)
    private String cedulaDni;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellido;

    // Relación con la huella: cada votante tiene una huella
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_huella")
    private HuellaDactilar huellaDactilar;
}
