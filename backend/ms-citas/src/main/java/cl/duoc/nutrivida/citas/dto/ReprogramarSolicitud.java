package cl.duoc.nutrivida.citas.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: Cuerpo de PATCH /api/citas/{id}/reprogramar (RN-05). Es el contrato JSON de la API: controla
 *      qué entra y qué sale sin exponer la entidad. Validaciones: @NotNull, que activa @Valid en el
 *      controlador y responden 400 con el detalle por campo.
 * ==================================================================================
 */

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

/** Cuerpo de PATCH /api/citas/{id}/reprogramar (RN-05). */
public record ReprogramarSolicitud(
        @NotNull(message = "Elige una fecha.") @Schema(example = "2026-11-23") LocalDate fecha,
        @NotNull(message = "Elige una hora.") @JsonFormat(pattern = "HH:mm")
        @Schema(type = "string", example = "11:00") LocalTime hora) {
}
