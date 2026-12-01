package com.example.cursos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad del modelo: un curso de capacitación con un cupo máximo de participantes.
 * Cada objeto Curso corresponde a una fila de la tabla "cursos".
 * Los atributos son privados (encapsulamiento) y se acceden con getters y setters.
 */
@Entity
@Table(name = "cursos")
public class Curso {

    /** Identificador único, generado automáticamente por la base de datos. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @Column(length = 120)
    private String instructor;

    /** Número máximo de participantes que pueden inscribirse. */
    @Column(nullable = false)
    private int cupo;

    /** Constructor vacío requerido por JPA para crear objetos desde la base de datos. */
    protected Curso() {
    }

    public Curso(String nombre, String descripcion, String instructor, int cupo) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.instructor = instructor;
        this.cupo = cupo;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public int getCupo() {
        return cupo;
    }

    public void setCupo(int cupo) {
        this.cupo = cupo;
    }
}
