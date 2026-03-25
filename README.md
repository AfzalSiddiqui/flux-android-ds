# flux-android-ds

**Design tokens for the Flux Android Design System.** Build your app's visual foundation once and reuse it everywhere.

`flux-android-ds` is the base layer of the Flux Design System for Android. It defines every visual property — colors, typography, spacing, shadows, borders, opacity, and theming — as **type-safe Kotlin tokens**. No hard-coded magic numbers.

---

## Features

- **16 semantic color tokens** — Brand, surface, text, semantic, border, overlay
- **10 typography styles** — Display, heading, body with system fonts
- **8-step spacing scale** — From 2dp (xxxs) to 48dp (xxl)
- **6 corner radius presets** — xs through full (pill)
- **3 shadow elevations** — Small, medium, large with configurable blur and offset
- **3 border widths** — Thin, medium, thick
- **5 opacity presets** — Subtle, light, muted, overlay, disabled
- **Shimmer effect** — Animated gradient sweep for skeleton loading
- **Runtime theme switching** — CompositionLocal-based, swap themes without touching components
- **Light/Dark mode** — Native support + custom color scheme toggle

---

## Installation

Add as a Gradle composite build dependency:

```kotlin
// settings.gradle.kts
includeBuild("../flux-android-ds")
```

```kotlin
// build.gradle.kts
dependencies {
    implementation("com.fluxds:ds")
}
```

```kotlin
import com.fluxds.ds.tokens.*
import com.fluxds.ds.theme.*
```

> **Note:** If you use `flux-android-foundation`, it includes `flux-android-ds` automatically.

---

## Token Reference

### Colors (FluxColors)

| Category | Tokens |
|----------|--------|
| Brand | `primary`, `secondary`, `accent` |
| Surface | `background`, `surface` |
| Text | `textPrimary`, `textSecondary` |
| Semantic | `success`, `warning`, `error` |
| Border | `border`, `divider` |
| On-Colors | `onPrimary`, `onSecondary`, `onError` |
| Overlay | `overlay` |

```kotlin
val colors = FluxColors.current

Text(
    text = "Hello",
    color = colors.textPrimary
)
Box(modifier = Modifier.background(colors.background))
```

### Typography (FluxTypography)

| Style | Size | Weight | Usage |
|-------|------|--------|-------|
| `largeTitle` | 34sp | Bold | Hero headings |
| `title1` | 28sp | Bold | Page titles |
| `title2` | 22sp | Bold | Section titles |
| `title3` | 20sp | W600 | Subsection titles |
| `headline` | 17sp | W600 | Emphasized labels |
| `body` | 17sp | Normal | Main content |
| `callout` | 16sp | Normal | Highlighted info |
| `subheadline` | 15sp | Normal | Supporting text |
| `footnote` | 13sp | Normal | Small descriptions |
| `caption` | 12sp | Normal | Metadata, timestamps |

```kotlin
Text(
    text = "Title",
    style = FluxTypography.title1
)
```

### Spacing (FluxSpacing)

| Token | Value | Usage |
|-------|-------|-------|
| `xxxs` | 2dp | Hairline gaps |
| `xxs` | 4dp | Tight padding |
| `xs` | 8dp | Small gaps |
| `sm` | 12dp | Compact padding |
| `md` | 16dp | Default padding |
| `lg` | 24dp | Section spacing |
| `xl` | 32dp | Large gaps |
| `xxl` | 48dp | Page margins |

```kotlin
Column(verticalArrangement = Arrangement.spacedBy(FluxSpacing.md)) { ... }
Modifier.padding(FluxSpacing.lg)
```

### Radius (FluxRadius)

| Token | Value |
|-------|-------|
| `xs` | 4dp |
| `sm` | 8dp |
| `md` | 12dp |
| `lg` | 16dp |
| `xl` | 24dp |
| `full` | 9999dp (pill) |

### Shadow (FluxShadow)

| Preset | Blur | Offset | Opacity |
|--------|------|--------|---------|
| `small` | 4dp | 2dp | 8% |
| `medium` | 8dp | 4dp | 12% |
| `large` | 16dp | 8dp | 16% |

```kotlin
FluxCard(shadow = FluxShadow.medium) { content() }
```

### Border (FluxBorder)

| Token | Value |
|-------|-------|
| `thin` | 1dp |
| `medium` | 1.5dp |
| `thick` | 2dp |

### Opacity (FluxOpacity)

| Token | Value | Usage |
|-------|-------|-------|
| `subtle` | 0.08 | Background tints |
| `light` | 0.1 | Light overlays |
| `muted` | 0.3 | Muted elements |
| `overlay` | 0.4 | Modal backgrounds |
| `disabled` | 0.5 | Disabled states |

---

## Theming

### Switch themes at runtime

```kotlin
// Use default theme
fluxThemeState.setThemeConfig(FluxThemeConfig.Default)

// Switch to dark brand theme
fluxThemeState.setThemeConfig(FluxThemeConfig.DarkBrand)

// Toggle color scheme
fluxThemeState.setColorSchemePreference(ColorSchemePreference.DARK)
fluxThemeState.setColorSchemePreference(ColorSchemePreference.SYSTEM)
```

### Apply theme to your app

```kotlin
FluxTheme {
    // All children automatically receive theme colors
    MyApp()
}
```

### Create a custom theme

```kotlin
val MyBrandLightTheme = FluxThemeColors(
    primary = Color(0xFFFF6B35),
    secondary = Color(0xFF004E89),
    accent = Color(0xFF00B4D8),
    background = Color.White,
    surface = Color(0xFFF8F9FA),
    textPrimary = Color(0xFF212529),
    textSecondary = Color(0xFF6C757D),
    success = Color(0xFF28A745),
    warning = Color(0xFFFFC107),
    error = Color(0xFFDC3545),
    border = Color(0xFFDEE2E6),
    divider = Color(0xFFE9ECEF),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onError = Color.White,
    overlay = Color.Black.copy(alpha = 0.4f)
)
```

---

## File Structure

```
flux-android-ds/
|-- settings.gradle.kts
|-- build.gradle.kts
|-- gradle.properties
|-- LICENSE
|-- README.md
+-- src/main/java/com/fluxds/ds/
    |-- tokens/
    |   |-- FluxSpacing.kt          (8-step Dp spacing scale)
    |   |-- FluxRadius.kt           (6 corner radius presets)
    |   |-- FluxBorder.kt           (3 border widths)
    |   |-- FluxOpacity.kt          (5 opacity presets)
    |   |-- FluxShadow.kt           (3 shadow elevations)
    |   +-- FluxTypography.kt       (10 text styles)
    |-- theme/
    |   |-- FluxThemeColors.kt      (16 semantic colors data class)
    |   |-- FluxDefaultTheme.kt     (light + dark system themes)
    |   |-- FluxDarkBrandTheme.kt   (purple brand theme)
    |   +-- FluxTheme.kt            (CompositionLocal provider + state)
    |-- modifiers/
    |   +-- FluxShimmerEffect.kt    (skeleton loading modifier)
    +-- utils/
        +-- ColorUtils.kt           (hex-to-Color parser)
```

---

## License

MIT License - Copyright (c) 2026 Afzal Siddiqui
