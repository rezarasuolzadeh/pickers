---
name: dependencies
description: Check for external libraries when choosing APIs, editing imports, configuring Gradle or adding production or test code.
---

# Do not use external libraries

## Choose platform APIs

Use project code, Kotlin standard APIs and Android SDK APIs. Preserve existing Compose wiring for the current UI. An existing direct or transitive dependency does not authorize new use of an external library.

For the bundled city database, prefer Android SQLite APIs. If a requirement cannot be met under this constraint, explain the limitation without introducing a dependency.

## Audit the change

Check imports, fully qualified calls, Gradle scripts, version catalogs and bundled files. Reject external libraries including test dependencies, local JARs, AARs and copied library sources.
