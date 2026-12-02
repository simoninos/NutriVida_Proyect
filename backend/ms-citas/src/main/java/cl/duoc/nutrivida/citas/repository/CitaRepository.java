package cl.duoc.nutrivida.citas.repository;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.1.2] P: ¿Por qué no hay SQL en métodos como findByPacienteIdOrderByFechaAscHoraAsc?
 *   R: Son consultas derivadas de Spring Data JPA: Spring lee el nombre y genera SELECT * FROM cita
 *      WHERE paciente_id=? ORDER BY fecha, hora. Devuelve LAS CITAS del paciente (Mis citas), no al
 *      paciente. Cuando el nombre no alcanza, se usa @Query (ver buscar y bloquear).
 *
 * [Simón · IE3.1.2] P: ¿Qué hace bloquear(id) con @Lock(PESSIMISTIC_WRITE)?
 *   R: Genera SELECT ... FOR UPDATE: la fila queda bloqueada hasta el COMMIT. Si la secretaria
 *      confirma mientras el paciente cancela, los dos cambios se hacen de a uno y el segundo ve el
 *      estado que dejó el primero.
 *
 * [Simón · IE3.2.3] P: ¿Cómo funcionan los filtros opcionales de GET /api/citas?
 *   R: En buscar(...), cada condición es (:param is null or campo = :param): si el filtro no viene,
 *      no restringe.
 * ==================================================================================
 */

import cl.duoc.nutrivida.citas.model.Cita;
import cl.duoc.nutrivida.citas.model.EstadoCita;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CitaRepository extends JpaRepository<Cita, String> {

    /** RN-10: citas del nutricionista ese día que ocupan agenda (para choques y disponibilidad). */
    List<Cita> findByNutricionistaIdAndFechaAndEstadoIn(String nutricionistaId, LocalDate fecha,
            Collection<EstadoCita> estados);

    /** GET /api/citas/mias. También sirve para RN-16 (teleconsulta tras una presencial). */
    List<Cita> findByPacienteIdOrderByFechaAscHoraAsc(String pacienteId);

    /** GET /api/citas/agenda: solo las del nutricionista del token. */
    List<Cita> findByNutricionistaIdAndFechaBetweenOrderByFechaAscHoraAsc(String nutricionistaId,
            LocalDate desde, LocalDate hasta);

    /**
     * Lee la cita con bloqueo exclusivo (SELECT … FOR UPDATE) hasta el COMMIT: dos cambios de
     * estado simultáneos sobre la misma cita (la secretaria confirma mientras el paciente cancela)
     * se hacen uno después del otro, y el segundo ve el estado que dejó el primero.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from Cita c where c.id = :id")
    Optional<Cita> bloquear(@Param("id") String id);

    /** GET /api/citas/estadisticas. */
    List<Cita> findByFechaBetween(LocalDate desde, LocalDate hasta);

    /** Para el citaId del comprobante: el enlace vive en cita.pago_id. */
    Optional<Cita> findByPago_Id(String pagoId);

    List<Cita> findByPago_IdIn(Collection<String> pagoIds);

    /**
     * GET /api/citas (SECRETARIA, ADMIN). Cada filtro es opcional: null no restringe, como
     * filtrarCitas de EP2. Ordenadas por fecha y hora.
     */
    @Query("""
            select c from Cita c
            where (:pacienteId is null or c.pacienteId = :pacienteId)
              and (:nutricionistaId is null or c.nutricionistaId = :nutricionistaId)
              and (:estado is null or c.estado = :estado)
              and (:desde is null or c.fecha >= :desde)
              and (:hasta is null or c.fecha <= :hasta)
            order by c.fecha, c.hora
            """)
    List<Cita> buscar(@Param("pacienteId") String pacienteId,
            @Param("nutricionistaId") String nutricionistaId,
            @Param("estado") EstadoCita estado,
            @Param("desde") LocalDate desde,
            @Param("hasta") LocalDate hasta);
}
