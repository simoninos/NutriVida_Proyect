package cl.duoc.nutrivida.citas.client;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.2.4] P: ¿Para qué sirve este cliente entre microservicios?
 *   R: ms-clinica no entregó el horario o el catálogo (ver ServicioNoDisponibleException). ms-citas
 *      se comunica por REST con los otros microservicios; si no responden, el error termina en 503.
 * ==================================================================================
 */

/** ms-clinica no entregó el horario o el catálogo (ver ServicioNoDisponibleException). */
public class ClinicaNoDisponibleException extends ServicioNoDisponibleException {

    public static final String MENSAJE =
            "No pudimos consultar el horario de la clínica. Intenta nuevamente en unos minutos.";

    public ClinicaNoDisponibleException(String detalle, boolean permiteRespaldo, Throwable causa) {
        super(MENSAJE, detalle, permiteRespaldo, causa);
    }
}
