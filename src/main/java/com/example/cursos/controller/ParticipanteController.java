package com.example.cursos.controller;

import com.example.cursos.dto.ParticipanteRequest;
import com.example.cursos.dto.ParticipanteResponse;
import com.example.cursos.service.ParticipanteService;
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

/** Ventanilla REST de participantes (/api/participantes). */
@RestController
@RequestMapping("/api/participantes")
public class ParticipanteController {

    private final ParticipanteService participanteService;

    public ParticipanteController(ParticipanteService participanteService) {
        this.participanteService = participanteService;
    }

    @GetMapping
    public List<ParticipanteResponse> listar() {
        return participanteService.listar();
    }

    @GetMapping("/{id}")
    public ParticipanteResponse obtener(@PathVariable Long id) {
        return participanteService.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ParticipanteResponse crear(@Valid @RequestBody ParticipanteRequest solicitud) {
        return participanteService.crear(solicitud);
    }

    @PutMapping("/{id}")
    public ParticipanteResponse actualizar(@PathVariable Long id, @Valid @RequestBody ParticipanteRequest solicitud) {
        return participanteService.actualizar(id, solicitud);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        participanteService.eliminar(id);
    }
}
