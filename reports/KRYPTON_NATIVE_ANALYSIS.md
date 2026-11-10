# Krypton Native Analysis - `e.dll` / `f.dll`

Date: 2026-11-09
Workspace: `C:\Users\dogst\AppData\Local\Temp\opencode\krypton_clean`
Scope: PE/native evidence only. No clean module source or evidence binary was modified.

## 0. Executive summary

- Both DLLs are **PE32+ x86-64** Windows DLLs.
- `e.dll` is a **jvmtp**-generated JNI/C++ core: 17,079,808 bytes, 9 sections, 78 imports, and only **3 exports**:
  - `JNI_OnLoad`
  - `Java_a_b804821ee8d998c32_a_init`
  - `jvmtp_seed`
- `f.dll` is a small JNI helper: 103,424 bytes, one export `Java_dev_krypton_Ig_bindModuleMetadata`.
- `.jvmtpbt` contains the jvmtp bootstrap/decrypt/anti-debug code; `.jvmtpmf` is a 24-byte manifest. The manifest is **version 2** and points at the entire `.text` section (`size = 0x00BC3F96`, offset `-0x1044000`). The decrypt path only runs when the version is `1`; with version `2`, the in-place `.text` decrypt is skipped. The shipped `.text` is therefore normal, coherent x86-64 code and is statically analyzable.
- Native registration is **lazy, per class**, not via 1,400 `Java_*` exports. Every transformed class calls `a.b804821ee8d998c32.a.init(ThisClass.class, id)` from `<clinit>`; the exported `init` switches on the numeric class id and registers a per-class array of JNI native methods.
- A scan of `.rdata` found **1,398** 24-byte `JNINativeMethod`-shaped records (`name*`, `signature*`, `fn*`). That is exactly **1,400 - 2** direct-export methods:
  - `a.b804821ee8d998c32.a.init` (exported from `e.dll`)
  - `dev.krypton.Ig.bindModuleMetadata` (exported from `f.dll`)
- The per-class table mechanism was verified end-to-end on `dev.krypton.17`: class id `2`, table at `0x7FFAF5556F30`, `0x270` bytes = 26 records, count `0x1A` = 26, matching the class's 26 native methods in declaration order. Names, descriptors, and function pointers are all recoverable.
- Anti-debugging is real but narrower than the import list suggests: `IsDebuggerPresent` and `CheckRemoteDebuggerPresent` are live in a `.text` checker cluster at `0x7FFAF528A250`; several imported process/module/display APIs have **no direct references** in `.text`/`.jvmtpbt` and appear to be unused or decoys. The `JNI_OnLoad`/`.jvmtpbt` debugger check is gated by manifest version `1`, so it is skipped in this version-2 build.
- This is **not** a native VM and **not** a byte-exact native lift. The native bodies are generated JNI/C++ with plaintext JNI names/descriptors; the hard problems are volume, JNI-heavy helper code, class-id association for a minority of classes, and semantic decompilation - not unpacking.

## 1. Artifacts and hashes

| Artifact | Size | SHA-256 |
|---|---:|---|
| `evidence/native/e.dll` | 17,079,808 | `623D406568B3D105AA4E0F01551F774683D7E7C5189EACB80A9A21F5B6ACCE3F` |
| `evidence/native/f.dll` | 103,424 | `81B213A445347483D01865017BFFDD54499CDA4D3229621A6177918D089C7B7A` |
| `KryptonClient.jar` | 14,281,787 | `8F4C7ADE70DA5E694A73E6F6C0A613C4A53397777D324510C8EF7ECF6A29F346` |

The DLLs embedded in the jar (`dev/krypton/Io/e.dll`, `dev/krypton/Io/f.dll`) are byte-identical to the evidence copies. `e.dll` and `f.dll` contain no PDB path and no COFF symbol table.

## 2. PE architecture, sections, exports, imports

### 2.1 `e.dll`

`objdump -f`:

```text
file format pei-x86-64
architecture: i386:x86-64
start address: 0x00007ffaf47911f0
```

PE header facts:

| Field | Value |
|---|---|
| Magic | `0x020B` (PE32+) |
| Machine | `0x8664` (x86-64) |
| Image base | `0x00007FFAF4790000` |
| Entry point RVA | `0x000011F0` |
| Size of image | `0x0104F000` |
| Section alignment / file alignment | `0x1000` / `0x200` |
| Subsystem | Windows GUI (2) |
| DllCharacteristics | `0x0160` - HIGH_ENTROPY_VA, DYNAMIC_BASE, NX_COMPAT |
| Checksum | 0 |
| Debug directory | `.buildid`, type 16 "Repro" only |
| Export directory name | `linked-x86_64-windows` |
| Linker | 14.0 |

Sections (`objdump -h`):

