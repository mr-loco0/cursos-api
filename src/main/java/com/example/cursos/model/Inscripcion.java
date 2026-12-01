package com.example.cursos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.time.LocalDateTime;

/**
 * Entidad del modelo que une un Participante con un Curso (cada inscripción apunta a un curso y a un participante).
 * La restricción única (curso, participante) hace que la propia base de datos impida
 * una inscripción duplicada, aunque falle alguna validación del código.
 */
@Entity
@Table(name = "inscripciones",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_inscripcion_curso_participante",
                columnNames = {"curso_id", "participante_id"}))
public class Inscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "curso_id")
    private Curso curso;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "participante_id")
    private Participante participante;

    @Column(nullable = false)
    private LocalDateTime fechaInscripcion;

    /** Constructor vacío requerido por JPA. */
    protected Inscripcion() {
    }

    public Inscripcion(Curso curso, Participante participante) {
        this.curso = curso;
        this.participante = participante;
        this.fechaInscripcion = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Curso getCurso() {
        return curso;
    }

    public Participante getParticipante() {
        return participante;
    }

    public LocalDateTime getFechaInscripcion() {
        return fechaInscripcion;
    }
}
