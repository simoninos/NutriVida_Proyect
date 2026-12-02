/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Gabriel · IE3.2.4] P: ¿Qué hace MedidorInasistencia.jsx y de dónde saca los datos?
 *   R: Componente de interfaz.
 * ==================================================================================
 */

export default function MedidorInasistencia({ tasa }) {
  const porcentaje = Math.round(Math.min(Math.max(tasa, 0), 1) * 1000) / 10;

  return (
    <div
      className="progress medidor-inasistencia mt-2"
      role="meter"
      aria-label="Tasa de inasistencia"
      aria-valuemin={0}
      aria-valuemax={100}
      aria-valuenow={porcentaje}
    >
      <div className="progress-bar bg-danger" style={{ width: `${porcentaje}%` }} />
    </div>
  );
}
