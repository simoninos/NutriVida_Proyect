package cl.duoc.nutrivida.usuarios.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Gabriel · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: PATCH /api/usuarios/{id}/estado (ADMIN). Es el contrato JSON de la API: controla qué entra y
 *      qué sale sin exponer la entidad. Validaciones: @NotNull, que activa @Valid en el controlador
 *      y responden 400 con el detalle por campo.
 * ==================================================================================
 */

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

/** PATCH /api/usuarios/{id}/estado (ADMIN). */
public record EstadoSolicitud(
        @Schema(example = "false") @NotNull(message = "Indica si la cuenta queda activa.") Boolean activo) {
}
