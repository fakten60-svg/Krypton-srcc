# Krypton Client 1.0.0 — clean recovered source

Authorized reverse-engineering work. Do not redistribute the original client.

![Krypton ClickGUI running in Minecraft 1.21.11](assets/krypton-clickgui.png)

some modules were reworked but follow og logic

Discord: <https://discord.gg/k9g3sNdbF>

---

## What this is

A clean, buildable Java reference for the recovered Krypton Client 1.0.0
Fabric mod. It contains every live module, its exact name/description/category,
and its setting declarations. The module bodies are readable behavioral
reconstructions — not byte-exact original source.

| Item | Value |
|---|---|
| Original jar | `KryptonClient.jar` |
| Size | 14,281,787 bytes |
| SHA-256 | `8f4c7ade70da5e694a73e6f6c0a613c4a53397777d324510c8ef7ecf6a29f346` |
| Minecraft | 1.21.11 |
| Fabric Loader | >= 0.19.0 |
| Java | 21 |
| Modules | **87** |
| Categories | 6 |
| Settings | **455** |
| Java sources | **186** |
| Compiled classes | **202** |
| GUI classes | **7** clean + 30 recovered evidence |
| HUD classes | **16** clean + 11 recovered evidence |
| Mixins | **47** recovered descriptors, 16 typed hooks |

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

Reference jar: `build/libs/krypton-clean.jar`.

## Validation

```text
Settings parity : 87/87 modules, 455/455 settings, 0 mismatches
Audit           : 0 forbidden markers, 0 empty lifecycle bodies
Compile         : 186 sources -> 202 classes, PASS
Smoke test      : 87 modules, 455 settings, 0 failures
Surface smoke   : GUI + 10 HUD elements + 47 mixins, PASS
Gradle          : BUILD SUCCESSFUL
```

## Layout

```text
source/
  src/main/java/com/krypton/clean/
    modules/        87 modules in 6 categories
    game/           player, entity, world, item, inventory, interaction
    event/          packet, chat, sound, block update
    render/         render context, boxes, vectors, projection
    settings/       clean setting API
    util/           timers, math, rotation, colour, filters
    gui/            ClickGUI screen, panels, module buttons, setting widgets
    hud/            HUD manager, editor, 10 elements, renderer facade
    mixins/         47-descriptor registry, bridge, 16 typed hooks
    KryptonClean    module registry
  compile.ps1
  build.gradle
  tools/SmokeTest.java
  tools/SurfaceSmoke.java
```

## Original runtime

The original jar was launched through Prism instance `Krypton-Recovered`
(Minecraft 1.21.11, Fabric Loader 0.19.5, Fabric API 0.141.6, Java 21):

- 87 named modules, 6 categories, 455 settings
- ClickGUI opens
- no client crash
- screenshot: `assets/krypton-clickgui.png`

## Native protection

The real module bodies are split between Java bytecode and `e.dll`, a **jvmtp**
JNI/C++ core (`.jvmtpbt`, `.jvmtpmf`, `jvmtp_seed`, `JNI_OnLoad`). `f.dll`
exports `Java_dev_krypton_Ig_bindModuleMetadata`. Anti-debug imports include
`IsDebuggerPresent`, `CheckRemoteDebuggerPresent` and `EnumDisplayDevicesA`.

44 of 87 modules are Java-dominant (native methods are <= 10% of the class);
43 are native-assisted. Per-module basis:
`reports/KRYPTON_MODULE_FIDELITY.md`.

## Evidence

- `evidence/cfr`, `evidence/vf` — decompiles of all 607 classes
- `evidence/modules.json`, `modules.csv`, `settings.csv` — live registry
- `evidence/class-inventory.csv/json` — 607 classes / 12,063 methods / 1,400 native
- `evidence/module-native-coverage.csv` — module-to-native coverage
- `evidence/gui/`, `evidence/hud/`, `evidence/mixins/` — curated class copies and indexes
- `evidence/native/e.dll`, `f.dll`, `REPORT.md` — native evidence
- `evidence/krypton-gui.png`, `krypton-launch.log`, `runtime-dump.txt`
- `reports/KRYPTON_RECOVERY_REPORT.md`, `KRYPTON_LAUNCH.md`,
  `KRYPTON_MODULE_FIDELITY.md`, `KRYPTON_NATIVE_ANALYSIS.md`

## Credits

inside Mxrk was here
