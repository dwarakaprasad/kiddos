import { defineConfig } from "@hey-api/openapi-ts";

const backend = process.env["KIDDOS_BACKEND_URL"];
if (backend === undefined) {
  throw new Error("Run this through tools/with-backend.ts");
}

export default defineConfig({
  input: `${backend}/v3/api-docs`,
  output: "src/shared/api/generated",
  plugins: [
    "@hey-api/typescript",
    "@hey-api/sdk",
    // The description names the address it was read from, which is not where the app will run.
    { name: "@hey-api/client-fetch", baseUrl: false },
  ],
});
