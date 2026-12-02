package cl.duoc.nutrivida.citas.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: GET /api/citas/estadisticas (RN-27, S-09). Misma forma que en EP2: el panel del admin no
 *      cambia entre modo local y modo API. Es el contrato JSON de la API: controla qué entra y qué
 *      sale sin exponer la entidad. No lleva validaciones: es de salida (respuesta).
 * ==================================================================================
 */

import java.time.LocalDate;
import java.util.List;

/**
 * GET /api/citas/estadisticas (RN-27, S-09). Misma forma que en EP2: el panel del admin
 * no cambia entre modo local y modo API.
 */
public record Estadisticas(
        int total,
        int atendidas,
        int inasistencias,
        double tasaInasistencia,
        List<PorNutricionista> porNutricionista,
        List<PorSemana> porSemana) {

    public record PorNutricionista(String nutricionistaId, int total) { }

    /** semana es el lunes de esa semana. */
    public record PorSemana(LocalDate semana, int total) { }
}
