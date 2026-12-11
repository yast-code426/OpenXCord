# OpenXCord

![OpenXCord Logo](docs/openxcord-logo.png)

**Free and open-source Minecraft proxy distribution for Minecraft 26.4 / protocol 778. No license key, no commercial gate, no paid unlock.**

Build title: **CloseMyau · dev Duotage ♡**

Original XCord repository: https://github.com/Dhruv-2103/XCord
Maintained proxy protocol baseline: https://github.com/SpigotMC/BungeeCord

---

## What this is

XCord was originally described as an advanced proxy fork focused on performance, low CPU usage, anti-exploit/anti-bot checks, anti-VPN tooling, native packet work, and performance-monitoring commands. OpenXCord preserves that XCord-compatible API/command surface for the modern 26.4 proxy while removing license-key checks, commercial messaging, and external validation dependencies.

The old XCord release was built against protocol 766 / 1.20.5-era proxy internals. Its distributed archive did not contain a clean recompilable source tree; the classes in `source/` are CFR decompilation and historical binary patches. The 26.4 login, encryption, configuration phase, compression, and packet serialization cannot be made compatible by editing old protocol numbers or dropping old classes into a modern jar.

This 26.4 OpenXCord build therefore:

- uses a maintained upstream proxy protocol baseline for the 26.4 network stack;
- compiles a clean-room XCord-compatibility layer for API events, whitelist/blacklist state, proxy/VPN whitelist state, proxy-side security checks, and the legacy command names;
- keeps the old XCord decompiled source and historical ASM notes under `source/` for provenance and review;
- clearly marks legacy detection/native modules that were not portable as unsupported, rather than shipping broken or hidden behavior.

## Protocol support

| Minecraft | Protocol ID | Status |
|---|---:|---|
| **26.4** | **778** | Supported by the maintained upstream proxy baseline used for this release |

The protocol packet implementation is the maintained upstream implementation. OpenXCord does not patch the old XCord binary to claim 26.4 support.

## Commands included in this build

Legacy XCord command surface preserved by the compatibility layer:

- `/xcord reload` — reload proxy listeners and call the XCord reload event.
- `/xcord clearblacklist` — clear the in-memory blacklist.
- `/xcord clearwhitelist` — clear the in-memory player/IP whitelist.
- `/xcord whitelist <player> [days] [ip]` — add a whitelist entry.
- `/xcord testcompression <seconds> [minSize]` — JDK zlib compression diagnostic.
- `/xcord testmemory` — print JVM heap and GC information.
- `/xcord timedelayedevents` — report that the legacy delayed-event profiler is not ported.
- `/xcord antibot <on|off>` — toggle the compatibility-layer anti-bot status and fire the toggle event.
- `/xcord security status` — print current security thresholds, tracked IPs, blocked IPs, and reload time.
- `/xcord security reload` — reload `openxcord-security.properties` without restarting the proxy.
- `/xvpn whitelist <player|ip>` — whitelist a player or IP for proxy/VPN exemptions.
- `/xvpn unwhitelist <player|ip>` — remove an exemption.
- `/xvpn list` — list exempted players and IPs.
- `/xvpn clearcache` — legacy detection cache is not bundled; this command reports that status.
- `/testmemory` — top-level memory diagnostic.
- `/timedelayedevents` — top-level legacy profiler status.

## Compatibility status

| Legacy XCord area | OpenXCord 26.4 status |
|---|---|
| License/key validation | Removed; no key is required |
| Commercial/trial messaging | Removed |
| `XCordAPI`, bypass filters, blacklist adapters | Clean-room compatibility facade included |
| Reload/anti-bot/whitelist events | Included against the maintained proxy event API |
| Player/IP whitelist and blacklist state | In-memory compatibility managers included |
| Anti-proxy/VPN whitelist state | Clean-room string-set replacement included |
| Anti-bot connection heuristics | Proxy-side login rate limiting and temporary IP block included; legacy obfuscated heuristic backend not ported |
| Anti-VPN / proxy blocking | Explicit IP and IPv4 CIDR blocklist plus exemption whitelist included; no bundled GeoIP/ASN database |
| Account blacklist, alt, and multi-open | Local name/UUID blacklist, optional offline-mode rejection, and max accounts-per-IP limit included; payment history and account age are not verified |
| Chat/command flood and proxy abuse | Proxy-side message/command flood cancellation included; movement, combat, reach, and speed cheats require a backend anticheat |
| Native XCord compression/cipher `.so` files | Not bundled; runtime uses the maintained upstream native/JDK code path |
| Delayed-event profiler | Command retained as an explicit unsupported stub |
| Discord webhook backend | Not ported in this clean-room build |
| Old decompiled anti-exploit and proxy fork internals | Retained in `source/` as reference; not compiled into this jar |