| # | Name | Virtual size | VMA | File offset | Raw size | Notes |
|---:|---|---:|---|---:|---:|---|
| 0 | `.text` | `0x00BC3F96` | `0x7FFAF4791000` | `0x400` | `0x00BC4000` | native code |
| 1 | `.rdata` | `0x0021E2C4` | `0x7FFAF5355000` | `0xBC4400` | `0x0021E400` | JNI tables, descriptors |
| 2 | `.buildid` | `0x0000001C` | `0x7FFAF5574000` | `0xDE2800` | `0x200` | Repro build id |
| 3 | `.data` | `0x00248C45` | `0x7FFAF5575000` | `0xDE2A00` | `0x00248E00` | writable, plaintext JNI strings |
| 4 | `.pdata` | `0x00015678` | `0x7FFAF57BE000` | `0x102B800` | `0x15800` | x64 unwind |
| 5 | `.jvmtpbt` | `0x00000743` | `0x7FFAF57D4000` | `0x1041000` | `0x800` | jvmtp bootstrap |
| 6 | `.jvmtpmf` | `0x00000018` | `0x7FFAF57D5000` | `0x1041800` | `0x200` | jvmtp manifest |
| 7 | `.tls` | `0x00003C30` | `0x7FFAF57D6000` | `0x1041A00` | `0x3E00` | TLS |
| 8 | `.reloc` | `0x000044E0` | `0x7FFAF57DA000` | `0x1045800` | `0x4600` | relocations |

Section entropy (Shannon, bits/byte):

| Section | Entropy | Interpretation |
|---|---:|---|
| `.text` | 6.093 | normal x86-64 code, not encrypted |
| `.rdata` | 7.875 | dense pointer tables/metadata |
| `.data` | 0.754 | mostly zero-filled, sparse initialized data |
| `.pdata` | 6.252 | unwind records |
| `.jvmtpbt` | 5.792 | code |
| `.jvmtpmf` | 3.768 | 24-byte manifest |

Exports (`objdump -p`): only 3, ordinal base 1.

| Ordinal | RVA | VMA | Name |
|---:|---:|---|---|
| 1 | `0x01044730` | `0x7FFAF57D4730` | `JNI_OnLoad` |
| 2 | `0x00B73B60` | `0x7FFAF5303B60` | `Java_a_b804821ee8d998c32_a_init` |
| 3 | `0x00B73AF0` | `0x7FFAF5303AF0` | `jvmtp_seed` |

Imports: 10 DLLs, 78 functions.

| DLL | Count | Notable APIs |
|---|---:|---|
| `KERNEL32.dll` | 47 | `IsDebuggerPresent`, `CheckRemoteDebuggerPresent`, `CreateToolhelp32Snapshot`, `Process32FirstW/NextW`, `Module32FirstW/NextW`, `EnumSystemFirmwareTables`, `GetSystemFirmwareTable`, `DeviceIoControl`, `VirtualProtect`, `VirtualQuery`, `CreateFileMappingW`, `MapViewOfFile`, `GetTickCount64`, `QueryUnbiasedInterruptTime` |
| `ADVAPI32.dll` | 6 | `RegCloseKey`, `RegCreateKeyExA`, `RegEnumKeyExA`, `RegOpenKeyExA`, `RegQueryValueExA`, `RegSetValueExA` |
| `USER32.dll` | 1 | `EnumDisplayDevicesA` |
| CRT API sets | 24 | heap/private/runtime/stdio/string/time/utility |

### 2.2 `f.dll`

PE32+ x86-64, image base `0x180000000`, entry `0x1474`, no PDB, linker 14.44, timestamp 2026-10-18. Sections:

| # | Name | Virtual size | VMA | File offset |
|---:|---|---:|---|---:|
| 0 | `.text` | `0xCF90` | `0x180001000` | `0x400` |
| 1 | `.rdata` | `0x9876` | `0x18000E000` | `0xD400` |
| 2 | `.data` | `0xC00` | `0x180018000` | `0x16E00` |
| 3 | `.pdata` | `0xF3C` | `0x18001A000` | `0x17A00` |
| 4 | `.fptable` | `0x100` | `0x18001B000` | `0x18A00` |
| 5 | `.reloc` | `0x65C` | `0x18001C000` | `0x18C00` |

- One export: `Java_dev_krypton_Ig_bindModuleMetadata` at RVA `0x1050` / VMA `0x180001050`.
- Imports: only `KERNEL32.dll`, 74 functions, including `IsDebuggerPresent` and `QueryPerformanceCounter`.

## 3. jvmtp markers, `JNI_OnLoad`, `init`, `jvmtp_seed`

### 3.1 Marker strings and sections

`strings -n 4` finds exactly the expected marker set:

