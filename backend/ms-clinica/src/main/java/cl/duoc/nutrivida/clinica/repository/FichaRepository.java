package cl.duoc.nutrivida.clinica.repository;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · IE3.1.2] P: ¿Qué consultas define y cómo se generan?
 *   R: Extiende JpaRepository, así que ya trae save, findById, findAll y delete. Consultas propias:
 *      findByNutricionistaIdOrderByPacienteIdAsc, findAllByOrderByPacienteIdAsc. Las que empiezan
 *      con find/exists se derivan del nombre del método; las que tienen @Query llevan JPQL o SQL
 *      escrito.
 * ==================================================================================
 */

import cl.duoc.nutrivida.clinica.model.Ficha;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FichaRepository extends JpaRepository<Ficha, String> {

    List<Ficha> findByNutricionistaIdOrderByPacienteIdAsc(String nutricionistaId);

    List<Ficha> findAllByOrderByPacienteIdAsc();
}
