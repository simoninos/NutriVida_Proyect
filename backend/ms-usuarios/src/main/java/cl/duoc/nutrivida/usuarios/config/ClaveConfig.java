package cl.duoc.nutrivida.usuarios.config;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Gabriel · IE3.3.4] P: ¿Qué hace BCrypt y por qué no se puede desencriptar?
 *   R: Es un hash de un solo sentido, con sal aleatoria por contraseña y lento a propósito (factor
 *      de costo 10). La sal hace inútiles las tablas precalculadas. El login no descifra: usa
 *      matches().
 * ==================================================================================
 */

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/** BCrypt para las contraseñas (G-31). En la base solo queda el hash de 60 caracteres. */
@Configuration
public class ClaveConfig {

    @Bean
    public PasswordEncoder codificadorClaves() {
        return new BCryptPasswordEncoder();
    }
}
