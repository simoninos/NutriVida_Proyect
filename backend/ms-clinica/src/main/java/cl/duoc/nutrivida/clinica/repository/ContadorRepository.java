package cl.duoc.nutrivida.clinica.repository;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · IE3.1.2] P: ¿Qué consultas define y cómo se generan?
 *   R: Extiende JpaRepository, así que ya trae save, findById, findAll y delete. Consultas propias:
 *      bloquear. Las que empiezan con find/exists se derivan del nombre del método; las que tienen
 *      @Query llevan JPQL o SQL escrito.
 * ==================================================================================
 */

import cl.duoc.nutrivida.clinica.model.Contador;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

public interface ContadorRepository extends JpaRepository<Contador, String> {

    /** SELECT … FOR UPDATE: la fila queda tomada hasta el COMMIT. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from Contador c where c.nombre = ?1")
    Optional<Contador> bloquear(String nombre);
}
