package cl.duoc.nutrivida.usuarios.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Gabriel · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: Token del contrato (§3) y la cuenta, para que el frontend arme la sesión sin otra llamada.
 *      expiraEn va en segundos (8 h = 28800). Es el contrato JSON de la API: controla qué entra y
 *      qué sale sin exponer la entidad. No lleva validaciones: es de salida (respuesta).
 * ==================================================================================
 */

/**
 * Token del contrato (§3) y la cuenta, para que el frontend arme la sesión sin otra llamada.
 * expiraEn va en segundos (8 h = 28800).
 */
public record LoginRespuesta(String token, String tipo, long expiraEn, UsuarioRespuesta usuario) {
}
