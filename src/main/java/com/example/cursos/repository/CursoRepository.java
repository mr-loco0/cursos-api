package com.example.cursos.repository;

import com.example.cursos.model.Curso;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

/**
 * DAO (Data Access Object) de cursos: la única capa que habla con la tabla "cursos".
 * JpaRepository ya trae guardar, buscar, listar y borrar sin escribir SQL.
 */
public interface CursoRepository extends JpaRepository<Curso, Long> {

    /**
     * Busca un curso y BLOQUEA su fila hasta terminar la transacción.
     * Así, si dos personas se inscriben al mismo tiempo al último cupo, la segunda espera
     * y encuentra el curso ya lleno (evita que se exceda el cupo).
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from Curso c where c.id = :id")
    Optional<Curso> buscarParaInscribir(@Param("id") Long id);
}
