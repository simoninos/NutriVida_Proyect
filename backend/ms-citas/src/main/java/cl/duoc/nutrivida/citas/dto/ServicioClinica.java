package cl.duoc.nutrivida.citas.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: Un servicio del catálogo, tal como lo entrega ms-clinica (GET /api/servicios). Son los
 *      mismos campos que serviciosSemilla de EP2; ms-citas usa solo estos y no lee el resto
 *      (descripción, cupoMax…). duracionMin es null en los planes, que no se agendan como una sola
 *      cita. Es el contrato JSON de la API: controla qué entra y qué sale sin exponer la entidad.
 *      No lleva validaciones: es de salida (respuesta).
 * ==================================================================================
 */

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Un servicio del catálogo, tal como lo entrega ms-clinica (GET /api/servicios). Son los mismos
 * campos que serviciosSemilla de EP2; ms-citas usa solo estos y no lee el resto (descripción,
 * cupoMax…). duracionMin es null en los planes, que no se agendan como una sola cita.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ServicioClinica(String codigo, String tipo, String nombre, Integer duracionMin, String modalidad,
        Integer precio, Boolean activo) {

    /** Igual que EP2 (citasService.js): "Presencial" y "Presencial (grupo)" son presenciales. */
    public boolean esPresencial() {
        return modalidad != null && modalidad.startsWith("Presencial");
    }

    /** Si ms-clinica no envía "activo", el servicio cuenta como activo (el catálogo público lista los activos). */
    public boolean estaActivo() {
        return !Boolean.FALSE.equals(activo);
    }
}
