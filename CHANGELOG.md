# Changelog

## 1.2.1-openxcord-26.4 — 2026-12-11

### Fixed
- Tolerate YAML configuration values that hosting panels or eggs write as quoted strings. Boolean settings now accept `true/false`, `yes/no`, `on/off`, and `1/0`; integer settings accept trimmed numeric strings.
- Avoid the startup `ClassCastException: String cannot be cast to Boolean` caused by quoted proxy, listener, or server boolean fields.

### Verified
- Rebuilt with JDK 17.0.21.1 and Maven 3.9.9 using `mvn -B -DskipTests -Dcheckstyle.skip=true package`.
- Smoke test with quoted booleans and integers in `config.yml` reaches proxy listener startup without a configuration cast exception.

## 1.2.0-openxcord-26.4 — 2026-12-11

### Added
- Proxy-side security manager and listener: login rate limiting, temporary IP block, explicit IP/IPv4 CIDR proxy/VPN blocklist, local name/UUID blacklist, optional offline-mode rejection, max accounts-per-IP limit, allowlist exemptions, and chat/command flood cancellation.
- `/xcord security status` and `/xcord security reload`; `/xcord reload` also reloads the security configuration.
- Documented sample `config/openxcord-security.properties`.
- Security sources under `xcord-compat/src/main/java/me/minebuilders/xcordapi/security/`.

### Verified
- Rebuilt with JDK 17.0.21.1 and Maven 3.9.9 using `mvn -B -DskipTests -Dcheckstyle.skip=true package`.
- Smoke test under JDK 17: security listener registers, default `openxcord-security.properties` is generated, proxy loads modules and reaches listener startup without severe errors.

### Security boundaries
- This release does not bundle GeoIP/ASN VPN classification, payment/account-age/black-card validation, or backend movement/combat anticheat. Proxy-side flood, IP multi-open, local blacklist, and configured CIDR checks are the enforced surface.

## 1.1.0-openxcord-26.4 — 2026-12-10

### Added
- Clean-room XCord-compatibility layer for Minecraft 26.4 / protocol 778.
- `XCordAPI`, bypass-filter and blacklist-adapter facades, whitelist/blacklist manager, and proxy/VPN whitelist manager.
- XCord-compatible events: reload, anti-bot toggle, and whitelist request.
- Legacy command surface: `/xcord reload|clearblacklist|clearwhitelist|whitelist|testcompression|testmemory|timedelayedevents|antibot`, `/xvpn whitelist|unwhitelist|list|clearcache`, `/testmemory`, and `/timedelayedevents`.
- Compatibility-layer sources under `xcord-compat/` and upstream baseline attribution under `upstream/`.

### Changed
- The 26.4 network stack uses the maintained upstream proxy baseline commit `004b62bbc6f856a4aed2dee58d4a362f3f830880` (`Minecraft 26.4 support`), protocol `778`.
- Proxy logger identity, display name, and status/reload command text use the OpenXCord brand.
- README and PATCHES now distinguish compiled compatibility-layer code from legacy decompiled reference material.

### Removed
- The previous v2.0.0 26.4 Release and Git tag were removed from GitHub; the old plain-rebuild commit was removed from this local history before the clean compatibility-layer commit.
- License-key validation, commercial/trial messaging, and external validation dependencies remain absent.

### Verified
- Built with JDK 17.0.21.1 and Maven 3.9.9 using `mvn -B -DskipTests -Dcheckstyle.skip=true package`.
- Smoke test under JDK 17: jar extracts modules, initializes the OpenXCord proxy, loads upstream modules, and reaches listener startup.
- `ProtocolConstants.MINECRAFT_26_4 = 778` is present in the built protocol library.

### Not ported
- Legacy GeoIP/ASN anti-VPN detection, obfuscated anti-bot heuristics, native XCord compression/cipher databases, delayed-event profiler internals, and Discord webhook backend are not compiled into this jar. Unsupported legacy areas are exposed as explicit stubs or status messages.

## 1.0.0-openxcord — 2026-12-08

### Changed
- Brand renamed: XCord → **OpenXCord**, signed **Dev Duotage ♡**.
- F3 display name, log prefix, User-Agent, and startup messages were renamed.

### Removed
- Startup license remote validation and `System.exit(0)` exit gate: the proxy starts without a key.
- Commercial guidance, mc-market/Discord authorization, and trial-mode warnings.
- Dependency on the original commercial `xcord.minebuilders.org:2052` service.
- Pterodactyl egg license-key and external download variables.

### Kept
- Legacy BungeeCord/Waterfall/Travertine compatibility layer and protection-module logic were preserved as archived reference under `source/`.
- This historical build targets protocol 766 / 1.20.5-era material; 1.21+ and 26.4 protocol support are not present in the original archived jar.
