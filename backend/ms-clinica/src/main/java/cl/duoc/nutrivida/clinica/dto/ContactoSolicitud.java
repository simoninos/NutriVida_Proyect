package cl.duoc.nutrivida.clinica.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: Cuerpo de POST /api/contactos. Reglas y mensajes de validarContacto (EP2). Es el contrato
 *      JSON de la API: controla qué entra y qué sale sin exponer la entidad. No lleva validaciones:
 *      es de salida (respuesta).
 * ==================================================================================
 */

import io.swagger.v3.oas.annotations.media.Schema;

/** Cuerpo de POST /api/contactos. Reglas y mensajes de validarContacto (EP2). */
public record ContactoSolicitud(
        @Schema(example = "Ana Pérez") String nombre,
        @Schema(example = "ana.perez@ejemplo.cl") String correo,
        @Schema(example = "+56 9 1234 5678") String telefono,
        @Schema(example = "Planes y precios", allowableValues = {"Consulta general", "Agendamiento de horas", "Planes y precios", "Talleres grupales", "Otro"}) String motivo,
        @Schema(example = "¿Tienen planes para deportistas de fin de semana?") String mensaje) {
}
