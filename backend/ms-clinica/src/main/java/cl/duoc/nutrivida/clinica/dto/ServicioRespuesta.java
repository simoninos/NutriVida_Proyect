package cl.duoc.nutrivida.clinica.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: Un servicio con los mismos campos que serviciosSemilla de EP2. ms-citas lee codigo, tipo,
 *      nombre, duracionMin, modalidad, precio y activo (contrato, integracion-ep3.md §7.3). cupoMax
 *      solo viaja en los talleres, como en EP2. Es el contrato JSON de la API: controla qué entra y
 *      qué sale sin exponer la entidad. No lleva validaciones: es de salida (respuesta).
 * ==================================================================================
 */

import cl.duoc.nutrivida.clinica.model.Servicio;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Un servicio con los mismos campos que serviciosSemilla de EP2. ms-citas lee codigo, tipo,
 * nombre, duracionMin, modalidad, precio y activo (contrato, integracion-ep3.md §7.3).
 * cupoMax solo viaja en los talleres, como en EP2.
 */
public record ServicioRespuesta(String codigo, String tipo, String nombre, Integer duracionMin, String modalidad,
        Integer precio, String descripcion, Boolean destacado,
        @JsonInclude(JsonInclude.Include.NON_NULL) Integer cupoMax, Boolean activo) {

    public static ServicioRespuesta de(Servicio s) {
        return new ServicioRespuesta(s.getCodigo(), s.getTipo(), s.getNombre(), s.getDuracionMin(), s.getModalidad(),
                s.getPrecio(), s.getDescripcion(), s.getDestacado(), s.getCupoMax(), s.getActivo());
    }
}
