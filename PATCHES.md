# OpenXCord patch and compatibility notes

## 26.4 clean-room compatibility build (2026-12-10)

The 26.4 `server/OpenXCord.jar` is not produced by patching the old XCord binary. It is built from the maintained upstream proxy source at commit `004b62bbc6f856a4aed2dee58d4a362f3f830880`, with the OpenXCord compatibility layer from `xcord-compat/` compiled into the proxy module.

### Compiled compatibility changes

- Proxy logger name, proxy display name, and built-in status/reload text use OpenXCord branding.
- `XCordAPI`, `Adapter`, `BypassFilter`, whitelist/blacklist manager, proxy/VPN whitelist manager, and XCord events are compiled into the proxy jar.
- Legacy `/xcord`, `/xvpn`, `/testmemory`, and `/timedelayedevents` command surfaces are registered by the compatibility layer.
- Security manager/listener enforce proxy-side login rate limits, temporary IP blocks, configured IP/CIDR proxy blocks, local name/UUID blacklists, max accounts-per-IP, allowlist exemptions, and chat/command flood cancellation.
- Configuration parsing accepts quoted boolean and integer values emitted by some hosting panels or eggs; this prevents a `String`-to-`Boolean` startup cast exception.
- Blacklist adapter callbacks and bypass filters are retained as in-memory plugin-facing hooks.

### Not compiled from legacy XCord

- Obfuscated anti-bot heuristics and attack counters.
- GeoIP/ASN proxy/VPN classification and IP database backend; explicit IP/CIDR blocking is included instead.
- Native XCord compression/cipher shared objects and installer.
- Delayed-event timing profiler internals.
- Legacy Discord webhook sender and serialized database files.

These remain archived under `source/` only as decompiled reference and historical patch evidence.

## Historical ASM changes on the old 1.20.5-era XCord.jar

The following notes describe the old binary cleanup preserved from the first OpenXCord release. They do not apply to the 26.4 clean-room jar.

### 1. License validation gate removed

- The original license validation scheduler's `System.exit(I)` path was neutralized so invalid/unauthorized responses no longer terminate the proxy.
- Trial/exit branches are no longer triggered by remote validation results.
- The retained `license-key` configuration field is compatibility-only and does not gate startup.

### 2. Remote commercial address localized

- The validation and blacklist download host `xcord.minebuilders.org` was changed to `127.0.0.1`; connection failure follows the existing fault-tolerant path and does not block startup.

### 3. Brand and messaging

| Original | OpenXCord cleanup |
|---|---|
| `XCord` F3/default display name | `OpenXCord` |
| License validation startup message | Free/open-source startup message; no key required |
| Trial-mode, mc-market, Discord authorization warnings | Removed or replaced with free/open-source notice |
| Original commercial service dependency | Removed from the startup path |
| User-Agent `XCord-Client` / `XCord-Blacklist-Fetcher` | `OpenXCord-Client` / `OpenXCord-Fetcher` in archived reference material |
| Log prefix `[XCord]` | `[OpenXCord]` in archived reference material |

### 4. Unchanged in archived reference

- Legacy package names such as `me.minebuilders.xcordapi` and internal reflection/JNI identifiers were retained in the old decompiled tree to avoid breaking archived references.
- Old protocol constants and packet handling were not changed; the archived old jar targets protocol 766 and must not be treated as 26.4-compatible.
