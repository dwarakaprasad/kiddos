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

You need Java 25. The Maven wrapper downloads everything else, including Node.js,
which only the build uses.

| Command | What it does |
|---|---|
| `./mvnw test` | Quick build: formatting, static analysis, architecture rules and tests |
| `./mvnw verify` | Full build: the quick build plus coverage and mutation testing. Must pass before merging |
| `./mvnw spotless:apply` | Fixes Java formatting |
| `./mvnw frontend:npm -pl frontend -Dfrontend.npm.arguments="run format:fix"` | Fixes frontend formatting, after a first build |
| `java -jar application/target/kiddos-application-0.1.0-SNAPSHOT.jar` | Runs the app at <http://localhost:8080>, after a full build |
| `config/checks/verify-checks.sh` | Proves each check fails when it should. Run it after changing a check |

There are three modules, built in this order:

- `backend`: the server, which publishes an OpenAPI description of its API.
- `frontend`: the React app. Its API types are generated from the running
  backend on every build, and its tests talk to that backend.
- `application`: the program that is installed, with the backend serving the
  built frontend.

In the backend, each feature has its own package. Two package names inside a feature have a
special meaning, which the build enforces:

- `internal`: only that feature may use it.
- `rules`: progress, Bounty, permission and visibility rules. Plain Java only,
  and tests must catch every planted bug.

In the frontend, each feature has its own folder in `src/features`. Other code
may import only its `index.ts`. A `rules` folder means the same as in the
backend. Code that features share goes in `src/shared`, which cannot use a
feature.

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
