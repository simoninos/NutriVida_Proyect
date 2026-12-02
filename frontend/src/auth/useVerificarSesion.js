/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Todos · IE3.3.5] P: ¿Qué hace este hook?
 *   R: Al montar la app, llama a verificarSesion(), que consulta GET /api/auth/me con el token
 *      guardado. Así la sesión sobrevive al F5, pero confirmada por el servidor.
 *
 * [Todos · IE3.2.4] P: ¿Qué contiene useVerificarSesion.js?
 *   R: Funciones exportadas: useVerificarSesion.
 * ==================================================================================
 */

import { useEffect, useState } from "react";
import { verificarSesion } from "./auth.js";

// G-35: al montar el layout (primera carga o F5) confirma la sesión con /api/auth/me.
// El cambio de estado vuelve a dibujar la barra con el nombre y el rol que dio el backend.
export function useVerificarSesion() {
  const [, setVerificada] = useState(0);
  useEffect(() => {
    let vigente = true;
    verificarSesion().then(() => {
      if (vigente) setVerificada((n) => n + 1);
    });
    return () => {
      vigente = false;
    };
  }, []);
}
