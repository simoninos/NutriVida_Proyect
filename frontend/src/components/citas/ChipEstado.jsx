/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Simón · IE3.2.4] P: ¿Qué hace ChipEstado.jsx y de dónde saca los datos?
 *   R: Componente de interfaz.
 * ==================================================================================
 */

import { ETIQUETAS_ESTADO } from "../../utils/citas.js";

// RN-01: el estado de una cita siempre se muestra con color y texto (guía visual 6.1).
// Los colores ya están en tema.css (.estado y .estado-PENDIENTE, .estado-CONFIRMADA, …).
export default function ChipEstado({ estado }) {
  return <span className={`estado estado-${estado}`}>{ETIQUETAS_ESTADO[estado] ?? estado}</span>;
}
