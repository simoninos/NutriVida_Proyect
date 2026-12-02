package cl.duoc.nutrivida.citas.exception;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.2.3] P: ¿Cómo se convierte un error en respuesta HTTP?
 *   R: 402 de POST /api/citas: el banco simulado rechazó la tarjeta (RN-19). CitaService la lanza
 *      con noRollbackFor, así el pago RECHAZADO queda guardado (contrato §5) pero la cita no se
 *      crea. Las excepciones de negocio llevan su código HTTP (400, 403, 404, 409) y
 *      GlobalExceptionHandler las transforma en el JSON común: timestamp, status, error, mensaje y
 *      ruta.
 * ==================================================================================
 */

import org.springframework.http.HttpStatus;

/**
 * 402 de POST /api/citas: el banco simulado rechazó la tarjeta (RN-19). CitaService la lanza con
 * noRollbackFor, así el pago RECHAZADO queda guardado (contrato §5) pero la cita no se crea.
 */
public class PagoRechazadoException extends ApiException {

    private final String pagoId;

    public PagoRechazadoException(String motivo, String pagoId) {
        super(HttpStatus.PAYMENT_REQUIRED, motivo);
        this.pagoId = pagoId;
    }

    public String getPagoId() { return pagoId; }
}
