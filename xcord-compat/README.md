# OpenXCord XCord-compatibility layer

This directory contains the clean-room 26.4 compatibility layer compiled into `server/OpenXCord.jar`.

## Included

- `Adapter<T>`, `BypassFilter`, `XCordAPI`, `XCordWhitelistManager`, `XCordProxyWhitelistManager`
- `XCordReloadEvent`, `XCordToggleAntibotEvent`, `XCordWhitelistEvent`
- Commands:
  - `/xcord reload`
  - `/xcord clearblacklist`
  - `/xcord clearwhitelist`
  - `/xcord whitelist <player> [days] [ip]`
  - `/xcord testcompression <seconds> [minSize]`
  - `/xcord testmemory`
  - `/xcord timedelayedevents`
  - `/xcord antibot <on|off>`
  - `/xvpn whitelist|unwhitelist|list|clearcache`
  - `/testmemory`
  - `/timedelayedevents`

## Not ported from legacy XCord

The legacy obfuscated anti-bot heuristics, GeoIP/ASN proxy detection, native XCord compression, native cipher/database files, Discord webhook backend, and delayed-event profiler were tied to the 1.20.5-era proxy internals and are not compiled into this 26.4 build. The command names and API surface are preserved; unsupported detection backends are intentionally represented as no-op or diagnostic stubs rather than hidden broken behavior.

## Baseline patches

`baseline-patches/` records the small branding and registration changes made on top of the maintained upstream proxy source. The full upstream source is included in the GitHub Release source archive.
