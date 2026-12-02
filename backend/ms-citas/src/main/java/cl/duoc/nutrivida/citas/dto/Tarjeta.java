package cl.duoc.nutrivida.citas.dto;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.2.3] P: ¿Por qué existe este DTO y qué valida?
 *   R: Datos de la tarjeta que llegan en POST /api/citas. Solo se usan para validar y simular el
 *      cobro: nunca se guardan. De la tarjeta queda únicamente pago.ultimos4. vencimiento viene
 *      como MM/AA, igual que en el formulario de EP2. Es el contrato JSON de la API: controla qué
 *      entra y qué sale sin exponer la entidad. No lleva validaciones: es de salida (respuesta).
 * ==================================================================================
 */

/**
 * Datos de la tarjeta que llegan en POST /api/citas. Solo se usan para validar y simular el
 * cobro: nunca se guardan. De la tarjeta queda únicamente pago.ultimos4.
 * vencimiento viene como MM/AA, igual que en el formulario de EP2.
 */
public record Tarjeta(String titular, String numero, String vencimiento, String cvv) {

    /** El número no aparece en logs ni en mensajes de error si alguien imprime el objeto. */
    @Override
    public String toString() {
        String digitos = numero == null ? "" : numero.replaceAll("\\D", "");
        String fin = digitos.length() >= 4 ? digitos.substring(digitos.length() - 4) : "";
        return "Tarjeta[titular=" + titular + ", numero=****" + fin + "]";
    }
}
