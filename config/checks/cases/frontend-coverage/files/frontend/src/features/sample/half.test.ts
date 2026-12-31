import { expect, test } from "vitest";
import { half } from "./half.ts";

test("only one side", () => {
  expect(half(true)).toBe("yes");
});
