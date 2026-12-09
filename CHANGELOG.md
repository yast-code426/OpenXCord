# Changelog

## [Unreleased] — 2026-12-09

### Added
- README 新增「指令（Commands）」一节，列出保留自 XCord 的管理与诊断指令及参数。

### Verified
- 对照反编译源码确认下列指令已在代理端注册，本次未改动其逻辑：`/xcord reload`、`/xcord clearblacklist`、`/xcord clearwhitelist`、`/xcord whitelist`、`/xcord testcompression <time> [minSize]`、`/timedelayedevents`、`/testmemory`、`/xvpn whitelist|listwhitelisted|unwhitelist|clearcache`。

### Changed
- 仅文档与更新日志变更；二进制、配置默认值和协议支持范围无变化。

## 1.0.0-openxcord — 2026-12-08

### Changed
- 品牌更名：XCord → **OpenXCord**，署名 **Dev Duotage ♡**
- F3 显示名默认值改为 OpenXCord
- 日志前缀、User-Agent、启动信息统一更名

### Removed
- 启动 license 远程校验与 `System.exit(0)` 退出闸门：无密钥也能启动运行
- 商业化引导文案（mc-market、Discord 授权、trial-mode 警告）
- 对原商业服务端 `xcord.minebuilders.org:2052` 的依赖（地址指向本地，失败走容错）
- Pterodactyl egg 中的 License Key 变量与外部下载链接变量

### Kept
- BungeeCord / Waterfall / Travertine 兼容层与防护模块原逻辑
- 协议支持 1.7.x – 1.20.x（protocol 766）；1.21+ 协议未在本版本移植
