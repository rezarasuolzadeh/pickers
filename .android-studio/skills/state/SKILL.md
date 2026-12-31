---
name: state
description: Manage Compose state without ViewModels when changing picker events, selection, lifecycle or restoration.
---

# Never use a ViewModel

## Choose the state owner

Keep transient state local with remember. Hoist shared state to the closest common owner and pass values down and events up. Reuse `PickerState` when its lifetime fits. Use `rememberSaveable` for saveable values when restoration is required.

Reject ViewModel subclasses, AndroidViewModel, providers, delegates, injected ViewModels and Compose `viewModel()` calls. Avoid global mutable state as a substitute.

## Verify selection and callbacks

Check selection and callback counts across recomposition, dismissal and recreation against the original behavior.
