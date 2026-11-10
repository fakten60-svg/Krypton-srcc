# Krypton Client 1.0.0 recovery report

Date: 2026-11-09

## Artifact

- `KryptonClient.jar` - 14,281,787 bytes
- SHA-256: `8f4c7ade70da5e694a73e6f6c0a613c4a53397777d324510c8ef7ecf6a29f346`
- Fabric mod id `krypton`, version `1.0.0`
- Minecraft 1.21.11, Fabric Loader >=0.19.0, Java 21
- Fabric API 0.141.6

## Inventory

| Metric | Value |
|---|---:|
| Classes | 607 |
| Methods | 12,063 |
| Native methods | 1,400 |
| Classes with native methods | 220 |
| SourceFile classes | 94 |
| Module registry entries | 88 (87 named modules) |
| Clean settings | 455 from the live registry |
| Native libraries | `e.dll` 17,079,808 bytes; `f.dll` 103,424 bytes |

Categories: Combat 24, Misc 22, Render 20, Donut 9, BaseFinding 7, Client 6
(one extra empty Client registry entry excluded from the clean module set).

## Obfuscation / protection

- jvmtp native transpilation (`jvmtp_seed`, `.jvmtpbt`, `.jvmtpmf`).
- `JNI_OnLoad` and `Java_a_b804821ee8d998c32_a_init` exports.
- Java string encryption/decryption (`dev.krypton.d`, `Constants`).
- Numeric/default-package classes and numeric Krypton classes.
- `f.dll` binds module metadata: `Java_dev_krypton_Ig_bindModuleMetadata`.
- Anti-debug imports: `IsDebuggerPresent`, `CheckRemoteDebuggerPresent`,
  `EnumDisplayDevicesA`.
- Loader rewrites module/category labels and bypasses the original auth service.

## Runtime

Krypton was launched through a cloned Prism instance `Krypton-Recovered`
using Fabric Loader 0.19.5, Fabric API 0.141.6 and Java 21:

- clients starts in offline singleplayer
- `[Krypton] Bypassing Auth...`
- 88 registry entries / 87 named modules
- 455 settings from the live registry
- no client crash

The original Realms feature request fails because the account is offline, but the
client/server still starts normally.

## Clean source

`source/src/main/java/com/krypton/clean` contains:

- 186 Java sources; 202 compiled classes with `compile.ps1`
- 87 clean module classes
- 6 categories
- 455 preserved setting declarations with exact labels, types and order
- module names, descriptions and categories copied from the live registry
- local game/event/render/settings/util adapters
- `KryptonClean` registry
- 7 clean GUI classes (ClickGUI screen, panels, module buttons, setting widgets,
  theme, renderer)
- 16 clean HUD classes (manager, editor, 10 elements, renderer facade)
- 47 recovered mixin descriptors, a dispatch bridge and 16 typed hook classes
- compile script, Gradle build, module smoke test, surface smoke test

The clean modules are **behaviorally inferred** from the live module names,
descriptions, setting labels, decompiled class structure and native evidence.
They are not byte-exact original Java.

## Validation

| Check | Result |
|---|---|
| Module files | 87/87 |
| Module name/description/category parity | 87/87, 0 mismatches |
| Setting label/count parity | 455/455, 0 mismatches |
| Forbidden markers / empty lifecycle bodies | 0 |
| Clean Java compile | 186 sources -> 202 classes, PASS |
| Registry/lifecycle smoke | 87 modules, 455 settings, 0 failures |
| Surface smoke | GUI + 10 HUD elements + 47 mixins, PASS |
| Gradle build | `BUILD SUCCESSFUL` |
| Reference jar | `build/libs/krypton-clean.jar`, 512,154 bytes, 202 classes |
| Fidelity basis | 44 Java-dominant modules, 43 native-assisted modules |

Per-module evidence basis: `reports/KRYPTON_MODULE_FIDELITY.md`.

## Native evidence

See `evidence/native/REPORT.md` and `reports/KRYPTON_NATIVE_ANALYSIS.md`.

The native module logic is jvmtp-generated JNI/C++; it was not fully lifted in
this pass. Evidence is retained for a later native/JNI recovery pass.

Key native findings:

- `e.dll` is PE32+ x86-64 with 9 sections and 3 exports (`JNI_OnLoad`,
  `Java_a_b804821ee8d998c32_a_init`, `jvmtp_seed`).
- `.jvmtpmf` is a 24-byte manifest, version `2`; the `.text` decrypt path only
  runs for version `1`, so the shipped `.text` is plaintext and analyzable.
- Native registration is lazy and per class via
  `a.b804821ee8d998c32.a.init(ThisClass.class, id)`.
- A `.rdata` scan found **1,398** 24-byte `JNINativeMethod` records, matching
  1,400 native methods minus the two direct exports.
- The 87 modules reference 62 native classes and 196 native methods; 1,204 native
  methods are in core/helper classes.
- Anti-debug is real (`IsDebuggerPresent`, `CheckRemoteDebuggerPresent`) but the
  manifest-version-2 path skips the `.jvmtpbt` debugger check; `EnumDisplayDevicesA`
  has no direct reference and appears unused.

## Evidence

- `evidence/cfr` - CFR decompile of all 607 classes
- `evidence/vf` - Vineflower decompile
- `evidence/modules.json` - live registry dump
- `evidence/modules.csv`, `settings.csv`
- `evidence/class-inventory.csv/json`
- `evidence/module-native-coverage.csv`
- `evidence/assets` - module metadata, settings labels, settings records
- `evidence/gui` - 30 recovered GUI/ClickGUI classes and index
- `evidence/hud` - 11 recovered HUD module/support classes and index
- `evidence/mixins` - 47 recovered `@Mixin` classes and index
- `evidence/native` - both DLLs and native report
- `evidence/krypton-gui.png`, `krypton-launch.log`, `runtime-dump.txt`

## Final limits

- Native bodies remain in `e.dll`; clean modules are inferred behavior.
- Clean source compiles against local adapters, not Minecraft/Fabric.
- The clean GUI/HUD/mixin layer is a compileable reference surface; runtime
  verification of the original ClickGUI uses the original jar.
- Exact original source would require the original build/PDB or a full jvmtp
  native lift.
