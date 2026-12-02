/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Todos · IE3.2.4] P: ¿Para qué sirve el proxy de Vite?
 *   R: En desarrollo, redirige /api/citas a localhost:8082, /api/usuarios a 8081, etc. Para el
 *      navegador todo viene de localhost:5173, así que no hay CORS. Replica las mismas rutas que
 *      tiene Nginx en Docker.
 * ==================================================================================
 */

import react from "@vitejs/plugin-react";
import { defineConfig } from "vite";

// En desarrollo, el proxy reparte /api/... al microservicio dueño de cada ruta (contrato EP3).
// El navegador solo habla con localhost:5173, así no necesita CORS y las rutas son las mismas
// que tendrá Nginx en el examen final.
const MS_USUARIOS = "http://localhost:8081";
const MS_CITAS = "http://localhost:8082";
const MS_CLINICA = "http://localhost:8083";

export default defineConfig({
  plugins: [react()],
  server: {
    port: 5173,
    proxy: {
      "/api/auth": MS_USUARIOS,
      "/api/usuarios": MS_USUARIOS,
      "/api/articulos": MS_USUARIOS,
      "/api/citas": MS_CITAS,
      "/api/pagos": MS_CITAS,
      "/api/disponibilidad": MS_CITAS,
      "/api/dev": MS_CITAS, // plan B: token de prueba del perfil dev de ms-citas
      "/api/servicios": MS_CLINICA,
      "/api/nutricionistas": MS_CLINICA,
      "/api/pacientes": MS_CLINICA,
      "/api/contactos": MS_CLINICA,
    },
  },
});
