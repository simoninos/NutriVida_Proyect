/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Catalina · Pruebas] P: ¿Qué verifica MapaClinica.test.jsx?
 *   R: Comprueba: dibuja el mapa de OpenStreetMap con su atribución y el marcador de la clínica
 *
 * [Catalina · Pruebas] P: ¿Cómo la corro y qué herramientas usa?
 *   R: Vitest + React Testing Library (render, screen, userEvent) sobre jsdom. Comando (en
 *      frontend/): npx vitest run src/components/clinica/MapaClinica.test.jsx
 * ==================================================================================
 */

import { render, screen } from "@testing-library/react";
import { describe, expect, it } from "vitest";
import MapaClinica from "./MapaClinica.jsx";

describe("MapaClinica", () => {
  it("dibuja el mapa de OpenStreetMap con su atribución y el marcador de la clínica", () => {
    const { container } = render(<MapaClinica />);

    expect(
      screen.getByRole("region", { name: "Mapa con la ubicación de la clínica" }),
    ).toBeInTheDocument();
    expect(screen.getByRole("link", { name: "OpenStreetMap" })).toHaveAttribute(
      "href",
      "https://www.openstreetmap.org/copyright",
    );
    expect(container.querySelector(".leaflet-marker-icon")).not.toBeNull();
  });
});