```text
@.jvmtpbtC
`.jvmtpmf
JNI_OnLoad
Java_a_b804821ee8d998c32_a_init
jvmtp_seed
```

No `VMProtect`, `Themida`, `.vmp`, or similar markers were found. The generated class shape (ordinary Java methods replaced with `native void _(Object[])`, plus per-class `a.init(Class,int)` and `Constants`/`Class 8` invokedynamic helpers) is consistent with a Java-bytecode-to-JNI/C++ transpiler/protector.

### 3.2 `.jvmtpmf` manifest and the skipped `.text` decrypt

24 bytes at file offset `0x1041800`:

```text
31 4B 41 50 54 4D 56 4A 02 00 00 00 96 3F BC 00 00 C0 FB FE FF FF FF FF
```

Decoded:

| Field | Value | Meaning |
|---|---|---|
| magic | `0x4A564D5450414B31` | ASCII bytes `1KAPTMVJ` (reversed `JV MTPAK1`) |
| version | `2` | decrypt path requires `1` |
| size | `0x00BC3F96` | exactly the `.text` virtual size |
| offset | `0xFFFFFFFFFEFBC000` = `-0x1044000` | `.jvmtpmf` VMA `0x7FFAF57D5000` - `0x1044000` = `.text` start `0x7FFAF4791000` |

`DllMain` is at `0x7FFAF57D4720`:

```asm
cmp edx, 1          ; DLL_PROCESS_ATTACH
je  0x7FFAF57D45E0
ret
```

`JNI_OnLoad` at `0x7FFAF57D4730`:

```asm
sub rsp, 0x28
call 0x7FFAF57D45E0
mov eax, 0x10006     ; JNI_VERSION_1_6
add rsp, 0x28
ret
```

The initializer `0x7FFAF57D45E0` does the following:

1. Verifies the manifest magic.
2. Requires version `== 1`, nonzero size.
3. Calls the `IsDebuggerPresent` wrapper at `0x45A0`; if true, calls `0x45C0` (`GetCurrentProcess` + `FlushInstructionCache`).
4. Calls `0x4000` to derive four 32-bit keys.
5. `VirtualProtect` on `manifest+offset`, length `size`, to RWX.
6. Calls `0x4020` to XOR/decrypt that region in place.
7. Restores protection, flushes the instruction cache, writes version `2`.

Because the shipped manifest is already **version 2**, steps 3-7 are skipped on both `DLL_PROCESS_ATTACH` and `JNI_OnLoad`. This is why `.text` disassembles coherently and why no unpacking is needed for static analysis. The decryptor is still present in `.jvmtpbt` and would matter for a version-1 build.

### 3.3 `jvmtp_seed`

`0x7FFAF5303AF0`:

```asm
test rcx, rcx
sete al
cmp  edx, 0x20
setl dl
or   dl, al
je   0x7FFAF5303B10
ret
```

So it validates `buffer != NULL && length >= 32`. At `0x3B10` it calls `0x5316AE0`, loads five globals at `0x57B8040..0x57B8050`, calls `0x47BE070`, then tail-jumps to the returned pointer with the original buffer in `rcx`.

Java side (`a/b804821ee8d998c32/a.java`):

```java
System.load(Ih.library("e.dll").toString());
byte[] seed = HexFormat.of().parseHex(
  "FC975091AAABFF9C43BCFAD83182E408B788E088A51EDAAFD3ED71AB5C05AE64");
NativeLibrary.getInstance(path).getFunction("jvmtp_seed")
  .invokeInt(new Object[]{seed, seed.length});
```

This is a seed-installation thunk. The exact downstream key schedule was **not** lifted; no claim is made that it decrypts the JNI name strings (those are already plaintext in `.data`).

### 3.4 `Java_a_b804821ee8d998c32_a_init`

`0x7FFAF5303B60` is a very large function (`0x116CD` bytes, ending at `0x7FFAF531522D`). Prologue:

```asm
push rsi; push rdi; push rbx
sub  rsp, 0xA80
mov  ebx, r9d        ; fourth JNI arg = class id
mov  rsi, r8         ; third JNI arg = jclass object
mov  rdi, rcx        ; JNIEnv*
```

It runs one-time setup helpers, then uses a **linear comparison chain on the class id**, not a jump table:

```text
test ebx,ebx                  ; id 0 path
cmp  ebx,1
...
cmp  ebx,0xD8                 ; id 216
```

Counted in the disassembly: **217 explicit `cmp ebx,imm` cases spanning 1..218** (id 159 is absent), plus the id-0 path. Id **219** also has no standalone compare; ids 159 and 219 are likely shared/fall-through cases. The id space therefore closely matches the 220 native classes, with two aliases/unresolved slots.

Each case copies an array of `count * 24` bytes from `.rdata` onto the stack and calls an internal JNI registration helper. Example for class id `2` (`dev.krypton.17`):

```asm
cmp  ebx, 2
...
lea  rdx, [0x7FFAF5556F30]   ; JNINativeMethod array
mov  r8d, 0x270              ; 624 bytes = 26 * 24
...
mov  r9d, 0x1A               ; 26 methods
call 0x7FFAF53154A0          ; registration helper (env, clazz, methods, count)
```

## 4. JNI registration pattern and class/method/descriptor mapping

### 4.1 Mechanism

For every transformed class:

```text
Java <clinit>
  +-> a.b804821ee8d998c32.a.init(ThisClass.class, numericId)
        +-> e.dll!Java_a_b804821ee8d998c32_a_init(JNIEnv*, jclass, ThisClass, id)
              +-> one-time jvmtp setup
              +-> switch (id)
              +-> copy JNINativeMethod[count] from .rdata
              +-> RegisterNatives(env, ThisClass, methods, count)
