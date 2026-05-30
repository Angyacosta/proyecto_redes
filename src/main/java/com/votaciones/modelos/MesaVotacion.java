package com.votaciones.modelos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "mesas_votacion")
public class MesaVotacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mesa")
    private Integer idMesa;

    // Nombre del colegio o sede donde está la mesa
    @Column(name = "puesto_votacion", nullable = false)
    private String puestoVotacion;

    @Column(name = "municipio_ciudad", nullable = false)
    private String municipioCiudad;

    // El equipo (PC) que gestiona esta mesa
    @ManyToOne
    @JoinColumn(name = "id_host", nullable = false)
    private Host host;
}
