# Kiddos: Coding Standards

Status: **Final, approved 2026-12-29**. Part of the [technical requirements](technical-requirements.md). FR means the [functional requirements](functional-requirements.md).

AI agents write all the code. The build is what gives the owner confidence in it, so every rule here is enforced by the build wherever a tool can check it. A rule that cannot be checked automatically is marked *(review)*.

## 1. The build

- 1.1 Maven builds everything, including the frontend and its checks.
- 1.2 One **full build** command runs every check in this document. It must pass before merging, and runs the same way locally and in GitHub Actions.
- 1.3 One **quick build** command runs formatting, static analysis, architecture rules and container-free tests, for use while working. It never replaces the full build.
- 1.4 Any violation fails the build. There are no warnings to ignore.
- 1.5 Tool versions are pinned.

## 2. Style and static analysis

| Area | Java | TypeScript and React |
|---|---|---|
| Formatting | google-java-format | Prettier |
| Style | Checkstyle with Google Java Style | ESLint, including React and hooks rules |
| Bugs and code smells | Error Prone, SpotBugs, PMD | typescript-eslint strict, type-aware rules |
| Null safety | NullAway | TypeScript strict mode |
| Compiler | All warnings are errors | `any` is not allowed |

- 2.1 Where two tools disagree, the formatter wins and the other tool's rule is turned off.

## 3. Architecture

- 3.1 Backend and frontend are organised by feature (families, goals, check-ins, bounties, reports), not by technical layer.
- 3.2 ArchUnit enforces, for Java:
  - a feature uses another only through its public interface
  - no cyclic dependencies
  - web code does not reach the database directly
  - progress and Bounty calculations do not depend on Spring, the web or the database
  - each Goal Type is self-contained
  - code checks permissions, never Role names
  - the current time comes only from the injected clock
  - dependencies are injected through constructors
- 3.3 ESLint import rules enforce the same feature boundaries in the frontend.
- 3.4 Names follow [GLOSSARY.md](../GLOSSARY.md).
- 3.5 The backend publishes an OpenAPI description, and the frontend's types are generated from it. A mismatch fails the build.

## 4. Testing

- 4.1 Work is test-driven: a failing test comes before the code that makes it pass *(review)*.
- 4.2 **No mocks.** Mocking libraries and features are banned, including mocked Spring beans, React modules and network calls. Tests use the real system.
- 4.3 Testcontainers runs the real Kiddos image for API and browser tests, and a real mail server for the optional email.
- 4.4 Database tests use a real SQLite file with the real schema changes applied.
- 4.5 Pure calculations are tested directly, without containers. A controllable clock is allowed.
- 4.6 Playwright covers full user journeys, including offline Check-ins and sync.
- 4.7 Every permission and visibility rule is tested for both what it allows and what it refuses, including access to another Family's data.

## 5. Coverage and test quality

- 5.1 Line and branch coverage is **100%** in Java and TypeScript.
- 5.2 Only generated code and an owner-approved exclusion list are left out. Each exclusion has a written reason.
- 5.3 Mutation testing (PIT for Java, Stryker for TypeScript) must catch **100%** of planted bugs in progress, Bounty, permission and visibility rules, and at least **80%** elsewhere. Planted bugs that cannot change behaviour go on the exclusion list.

## 6. Protecting the checks

- 6.1 Disabled or skipped tests fail the build.
- 6.2 A suppressed warning needs a written reason next to it, or the build fails.
- 6.3 Build files, tool settings, exclusion lists, GitHub workflows, the custom checker and this document need the owner's explicit approval to change (CODEOWNERS).

## 7. Custom checker

A small Java tool, run by the build and held to these same standards, for what no other tool can check. A custom rule in an existing tool is preferred when it can do the job. It starts with:

- 7.1 every functional requirement in a finished build step is linked to at least one test, by its FR number
- 7.2 names in code do not use the glossary's "Avoid" words for a term, with an approved list for legitimate technical uses
- 7.3 rules 6.1 and 6.2, where other tools leave gaps

## 8. Security, privacy and logging

- 8.1 The full build scans for vulnerable libraries and committed secrets. High and critical vulnerabilities fail it.
- 8.2 Library updates arrive as automatic pull requests.
- 8.3 Logs at info level and above contain only internal IDs, never names, emails, Goal details or Evidence.
- 8.4 Debug and trace logs may contain those details. They are off by default, and the Admin can turn them on.
- 8.5 Passwords, PINs, sign-in tokens, setup codes, private keys and photos are never logged at any level.

## 9. Accessibility

- 9.1 Both interfaces meet WCAG 2.2 AA. Automated checks run on every screen in the browser tests.
- 9.2 Each new screen also gets a short manual check: keyboard only, zoomed to 200%, and with a screen reader *(review)*.

## 10. Git workflow

- 10.1 Every change goes through a branch and a pull request. `main` is protected.
- 10.2 Merging needs a passing full build and the owner's approval. Agents open pull requests from the bot account, since GitHub does not let authors approve their own.
- 10.3 Commit messages follow Conventional Commits, such as `feat: add bounty review`. The build checks this.
- 10.4 A short `CLAUDE.md` points agents to this document, the glossary and the build commands.
