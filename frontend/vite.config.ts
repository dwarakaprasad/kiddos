import react from "@vitejs/plugin-react";
import { defineConfig } from "vitest/config";

export default defineConfig({
  plugins: [react()],
  build: {
    // Spring Boot serves this folder of the frontend's jar.
    outDir: "target/classes/META-INF/resources",
    emptyOutDir: true,
  },
  test: {
    environment: "jsdom",
    include: ["src/**/*.test.{ts,tsx}"],
    setupFiles: "tools/test-setup.ts",
    allowOnly: false,
    coverage: {
      // The app's code. tools/ only runs the build, so a fault there stops the build itself.
      include: ["src/**"],
      // Generated from the backend's OpenAPI description.
      exclude: ["src/shared/api/generated/**"],
      reportsDirectory: "target/coverage",
      thresholds: { lines: 100, branches: 100 },
    },
  },
});
