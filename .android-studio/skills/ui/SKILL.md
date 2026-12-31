---
name: ui
description: Preserve Compose visuals and interactions when editing layouts, resources, gestures, themes or displayed values.
---

# Preserve the current UI and interactions

## Compare the same picker state

Capture the affected picker before editing when possible. Compare the same data, selection, device size, font scale, locale and theme. Check Persian digits and RTL alignment where applicable.

Preserve text, typography, colors, spacing, dimensions, item order, scroll snapping, animations, focus and touch behavior. Exercise opening, scrolling, selecting, confirming and dismissing where supported.

## Check visual and interaction parity

Inspect formatted values and resources even when composables are untouched. Correct unintended differences. If runtime comparison is unavailable, report static checks and unverified visual states.
