package cl.duoc.nutrivida.clinica;

/*
 * [Catalina · IE3.1.2] P: ¿Qué hace esta clase?
 *   R: Es el punto de entrada: @SpringBootApplication activa la configuración automática y el
 *      escaneo de componentes (controller, service, repository) de este paquete.
 * ==================================================================================
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MsClinicaApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsClinicaApplication.class, args);
    }
}
