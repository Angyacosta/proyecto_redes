package com.votaciones.modelos;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "elecciones")
public class Eleccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_eleccion")
    private Integer idEleccion;

    @Column(name = "nombre_eleccion", nullable = false)
    private String nombreEleccion;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Column(name = "fecha_apertura", nullable = false)
    private LocalDateTime fechaApertura;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Column(name = "fecha_cierre")
    private LocalDateTime fechaCierre;

    // Estado posible: PROGRAMADA, ABIERTA, CERRADA, AUDITADA
    @Column(nullable = false)
    private String estado;
}
