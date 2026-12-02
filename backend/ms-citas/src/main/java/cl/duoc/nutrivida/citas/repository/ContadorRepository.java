package cl.duoc.nutrivida.citas.repository;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.1.2] P: ¿Qué consultas define y cómo se generan?
 *   R: Extiende JpaRepository, así que ya trae save, findById, findAll y delete. Consultas propias:
 *      bloquear. Las que empiezan con find/exists se derivan del nombre del método; las que tienen
 *      @Query llevan JPQL o SQL escrito.
 * ==================================================================================
 */

import cl.duoc.nutrivida.citas.model.Contador;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ContadorRepository extends JpaRepository<Contador, String> {

    /** SELECT … FOR UPDATE: la fila queda bloqueada hasta el COMMIT de quien pidió el número. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from Contador c where c.nombre = :nombre")
    Optional<Contador> bloquear(@Param("nombre") String nombre);
}
