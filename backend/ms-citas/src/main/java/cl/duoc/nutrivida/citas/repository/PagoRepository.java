package cl.duoc.nutrivida.citas.repository;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.1.2] P: ¿Qué consultas define y cómo se generan?
 *   R: Extiende JpaRepository, así que ya trae save, findById, findAll y delete. Las que empiezan
 *      con find/exists se derivan del nombre del método; las que tienen @Query llevan JPQL o SQL
 *      escrito.
 * ==================================================================================
 */

import cl.duoc.nutrivida.citas.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PagoRepository extends JpaRepository<Pago, String> { }
