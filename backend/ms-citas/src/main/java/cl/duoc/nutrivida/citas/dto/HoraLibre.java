package cl.duoc.nutrivida.citas.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: Una hora libre de la agenda rápida del Inicio (GET /api/disponibilidad/proximas). Es el
 *      contrato JSON de la API: controla qué entra y qué sale sin exponer la entidad. No lleva
 *      validaciones: es de salida (respuesta).
 * ==================================================================================
 */

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.time.LocalTime;

/** Una hora libre de la agenda rápida del Inicio (GET /api/disponibilidad/proximas). */
public record HoraLibre(
        @Schema(example = "NUT003") String nutricionistaId,
        @Schema(example = "2026-11-16") LocalDate fecha,
        @JsonFormat(pattern = "HH:mm") @Schema(type = "string", example = "08:00") LocalTime hora) {
}
