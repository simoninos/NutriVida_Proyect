package cl.duoc.nutrivida.clinica.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: Medición con los campos de medicionesSemilla de EP2. Es el contrato JSON de la API: controla
 *      qué entra y qué sale sin exponer la entidad. No lleva validaciones: es de salida
 *      (respuesta).
 * ==================================================================================
 */

import cl.duoc.nutrivida.clinica.model.Medicion;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Medición con los campos de medicionesSemilla de EP2. */
public record MedicionRespuesta(String id, String pacienteId, String nutricionistaId, LocalDate fecha,
        BigDecimal pesoKg, BigDecimal tallaCm, BigDecimal cinturaCm, BigDecimal caderaCm, BigDecimal grasaPct,
        String notas) {

    public static MedicionRespuesta de(Medicion m) {
        return new MedicionRespuesta(m.getId(), m.getPacienteId(), m.getNutricionistaId(), m.getFecha(),
                m.getPesoKg(), m.getTallaCm(), m.getCinturaCm(), m.getCaderaCm(), m.getGrasaPct(), m.getNotas());
    }
}
