import { http } from "msw";
import { expect, test, vi } from "vitest";

vi.mock("./deep.ts");
const { spyOn } = vi;
globalThis.fetch = () => Promise.reject(new Error());

test("mocks", () => {
  expect([http, vi.fn(), spyOn]).toBeDefined();
});
