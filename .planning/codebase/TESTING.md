# TESTING.md — Testing

**Date:** 2026-05-09
**Focus:** quality
**Scope:** full repo

## Test Infrastructure

**There are zero tests in this project.**

| Test Type | Status |
|-----------|--------|
| Unit tests | ❌ None |
| Integration tests | ❌ None |
| Minecraft Game Tests | ❌ None |
| Any test files | ❌ None |

## Test Directory

No `src/test/` directory exists. No files matching `*Test*.java` or `*Spec*.java` exist anywhere in the codebase.

## Build System Test Config

The `build.gradle` defines a `gameTestServer` run configuration (lines 98-100):
```groovy
gameTestServer {
    property 'forge.enabledGameTestNamespaces', mod_id
}
```
This run config is part of the standard Forge MDK template but is not used by this project (no game tests exist).

## Verification Strategy (GSD Workflow)

Since there are no automated tests, migration verification relies on:
1. **`./gradlew compileJava`** — compilation check (primary verification)
2. **`./gradlew runData`** — data generation verification
3. **`./gradlew runClient`** — manual runtime testing
4. **`gsd-verifier` sub-agent** — goal-backward analysis of phase deliverables

## Coverage

- **Code coverage:** 0% (no tests)
- **Test automation:** None
- **CI integration:** None (no CI/CD pipeline configured)
- **Static analysis:** None (no linting, no SpotBugs, no Checkstyle)

## Mocking

No mocking frameworks are used or configured. The project does not have any test dependencies in `build.gradle`.

## Risk

The absence of tests means:
- **Regression detection is entirely manual** (compile-time + runtime testing only)
- **Migration correctness** relies on careful code review and the GSD verification workflow
- **No safety net** for refactoring or API migration changes
