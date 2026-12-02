package cl.duoc.nutrivida.clinica.repository;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · IE3.1.2] P: ¿Qué consultas define y cómo se generan?
 *   R: Extiende JpaRepository, así que ya trae save, findById, findAll y delete. Consultas propias:
 *      findFirstByPacienteIdOrderByVigenteDesdeDescIdDesc. Las que empiezan con find/exists se
 *      derivan del nombre del método; las que tienen @Query llevan JPQL o SQL escrito.
 * ==================================================================================
 */

import cl.duoc.nutrivida.clinica.model.PlanAlimentario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanAlimentarioRepository extends JpaRepository<PlanAlimentario, String> {

    /** El vigente: el de vigenteDesde más reciente y, si empatan, el último creado (igual que EP2). */
    Optional<PlanAlimentario> findFirstByPacienteIdOrderByVigenteDesdeDescIdDesc(String pacienteId);
}
