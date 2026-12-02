package cl.duoc.nutrivida.citas.client;

/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.2.4] P: ¿Para qué sirve este cliente entre microservicios?
 *   R: Lo que ms-citas pregunta a ms-usuarios (Gabriel): si la cuenta del token sigue activa.
 *      Decisión del equipo (13/11): un usuario desactivado pierde el acceso al instante, aunque su
 *      JWT de 8 h siga vigente. El token solo dice quién es; si puede entrar lo dice ms-usuarios.
 *      Implementaciones: UsuariosHttp, UsuariosSimulado (semillas de EP2) y UsuariosConRespaldo
 *      (modo auto). UsuariosConfig elige con NU ms-citas se comunica por REST con los otros
 *      microservicios; si no responden, el error termina en 503.
 * ==================================================================================
 */

/**
 * Lo que ms-citas pregunta a ms-usuarios (Gabriel): si la cuenta del token sigue activa.
 * Decisión del equipo (13/11): un usuario desactivado pierde el acceso al instante, aunque su
 * JWT de 8 h siga vigente. El token solo dice quién es; si puede entrar lo dice ms-usuarios.
 *
 * <p>Implementaciones: {@link UsuariosHttp}, {@link UsuariosSimulado} (semillas de EP2) y
 * {@link UsuariosConRespaldo} (modo auto). UsuariosConfig elige con NUTRIVIDA_USUARIOS_MODO.
 */
public interface UsuariosClient {

    enum EstadoCuenta {
        ACTIVA,
        DESACTIVADA,
        /** Solo en las semillas: un usuario que no está en ellas (por ejemplo, uno recién registrado). */
        DESCONOCIDA
    }

    EstadoCuenta estado(String usuarioId);
}
