import type { JSDOM } from "jsdom";
import { beforeEach } from "vitest";

declare global {
  var jsdom: JSDOM;
}

const backend = process.env["KIDDOS_BACKEND_URL"];
if (backend === undefined) {
  throw new Error("Run the tests through tools/with-backend.ts");
}

beforeEach(() => {
  // As in production, the page comes from the same address as the backend.
  jsdom.reconfigure({ url: backend });
});
