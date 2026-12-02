/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Todos · Pruebas] P: ¿Qué es un mock y para qué se usa aquí?
 *   R: Un reemplazo controlado de una dependencia. Con vi.mock se simula un service para probar un
 *      componente sin backend, y se verifica con toHaveBeenCalledWith que lo llamó con los datos
 *      correctos.
 *
 * [Todos · Pruebas] P: ¿Qué verifica setup.js?
 *   R: Ver los bloques it().
 *
 * [Todos · Pruebas] P: ¿Cómo la corro y qué herramientas usa?
 *   R: Vitest + React Testing Library (render, screen, userEvent) sobre jsdom. Comando (en
 *      frontend/): npx vitest run src/test/setup.js
 * ==================================================================================
 */

import "@testing-library/jest-dom/vitest";
import { cleanup } from "@testing-library/react";
import { afterEach } from "vitest";

afterEach(() => {
  cleanup();
  localStorage.clear();
});
