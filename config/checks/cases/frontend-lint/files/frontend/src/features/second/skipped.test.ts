import { expect, test } from "vitest";

test.skip("skipped", () => {
  expect(1).toBe(1);
});

test("skipped by option", { skip: true }, () => {
  expect(1).toBe(1);
});

test.only("focused", () => {
  expect(1).toBe(1);
});
