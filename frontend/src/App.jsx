/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Todos · IE3.3.6] P: ¿Cómo está organizado el enrutamiento?
 *   R: App.jsx junta las rutas de cada módulo (rutas/rutasAcceso, rutasCitas y rutasClinica) dentro
 *      de LayoutPrincipal. Todo /admin va envuelto una sola vez en <RutaProtegida
 *      roles={["ADMIN"]}> con LayoutAdmin. Cada módulo protege sus propias rutas: por ejemplo,
 *      rutasCitas usa protegida(["PACIENTE"], <MisCitas />).
 *
 * [Todos · IE3.3.5] P: ¿Para qué está <SesionExpirada /> arriba de todo?
 *   R: Escucha el evento de sesión expirada que emite http.js ante un 401 y lleva al login con el
 *      aviso, esté el usuario en la página que esté.
 * ==================================================================================
 */

import { Route, Routes } from "react-router-dom";
import LayoutPrincipal from "./layouts/LayoutPrincipal.jsx";
import LayoutAdmin from "./layouts/LayoutAdmin.jsx";
import RutaProtegida from "./components/comunes/RutaProtegida.jsx";
import { rutasAcceso, rutasAdminAcceso } from "./rutas/rutasAcceso.jsx";
import { rutasCitas, rutasAdminCitas } from "./rutas/rutasCitas.jsx";
import { rutasClinica, rutasAdminClinica } from "./rutas/rutasClinica.jsx";
import NoEncontrada from "./pages/acceso/NoEncontrada.jsx";
import SesionExpirada from "./components/comunes/SesionExpirada.jsx";

export default function App() {
  return (
    <>
      <SesionExpirada />
      <Routes>
        <Route element={<LayoutPrincipal />}>
          {rutasClinica}
          {rutasCitas}
          {rutasAcceso}
          <Route path="*" element={<NoEncontrada />} />
        </Route>
        <Route
          path="admin"
          element={
            <RutaProtegida roles={["ADMIN"]}>
              <LayoutAdmin />
            </RutaProtegida>
          }
        >
          {rutasAdminAcceso}
          {rutasAdminCitas}
          {rutasAdminClinica}
        </Route>
      </Routes>
    </>
  );
}
