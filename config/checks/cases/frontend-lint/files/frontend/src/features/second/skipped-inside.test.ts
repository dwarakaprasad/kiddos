import { expect, test } from "vitest";

const options = { skip: true };

test("skipped by shared options", options, () => {
  expect(1).toBe(1);
});

test("skipped from inside", ({ skip }) => {
  skip();
  // eslint-disable-next-line no-restricted-syntax -- a reason does not help
  expect(test.skip).toBeDefined();
});
