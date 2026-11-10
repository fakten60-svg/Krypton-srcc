# Krypton GUI, HUD and mixin recovery

Date: 2026-11-09

## Scope

This report covers the non-module surfaces requested for the clean Krypton tree:

- ClickGUI and GUI widget classes;
- HUD manager, editor and element classes;
- recovered Fabric `@Mixin` classes.

The module tree is separate: 87 modules / 455 settings, documented in
`KRYPTON_RECOVERY_REPORT.md` and `KRYPTON_MODULE_FIDELITY.md`.

## GUI

The original ClickGUI is the screen class `dev.krypton.56`, which implements the
screen marker `dev.krypton.9z_0`. The abstract screen bases are `dev.krypton.3m_0`,
`dev.krypton.21` and `dev.krypton.1w_0`; the widget/panel implementations extend
`3m_0` (`31`, `36`, `3b`, `3b_0`, `3h_0`, `3o`, `3s`, `3s_0`, `3v_0`, `3q_0`).
The Screen mixin `dev.krypton.1o` cancels vanilla screen rendering when the
current screen implements `9z_0`.

Clean equivalents under `source/src/main/java/com/krypton/clean/gui`:

| Class | Role |
|---|---|
| `ClickGUI` | Module/category/search model |
| `ClickGUIScreen` | Full screen layout, tabs, search, input routing |
| `CategoryPanel` | Category panel with scroll and filtering |
| `ModuleButton` | Module row, toggle and expandable settings |
| `SettingWidget` | Bool/slider/range/mode/item/keybind/text/color editor |
| `Theme` | Accent, panel, text and state palette |
| `GuiRenderer` | 2D panel/text/toggle/bar/scrollbar helpers |

Counts: **7 clean classes**, **30 recovered evidence classes** in
`evidence/gui/GUI_INDEX.md`.

## HUD

The original HUD is the 35-setting module `dev.krypton.6n` (58 methods). The
related HUD modules are `6m` (Inventory HUD), `6f` (NameTags), `6h` (Target HUD),
`6a` (Music HUD) and `6d` (SwingSpeed).

Clean equivalents under `source/src/main/java/com/krypton/clean/hud`:

| Class | Role |
|---|---|
| `HudManager` | Element registry, editor state, dispatch |
| `HudEditorScreen` | Editor open/close/render/input facade |
| `HudElement` | Draggable element base |
| `HudElementType` | 10 element types and defaults |
| `HudContext` | Per-frame client/modules/theme bundle |
| `HudRenderer` | Backwards-compatible HUD facade |
| `WatermarkElement` | KRYPTON watermark |
| `ModuleListElement` | Enabled-module array list |
| `TargetElement` | Target name/health/distance |
| `InventoryElement` | 9-slot hotbar with counts/durability |
| `ArmorElement` | 4 armor slots with durability |
| `PotionElement` | Active item/absorption/health |
| `CoordsElement` | XYZ and nether coordinates |
| `RadarElement` | Nearby-player radar |
| `NotificationElement` | Timed notification feed |
| `KeybindElement` | Enabled-module keybind list |

Counts: **16 clean classes**, **11 recovered evidence classes** in
`evidence/hud/HUD_INDEX.md`.

## Mixins

`evidence/mixins/MIXIN_INDEX.md` lists **47 recovered `@Mixin` classes**. Targets
include `class_310` (MinecraftClient), `class_437` (Screen), `class_746`
(ClientPlayerEntity), `class_1309` (LivingEntity), `class_1297` (Entity),
`class_2535` (ClientConnection), `class_4184` (Camera), `class_268` (ChatHud),
`class_757` (GameRenderer) and `class_852` (Block).

Clean equivalents under `source/src/main/java/com/krypton/clean/mixins`:

- `MixinRegistry` — 47 descriptors (original class, target, injection, source);
- `MixinDescriptor` — descriptor record;
- `MixinContext` — typed hook payload;
- `MixinHandler` / `RecoveredMixin` — generic handler;
- `MixinBridge` — dispatches hooks into all 87 clean modules;
- 16 typed hooks: screen, keyboard, mouse, client tick, world render, HUD render,
  packet, chat, entity spawn, entity death, attack, block update, block break,
  block place, camera, item use.

The original mixin bodies reference Minecraft/Fabric mappings, encrypted strings
and native methods. They are retained as evidence; the clean mixin layer is a
compileable surface, not a Fabric runtime replacement.

## Validation

```text
Clean compile  : 186 sources -> 202 classes, PASS
Module smoke   : 87 modules, 455 settings, 0 failures
Surface smoke  : SURFACE gui=true hud=10 mixins=47
Gradle build   : BUILD SUCCESSFUL
Reference jar  : 202 classes, 512,154 bytes
```

The surface smoke test exercises:

- ClickGUI open/render/click/search/scroll/close;
- HUD manager render, editor drag, notification push;
- every typed mixin hook;
- a generic `RecoveredMixin` for each of the 47 descriptors.

## Limits

- The clean GUI/HUD classes are layout and behavior models. They compile and
  smoke-test against the local adapters, not against Minecraft's screen stack.
- The original GUI/HUD implementation is verified only through the original jar
  runtime screenshot and log.
- The clean mixin classes do not carry `@Mixin` annotations and do not transform
  Minecraft bytecode; they model the recovered hook surface.
- Exact original GUI/HUD/mixin bodies require the original source or a full
  Minecraft/Fabric mapping and native lift.
