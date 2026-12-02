package cl.duoc.nutrivida.usuarios.repository;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Gabriel · IE3.1.2] P: ¿Qué consultas define y cómo se generan?
 *   R: Extiende JpaRepository, así que ya trae save, findById, findAll y delete. Consultas propias:
 *      findByCorreo, existsByCorreo, existsByCorreoAndIdNot, existsByRut, existsByRutAndIdNot,
 *      existsByNutricionistaId, existsByNutricionistaIdAndIdNot. Las que empiezan con find/exists
 *      se derivan del nombre del método; las que tienen @Query llevan JPQL o SQL escrito.
 * ==================================================================================
 */

import cl.duoc.nutrivida.usuarios.model.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {

    Optional<Usuario> findByCorreo(String correo);

    // Duplicados (409). Al editar se excluye la propia cuenta.
    boolean existsByCorreo(String correo);
    boolean existsByCorreoAndIdNot(String correo, String id);
    boolean existsByRut(String rut);
    boolean existsByRutAndIdNot(String rut, String id);
    boolean existsByNutricionistaId(String nutricionistaId);
    boolean existsByNutricionistaIdAndIdNot(String nutricionistaId, String id);
}
