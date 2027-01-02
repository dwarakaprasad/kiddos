import { createServer } from "node:http";
import { expect, test, vi } from "vitest";
import { status } from "../../shared/api/generated/index.ts";

let copy;
copy = vi;

test("fakes the network", async () => {
  Reflect.set(globalThis, "fetch", createServer);
  const fake = () => Promise.resolve(Response.json({ version: "fake" }));
  expect(await status({ fetch: fake })).toBe(copy);
  expect(await import("vitest")).toBeDefined();
});
