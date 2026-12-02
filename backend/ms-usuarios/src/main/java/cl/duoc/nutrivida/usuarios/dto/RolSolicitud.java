package cl.duoc.nutrivida.usuarios.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Gabriel · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: PATCH /api/usuarios/{id}/rol (ADMIN). nutricionistaId solo para NUTRICIONISTA. Es el
 *      contrato JSON de la API: controla qué entra y qué sale sin exponer la entidad. Validaciones:
 *      @NotBlank, @Pattern, que activa @Valid en el controlador y responden 400 con el detalle por
 *      campo.
 * ==================================================================================
 */

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/** PATCH /api/usuarios/{id}/rol (ADMIN). nutricionistaId solo para NUTRICIONISTA. */
public record RolSolicitud(
        @Schema(example = "NUTRICIONISTA")
        @NotBlank(message = "Selecciona un rol.")
        @Pattern(regexp = Formatos.ROL, message = "El rol no es válido.") String rol,
        @Schema(example = "NUT004") String nutricionistaId) {
}
