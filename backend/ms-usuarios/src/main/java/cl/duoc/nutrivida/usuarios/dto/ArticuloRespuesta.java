package cl.duoc.nutrivida.usuarios.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Gabriel · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: Consejo con los campos de EP2 (data/semillas/articulos.js). Es el contrato JSON de la API:
 *      controla qué entra y qué sale sin exponer la entidad. No lleva validaciones: es de salida
 *      (respuesta).
 * ==================================================================================
 */

import cl.duoc.nutrivida.usuarios.model.Articulo;
import java.time.LocalDate;

/** Consejo con los campos de EP2 (data/semillas/articulos.js). */
public record ArticuloRespuesta(String id, String titulo, String resumen, String contenido,
        String autorNutricionistaId, LocalDate fecha) {

    public static ArticuloRespuesta de(Articulo a) {
        return new ArticuloRespuesta(a.getId(), a.getTitulo(), a.getResumen(), a.getContenido(),
                a.getAutorNutricionistaId(), a.getFecha());
    }
}
