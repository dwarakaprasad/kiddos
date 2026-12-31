import comments from "@eslint-community/eslint-plugin-eslint-comments/configs";
import eslintReact from "@eslint-react/eslint-plugin";
import js from "@eslint/js";
import vitestPlugin from "@vitest/eslint-plugin";
import boundaries from "eslint-plugin-boundaries";
import { createTypeScriptImportResolver } from "eslint-import-resolver-typescript";
import { importX } from "eslint-plugin-import-x";
import reactHooks from "eslint-plugin-react-hooks";
import { defineConfig, globalIgnores } from "eslint/config";
import { configs as typescript } from "typescript-eslint";

const NO_MOCKS =
  "Mocks are banned (coding standard 4.2). Test the real system.";

// Coding standard 4.5 allows a controllable clock. Everything else on "vi" is refused.
const ALLOWED_VI =
  "/^(useFakeTimers|useRealTimers|isFakeTimers|setSystemTime|getMockedSystemTime|getRealSystemTime|advanceTimers.*|runAllTimers.*|runOnlyPendingTimers.*|clearAllTimers|getTimerCount|waitFor|waitUntil)$/";

const PURE_RULES =
  "Rules are plain calculations that use only other rules (coding standard 3.2).";

const NETWORK = "/^(fetch|XMLHttpRequest|WebSocket|EventSource)$/";

const MOCKS = [
  {
    selector: `MemberExpression[object.name=/^(vi|vitest)$/]:not([computed=false][property.name=${ALLOWED_VI}])`,
    message: NO_MOCKS,
  },
  {
    // Renaming, copying or unpacking "vi" would hide its mocks from the rule above.
    selector:
      ":not(MemberExpression, ImportSpecifier) > Identifier[name=/^(vi|vitest)$/], ImportSpecifier[imported.name=/^(vi|vitest)$/][local.name!=/^(vi|vitest)$/], ImportNamespaceSpecifier[parent.source.value='vitest'], ImportExpression[source.value='vitest']",
    message: NO_MOCKS,
  },
  {
    selector: `AssignmentExpression[left.property.name=${NETWORK}], AssignmentExpression[left.property.value=${NETWORK}], AssignmentExpression[left.name=${NETWORK}], CallExpression[callee.property.name=/^(defineProperty|defineProperties|assign|set)$/][arguments.0.name=/^(globalThis|window|global|self)$/]`,
    message: NO_MOCKS,
  },
  {
    // The generated client accepts a replacement for fetch.
    selector:
      "Property[key.name='fetch'], Property[key.value='fetch'], CallExpression[callee.property.name='setConfig']",
    message: NO_MOCKS,
  },
];

// Coding standard 6.1, for the ways of skipping a test that the Vitest rules miss.
const SKIPPED_TESTS = {
  selector:
    "MemberExpression[property.name=/^(skip|skipIf|runIf|todo|fails)$/], Property[key.name=/^(skip|skipIf|runIf|todo|fails|only)$/]",
  message: "Tests must not be skipped (coding standard 6.1).",
};

