---
name: logic
description: Separate Kotlin responsibilities when writing or reviewing classes, functions, composables, extensions and tests.
---

# Give every function and class one responsibility

## Separate rules from rendering

Identify one reason for each class to change and one task for each function. Check both levels independently. Keep steps that serve a single outcome together.

Separate independently changing rules, storage and rendering. For example, keep month length rules in `DateOptions.kt` and let the picker display the result. Prefer a focused private function when no separate state is needed. Keep time formatting in `TimeFormat.kt` and wheel ordering in NumberOptions.kt.

## Check behavior at the boundaries

Verify that changing validation does not require changing layout. Check boundary inputs and callback behavior after extraction.