```

A `JNINativeMethod` on x64 is 24 bytes:

```c
typedef struct {
    const char* name;       // +0x00
    const char* signature;  // +0x08
    void*       fnPtr;      // +0x10
} JNINativeMethod;
```

The table records are in `.rdata`; both `name` and `signature` pointers point into `.data`, where the strings are **plaintext**, not encrypted. `fnPtr` points into `.text`.

This means the mapping is positional and fully static:

1. Read the Java class's `ACC_NATIVE` methods in class-file declaration order.
2. Read the class's table slice and count from the `init` case.
3. Pair table entry *i* with native method *i*; verify the plaintext name/signature strings.
4. The function pointer is the native implementation. At runtime add the actual DLL base (ASLR); the addresses below use the default image base.

### 4.2 Worked example: `dev.krypton.17` (class id 2)

Java: `17.java` has 26 native methods. The first eight are transformed instance methods (decompiler prints `_` because the real JVM names start with digits `8,7,4,5,9,3,6,7`); the remaining 18 are static helpers, including invokedynamic/reflection helpers. The class calls:

```java
a.b804821ee8d998c32.a.init(17.class, 2);
```

DLL case: table `0x7FFAF5556F30`, size `0x270` = 26 entries, count `0x1A` = 26. The table contents match the Java declarations exactly in order:

| # | Name | Descriptor | Native function |
|---:|---|---|---:|
| 0 | `8` | `([Ljava/lang/Object;)V` | `0x7FFAF51D60D0` |
| 1 | `7` | `([Ljava/lang/Object;)V` | `0x7FFAF51D6980` |
| 2 | `4` | `([Ljava/lang/Object;)V` | `0x7FFAF51D6F90` |
| 3 | `5` | `([Ljava/lang/Object;)V` | `0x7FFAF51D8470` |
| 4 | `9` | `([Ljava/lang/Object;)V` | `0x7FFAF51D9A60` |
| 5 | `3` | `([Ljava/lang/Object;)V` | `0x7FFAF51E5960` |
| 6 | `6` | `([Ljava/lang/Object;)V` | `0x7FFAF51E83C0` |
| 7 | `7` | `([Ljava/lang/Object;)Z` | `0x7FFAF51E9C40` |
| 8 | `a` | `(Ljava/lang/Exception;)Ljava/lang/Exception;` | `0x7FFAF51EB260` |
| 9 | `a` | `([B)Ljava/lang/String;` | `0x7FFAF51EB280` |
| 10 | `a` | `(IJ)I` | `0x7FFAF51EB7D0` |
| 11 | `a` | `(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I` | `0x7FFAF51EDA60` |
| 12 | `a` | `(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;` | `0x7FFAF51EDFF0` |
| 13 | `a` | `(JJ)I` | `0x7FFAF51EF070` |
| 14 | `a` | `()V` | `0x7FFAF51EF810` |
| 15 | `b` | `(JJ)Ljava/lang/Class;` | `0x7FFAF51F1940` |
| 16 | `a` | `(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;` | `0x7FFAF51F2110` |
| 17 | `b` | same `Field` descriptor | `0x7FFAF51F23C0` |
| 18 | `c` | `(JJ)Ljava/lang/reflect/Field;` | `0x7FFAF51F25C0` |
| 19 | `a` | `(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;` | `0x7FFAF51F3400` |
| 20 | `b` | same `Method` descriptor | `0x7FFAF51F3870` |
| 21 | `d` | `(JJ)Ljava/lang/reflect/Method;` | `0x7FFAF51F3A90` |
| 22 | `a` | `(...;JJ)Ljava/lang/invoke/MethodHandle;` | `0x7FFAF51F4CB0` |
| 23 | `a` | `(...;[Ljava/lang/Object;)Ljava/lang/Object;` | `0x7FFAF51F6CB0` |
| 24 | `b` | `(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;` | `0x7FFAF51F7130` |
| 25 | `1ad7bbd363` | `()V` | `0x7FFAF51F8220` |

Entry 25 is a synthetic hash-named `()V` method. It is present in `class-inventory.csv` (`native_names` ends with `1ad7bbd363`) but was not emitted by the decompiler in `17.java`. This pattern appears for 25 classes.

### 4.3 Global table scan: 1,398 records

Scanning `.rdata` for 24-byte records where both string pointers lie in `.data` and the function pointer lies in `.text` yields:

| Metric | Count |
|---|---:|
| Records | **1,398** |
| Unique function pointers | **1,398** |
| Function pointers exactly matching a `.pdata` function start | **1,393** |
| Function pointers in 16-byte `jmp 0x7FFAF4794160` thunks | **5** |
| Unique method-name strings | 152 |
| Unique descriptor strings | 130 |
| Hash-like `()V` marker methods | 25 |
| Records whose name/signature point into `.data` | 1,398 / 1,398 |

Top method names are heavily overloaded/obfuscated: `a` x327, `b` x199, `0` x122, `4` x89, `c` x84, `3` x82. The most common descriptors are `([Ljava/lang/Object;)V` (transformed ordinary method wrapper) and `()V`.

The arithmetic closes exactly:

```text
1,400 native methods in the 607 class files
-   2 native methods implemented by direct Java_* exports:
      a.b804821ee8d998c32.a.init        (e.dll)
      dev.krypton.Ig.bindModuleMetadata (f.dll)
= 1,398 JNINativeMethod records in e.dll
```

The scan is heuristic, but the exact 1,398 closure, the 1,398 unique function pointers, the 1,393 `.pdata` matches, and the independent class-17 check make a large false-positive population implausible.

The five non-`.pdata` pointers are all 16-byte `jmp 0x7FFAF4794160` thunks, not five independent implementations.

### 4.4 Class-id coverage and limits

- `init` contains 217 explicit id comparisons (1..218) plus an id-0 path.
- 135 distinct ids are directly tied to a Java class by `a.init(ThisClass.class, id)` in the decompiled tree. Example mappings: id `2` -> `17`, id `4` -> `5_`, id `5` -> `7y`, id `6` -> `7V`, id `8` -> `2j`, id `188` -> `8`.
- The remaining ids are not directly readable from the decompiled Java text because of omitted `<clinit>` bodies, case-sibling classes, or classes initialized indirectly. They are recoverable from class-file bytecode or a runtime hook of `init`/`RegisterNatives`.
- A class-file parser independently reproduced the inventory totals: **607 classes, 220 native classes, 1,400 native methods**. It also matched `dev.krypton.17` to the 26-record table uniquely. Many other classes have identical name/descriptor sequences, so sequence matching alone is ambiguous for 130 classes; the class id resolves them.

## 5. `f.dll` - `bindModuleMetadata`

Export `Java_dev_krypton_Ig_bindModuleMetadata` at `0x180001050` implements `native void bindModuleMetadata(Class<?>, Class<?>)`.

Observed JNI calls via the `JNIEnv` function table:

| Offset | JNI index | Function | Use |
|---:|---:|---|---|
| `0xA8` | 21 | `NewGlobalRef` | global-ref the second class argument |
| `0x388` | 113 | `GetStaticMethodID` | resolve `prepare(Ljava/lang/Object;)Z` on the second class |
| `0x6B8` | 215 | `RegisterNatives` | register one native on the first class |
| `0x720` | 228 | `ExceptionCheck` | check after registration |
| `0x30` | 6 | `FindClass` | `java/lang/IllegalStateException` |
| `0x70` | 14 | `ThrowNew` | `"Cannot bind recovered module metadata"` |
| `0x3B0` | 118 | `CallStaticBooleanMethodV` | call `prepare(arg)` |

It registers this native on the **first** class argument:

```text
name      = "1"
signature = "([Ljava/lang/Object;)Z"
fnPtr     = 0x180001030
```

`0x180001030` loads the global ref and `prepare` method id and tail-jumps to `0x180001000`, which calls `prepare(Object)` through `CallStaticBooleanMethodV`. On registration failure (`RegisterNatives != JNI_OK`), it throws `IllegalStateException("Cannot bind recovered module metadata")`.

Java caller (`Il.bootstrap`):

```java
Ig.bindModuleMetadata(someClass, Ij.class);
...
Ij.prepare(moduleObject);   // fills fields from /dev/krypton/Io/a
```

So `f.dll` is a small metadata-binding bridge, not a second native logic core.

## 6. Anti-debug / anti-analysis

### 6.1 Live checks

The `.jvmtpbt` check at `0x7FFAF57D45A0` is the classic pair:

```asm
call IsDebuggerPresent
test eax,eax
setne al
ret
```

and `0x45C0` calls `GetCurrentProcess` / `FlushInstructionCache`. But `0x45E0` only calls these when manifest version `== 1`; this build is version 2, so that path is **not executed**.

The live `.text` checker is a cluster at `0x7FFAF528A250`:

- `0x528A254` - `IsDebuggerPresent`
- `0x528A274` - `CheckRemoteDebuggerPresent(GetCurrentProcess(), &present)`
- If either reports a debugger, sets bit `0x1` in global `0x7FFAF559F414`.
- `0x528A3C0` is a small helper that also checks both APIs and returns a boolean.
- Checks for `0xCC` (INT3) at the first bytes of `0x528A3C0` and `0x528A410`; sets bit `0x40`.
- Calls `0x528A410` (large checker) and `0x528ACA0`; sets bits `0x10` / `0x80`.
- If the flag is nonzero, sets byte `0x7FFAF57BDC40 = 1`.

Live references found by direct RIP-relative call scan:

| API | Live call sites |
|---|---|
| `IsDebuggerPresent` | `0x528A254`, `0x528A347`, `0x528A3C4`, `0x57D45A4` |
| `CheckRemoteDebuggerPresent` | `0x528A274`, `0x528A367`, `0x528A3ED` |

### 6.2 Imported but not directly referenced

A byte scan of `.text` + `.jvmtpbt` for direct RIP-relative `call`/`mov` references to the IAT found **zero** direct references for:

`CreateToolhelp32Snapshot`, `Process32FirstW`, `Process32NextW`, `Module32FirstW`, `Module32NextW`, `EnumDisplayDevicesA`, `RegOpenKeyExA`, `RegQueryValueExA`, `RegCreateKeyExA`, `RegSetValueExA`.

`RegCloseKey` has one reference, `DeviceIoControl` one, `EnumSystemFirmwareTables` four, `GetSystemFirmwareTable` two. These may be reached indirectly or be unused. In particular, the earlier claim that `EnumDisplayDevicesA` is an active anti-debug check is **not supported by the direct xref evidence**; it is imported but unreferenced in the scanned code.

`f.dll` has two live `IsDebuggerPresent` references (`0x1800019DF`, `0x180005ECF`) and one `QueryPerformanceCounter` reference (`0x18000150D`). The `0x1800019DF` site sits in a CRT fatal-error / unhandled-exception path (it sets up `SetUnhandledExceptionFilter`/`UnhandledExceptionFilter`), not a standalone gate before the JNI export.

### 6.3 Practical bypass considerations

- **Preferred:** analyze offline. `.text` is plaintext in this build; no debugger is required to read it, and `jvmtp_seed` is not needed for static JNI mapping.
- For dynamic JNI tracing, hook or patch the IAT slots for `IsDebuggerPresent` (`0x7FFAF55613E0`) and `CheckRemoteDebuggerPresent` (`0x7FFAF55612D8`) to return 0. This neutralizes the two API checks.
- If the cluster still fires, patch `0x7FFAF528A3C0` to `xor eax,eax; ret`, or patch the top-level checker `0x7FFAF528A250` to `ret`. Clearing `0x7FFAF559F414` / `0x7FFAF57BDC40` is a less reliable alternative because the checker runs again.
- The INT3 checks mean software breakpoints at `0x528A3C0` / `0x528A410` are detectable. Use hardware breakpoints or patch the checker rather than placing `0xCC` there.
- No `NtQueryInformationProcess`, `NtSetInformationThread`, or `ThreadHideFromDebugger` imports were observed in the import table. Standard debugger-hiding is likely sufficient, but patching the two imports is deterministic.
- Because `JNI_OnLoad` returns before the version-1 anti-debug path, a tracer that attaches after load will not trip the `.jvmtpbt` check.

## 7. What is recoverable, and what is not

| Goal | Recoverability | Evidence / method |
|---|---|---|
| PE architecture, sections, exports, imports | **Complete** | `objdump -f/-h/-p`; tables above |
| jvmtp markers, manifest, JNI_OnLoad, seed, init | **Complete** | exports, disassembly, manifest bytes |
| Class/method/descriptor -> native function | **Complete for the 1,398 table records** | 24-byte records, plaintext names/sigs, class 17 verified |
| Class id -> Java class | **Partial in this pass; mechanically recoverable** | 135 ids direct from `<clinit>`; rest from bytecode/runtime |
| Native function boundaries | **Complete for 7,306 regions** | `.pdata`; 99.25% of `.text` |
| C-like pseudocode per function | **Feasible, not done here** | Ghidra/IDA on plaintext `.text`; JNI descriptors give types |
| Exact native semantics of all 1,400 methods | **No** - large manual/automated lift | 12.2 MB code, generated JNI, shared helpers |
| Exact original C++ source | **No** | no PDB, no symbols, generated code only |
| Original Java source | **No** | obfuscated bytecode + string/indy crypto; clean tree is inferred |
| Runtime argument/object behavior | **Yes, with tracing** | hook `init`, `RegisterNatives`, JNI calls |

Important limits:

- This report does **not** claim a full native lift. Only `jvmtp_seed`, `JNI_OnLoad`, the `init` prologue/case shape, the class-17 table, the `f.dll` export, and the anti-debug cluster were disassembled in detail.
- `.jvmtpbt` contains a dormant in-place decryptor for `.text`; it is only relevant if a version-1 build is analyzed. The version-2 artifact does not execute it.
- Five table entries are thunks to a shared target, not five unique methods.
- 85 native classes are not tied to a directly observed id by the decompiled text alone. This is a bookkeeping gap, not a missing implementation: all 1,400 native methods are present in the jar and 1,398 are in the table.
- The decompiled tree is case-collapsed on Windows (`9o.java` / `9O.java` cannot coexist). The jar and `class-inventory.csv` are authoritative for the 607 ordinal-distinct entries.
- Indirect/`GetProcAddress` references to imported APIs cannot be ruled out by a direct RIP-relative scan; the "unreferenced" list is a direct-xref statement, not proof of dead code.

## 8. Relationship between 1,400 native methods, 220 native classes, 87 modules, and the 17 MB DLL

### 8.1 Class and method distribution

From `class-inventory.csv` (607 ordinal-distinct class entries):

| Metric | Value |
|---|---:|
| Classes | 607 |
| Methods | 12,063 |
| Native methods | 1,400 (11.6%) |
| Classes with native methods | 220 |
| Classes with a `SourceFile` attribute | 94 / 607 |
| Case-distinct sibling pairs (e.g. `9o` / `9O`) | 168 pairs |
| Native methods per native class (median) | 3 |
| Native classes with 1-5 native methods | 186 |
| Native classes with 6-10 | 10 |
| Native classes with 11-20 | 3 |
| Native classes with 21-50 | 16 |
| Native classes with 51-100 | 4 |
| Native classes with >100 | 1 |

Largest native classes:

| Class | Native methods | Total methods |
|---|---:|---:|
| `dev/krypton/3H` | 110 | 112 |
| `dev/krypton/3o` | 72 | 74 |
| `dev/krypton/2E` | 66 | 68 |
| `dev/krypton/5u` | 58 | 60 |
| `dev/krypton/4N` | 53 | 55 |

This is not "220 modules each with a large native body." It is a small number of heavy core/helper classes plus many classes with only a handful of native entry points.

### 8.2 Modules vs native core

`module-native-coverage.csv` has 88 rows: **87 named modules** plus one blank Client registry entry. Runtime dump confirms `size=88` and `core=dev.krypton.2E`.

| Metric | Value |
|---|---:|
| Named modules | 87 |
| Coverage rows | 88 |
| Unique native classes referenced by module rows | 62 |
| Native methods declared on those 62 module classes | 196 (14.0%) |
| Native methods on the other 158 native classes | 1,204 (86.0%) |
| Setting records in coverage CSV | 459 |
| Clean settings retained (README) | 455 |

Categories: Combat 24, Misc 22, Render 20, Donut 9, BaseFinding 7, Client 6 (88 rows including one blank Client entry).

So the 87 module classes are mostly shells/settings surfaces; 86% of native methods live in core/helper/mixin classes such as `2E`, `2W`, `3H`, `3o`, `4N`, `5u`. The clean module source's behavior is inferred from the shells, live registry, settings assets, and decompiled support classes - not from reading 1,400 native bodies.

### 8.3 Code volume

`.pdata` describes **7,306 functions**:

| Metric | Value |
|---|---:|
| Function records | 7,306 |
| Sum of function sizes | 12,244,232 bytes |
| `.text` size | 12,337,046 bytes |
| Coverage | 99.25% |
| Average function | 1,675.9 bytes |
| Median function | 148 bytes |
| Functions <64 B | 506 |
| 64-255 B | 3,322 |
| 256-1023 B | 2,114 |
| >=1024 B | 1,364 |
| Largest function | 369,617 bytes at `0x7FFAF507FE50` |

Eight largest functions total 1,320,723 bytes (10.7% of `.text`). `12.3 MB / 1,400 ~= 8.8 KB` per native method is therefore misleading: most functions are small wrappers/helpers, while a small number of large runtime/dispatch functions dominate. The 17 MB file is mostly generated code, JNI plumbing, jvmtp runtime, string/metadata tables, and CRT/static support - not 1,400 hand-written feature implementations.

## 9. Difficulty ratings

Scale: 1 = easy, 10 = effectively infeasible from this artifact.

| Task | Rating | Rationale |
|---|---:|---|
| **Java deobfuscation (behavior/source-level)** | **8/10** | 607 classes, 12,063 methods, numeric identifiers, only 94 `SourceFile` attributes, 168 case-sibling pairs, string/indy crypto (`d`, `Constants`), DES usage, decompiler failures. Module names/settings are readable in assets, but exact original Java is not. |
| **JNI mapping (class/method/descriptor -> native fn)** | **3/10** | The hard part is already solved structurally: 1,398 plaintext 24-byte records, unique function pointers, class-17 table verified. Remaining work is automation of class-id/table association for the class/id pairs not directly tied by decompiled `<clinit>`; a runtime `init`/`RegisterNatives` hook closes that easily. |
| **Readable native logic (per-function pseudocode)** | **9/10** | 12.2 MB, 7,306 functions, no symbols, generated JNI/C++, shared dispatchers, anti-debug cluster, JNI-heavy object/array traffic. Targeted functions are tractable in Ghidra, but a full semantic lift is a major project. |
| **Exact original source** | **10/10** | No PDB, no source, no symbols; the DLL is generated native code, not a compression of the original C++. Even a perfect decompilation yields behavior, not the original source. Only a behavioral reimplementation is possible. |

A practical split:

- **Behavioral clone of the 87 modules:** moderate; the Java shells/settings/assets plus targeted native tracing are enough for semantics.
- **Function-level native map:** low effort now; generate the CSV from the 1,398 records and class-id tables.
- **Full native reimplementation:** very high; months of work, not a single-pass lift.

## 10. Commands and reproducibility

All commands run from the workspace root.

```powershell
# hashes and identities
Get-FileHash evidence\native\e.dll -Algorithm SHA256
Get-FileHash evidence\native\f.dll -Algorithm SHA256
Get-FileHash KryptonClient.jar -Algorithm SHA256

# PE structure
objdump -f evidence\native\e.dll
objdump -h evidence\native\e.dll
objdump -p evidence\native\e.dll
objdump -f evidence\native\f.dll
objdump -h evidence\native\f.dll
objdump -p evidence\native\f.dll

# exports / key functions
objdump -d --start-address=0x7ffaf57d4000 --stop-address=0x7ffaf57d4743 `
  -M intel evidence\native\e.dll
objdump -d --start-address=0x7ffaf5303af0 --stop-address=0x7ffaf5303b70 `
  -M intel evidence\native\e.dll
objdump -d --start-address=0x7ffaf5303b60 --stop-address=0x7ffaf531522d `
  -M intel evidence\native\e.dll
objdump -d --start-address=0x7ffaf5304074 --stop-address=0x7ffaf53040f8 `
  -M intel evidence\native\e.dll
objdump -d --start-address=0x7ffaf528a180 --stop-address=0x7ffaf528a440 `
  -M intel evidence\native\e.dll
objdump -d --start-address=0x180001050 --stop-address=0x180001170 `
  -M intel evidence\native\f.dll

# strings
strings -n 4 evidence\native\e.dll > work\native\e.strings.txt
strings -n 4 -el evidence\native\e.dll > work\native\e.strings_utf16.txt
strings -n 4 evidence\native\f.dll > work\native\f.strings.txt

# inspect manifest bytes
$fs=[IO.File]::OpenRead('evidence\native\e.dll')
$fs.Seek(0x1041800,'Begin'); $b=New-Object byte[] 24; $fs.Read($b,0,24)
($b | % { $_.ToString('X2') }) -join ' '
```

JNI record scan (PowerShell/.NET, summarized):

```text
for each 8-byte aligned offset in .rdata:
    q0 = u64[o+0x00]   # name pointer
    q1 = u64[o+0x08]   # signature pointer
    q2 = u64[o+0x10]   # function pointer
    accept if q0,q1 in .data and q2 in .text
    advance 24 bytes while the pattern continues
```

Results are in `work/native/` (`e_jni_records.csv`, 1,398 rows; `e_init_disasm.txt`, `e_pdata_full.txt`, `e_jvmtpbt_hex.txt`, `f_export_disasm.txt`). `work/native/jni_map.py` is the independent class-file/JNI-record parser used to confirm the 607/220/1,400 totals and the class-17 mapping.

## 11. Bottom line

The artifact is statically friendly in the parts that matter most: the jvmtp `.text` is not encrypted in this build, the JNI registration tables are in `.rdata`, and the method names/signatures are plaintext in `.data`. The JNI record set for 1,398 methods is recoverable without running the client; class association is complete for the 135 directly observed ids and can be completed from class-file bytecode or a runtime hook. What remains genuinely hard is not finding the native functions; it is understanding 12.2 MB of generated JNI/C++ well enough to reproduce their behavior, and tying the remaining class/id associations to Java classes. Exact original source is not recoverable from this evidence.
