/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Todos · IE3.3.6] P: ¿Cómo se restringen las páginas por rol?
 *   R: Cada ruta privada en App.jsx va envuelta en <RutaProtegida roles={[...]}>. Sin sesión:
 *      <Navigate to="/login"> guardando la ruta de origen. Con un rol que no corresponde: vuelve al
 *      inicio con "No tienes acceso a esa sección".
 *
 * [Todos · IE3.3.6] P: ¿Por qué no basta con esto?
 *   R: Porque el frontend es experiencia de usuario, no seguridad: se puede editar el localStorage
 *      o llamar a la API con Swagger o curl. Si alguien cambia su rol a ADMIN en el navegador, ve
 *      el menú, pero cada petición responde 403, porque el rol que vale es el que viene firmado en
 *      el JWT.
 * ==================================================================================
 */

import { Navigate, useLocation } from "react-router-dom";
import { obtenerSesion } from "../../auth/auth.js";
import { sesionVencida } from "../../auth/token.js";

export default function RutaProtegida({ roles = [], children }) {
  const location = useLocation();
  // Se revisa antes de obtenerSesion, que borra el token vencido.
  const vencida = sesionVencida();
  const sesion = obtenerSesion();

  if (!sesion) {
    const aviso = vencida ? "Tu sesión expiró. Inicia sesión nuevamente." : null;
    return (
      <Navigate to="/login" state={{ desde: location.pathname + location.search, aviso }} replace />
    );
  }

  // DEFENSA: esto solo esconde la página; la autorización real es @PreAuthorize en el backend.
  if (roles.length > 0 && !roles.includes(sesion.rol)) {
    return <Navigate to="/" state={{ mensaje: "No tienes acceso a esa sección." }} replace />;
  }

  return children;
}
