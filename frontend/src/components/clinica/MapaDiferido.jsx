/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · IE3.2.4] P: ¿Qué hace MapaDiferido.jsx y de dónde saca los datos?
 *   R: Componente de interfaz.
 * ==================================================================================
 */

import { lazy, Suspense } from "react";

const MapaClinica = lazy(() => import("./MapaClinica.jsx"));

export default function MapaDiferido({ alto = 320 }) {
  return (
    <Suspense
      fallback={
        <div
          className="border rounded-3 bg-white d-flex align-items-center justify-content-center small text-body-secondary"
          style={{ height: alto }}
          role="status"
        >
          Cargando mapa...
        </div>
      }
    >
      <MapaClinica alto={alto} />
    </Suspense>
  );
}
