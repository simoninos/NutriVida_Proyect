/*
 * ======================= DEFENSA EP3 · PREGUNTAS PROBABLES =======================
 * Copia de estudio de Simón. No subir al repositorio del grupo.
 *
 * [Todos · Pruebas] P: ¿Cómo están configuradas las pruebas del frontend?
 *   R: Vitest con entorno jsdom (simula el navegador) y src/test/setup.js, que carga jest-dom para
 *      matchers como toBeInTheDocument. Comandos: npm test y npm run test:coverage (informe en
 *      coverage/index.html).
 *
 * [Todos · IE3.2.4] P: ¿Qué contiene vitest.config.js?
 *   R: Funciones de apoyo.
 * ==================================================================================
 */

import react from "@vitejs/plugin-react";
import { defineConfig } from "vitest/config";

export default defineConfig({
  plugins: [react()],
  test: {
    environment: "jsdom",
    globals: true,
    setupFiles: "./src/test/setup.js",
    css: false,
    coverage: {
      provider: "v8",
      reporter: ["text", "html"],
      include: ["src/**/*.{js,jsx}"],
      exclude: ["src/main.jsx", "src/test/**", "src/data/semillas/**", "src/**/*.test.{js,jsx}"],
    },
  },
});
