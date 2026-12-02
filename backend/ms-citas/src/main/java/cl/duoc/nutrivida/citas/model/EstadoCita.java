package cl.duoc.nutrivida.citas.model;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.1.2] P: ¿Qué es EstadoCita?
 *   R: RN-01: estados de una cita. Las transiciones permitidas (RN-02) están en service.ReglasCita.
 *      ATENDIDA, CANCELADA e INASISTENCIA son finales. Es un enum: un conjunto cerrado de valores.
 *      Se guarda como texto en la columna (@Enumerated(EnumType.STRING)), así un cambio de orden no
 *      corrompe los datos.
 * ==================================================================================
 */

/**
 * RN-01: estados de una cita. Las transiciones permitidas (RN-02) están en service.ReglasCita.
 * ATENDIDA, CANCELADA e INASISTENCIA son finales.
 */
public enum EstadoCita {
    PENDIENTE,
    CONFIRMADA,
    ATENDIDA,
    CANCELADA,
    INASISTENCIA;

    /** RN-10: solo las citas pendientes o confirmadas ocupan horario en la agenda. */
    public boolean ocupaAgenda() {
        return this == PENDIENTE || this == CONFIRMADA;
    }
}
