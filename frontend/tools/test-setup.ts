import type { JSDOM } from "jsdom";
import { beforeEach } from "vitest";
import { backendUrl } from "./backend-url.ts";

declare global {
  var jsdom: JSDOM;
}

beforeEach(() => {
  // As in production, the page comes from the same address as the backend.
  jsdom.reconfigure({ url: backendUrl });
});
