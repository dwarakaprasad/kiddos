import { expect, test } from "vitest";
import { enough } from "./enough.ts";

test("the boundary is not tested", () => {
  expect(enough(2, 1)).toBe(true);
  expect(enough(1, 2)).toBe(false);
});
