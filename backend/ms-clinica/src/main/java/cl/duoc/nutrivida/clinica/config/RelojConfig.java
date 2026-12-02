package cl.duoc.nutrivida.clinica.config;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · IE3.1.2] P: ¿Qué configura esta clase?
 *   R: "Hoy" en la zona de la clínica. Las pruebas lo cambian por un reloj fijo. Es una clase
 *      @Configuration: crea beans que Spring inyecta en otras clases.
 * ==================================================================================
 */

import java.time.Clock;
import java.time.ZoneId;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** "Hoy" en la zona de la clínica. Las pruebas lo cambian por un reloj fijo. */
@Configuration
public class RelojConfig {

    @Bean
    public Clock reloj() {
        return Clock.system(ZoneId.of("America/Santiago"));
    }
}
