package com.votaciones.servicios;

import com.votaciones.biometrico.FingerprintService;
import com.votaciones.modelos.HuellaDactilar;
import com.votaciones.modelos.Votante;
import com.votaciones.repositorios.HuellaRepositorio;
import com.votaciones.repositorios.VotanteRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class HuellaServicio {

    private final HuellaRepositorio huellaRepositorio;
    private final VotanteRepositorio votanteRepositorio;

    private FingerprintService lector;

    /** Retorna el lector, inicializándolo la primera vez (lazy). */
    private synchronized FingerprintService getLector() throws Exception {
        if (lector == null) {
            lector = new FingerprintService();
        }
        return lector;
    }

    /**
     * Captura una huella del lector y la asocia al votante.
     * Si ya tenía huella, actualiza los bytes almacenados.
     */
    @Transactional
    public void registrarHuella(Integer idVotante) throws Exception {
        Votante votante = votanteRepositorio.findById(idVotante)
                .orElseThrow(() -> new RuntimeException("Votante no encontrado con id: " + idVotante));

        byte[] bytes = getLector().capturarHuella();

        HuellaDactilar huella = votante.getHuellaDactilar();
        if (huella == null) {
            huella = new HuellaDactilar();
        }
        huella.setPatronBiometrico(bytes);
        huella.setCalidadMuestra(80.0f);

        HuellaDactilar guardada = huellaRepositorio.save(huella);
        votante.setHuellaDactilar(guardada);
        votanteRepositorio.save(votante);
    }

    /**
     * Captura una huella del lector y la compara (1:1) contra la del votante.
     * Retorna true si coincide, false si no.
     * Lanza excepción si el votante no tiene huella registrada.
     */
    @Transactional
    public boolean verificarHuella(Integer idVotante) throws Exception {
        Votante votante = votanteRepositorio.findById(idVotante)
                .orElseThrow(() -> new RuntimeException("Votante no encontrado con id: " + idVotante));

        if (votante.getHuellaDactilar() == null) {
            throw new RuntimeException("El votante no tiene huella dactilar registrada.");
        }

        byte[] guardada   = votante.getHuellaDactilar().getPatronBiometrico();
        byte[] capturada  = getLector().capturarHuella();

        return getLector().comparar(capturada, guardada);
    }

    /** Verifica si el lector está conectado. */
    public boolean lectorDisponible() {
        try {
            getLector();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
