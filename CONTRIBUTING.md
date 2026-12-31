# Contributing

Issues, documentation and code contributions are welcome. For substantial
changes, open an issue first to discuss the approach. Report security issues
privately as described in [SECURITY.md](SECURITY.md).

Development has just started. Read the
[glossary](GLOSSARY.md) and [requirements](docs/functional-requirements.md)
before proposing changes. Code must follow the
[coding standards](docs/coding-standards.md), which include test-driven
development, no mocks and 100% coverage.

## Building

You need Java 25. The Maven wrapper downloads everything else.

| Command | What it does |
|---|---|
| `./mvnw test` | Quick build: formatting, static analysis, architecture rules and tests |
| `./mvnw verify` | Full build: the quick build plus coverage and mutation testing. Must pass before merging |
| `./mvnw spotless:apply` | Fixes formatting |
| `config/checks/verify-checks.sh` | Proves each check fails when it should. Run it after changing a check |

Each feature has its own package. Two package names inside a feature have a
special meaning, which the build enforces:

- `internal`: only that feature may use it.
- `rules`: progress, Bounty, permission and visibility rules. Plain Java only,
  and tests must catch every planted bug.

## Submitting changes

1. Create a branch and make your changes.
2. Update the relevant documentation and tests.
3. Run `./mvnw verify` and `git diff --check`, and describe any other validation
   you ran.
4. Open a pull request. Changes to the default branch require a passing `check`
   and an approval from another reviewer.

Do not include real family information, children's information, credentials,
photos or private logs in public issues, pull requests or test fixtures.
Use fictional examples.

Contributions are licensed under the [Apache License 2.0](LICENSE).
