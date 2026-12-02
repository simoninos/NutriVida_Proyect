package cl.duoc.nutrivida.clinica.repository;

/*
 * [Catalina · IE3.1.2] P: ¿Qué consultas define y cómo se generan?
 *   R: Extiende JpaRepository, así que ya trae save, findById, findAll y delete. Las que empiezan
 *      con find/exists se derivan del nombre del método; las que tienen @Query llevan JPQL o SQL
 *      escrito.
 * ==================================================================================
 */

import cl.duoc.nutrivida.clinica.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicioRepository extends JpaRepository<Servicio, String> { }
