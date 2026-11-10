# Krypton native evidence

## Files

| File | Size | SHA-256 |
|---|---:|---|
| `e.dll` | 17,079,808 | `623d406568b3d105aa4e0f01551f774683d7e7c5189eacb80a9a21f5b6acce3f` |
| `f.dll` | 103,424 | `81b213a445347483d01865017bffdd54499cda4d3229621a6177918d089c7b7a` |

## Protector identification

`e.dll` contains:

- `.jvmtpbt` section
- `.jvmtpmf` section
- export `jvmtp_seed`
- export `JNI_OnLoad`
- export `Java_a_b804821ee8d998c32_a_init`

This is **jvmtp**, a Java-bytecode-to-C++/JNI transpiler/protector. It is not
VMProtect or Themida. The Java jar still contains native declarations; selected
method bodies were moved into `e.dll`.

`f.dll` exports:

```text
Java_dev_krypton_Ig_bindModuleMetadata
```

It binds the live module metadata/settings registry to the native module objects.

## Native hardening

`e.dll` imports:

- `CheckRemoteDebuggerPresent`
- `IsDebuggerPresent`
- `EnumDisplayDevicesA`

`f.dll` imports `IsDebuggerPresent` and `QueryPerformanceCounter`.

The live checker cluster is at `0x7FFAF528A250`; `EnumDisplayDevicesA` and
several process/module enumeration imports have no direct references and appear
to be unused or decoys. The `.jvmtpbt` debugger check is gated by manifest
version `1`; the shipped manifest is version `2`, so it is skipped.

## Registration and recovery

- `.jvmtpmf` is a 24-byte manifest: magic `1KAPTMVJ`, version `2`, size
  `0x00BC3F96`, offset `-0x1044000` (the whole `.text`). The in-place decrypt
  path only runs for version `1`, so the shipped `.text` is plaintext x86-64.
- Native registration is lazy and per class: each transformed class calls
  `a.b804821ee8d998c32.a.init(ThisClass.class, id)` from `<clinit>`; the DLL
  switches on the class id and copies a `JNINativeMethod[]` from `.rdata`.
- A `.rdata` scan found **1,398** 24-byte `JNINativeMethod` records, i.e.
  1,400 native methods minus the two direct exports.
- `dev.krypton.17` was verified end-to-end: class id `2`, table
  `0x7FFAF5556F30`, 26 records, matching 26 Java native methods in order.
- The 87 named modules reference 62 native classes and only 196 native methods;
  1,204 native methods live in core/helper classes.
- `.text` is 12,337,046 bytes with 7,306 functions (median 148 bytes), so the
  17 MB is not 1,400 large hand-written module methods.

Full analysis: `reports/KRYPTON_NATIVE_ANALYSIS.md`.

## Sections

`e.dll` PE32+ x86-64:

| Section | Size | Notes |
|---|---:|---|
| `.text` | 0xBC3F96 (~12.3 MB) | plaintext native code |
| `.rdata` | 0x21E2C4 (~2.2 MB) | Java strings/descriptors/JNI tables |
| `.buildid` | 0x1C | Repro build id |
| `.data` | 0x248C45 (~2.4 MB) | writable data, plaintext JNI names |
| `.pdata` | 0x15678 | exception unwind |
| `.jvmtpbt` | 0x743 | jvmtp bootstrap/anti-debug |
| `.jvmtpmf` | 0x18 | jvmtp manifest (version 2) |
| `.tls` | 0x3C30 | thread-local storage |
| `.reloc` | 0x44E0 | relocations |

## Native strings observed

The native library contains Java descriptors and JNI-style strings including:

- `java/lang/String`
- `java/util/List`
- `java/util/concurrent/atomic/AtomicLong`
- `java/lang/invoke/MethodHandles$Lookup`
- `JNI_OnLoad`
- `Java_a_b804821ee8d998c32_a_init`
- `class cast exception`

The presence of Java descriptors and `JNI_OnLoad` is consistent with transpiled
JNI code, not a pure native VM.

## Recovery implications

- Plain jvmtp output is structured C++/JNI and is materially easier to analyze
  than a native VM.
- JNI-heavy methods can be recovered through JNI call tracing, `RegisterNatives`
  mapping and static JNI type recovery.
- Pure native computation methods still require IDA/Ghidra and manual analysis.
- The anti-debug checks should be bypassed or the DLL analyzed offline.
- There is no PDB in the artifact. Exact original source remains unavailable.
