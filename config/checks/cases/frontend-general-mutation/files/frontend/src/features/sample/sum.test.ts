import { expect, test } from "vitest";
import { sums } from "./sum.ts";

test("results are not checked", () => {
  expect(sums(1, 2)).toHaveLength(9);
});
