package cl.duoc.nutrivida.usuarios.model;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Gabriel · IE3.1.2] P: ¿Qué es Rol?
 *   R: Roles del contrato (§3). El JWT los lleva como texto y Spring los ve como ROLE_X. Es un
 *      enum: un conjunto cerrado de valores. Se guarda como texto en la columna
 *      (@Enumerated(EnumType.STRING)), así un cambio de orden no corrompe los datos.
 * ==================================================================================
 */

/** Roles del contrato (§3). El JWT los lleva como texto y Spring los ve como ROLE_X. */
public enum Rol {
    ADMIN, SECRETARIA, NUTRICIONISTA, PACIENTE
}
