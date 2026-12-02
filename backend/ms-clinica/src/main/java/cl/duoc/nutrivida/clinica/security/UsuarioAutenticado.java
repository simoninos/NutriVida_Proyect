package cl.duoc.nutrivida.clinica.security;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · IE3.3.4] P: ¿Qué papel cumple UsuarioAutenticado en la seguridad?
 *   R: Quién hace la petición, tal como viene en el JWT (claims sub, rol, nombre, nutricionistaId).
 *      Los services lo usan para las reglas de dueño: "esta cita es tuya", "este paciente es tuyo".
 *      Ver también JwtFiltro y SecurityConfig.
 * ==================================================================================
 */

/**
 * Quién hace la petición, tal como viene en el JWT (claims sub, rol, nombre, nutricionistaId).
 * Los services lo usan para las reglas de dueño: "esta cita es tuya", "este paciente es tuyo".
 */
public record UsuarioAutenticado(String id, String rol, String nombre, String nutricionistaId) {

    public boolean tieneRol(String... roles) {
        for (String r : roles) {
            if (r.equals(rol)) return true;
        }
        return false;
    }
}
