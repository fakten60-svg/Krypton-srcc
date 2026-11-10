# Krypton launch verification

## Instance

- Prism instance: `Krypton-Recovered`
- Minecraft 1.21.11
- Fabric Loader 0.19.5
- Fabric API 0.141.6+1.21.11
- Java: 21.0.7 Microsoft runtime
- Mod: `KryptonClient.jar` (original recovered artifact)
- No other client mods in the instance

## Result

- Game starts into offline singleplayer
- `[Krypton] Bypassing Auth...`
- `[Krypton] Done!`
- 87 named modules
- 6 categories
- 455 live settings
- ClickGUI opens with all module lists
- no client crash

Final capture: `2026-11-09_20.57.54.png`, copied to
`evidence/krypton-gui-final.png`. The screenshot shows all six categories
(Combat, Misc, Donut, BaseFinding, Render, Client), the search bar, and the
module toggles.

## Evidence

- `evidence/krypton-gui.png` and `krypton-gui-final.png`
- `evidence/krypton-launch.log`
- `evidence/runtime-dump.txt`
- `evidence/modules.json`

The Realms feature request fails because the account is offline, but the client
and local world both start normally.