## Security configuration

On first start OpenXCord writes `openxcord-security.properties` in the proxy working directory. A documented sample is included at `config/openxcord-security.properties`.

Key settings:

- `security.anti-bot.max-joins-per-ip`, `security.anti-bot.window-seconds`, `security.anti-bot.block-minutes` — bot login rate limit and temporary IP block.
- `security.anti-vpn.block-cidrs` — comma-separated IPs or IPv4 CIDR ranges to block.
- `security.account-blacklist.names`, `security.account-blacklist.uuids` — local blocked player names and UUIDs.
- `security.account-blacklist.max-accounts-per-ip` — limit currently connected accounts from one IP.
- `security.account-blacklist.reject-offline-connections` — optional strict offline-mode rejection; disabled by default.
- `security.allowlist` — exempt IPs, names, or UUIDs from security checks.
- `security.flood.max-messages`, `security.flood.window-seconds` — proxy-side chat/command flood threshold.

This layer protects proxy login, spam, IP multi-open, local blacklists, and configured proxy CIDRs. It does not perform GeoIP/ASN classification, payment/account-age validation, or backend movement/combat anticheat.

## Install

1. Install **Java 17 or newer** (Java 21 is also acceptable).
2. Place `server/OpenXCord.jar` in your proxy directory.
3. Start:

   ```bash
   java -Xms256M -Xmx512M -XX:+UseG1GC -Dterminal.jline=false -jar OpenXCord.jar
   ```

4. First startup generates `config.yml`, `locations.yml`, and upstream module files. No license-key field is required.

Back-end server configuration follows the maintained BungeeCord-compatible proxy configuration format.

OpenXCord 1.2.1 tolerates booleans and integers written with quotes by some hosting panels or eggs, for example `online_mode: "false"`. The recommended `config.yml` still uses plain YAML values such as `online_mode: false`; quoted strings are accepted only as a compatibility fallback.

## Build and verification

Release build used:

- JDK: 17.0.21.1
- Maven: 3.9.9
- Upstream commit: `004b62bbc6f856a4aed2dee58d4a362f3f830880`
- Protocol constant: `MINECRAFT_26_4 = 778`
- Package command:

  ```bash
  mvn -B -DskipTests -Dcheckstyle.skip=true package
  ```

Smoke verification: the jar extracts bundled modules, registers the security listener, writes the default security configuration, loads upstream modules, and reaches listener startup under JDK 17. The 1.2.1 smoke test also uses quoted boolean and integer config values to verify the configuration cast fix. Upstream unit tests were not run during this release packaging.

## Release contents

| File | Description |
|---|---|
| `server/OpenXCord.jar` | Compiled 26.4 / protocol 778 proxy jar with the XCord-compatibility layer |
| `xcord-compat/` | Clean-room compatibility API, events, managers, security layer, and command sources |
| `config/openxcord-security.properties` | Documented sample security configuration |
| `source/` | Legacy XCord decompiled source, old jar resources, and historical ASM patch reference |
| `upstream/bungeecord-commit.txt` | Upstream baseline, protocol version, and build notes |
| `upstream/BungeeCord-LICENSE.txt` | Upstream proxy license |
| `egg/egg-openxcord.json` | Pterodactyl egg without license variables |
| `PATCHES.md` | Historical patch and compatibility-layer notes |
| `CHANGELOG.md` | Version history |

The GitHub Release source archive also includes the full maintained upstream proxy source used to build the jar.

## License and attribution

OpenXCord branding, documentation, and compatibility-layer sources are provided free and open source. The upstream proxy and its dependencies retain their original license terms; see `upstream/BungeeCord-LICENSE.txt`, `source/jar-root/LICENSE`, and dependency licenses included in the source archive.

Original XCord project: https://github.com/Dhruv-2103/XCord

---

*OpenXCord · Free and open source · CloseMyau · dev Duotage ♡*
