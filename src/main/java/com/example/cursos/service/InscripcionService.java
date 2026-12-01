package com.example.cursos.service;

import com.example.cursos.dto.InscripcionRequest;
import com.example.cursos.dto.InscripcionResponse;
import com.example.cursos.exception.RecursoNoEncontradoException;
import com.example.cursos.exception.ReglaNegocioException;
import com.example.cursos.model.Curso;
import com.example.cursos.model.Inscripcion;
import com.example.cursos.model.Participante;
import com.example.cursos.repository.CursoRepository;
import com.example.cursos.repository.InscripcionRepository;
import com.example.cursos.repository.ParticipanteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Lógica de negocio de las inscripciones: aquí viven las dos reglas que resuelven
 * los problemas del centro de capacitación (inscripciones duplicadas y cursos sin cupo).
 */
@Service
public class InscripcionService {

    private final CursoRepository cursoRepository;
    private final ParticipanteRepository participanteRepository;
    private final InscripcionRepository inscripcionRepository;

    public InscripcionService(CursoRepository cursoRepository,
                              ParticipanteRepository participanteRepository,
                              InscripcionRepository inscripcionRepository) {
        this.cursoRepository = cursoRepository;
        this.participanteRepository = participanteRepository;
        this.inscripcionRepository = inscripcionRepository;
    }

    /**
     * Inscribe a un participante en un curso.
     * Paso 1: busca el curso (bloqueando su fila) y el participante.
     * Paso 2: rechaza si el participante ya está inscrito en ese curso.
     * Paso 3: rechaza si el curso ya llegó a su cupo.
     * Paso 4: guarda la inscripción.
     */
    @Transactional
    public InscripcionResponse inscribir(InscripcionRequest solicitud) {
        Curso curso = cursoRepository.buscarParaInscribir(solicitud.cursoId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el curso con id " + solicitud.cursoId()));
        Participante participante = participanteRepository.findById(solicitud.participanteId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el participante con id " + solicitud.participanteId()));

        if (inscripcionRepository.existsByCursoIdAndParticipanteId(curso.getId(), participante.getId())) {
            throw new ReglaNegocioException(participante.getNombre()
                    + " ya está inscrito en el curso " + curso.getNombre());
        }

        long inscritos = inscripcionRepository.countByCursoId(curso.getId());
        if (inscritos >= curso.getCupo()) {
            throw new ReglaNegocioException("El curso " + curso.getNombre()
                    + " ya no tiene cupos disponibles");
        }

        Inscripcion guardada = inscripcionRepository.save(new Inscripcion(curso, participante));
        return InscripcionResponse.de(guardada);
    }

    /** Lista las inscripciones; si se indica un curso, solo las de ese curso. */
    @Transactional(readOnly = true)
    public List<InscripcionResponse> listar(Long cursoId) {
        List<Inscripcion> inscripciones = (cursoId == null)
                ? inscripcionRepository.findAll()
                : inscripcionRepository.findByCursoId(cursoId);
        return inscripciones.stream().map(InscripcionResponse::de).toList();
    }

    /** Cancela una inscripción (libera el lugar en el curso). */
    @Transactional
    public void cancelar(Long id) {
        if (!inscripcionRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No existe la inscripción con id " + id);
        }
        inscripcionRepository.deleteById(id);
    }
}
