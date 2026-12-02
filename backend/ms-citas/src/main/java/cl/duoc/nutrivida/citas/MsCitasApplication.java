package cl.duoc.nutrivida.citas;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.1.2] P: ¿Qué hace esta clase?
 *   R: Es el punto de entrada: @SpringBootApplication activa la configuración automática y el
 *      escaneo de componentes (controller, service, repository) de este paquete.
 * ==================================================================================
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MsCitasApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsCitasApplication.class, args);
    }
}
