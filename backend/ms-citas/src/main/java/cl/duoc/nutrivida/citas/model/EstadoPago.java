package cl.duoc.nutrivida.citas.model;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.1.2] P: ¿Qué es EstadoPago?
 *   R: RN-19: un pago se aprueba o se rechaza. RN-08: al cancelar la cita, el pago aprobado pasa a
 *      REEMBOLSADO. Solo los APROBADOS suman en el total recaudado (RN-27). Es un enum: un conjunto
 *      cerrado de valores. Se guarda como texto en la columna (@Enumerated(EnumType.STRING)), así
 *      un cambio de orden no corrompe los datos.
 * ==================================================================================
 */

/**
 * RN-19: un pago se aprueba o se rechaza. RN-08: al cancelar la cita, el pago aprobado pasa
 * a REEMBOLSADO. Solo los APROBADOS suman en el total recaudado (RN-27).
 */
public enum EstadoPago {
    APROBADO,
    RECHAZADO,
    REEMBOLSADO
}
