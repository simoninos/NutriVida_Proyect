package cl.duoc.nutrivida.usuarios.repository;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Gabriel · IE3.1.2] P: ¿Qué consultas define y cómo se generan?
 *   R: Extiende JpaRepository, así que ya trae save, findById, findAll y delete. Consultas propias:
 *      findAllByOrderByFechaDesc. Las que empiezan con find/exists se derivan del nombre del
 *      método; las que tienen @Query llevan JPQL o SQL escrito.
 * ==================================================================================
 */

import cl.duoc.nutrivida.usuarios.model.Articulo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticuloRepository extends JpaRepository<Articulo, String> {

    /** Del más reciente al más antiguo, como en EP2. */
    List<Articulo> findAllByOrderByFechaDesc();
}
