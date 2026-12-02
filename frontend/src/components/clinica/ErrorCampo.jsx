/*
 * [Catalina · IE3.2.4] P: ¿Qué hace ErrorCampo.jsx y de dónde saca los datos?
 *   R: Componente de interfaz.
 * ==================================================================================
 */

export default function ErrorCampo({ id, mensaje }) {
  if (!mensaje) return null;
  return (
    <div id={`${id}-error`} className="invalid-feedback" role="alert">
      {mensaje}
    </div>
  );
}
