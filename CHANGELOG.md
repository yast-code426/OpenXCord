# Changelog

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
