package com.example.cursos.service;

import com.example.cursos.dto.CursoRequest;
import com.example.cursos.dto.CursoResponse;
import com.example.cursos.exception.RecursoNoEncontradoException;
import com.example.cursos.exception.ReglaNegocioException;
import com.example.cursos.model.Curso;
import com.example.cursos.repository.CursoRepository;
import com.example.cursos.repository.InscripcionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Lógica de negocio de los cursos. El controlador recibe la petición y delega aquí;
 * este servicio aplica las reglas y usa los repositorios (DAO) para leer y guardar.
 */
@Service
public class CursoService {

    private final CursoRepository cursoRepository;
    private final InscripcionRepository inscripcionRepository;

    public CursoService(CursoRepository cursoRepository, InscripcionRepository inscripcionRepository) {
        this.cursoRepository = cursoRepository;
        this.inscripcionRepository = inscripcionRepository;
    }

    /** Lista todos los cursos con sus lugares disponibles. */
    @Transactional(readOnly = true)
    public List<CursoResponse> listar() {
        return cursoRepository.findAll().stream().map(this::aRespuesta).toList();
    }

    /** Devuelve un curso o lanza 404 si no existe. */
    @Transactional(readOnly = true)
    public CursoResponse obtener(Long id) {
        return aRespuesta(buscarEntidad(id));
    }

    @Transactional
    public CursoResponse crear(CursoRequest solicitud) {
        Curso curso = new Curso(solicitud.nombre().trim(), solicitud.descripcion(),
                solicitud.instructor(), solicitud.cupo());
        return aRespuesta(cursoRepository.save(curso));
    }

    /**
     * Edita un curso. Regla: no se puede bajar el cupo por debajo de las personas
     * que ya están inscritas.
     */
    @Transactional
    public CursoResponse actualizar(Long id, CursoRequest solicitud) {
        Curso curso = buscarEntidad(id);
        long inscritos = inscripcionRepository.countByCursoId(id);
        if (solicitud.cupo() < inscritos) {
            throw new ReglaNegocioException("No se puede bajar el cupo a " + solicitud.cupo()
                    + " porque ya hay " + inscritos + " personas inscritas");
        }
        curso.setNombre(solicitud.nombre().trim());
        curso.setDescripcion(solicitud.descripcion());
        curso.setInstructor(solicitud.instructor());
        curso.setCupo(solicitud.cupo());
        return aRespuesta(curso);
    }

    /** Elimina un curso. Regla: solo si no tiene personas inscritas. */
    @Transactional
    public void eliminar(Long id) {
        Curso curso = buscarEntidad(id);
        if (inscripcionRepository.countByCursoId(id) > 0) {
            throw new ReglaNegocioException("No se puede eliminar el curso porque tiene personas inscritas");
        }
        cursoRepository.delete(curso);
    }

    private Curso buscarEntidad(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el curso con id " + id));
    }

    private CursoResponse aRespuesta(Curso curso) {
        return CursoResponse.de(curso, inscripcionRepository.countByCursoId(curso.getId()));
    }
}
