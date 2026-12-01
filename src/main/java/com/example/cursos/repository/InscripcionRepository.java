package com.example.cursos.repository;

import com.example.cursos.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * DAO de inscripciones. Contiene las consultas que necesitan las reglas del negocio.
 */
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

    /** ¿Este participante ya está inscrito en este curso? (regla anti duplicados). */
    boolean existsByCursoIdAndParticipanteId(Long cursoId, Long participanteId);

    /** Cuántas personas hay inscritas en un curso (sirve para calcular los cupos disponibles). */
    long countByCursoId(Long cursoId);

    /** Cuántos cursos tiene inscritos un participante. */
    long countByParticipanteId(Long participanteId);

    /** Lista de inscripciones de un curso. */
    List<Inscripcion> findByCursoId(Long cursoId);
}
