import everythingElse from "./stryker.config.js";

/**
 * Coding standard 5.3: tests must catch every planted bug in progress, Bounty, permission and
 * visibility rules.
 *
 * @type {import("@stryker-mutator/api/core").PartialStrykerOptions}
 */
export default {
  ...everythingElse,
  mutate: ["src/**/rules/**/*.{ts,tsx}", "!src/**/*.test.{ts,tsx}"],
  // Until the first rule exists.
  allowEmpty: true,
  htmlReporter: { fileName: "target/mutation/rules.html" },
  thresholds: { high: 100, low: 100, break: 100 },
};
