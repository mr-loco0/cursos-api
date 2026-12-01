package com.example.cursos.controller;

import com.example.cursos.dto.CursoRequest;
import com.example.cursos.dto.CursoResponse;
import com.example.cursos.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Ventanilla REST de cursos (/api/cursos). Solo recibe la petición, valida los datos
 * y delega el trabajo al servicio; no contiene reglas de negocio.
 */
@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    /** GET /api/cursos : lista de cursos con lugares disponibles. */
    @GetMapping
    public List<CursoResponse> listar() {
        return cursoService.listar();
    }

    /** GET /api/cursos/{id} : un curso. */
    @GetMapping("/{id}")
    public CursoResponse obtener(@PathVariable Long id) {
        return cursoService.obtener(id);
    }

    /** POST /api/cursos : crea un curso (responde 201). */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CursoResponse crear(@Valid @RequestBody CursoRequest solicitud) {
        return cursoService.crear(solicitud);
    }

    /** PUT /api/cursos/{id} : edita un curso. */
    @PutMapping("/{id}")
    public CursoResponse actualizar(@PathVariable Long id, @Valid @RequestBody CursoRequest solicitud) {
        return cursoService.actualizar(id, solicitud);
    }

    /** DELETE /api/cursos/{id} : elimina un curso (responde 204). */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        cursoService.eliminar(id);
    }
}
