package com.example.cursos.controller;

import com.example.cursos.dto.InscripcionRequest;
import com.example.cursos.dto.InscripcionResponse;
import com.example.cursos.service.InscripcionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Ventanilla REST de inscripciones (/api/inscripciones). */
@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController {

    private final InscripcionService inscripcionService;

    public InscripcionController(InscripcionService inscripcionService) {
        this.inscripcionService = inscripcionService;
    }

    /** GET /api/inscripciones o /api/inscripciones?cursoId=1 : lista (opcionalmente de un solo curso). */
    @GetMapping
    public List<InscripcionResponse> listar(@RequestParam(required = false) Long cursoId) {
        return inscripcionService.listar(cursoId);
    }

    /** POST /api/inscripciones : inscribe a un participante (409 si está duplicada o el curso está lleno). */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InscripcionResponse inscribir(@Valid @RequestBody InscripcionRequest solicitud) {
        return inscripcionService.inscribir(solicitud);
    }

    /** DELETE /api/inscripciones/{id} : cancela la inscripción. */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelar(@PathVariable Long id) {
        inscripcionService.cancelar(id);
    }
}
