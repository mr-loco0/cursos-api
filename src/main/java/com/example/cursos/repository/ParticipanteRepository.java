package com.example.cursos.repository;

import com.example.cursos.model.Participante;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * DAO de participantes. Spring genera el SQL a partir del nombre de cada método.
 */
public interface ParticipanteRepository extends JpaRepository<Participante, Long> {

    /** ¿Ya existe alguien con este correo? (sin distinguir mayúsculas). */
    boolean existsByCorreoIgnoreCase(String correo);

    /** Igual que el anterior, pero ignorando a un participante (sirve al editar sus datos). */
    boolean existsByCorreoIgnoreCaseAndIdNot(String correo, Long id);
}
