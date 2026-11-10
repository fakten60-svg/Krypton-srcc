# Krypton evidence

| File | Purpose |
|---|---|
| `cfr/` | CFR decompile of all 607 classes |
| `vf/` | Vineflower decompile |
| `assets/` | `Io/a` module registry, `c` setting labels, `d` setting records, `b` runtime key |
| `gui/` | recovered GUI/ClickGUI classes plus `GUI_INDEX.md` |
| `hud/` | recovered HUD modules/support plus `HUD_INDEX.md` |
| `mixins/` | 47 recovered `@Mixin` classes plus `MIXIN_INDEX.md` |
| `modules.json` | live module registry: 88 entries / 87 named modules / 459 settings |
| `modules.csv`, `settings.csv` | flat registry and setting tables |
| `class-inventory.csv/json` | 607 classes, 12,063 methods, 1,400 native methods, 220 native classes |
| `module-native-coverage.csv` | module to native class/method coverage |
| `native/` | `e.dll`, `f.dll`, native report and hashes |
| `runtime-dump.txt` | raw live reflection dump of the module/settings graph |
| `krypton-launch.log` | successful Fabric launch log |
| `krypton-gui.png`, `krypton-gui-final.png` | live ClickGUI screenshots |

Native `e.dll` is jvmtp; `f.dll` binds module metadata. The original jar launches
and the GUI/registry dump was captured without enabling modules.

Clean equivalents are in the source tree:

- `source/src/main/java/com/krypton/clean/gui` - ClickGUI screen, category panels,
  module buttons and setting widgets
- `source/src/main/java/com/krypton/clean/hud` - HUD manager, editor, elements and
  renderer facade
- `source/src/main/java/com/krypton/clean/mixins` - mixin registry (47 recovered
  descriptors), bridge and 16 typed hook classes
