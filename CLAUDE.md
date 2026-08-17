# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project overview

SwingFx is a drop-in-compatible reimplementation of `java.awt`/`javax.swing`/`javax.accessibility`
backed by a JavaFX rendering engine. The goal: take an existing Swing/AWT codebase, change only the
import statements, and have it run unmodified on top of JavaFX. Single-module Gradle (Kotlin DSL)
project; the library lives entirely under `lib/`.

## Commands

Build/test (run from repo root, uses the Gradle wrapper):

```
./gradlew compileJava          # compile main sources
./gradlew test                 # run the full JUnit 5 (Jupiter) test suite
./gradlew test --tests org.example.ComponentAndModelTest        # single test class
./gradlew test --tests org.example.ComponentAndModelTest.testButtonAndAction  # single test method
./gradlew check                # compile + test
./gradlew run                  # launch org.example.demo.SwingFxDemoApp (the showcase app)
```

Migration tool, for rewriting a *different* project's imports from real Swing/AWT to SwingFx:

```
python3 scripts/migrate_to_swingfx.py --dry-run /path/to/project   # preview
python3 scripts/migrate_to_swingfx.py /path/to/project             # apply
python3 scripts/migrate_to_swingfx.py --include-fqcn /path/to/project  # also rewrite fully-qualified names in code, not just imports
```
(`scripts/migrate_to_swingfx.sh` is a thin wrapper around the same script.) This tool is not part of
the library build — it's a standalone adoption aid, and its `IMPORT_REPLACEMENTS` table is the
authoritative map of which `java.awt.*`/`javax.swing.*` subpackages become which `swingfx.*` subpackages.

## Hard rule

**NEVER add Swing/AWT code to support third-party libraries.** SwingFx is a drop-in replacement for
Swing/AWT, not a compatibility shim that bends to match one — third-party code must adapt to
SwingFx's API (via the import-rewriting migration script or manual porting), not the other way
around. Do not special-case, wrap, or reintroduce real `java.awt`/`javax.swing` types into
`swingfx.*` to make some external library work.

## Architecture

### Package mirroring

`swingfx.awt`, `swingfx.swing`, `swingfx.accessibility` (with the same subpackage layout as their
JDK counterparts — e.g. `swingfx.swing.text.html`, `swingfx.awt.geom`, `swingfx.swing.plaf.synth`)
mirror the real JDK packages class-for-class and method-for-method. When adding or changing a class,
match the corresponding `java.awt`/`javax.swing` API surface rather than inventing new signatures —
consumers' code is expected to compile against SwingFx with zero changes beyond import lines.

### Rendering bridge (`swingfx.core`)

- `SwingFxToolkit` — owns the JavaFX `Platform` lifecycle (lazy `Platform.startup`, safe to call from
  any thread), thread-marshalling helpers (`runOnFxThread`, `runOnFxThreadAndWait`), and conversions
  between SwingFx value types (`Color`, `Font`, `Cursor`, `Insets`) and their JavaFX equivalents.
  `swingfx.awt.Component` calls `SwingFxToolkit.init()` in a static initializer, so touching almost
  any SwingFx class boots JavaFX.
- `FxGraphics2D` — implements AWT-style `Graphics2D` painting on top of a JavaFX `GraphicsContext`.
  This is what `paintComponent`/`paintBorder` calls actually draw into.
- `SwingContainerPane` — a JavaFX `Pane` that hosts an unmanaged `Canvas` (painted via
  `FxGraphics2D`) plus child FX nodes, and delegates all sizing/layout to the wrapped
  `swingfx.awt.Container` and its Swing `LayoutManager` (`container.doLayout()`,
  `getPreferredSize()`/`getMinimumSize()` drive the JavaFX `computePref*`/`computeMin*` overrides).
  This is the seam where "Swing layout semantics" meet "JavaFX scene graph."

### Component model

`swingfx.awt.Component`/`Container` and `swingfx.swing.JComponent` (which extends `Container`) are
**ground-up reimplementations**, not subclasses of `java.awt.Component`/`javax.swing.JComponent`.
Each wraps a JavaFX `Node` via a protected `fxNode` field. Likewise the geometry/value types
(`Point`, `Rectangle`, `Dimension`, `Insets`, `Color`, `Cursor`, `Image`, ...) are independent classes
that happen to share the JDK's API shape — they are *not* type-compatible with `java.awt.*` types,
only source-compatible after import rewriting. `Font` is the one exception: `swingfx.awt.Font extends
java.awt.Font`. That inconsistency currently breaks compilation (`Font.getTransform()` overrides
`java.awt.Font.getTransform()` but returns `swingfx.awt.geom.AffineTransform`, which isn't a subtype
of `java.awt.geom.AffineTransform`) — worth knowing if you're touching `swingfx.awt.Font` or hunting
a `compileJava` failure.

### Vendored binding/component libraries (`org.jdesktop.*`)

These are adapted from the SwingLabs ecosystem (JSR-295-style beans binding, SwingX):

- `org.jdesktop.beansbinding` — generic property-binding framework (`Binding`, `AutoBinding`,
  `BeanProperty`, `ELProperty`, `Converter`, `Validator`). Deliberately has zero dependency on any
  Swing/AWT type, real or SwingFx.
- `org.jdesktop.observablecollections` — `ObservableList` used as a binding source.
- `org.jdesktop.swingbinding` — bridges beansbinding to UI components (`JTableBinding`,
  `JListBinding`, `JComboBoxBinding`). It intentionally holds the target component as `Object` and
  works through reflection so a single binding class supports *either* real `javax.swing.JTable` or
  `swingfx.swing.JTable` (and same for JList/JComboBox) — don't tighten these fields to a concrete
  SwingFx type.
- `org.jdesktop.swingx` — extra components/layout managers not in this file's package-mirroring
  contract (`JXTreeTable`, `JXHyperlink`, `HorizontalLayout`/`VerticalLayout`/`StackLayout`,
  `DropShadowBorder`, `Highlighter`), plus tree-table support classes in `treetable/`.

### Look and feel

`swingfx.swing.plaf` includes `basic`, `nimbus`, and a fairly complete `synth` implementation
(per-component `Synth*UI` classes plus `SynthStyle`/`SynthContext`/`SynthPainter`) — this is the
largest single subpackage and the place to look for how pluggable-look-and-feel painting is wired
through `FxGraphics2D`.

### Demo app

`org.example.demo.SwingFxDemoApp` (run via `./gradlew run`) is the canonical "what drop-in
compatibility looks like" reference — its own comment states the intent: only the `swingfx.awt.*`/
`swingfx.swing.*` imports differ from a normal Swing app. Use it as the sanity check when validating
that a new component or API addition behaves like real Swing.

### Dependencies

JavaFX 21 modules (`javafx.controls`, `fxml`, `graphics`, `base`, `web`, `swing`) via the
`org.openjfx.javafxplugin` Gradle plugin, `commons-math3`, `guava`, and `jakarta.el` (used by
`ELProperty` in beansbinding). Versions are pinned in `gradle/libs.versions.toml` and
`lib/build.gradle.kts`. Java toolchain: 21. Tests use JUnit Jupiter 6.0.1.
