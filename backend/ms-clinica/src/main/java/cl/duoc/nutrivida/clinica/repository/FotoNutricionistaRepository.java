package cl.duoc.nutrivida.clinica.repository;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · IE3.1.2] P: ¿Qué consultas define y cómo se generan?
 *   R: Extiende JpaRepository, así que ya trae save, findById, findAll y delete. Las que empiezan
 *      con find/exists se derivan del nombre del método; las que tienen @Query llevan JPQL o SQL
 *      escrito.
 * ==================================================================================
 */

import cl.duoc.nutrivida.clinica.model.FotoNutricionista;
import java.time.Instant;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface FotoNutricionistaRepository extends JpaRepository<FotoNutricionista, String> {

    /** Solo id y fecha, sin la imagen: para armar fotoUrl al listar. */
    @Query("select f.nutricionistaId, f.actualizadaEn from FotoNutricionista f")
    List<Object[]> versiones();

    @Query("select f.actualizadaEn from FotoNutricionista f where f.nutricionistaId = ?1")
    Instant version(String nutricionistaId);
}
