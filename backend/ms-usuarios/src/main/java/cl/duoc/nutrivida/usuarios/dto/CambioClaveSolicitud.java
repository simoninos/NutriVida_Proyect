package cl.duoc.nutrivida.usuarios.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Gabriel · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: PUT /api/usuarios/{id}/clave: solo el propio usuario, con su clave actual. Es el contrato
 *      JSON de la API: controla qué entra y qué sale sin exponer la entidad. Validaciones:
 *      @NotBlank, @Pattern, que activa @Valid en el controlador y responden 400 con el detalle por
 *      campo.
 * ==================================================================================
 */

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/** PUT /api/usuarios/{id}/clave: solo el propio usuario, con su clave actual. */
public record CambioClaveSolicitud(
        @Schema(example = "Paciente2026!")
        @NotBlank(message = "Ingresa tu contraseña actual.") String claveActual,
        @Schema(example = "Nueva2026!")
        @NotBlank(message = "Ingresa una contraseña.")
        @Pattern(regexp = Formatos.CLAVE, message = Formatos.MSJ_CLAVE) String claveNueva) {
}
