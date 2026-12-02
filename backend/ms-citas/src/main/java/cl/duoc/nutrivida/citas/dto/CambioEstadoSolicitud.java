package cl.duoc.nutrivida.citas.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: Cuerpo de PATCH /api/citas/{id}/estado. Es el contrato JSON de la API: controla qué entra y
 *      qué sale sin exponer la entidad. Validaciones: @NotNull, que activa @Valid en el controlador
 *      y responden 400 con el detalle por campo.
 * ==================================================================================
 */

import cl.duoc.nutrivida.citas.model.EstadoCita;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

/** Cuerpo de PATCH /api/citas/{id}/estado. */
public record CambioEstadoSolicitud(
        @NotNull(message = "Indica el nuevo estado.") @Schema(example = "CONFIRMADA") EstadoCita estado) {
}
