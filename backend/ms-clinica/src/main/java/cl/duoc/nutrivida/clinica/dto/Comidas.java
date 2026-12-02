package cl.duoc.nutrivida.clinica.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: Las 5 comidas del plan, como en EP2 (COMIDAS_PLAN). Es el contrato JSON de la API: controla
 *      qué entra y qué sale sin exponer la entidad. No lleva validaciones: es de salida
 *      (respuesta).
 * ==================================================================================
 */

import io.swagger.v3.oas.annotations.media.Schema;

/** Las 5 comidas del plan, como en EP2 (COMIDAS_PLAN). */
public record Comidas(
        @Schema(example = "Avena con fruta y yogur natural.") String desayuno,
        @Schema(example = "Una fruta y 10 almendras.") String colacion,
        @Schema(example = "Legumbres con ensalada y arroz integral.") String almuerzo,
        @Schema(example = "Pan integral con palta y té.") String once,
        @Schema(example = "Verduras salteadas con huevo.") String cena) {
}