export default defineConfig(
  globalIgnores(["target/", ".stryker-tmp/", "src/shared/api/generated/"]),
  {
    linterOptions: { reportUnusedDisableDirectives: "error" },
  },
  js.configs.recommended,
  typescript.strictTypeChecked,
  typescript.stylisticTypeChecked,
  eslintReact.configs["strict-type-checked"],
  reactHooks.configs.flat["recommended-latest"],
  importX.flatConfigs.recommended,
  importX.flatConfigs.typescript,
  comments.recommended,
  {
    languageOptions: {
      parserOptions: {
        projectService: true,
        tsconfigRootDir: import.meta.dirname,
      },
    },
    settings: {
      "import-x/resolver-next": [createTypeScriptImportResolver()],
      "import/resolver": { typescript: true },
    },
    rules: {
      "import-x/no-cycle": "error",
      "import-x/no-extraneous-dependencies": "error",

      // Coding standard 6.2: a suppressed warning names its rule and says why.
      "@eslint-community/eslint-comments/no-unlimited-disable": "error",
      "@eslint-community/eslint-comments/require-description": "error",
      // These have no exceptions, so no reason is good enough.
      "@eslint-community/eslint-comments/no-restricted-disable": [
        "error",
        "no-restricted-*",
        "no-warning-comments",
        "boundaries/*",
        "import-x/no-cycle",
        "vitest/*",
        "@eslint-community/*",
      ],
      // Other tools' ignore comments have no such check. Exclusions go in their settings, which the
      // owner approves.
      "no-warning-comments": [
        "error",
        {
          terms: [
            "prettier-ignore",
            "v8 ignore",
            "c8 ignore",
            "istanbul ignore",
            "node:coverage",
            "stryker disable",
          ],
          location: "anywhere",
        },
      ],

      // Coding standard 4.2.
      "no-restricted-imports": [
        "error",
        {
          patterns: [
            {
              regex:
                "^(@jest/|jest|sinon|msw|nock|fetch-mock|axios-mock-adapter|testdouble|ts-mockito|proxyquire|@vitest/spy|@mswjs/|vitest-fetch-mock|jest-fetch-mock|undici$)",
              message: NO_MOCKS,
            },
            {
              regex: "^(node:)?(http|https|http2|net)$",
              message: `A server written for a test is a mock. ${NO_MOCKS}`,
            },
          ],
        },
      ],
      "no-restricted-syntax": ["error", ...MOCKS],
    },
  },
  {
    // Coding standard 3.3. Features live in src/features/<name>, and share only their index.
    files: ["src/**"],
    plugins: { boundaries },
    settings: {
      "boundaries/elements": [
        {
          type: "feature",
          pattern: "src/features/*",
          capture: ["name"],
          partialMatch: false,
        },
        {
          type: "shared",
          pattern: "src/shared/*",
          capture: ["name"],
          partialMatch: false,
        },
        { type: "app", pattern: "src", partialMatch: false },
      ],
      "boundaries/elements-single-match": true,
    },
    rules: {
      "boundaries/no-unknown-files": "error",
      "boundaries/no-unknown-dependencies": "error",
      "boundaries/dependencies": [
        "error",
        {
          default: "disallow",
          policies: [
            {
              // Libraries are not part of the architecture.
              allow: { to: { module: { origin: ["external", "core"] } } },
            },
            {
              from: { element: { type: "app" } },
              allow: { to: { element: { type: ["app", "shared"] } } },
            },
            {
              from: { element: { type: ["feature", "shared"] } },
              allow: { to: { element: { type: "shared" } } },
            },
            {
              from: { element: { type: ["app", "feature"] } },
              allow: {
                to: {
                  element: { type: "feature", fileInternalPath: "index.ts" },
                },
              },
            },
            {
              from: { element: { type: "feature" } },
              allow: {
                to: {
                  element: {
                    type: "feature",
                    captured: { name: "{{ from.element.captured.name }}" },
                  },
                },
              },
            },
          ],
        },
      ],
    },
  },
  {
    // Rules are plain calculations: no libraries, no browser, no backend, no clock (coding
    // standard 3.2). They import only other rules, so nothing reaches them indirectly either.
    files: ["src/**/rules/**"],
    ignores: ["**/*.test.*"],
    rules: {
      "no-restricted-globals": [
        "error",
        ...[
          "window",
          "document",
          "globalThis",
          "self",
          "navigator",
          "location",
          "history",
          "localStorage",
          "sessionStorage",
          "indexedDB",
          "caches",
          "fetch",
          "XMLHttpRequest",
          "WebSocket",
          "EventSource",
          "process",
          "performance",
        ].map((name) => ({ name, message: PURE_RULES })),
      ],
      "no-restricted-imports": [
        "error",
        {
          patterns: [{ regex: "^(?!\\./|.*/rules/)", message: PURE_RULES }],
        },
      ],
      "no-restricted-syntax": [
        "error",
        ...MOCKS,
        {
          selector:
            "ImportExpression, MemberExpression[object.name='Date'][property.name='now'], NewExpression[callee.name='Date'][arguments.length=0], CallExpression[callee.name='Date']",
          message: PURE_RULES,
        },
      ],
    },
  },
  {
    files: ["src/**/*.test.{ts,tsx}"],
    extends: [vitestPlugin.configs.recommended],
    rules: {
      "no-restricted-syntax": ["error", ...MOCKS, SKIPPED_TESTS],
      "vitest/no-disabled-tests": "error",
      "vitest/no-focused-tests": "error",
      "vitest/no-conditional-tests": "error",
      "vitest/no-conditional-expect": "error",
      "vitest/no-conditional-in-test": "error",
      "vitest/no-standalone-expect": "error",
      "vitest/warn-todo": "error",
    },
  },
  {
    // Mutation testing and the type-aware rules cover TypeScript only.
    files: ["src/**/*.{js,jsx,mjs,cjs,mts,cts}"],
    rules: {
      "no-restricted-syntax": [
        "error",
        { selector: "Program", message: "Source files are .ts or .tsx." },
      ],
    },
  },
);
