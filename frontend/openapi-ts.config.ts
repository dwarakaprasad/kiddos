import { defineConfig } from "@hey-api/openapi-ts";
import { backendUrl } from "./tools/backend-url.ts";

export default defineConfig({
  input: `${backendUrl}/v3/api-docs`,
  output: "src/shared/api/generated",
  plugins: [
    "@hey-api/typescript",
    "@hey-api/sdk",
    // The description names the address it was read from, which is not where the app will run.
    { name: "@hey-api/client-fetch", baseUrl: false },
  ],
});
