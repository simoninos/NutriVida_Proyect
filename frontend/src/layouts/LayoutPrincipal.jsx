/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Todos · IE3.2.4] P: ¿Qué hace LayoutPrincipal.jsx y de dónde saca los datos?
 *   R: Componente de interfaz.
 *
 * [Todos · IE3.3.6] P: ¿Para qué sirve un layout?
 *   R: Envuelve las páginas con el menú y el pie; <Outlet /> marca dónde se dibuja la página de la
 *      ruta.
 * ==================================================================================
 */

import { Outlet, useLocation } from "react-router-dom";
import Navbar from "../components/comunes/Navbar.jsx";
import Footer from "../components/comunes/Footer.jsx";
import { useVerificarSesion } from "../auth/useVerificarSesion.js";

export default function LayoutPrincipal() {
  const location = useLocation();
  useVerificarSesion();
  const mensaje = location.state?.mensaje;
  const esExito = location.state?.tipo === "exito";

  return (
    <div className="d-flex flex-column min-vh-100">
      <Navbar />
      <main className="flex-grow-1">
        {mensaje && (
          <div className="container pt-3">
            <div
              className={`alert mb-0 ${esExito ? "alert-success" : "alert-warning"}`}
              role={esExito ? "status" : "alert"}
            >
              {mensaje}
            </div>
          </div>
        )}
        <Outlet />
      </main>
      <Footer />
    </div>
  );
}
