package cl.duoc.nutrivida.usuarios.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Gabriel · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: POST /api/auth/login. Es el contrato JSON de la API: controla qué entra y qué sale sin
 *      exponer la entidad. Validaciones: @NotBlank, que activa @Valid en el controlador y responden
 *      400 con el detalle por campo.
 * ==================================================================================
 */

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/** POST /api/auth/login. */
public record LoginSolicitud(
        @Schema(example = "javiera.soto@correo.cl")
        @NotBlank(message = "Ingresa el correo.") String correo,
        @Schema(example = "Paciente2026!")
        @NotBlank(message = "Ingresa la contraseña.") String clave) {
}
