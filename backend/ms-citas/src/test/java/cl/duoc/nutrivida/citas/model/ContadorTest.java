package cl.duoc.nutrivida.citas.model;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · Pruebas] P: ¿Qué verifica ContadorTest.java?
 *   R: Comprueba: siguiente() avanza de a uno desde el último entregado (C0005 → C0006 → C0007)
 *
 * [Simón · Pruebas] P: ¿Qué tipo de prueba es y cómo la corro?
 *   R: Prueba de repositorio o de lógica pura, sin servidor web. Comando (en la carpeta del
 *      servicio): .\mvnw test -Dtest=ContadorTest
 * ==================================================================================
 */

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** El correlativo de IDs: cada llamada entrega el número siguiente y lo deja guardado. */
class ContadorTest {

    @Test
    @DisplayName("siguiente() avanza de a uno desde el último entregado (C0005 → C0006 → C0007)")
    void avanzaDeAUno() {
        Contador citas = new Contador(Contador.CITA, 5);
        assertThat(citas.siguiente()).isEqualTo(6);
        assertThat(citas.siguiente()).isEqualTo(7);
        assertThat(citas.getUltimo()).isEqualTo(7);
        assertThat(citas.getNombre()).isEqualTo("CITA");
    }
}
