package com.votaciones.servicios;

import com.votaciones.modelos.*;
import com.votaciones.repositorios.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.OffsetDateTime;

// ══════════════════════════════════════════════════════════════
//  VotacionServicio — flujo principal: autenticar y votar
// ══════════════════════════════════════════════════════════════
@Service
@RequiredArgsConstructor
public class VotacionServicio {

    private final RegistroRepositorio    registroRepositorio;
    private final VotoRepositorio        votoRepositorio;
    private final VotanteRepositorio     votanteRepositorio;
    private final EleccionRepositorio    eleccionRepositorio;
    private final MesaRepositorio        mesaRepositorio;
    private final CandidatoRepositorio   candidatoRepositorio;
    private final DispositivoRepositorio dispositivoRepositorio;

    // Verificar si un votante ya votó en una elección
    public boolean yaVoto(Integer idVotante, Integer idEleccion) {
        return registroRepositorio
                .existsByVotanteIdVotanteAndEleccionIdEleccion(idVotante, idEleccion);
    }

    // Registrar que un votante participó y guardar su voto
    // Se hace en una sola transacción: si algo falla, no se guarda nada
    @Transactional
    public String registrarVoto(Integer idVotante, Integer idEleccion,
                                Integer idCandidato, Integer idMesa,
                                Integer idDispositivo) {

        // 1. Verificar que el votante no haya votado antes
        if (yaVoto(idVotante, idEleccion)) {
            throw new RuntimeException("Este votante ya ejerció su voto en esta elección");
        }

        // 2. Cargar los objetos necesarios desde la base de datos
        Votante votante = votanteRepositorio.findById(idVotante)
                .orElseThrow(() -> new RuntimeException("Votante no encontrado"));

        Eleccion eleccion = eleccionRepositorio.findById(idEleccion)
                .orElseThrow(() -> new RuntimeException("Elección no encontrada"));

        if (!eleccion.getEstado().equals("ABIERTA")) {
            throw new RuntimeException("La elección no está abierta");
        }

        MesaVotacion mesa = mesaRepositorio.findById(idMesa)
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada"));

        Candidato candidato = candidatoRepositorio.findById(idCandidato)
                .orElseThrow(() -> new RuntimeException("Candidato no encontrado"));

        DispositivoBiometrico dispositivo = dispositivoRepositorio.findById(idDispositivo)
                .orElseThrow(() -> new RuntimeException("Dispositivo no encontrado"));

        // 3. Guardar el REGISTRO DE PARTICIPACIÓN (quién votó, cuándo, dónde)
        RegistroParticipacion registro = new RegistroParticipacion();
        registro.setVotante(votante);
        registro.setEleccion(eleccion);
        registro.setMesa(mesa);
        registro.setDispositivo(dispositivo);
        registro.setFechaHora(OffsetDateTime.now());
        registroRepositorio.save(registro);

        // 4. Guardar el VOTO (sin referencia al votante — secreto del voto)
        VotoElectronico voto = new VotoElectronico();
        voto.setEleccion(eleccion);
        voto.setCandidato(candidato);
        voto.setMesa(mesa);
        voto.setFechaVoto(LocalDate.now());
        votoRepositorio.save(voto);

        return "Voto registrado exitosamente";
    }
}
