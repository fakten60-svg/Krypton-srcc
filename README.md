# Krypton Client 1.0.0 — clean buildable recovery

Authorized reverse-engineering work. Do not redistribute the original client.

![Krypton ClickGUI running in Minecraft 1.21.11](source/assets/krypton-clickgui.png)

some modules were reworked but follow og logic

Discord: <https://discord.gg/k9g3sNdbF>

---

## Package contents

| Path | What it is |
|---|---|
| `KryptonClient.jar` | Original recovered runnable artifact (byte-identical) |
| `source/` | Clean Java API + 87 rewritten modules + GUI/HUD/mixins + build scripts |
| `evidence/` | Decompiles, live registry dump, native DLLs, screenshots, logs |
| `reports/` | Recovery, launch, fidelity and native-analysis reports |
| `CREDITS.txt` | `inside Mxrk was here` |

## Artifact

| Item | Value |
|---|---|
| Jar | `KryptonClient.jar` |
| Size | 14,281,787 bytes |
| SHA-256 | `8f4c7ade70da5e694a73e6f6c0a613c4a53397777d324510c8ef7ecf6a29f346` |
| Minecraft | 1.21.11 |
| Fabric Loader | >= 0.19.0 |
| Java | 21 |
| Classes | 607 |
| Methods | 12,063 |
| Native methods | 1,400 |
| Native classes | 220 |
| Live modules | **87** |
| Categories | **6** |
| Settings | **455** |
| Java sources | **186** |
| Compiled classes | **202** |
| Recovered mixins | **47** |

Category split: Combat 24, Misc 22, Render 20, Donut 9, BaseFinding 7, Client 5.
The live registry has one extra blank Client entry; it is excluded from the
clean module set and retained in `evidence/modules.json`.

## Build

```powershell
cd source
.\compile.ps1
```

or:

```powershell
cd source
.\gradlew.bat build
```

The Gradle reference jar is `source/build/libs/krypton-clean.jar`.

## Validation

```text
Module/description/category parity: 87/87, 0 mismatches
Setting label/count parity        : 455/455, 0 mismatches
Forbidden markers / empty bodies  : 0
Clean compile                     : 186 sources -> 202 classes, PASS
Registry/lifecycle smoke          : 87 modules, 455 settings, 0 failures
Surface smoke                     : GUI + 10 HUD elements + 47 mixins, PASS
Gradle build                      : BUILD SUCCESSFUL
```

## Runtime

Original jar launched through Prism instance `Krypton-Recovered` with
Minecraft 1.21.11, Fabric Loader 0.19.5, Fabric API 0.141.6 and Java 21:

- `[Krypton] Bypassing Auth...`
- 87 named modules, 6 categories, 455 settings
- ClickGUI opens
- no client crash

Proof: `evidence/krypton-gui.png`, `evidence/krypton-launch.log`.

## GUI, HUD and mixins

The clean tree now includes the full recovered surface, not just modules:

- **GUI** — `ClickGUIScreen`, category panels, module buttons, setting widgets,
  theme and 2D renderer. 7 classes; 30 recovered GUI classes in `evidence/gui`.
- **HUD** — manager, editor, watermark, module list, target, inventory, armor,
  potions, coordinates, radar, notifications and keybinds. 16 classes; 11
  recovered HUD classes in `evidence/hud`.
- **Mixins** — 47 recovered `@Mixin` descriptors, a dispatch bridge and 16 typed
  hook classes. Original mixin sources are in `evidence/mixins`.

Surface smoke output:

```text
SURFACE gui=true hud=10 mixins=47
```

## Native core

`e.dll` is a 17,079,808-byte **jvmtp** core:

- `.jvmtpbt`, `.jvmtpmf`, `jvmtp_seed`
- `JNI_OnLoad`, `Java_a_b804821ee8d998c32_a_init`
- anti-debug imports: `IsDebuggerPresent`, `CheckRemoteDebuggerPresent`,
  `EnumDisplayDevicesA`

`f.dll` (103,424 bytes) exports `Java_dev_krypton_Ig_bindModuleMetadata`.

44 of 87 modules are Java-dominant (<= 10% native methods); 43 are
native-assisted. The clean tree is a behavioral reconstruction, not a native
lift or byte-exact original source.

## Reports

- `reports/KRYPTON_RECOVERY_REPORT.md` — inventory, recovery, validation, limits
- `reports/KRYPTON_LAUNCH.md` — runtime verification
- `reports/KRYPTON_MODULE_FIDELITY.md` — per-module evidence basis
- `reports/KRYPTON_NATIVE_ANALYSIS.md` — jvmtp/JNI analysis and recovery limits
- `evidence/native/REPORT.md` — native file hashes, sections, imports/exports
- `evidence/gui/GUI_INDEX.md` — 30 recovered GUI classes
- `evidence/hud/HUD_INDEX.md` — 11 recovered HUD classes
- `evidence/mixins/MIXIN_INDEX.md` — 47 recovered mixins and targets

## Credits

inside Mxrk was here
