package cl.duoc.nutrivida.citas.repository;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.1.2] P: ¿Para qué existe la tabla agenda_dia si no guarda datos?
 *   R: Es un candado. bloquear() hace INSERT ... ON DUPLICATE KEY UPDATE: crea la fila del
 *      nutricionista y el día, o la toma si ya existe, y en ambos casos la deja bloqueada hasta el
 *      COMMIT. Dos reservas del mismo día con el mismo nutricionista se hacen una después de la
 *      otra.
 *
 * [Simón · IE3.1.2] P: ¿Por qué se bloquea el día y no la cita?
 *   R: Porque la cita nueva todavía no existe: no hay fila que bloquear. Bloquear el día cubre
 *      también citas que se pisan por duración aunque empiecen a distinta hora.
 *
 * [Simón · Experto] P: ¿Por qué una sola sentencia y no INSERT y después SELECT FOR UPDATE?
 *   R: Porque serían dos bloqueos, y dos reservas simultáneas podrían quedar esperándose mutuamente
 *      (deadlock).
 * ==================================================================================
 */

import cl.duoc.nutrivida.citas.model.AgendaDia;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AgendaDiaRepository extends JpaRepository<AgendaDia, AgendaDia.Clave> {

    /**
     * Contrato §5: toma la agenda del nutricionista para ese día hasta el COMMIT. Debe llamarse
     * dentro de un @Transactional, antes de revisar choques y de guardar la cita.
     *
     * Una sola sentencia crea la fila si no existe o la toma si ya existe, y en ambos casos la
     * deja con bloqueo exclusivo. (Insertar si falta y luego SELECT … FOR UPDATE son dos bloqueos
     * y dos reservas simultáneas pueden quedar esperándose: deadlock.)
     */
    @Modifying(flushAutomatically = true)
    @Query(value = """
            INSERT INTO agenda_dia (nutricionista_id, fecha) VALUES (:nutricionistaId, :fecha)
            ON DUPLICATE KEY UPDATE fecha = fecha
            """, nativeQuery = true)
    int bloquear(@Param("nutricionistaId") String nutricionistaId, @Param("fecha") LocalDate fecha);
}
