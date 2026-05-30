package com.votaciones.servicios;

import com.votaciones.modelos.Votante;
import com.votaciones.repositorios.HuellaRepositorio;
import com.votaciones.repositorios.VotanteRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// ══════════════════════════════════════════════════════════════
//  VotanteServicio — todo lo relacionado con los votantes
// ══════════════════════════════════════════════════════════════
@Service
@RequiredArgsConstructor
public class VotanteServicio {

    private final VotanteRepositorio votanteRepositorio;
    private final HuellaRepositorio huellaRepositorio;

    // Listar todos los votantes
    public List<Votante> listarTodos() {
        return votanteRepositorio.findAll();
    }

    // Buscar un votante por su ID
    public Votante buscarPorId(Integer id) {
        return votanteRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Votante no encontrado con id: " + id));
    }

    // Buscar un votante por su cédula
    public Votante buscarPorCedula(String cedula) {
        return votanteRepositorio.findByCedulaDni(cedula)
                .orElseThrow(() -> new RuntimeException("Votante no encontrado con cédula: " + cedula));
    }

    // Guardar un nuevo votante
    @Transactional
    public Votante guardar(Votante votante) {
        if (votanteRepositorio.existsByCedulaDni(votante.getCedulaDni())) {
            throw new RuntimeException("Ya existe un votante con esa cédula");
        }
        return votanteRepositorio.save(votante);
    }

    // Actualizar un votante existente
    @Transactional
    public Votante actualizar(Integer idVotante, Votante votanteActualizado) {
        Votante votante = votanteRepositorio.findById(idVotante)
                .orElseThrow(() -> new RuntimeException("Votante no encontrado con id: " + idVotante));

        // Actualizar datos básicos
        votante.setNombre(votanteActualizado.getNombre());
        votante.setApellido(votanteActualizado.getApellido());

        // Si la cédula cambió, verificar que no exista otra con ese número
        if (!votante.getCedulaDni().equals(votanteActualizado.getCedulaDni())) {
            if (votanteRepositorio.existsByCedulaDni(votanteActualizado.getCedulaDni())) {
                throw new RuntimeException("Ya existe otro votante con esa cédula");
            }
            votante.setCedulaDni(votanteActualizado.getCedulaDni());
        }

        return votanteRepositorio.save(votante);
    }

    // Eliminar un votante y su huella asociada
    @Transactional
    public void eliminar(Integer idVotante) {
        Votante votante = votanteRepositorio.findById(idVotante)
                .orElseThrow(() -> new RuntimeException("Votante no encontrado con id: " + idVotante));

        // Eliminar la huella asociada si existe
        if (votante.getHuellaDactilar() != null) {
            huellaRepositorio.delete(votante.getHuellaDactilar());
        }

        // Eliminar el votante
        votanteRepositorio.delete(votante);
    }
}
