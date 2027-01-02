/**
 * Mutation testing for everything except rules, which stryker.rules.config.js holds to 100%.
 * They are measured apart so that their higher score cannot hide a low one here.
 *
 * @type {import("@stryker-mutator/api/core").PartialStrykerOptions}
 */
export default {
  testRunner: "vitest",
  plugins: ["@stryker-mutator/vitest-runner"],
  mutate: [
    "src/**/*.{ts,tsx}",
    "!src/**/*.test.{ts,tsx}",
    "!src/shared/api/generated/**",
    "!src/**/rules/**",
  ],
  ignorePatterns: ["target"],
  reporters: ["clear-text", "html"],
  htmlReporter: { fileName: "target/mutation/report.html" },
  thresholds: { high: 100, low: 80, break: 80 },
};
