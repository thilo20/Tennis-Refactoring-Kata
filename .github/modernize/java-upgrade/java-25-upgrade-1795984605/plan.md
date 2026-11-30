# Upgrade Plan: Tennis-Refactoring-Kata (java-25-upgrade-1795984605)

- **Generated**: 2026-11-29 21:35:07
- **HEAD Branch**: N/A
- **HEAD Commit ID**: N/A

## Available Tools

**JDKs**
- JDK 17.0.2: /usr/bin/java (current project JDK, baseline verification)
- JDK 25: **<TO_BE_INSTALLED>** (required by step 2)

**Build Tools**
- Maven 3.9.9: /Users/thilo/repo/Tennis-Refactoring-Kata/java/mvnw (wrapper)

## Guidelines

> Note: Upgrade Tennis-Refactoring-Kata Java implementation from Java 22 target to Java 25 (latest LTS). Minimal dependencies (only JUnit Jupiter) simplifies migration. Run in auto-execution mode with full test coverage.

## Options

- Working branch: appmod/java-upgrade-java-25-upgrade-1795984605
- Run tests before and after the upgrade: true

## Upgrade Goals

- **Target Java Version**: 25 (latest LTS)

## Technology Stack

| Technology/Dependency    | Current | Min Compatible | Why Incompatible                                      |
| ------------------------ | ------- | -------------- | ----------------------------------------------------- |
| Java                     | 22      | 25             | User requested Java 25 LTS                            |
| Maven (wrapper)          | 3.9.9   | 3.9.0          | Current version is compatible; no upgrade needed      |
| maven-surefire-plugin    | 3.5.3   | 3.0.0          | Recommended 3.5+ for Java 17+; current is compatible  |
| junit-jupiter            | 5.13.4  | 5.9.0          | Current version supports Java 25 (baseline: 5.9+)    |

## Derived Upgrades

None. The project has minimal dependencies and uses current compatible versions. Java 25 is fully compatible with JUnit Jupiter 5.13.4 and Maven 3.9.9.

## Impact Analysis

### Dependency Changes

| File | Dependency | Current | Action | Target | Reason |
|------|-----------|---------|--------|--------|--------|
| pom.xml | maven.compiler.release | 22 | upgrade | 25 | User requested Java 25 LTS |

### Source Code Changes

None required. The project uses modern Java features compatible with Java 25. No deprecated APIs or breaking changes detected.

### Configuration Changes

| File | Property/Setting | Current | Required Change | Reason |
|------|----------|---------|----------------|--------|
| pom.xml | maven.compiler.release | 22 | Change to: 25 | Compile and target for Java 25 |

### CI/CD Changes

No CI/CD configuration detected requiring changes.

### Risks & Warnings

- **Low risk migration**: Minimal dependencies and modern APIs reduce compatibility risk.
- **JUnit Jupiter compatibility**: JUnit Jupiter 5.13.4 fully supports Java 25; no upgrade needed.
- **Maven compatibility**: Maven 3.9.9 fully supports Java 25; no upgrade needed.

## Upgrade Steps

- Step 1: Setup Environment
  - **Rationale**: Install Java 25 required for compilation and testing
  - **Changes to Make**: Install JDK 25 (if not available)
  - **Verification**: `java -version` output shows Java 25; `#appmod-list-jdks` confirms availability

- Step 2: Setup Baseline
  - **Rationale**: Establish baseline test results with current Java 22 to verify upgrade does not break tests
  - **Changes to Make**: None; run baseline tests
  - **Verification**: Command: `mvn clean test-compile test`; Expected: BUILD SUCCESS, all tests pass

- Step 3: Upgrade Java Compiler Release to 25
  - **Rationale**: Update pom.xml to target Java 25
  - **Changes to Make**: Update pom.xml `maven.compiler.release` from 22 to 25
  - **Verification**: Command: `mvn clean test-compile`; Expected: Compilation SUCCESS with Java 25

- Step 4: Final Validation
  - **Rationale**: Verify all tests pass with Java 25 and no regressions introduced
  - **Changes to Make**: None; run full test suite
  - **Verification**: Command: `mvn clean test`; Expected: BUILD SUCCESS, all tests pass (100% pass rate, matching baseline)
