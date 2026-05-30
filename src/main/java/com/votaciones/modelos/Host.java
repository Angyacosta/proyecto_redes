package com.votaciones.modelos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "hosts")
public class Host {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_host")
    private Integer idHost;

    @Column(name = "nombre_equipo", nullable = false)
    private String nombreEquipo;

    @Column(name = "mac_address", nullable = false, unique = true)
    private String macAddress;

    @Column(name = "ip_asignada", nullable = false)
    private String ipAsignada;

    @Column(nullable = false)
    private Boolean activo;
}
