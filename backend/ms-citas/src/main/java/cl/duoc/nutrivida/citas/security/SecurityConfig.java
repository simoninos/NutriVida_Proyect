package cl.duoc.nutrivida.citas.security;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Todos · IE3.3.4] P: ¿Qué significa STATELESS?
 *   R: Que el servidor no guarda sesiones en memoria: cada petición trae su JWT y el filtro lo
 *      valida. La sesión vive en el navegador (localStorage). Por eso cualquier microservicio puede
 *      validar el token por su cuenta.
 *
 * [Todos · IE3.3.4] P: ¿Por qué está desactivado CSRF?
 *   R: CSRF aprovecha las cookies que el navegador manda solo. Aquí el token va en el header
 *      Authorization, que el navegador no agrega por su cuenta, así que ese ataque no aplica.
 *
 * [Todos · IE3.2.4] P: ¿Qué es CORS y por qué casi no aplica?
 *   R: Regla del NAVEGADOR que bloquea leer respuestas de otro origen; el servidor solo declara qué
 *      orígenes permite. Con el proxy de Vite o con Nginx todo sale del mismo origen. No protege a
 *      la API: Postman lo ignora.
 *
 * [Simón · Experto] P: ¿Qué es público en ms-citas y por qué?
 *   R: Swagger y GET /api/disponibilidad (cualquier visitante puede ver horas libres). Ojo: un 200
 *      en una ruta pública no demuestra autenticación; para eso se usa /api/citas/mias.
 * ==================================================================================
 */

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

/**
 * Reglas de acceso de ms-citas. Sin sesión de servidor (STATELESS): cada petición trae su JWT.
 * Lo público se declara aquí; lo demás exige token, y el rol fino va con @PreAuthorize en cada
 * endpoint, para que quede a la vista junto al método que protege.
 */
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    /** Swagger y token de desarrollo: siempre accesibles. */
    private static final String[] PUBLICAS = { "/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**", "/api/dev/**", "/error" };

    /** Consultas GET públicas de este microservicio (Forma D: solo lo indispensable). */
    private static final String[] GET_PUBLICAS = { "/api/disponibilidad/**" };

    @Bean
    public SecurityFilterChain cadena(HttpSecurity http, JwtFiltro jwtFiltro,
            ManejadorErroresSeguridad manejador) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // API sin cookies: el token va en un header, no hay CSRF
                .cors(cors -> { })
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(e -> e.authenticationEntryPoint(manejador).accessDeniedHandler(manejador))
                .authorizeHttpRequests(a -> a
                        .requestMatchers(PUBLICAS).permitAll()
                        .requestMatchers(HttpMethod.GET, GET_PUBLICAS).permitAll()
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .anyRequest().authenticated())
                .addFilterBefore(jwtFiltro, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    /**
     * Sin usuarios en memoria: aquí nadie inicia sesión con usuario y clave (eso lo hace ms-usuarios).
     * Las peticiones se autentican solo con el JWT (JwtFiltro). Sin este bean, Spring Boot crea un
     * usuario "user" con una clave al azar y lo avisa en el log ("Using generated security password").
     */
    @Bean
    public UserDetailsService sinUsuariosEnMemoria() {
        return new InMemoryUserDetailsManager();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource(@Value("${nutrivida.cors.origenes}") String origenes) {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(Arrays.stream(origenes.split(",")).map(String::trim).toList());
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("Authorization", "Content-Type"));
        UrlBasedCorsConfigurationSource fuente = new UrlBasedCorsConfigurationSource();
        fuente.registerCorsConfiguration("/api/**", config);
        return fuente;
    }
}
