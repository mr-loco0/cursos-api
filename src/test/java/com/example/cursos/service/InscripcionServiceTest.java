package com.example.cursos.service;

import com.example.cursos.dto.CursoRequest;
import com.example.cursos.dto.CursoResponse;
import com.example.cursos.dto.InscripcionRequest;
import com.example.cursos.dto.ParticipanteRequest;
import com.example.cursos.dto.ParticipanteResponse;
import com.example.cursos.exception.RecursoNoEncontradoException;
import com.example.cursos.exception.ReglaNegocioException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Pruebas de funcionamiento de las reglas del negocio (con una base de datos en memoria).
 * Cada prueba se ejecuta dentro de una transacción que se deshace al terminar,
 * así no quedan datos de prueba guardados.
 */
@SpringBootTest
@Transactional
class InscripcionServiceTest {

    @Autowired
    private CursoService cursoService;

    @Autowired
    private ParticipanteService participanteService;

    @Autowired
    private InscripcionService inscripcionService;

    private CursoResponse crearCurso(int cupo) {
        return cursoService.crear(new CursoRequest("Curso de prueba", "Descripción", "Instructor", cupo));
    }

    private ParticipanteResponse crearParticipante(String correo) {
        return participanteService.crear(new ParticipanteRequest("Participante " + correo, correo));
    }

    @Test
    void inscribirDisminuyeLosCuposDisponibles() {
        CursoResponse curso = crearCurso(2);
        ParticipanteResponse persona = crearParticipante("uno@prueba.com");

        inscripcionService.inscribir(new InscripcionRequest(curso.id(), persona.id()));

        CursoResponse actualizado = cursoService.obtener(curso.id());
        assertEquals(1, actualizado.inscritos());
        assertEquals(1, actualizado.cuposDisponibles());
    }

    @Test
    void noPermiteInscripcionDuplicada() {
        CursoResponse curso = crearCurso(5);
        ParticipanteResponse persona = crearParticipante("dos@prueba.com");
        inscripcionService.inscribir(new InscripcionRequest(curso.id(), persona.id()));

        assertThrows(ReglaNegocioException.class,
                () -> inscripcionService.inscribir(new InscripcionRequest(curso.id(), persona.id())));
    }

    @Test
    void noPermiteExcederElCupo() {
        CursoResponse curso = crearCurso(1);
        ParticipanteResponse primero = crearParticipante("tres@prueba.com");
        ParticipanteResponse segundo = crearParticipante("cuatro@prueba.com");
        inscripcionService.inscribir(new InscripcionRequest(curso.id(), primero.id()));

        assertThrows(ReglaNegocioException.class,
                () -> inscripcionService.inscribir(new InscripcionRequest(curso.id(), segundo.id())));
    }

    @Test
    void cancelarLiberaUnLugar() {
        CursoResponse curso = crearCurso(1);
        ParticipanteResponse persona = crearParticipante("cinco@prueba.com");
        Long idInscripcion = inscripcionService
                .inscribir(new InscripcionRequest(curso.id(), persona.id())).id();

        inscripcionService.cancelar(idInscripcion);

        assertEquals(1, cursoService.obtener(curso.id()).cuposDisponibles());
    }

    @Test
    void noPermiteCorreoRepetido() {
        crearParticipante("seis@prueba.com");

        assertThrows(ReglaNegocioException.class, () -> crearParticipante("SEIS@prueba.com"));
    }

    @Test
    void rechazaInscribirEnCursoInexistente() {
        ParticipanteResponse persona = crearParticipante("siete@prueba.com");

        assertThrows(RecursoNoEncontradoException.class,
                () -> inscripcionService.inscribir(new InscripcionRequest(999999L, persona.id())));
    }
}
