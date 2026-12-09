# OpenXCord

![OpenXCord Logo](docs/openxcord-logo.png)

**Free & open-source BungeeCord / Waterfall-compatible proxy fork. No license key, no commercial gate, no paid features.**

Maintained by **Dev Duotage ♡**

上游原仓库：https://github.com/Dhruv-2103/XCord

---

## 这是什么

OpenXCord 是在 BungeeCord / Waterfall / Travertine 代理端基础上，整合 XCord 的反机器人、反代理、反 VPN、连接速度校验、原生压缩等防护与优化模块的代理分支。本版本去掉了原版的授权密钥校验、远程校验闸门和商业化提示，**不填密钥也能正常启动和使用**。

## 特性

- 🔓 **无需密钥**：移除启动时的 license 校验与 `System.exit(0)` 退出闸门，不填 license-key 也能运行
- 🆓 **永久免费、开源发布**：无付费墙、无 mc-market 链接、无 Discord 授权引导
- 🤖 反机器人：连接速度、登录速度、聊天校验、DNS 校验等连接检查
- 🛡️ 反代理 / 反 VPN：内置代理与 VPN 识别及白名单接口
- ⚡ 性能：原生 packet 压缩、批量发包、优化网络线程占用
- 🧩 对外 API：`me.minebuilders.xcordapi` 提供白名单、黑名单 Adapter、反机器人开关、重载事件、Discord Webhook 等扩展点

## 指令（Commands）

以下指令为 OpenXCord 保留自 XCord 的管理与诊断指令，已对照反编译源码确认在代理端注册：

| Command | Description |
|---|---|
| `/xcord reload` | Reloads the configuration. |
| `/xcord clearblacklist` | Manually resets the blacklist. |
| `/xcord clearwhitelist` | Manually resets the whitelist. |
| `/xcord whitelist` | Manually whitelists a specified user. |
| `/xcord testcompression <time> [minSize]` | Tests all compression levels so you can find the best performance/size ratio for your server in seconds. |
| `/timedelayedevents` | Outprints the time plugins take to process events. Very useful for figuring out what's bogging down your initial logins and proxy. Similar to `/timings` on Spigot, but no web-gui (Yet). |
| `/testmemory` | Prints details about memory usage and garbage collection events. Useful for figuring out lag caused by memory consumption or leak issues. |
| `/xvpn` | Command tree for managing VPNs: `/xvpn whitelist <IP/player>` add to anti-VPN/proxy whitelist, `/xvpn unwhitelist <IP/player>` remove from it, `/xvpn listwhitelisted` list whitelisted IPv4 addresses, `/xvpn clearcache` flush the anti-proxy/VPN cache. |

权限节点：`xcord.command.base`、`xcord.command.reload`、`xcord.command.vpn`；`/testmemory` 与 `/timedelayedevents` 复用代理端重载类权限。

## ⚠️ 版本与协议支持（务必先读）

本分支继承自 Travertine 1.19 线，**内置协议支持 Minecraft 1.7.x – 1.20.x（最高协议号 766，MC 1.20.5）**。

最新的 1.21.x 客户端协议与数据包格式没有在本次发布中移植：BungeeCord 系代理的数据包处理是按协议逐版维护的，把 1.20.5 的代理核心升到 1.21.11 需要整体重新同步最新 Waterfall/Travertine 上游并适配全部 packet，不是改一个协议号常量能完成的。1.21+ 客户端接入本代理不保证稳定；需要支持最新正式版，请在最新上游 Waterfall/Travertine 上重新合入 OpenXCord 的防护模块。

## 安装

1. 安装 **Java 17 或更高版本**（推荐 21）。
2. 把 `server/OpenXCord.jar` 放到代理服务端目录。
3. 启动：

   ```bash
   java -Xms256M -Xmx512M -XX:+UseG1GC -Dterminal.jline=false -jar OpenXCord.jar
   ```

4. 首次启动生成 `config.yml` 及 OpenXCord 配置段；**不需要也不要填写 license-key**，该字段已被忽略。

后端接 Spigot / Paper / Velocity 后端服务，配置方式与 BungeeCord / Waterfall 一致。


## 上游 XCord 原始介绍（摘自原仓库 README）

> 以下内容来自上游 XCord 仓库 README：https://github.com/Dhruv-2103/XCord ，用于说明本分支继承的防护与优化模块背景；其中协议、更新频率等表述以上游发布时期为准，OpenXCord 当前实际协议支持范围以上文「⚠️ 版本与协议支持」为准。

XCord is an advanced Bungeecord fork designed for high performance, low CPU usage, and packed with a powerful anti-exploit/anti-bot solution, making it a top choice for server administrators seeking enhanced network security and performance.

### Features

- **High Performance**: Various optimizations, native packet compression, and encryption ensure decreased CPU usage and latency.
- **Anti-Bot Protection**: Built-in powerful anti-bot system with multiple checks to prevent bot attacks while maintaining server performance.
- **Anti-Exploit**: Blocks known and unknown Bungeecord and Spigot exploits, providing a secure gaming environment.
- **Configuration Flexibility**: Over 200+ configurable options for fine-tuning to suit your server's needs.
- **Native Network Stability**: Packet batching system and optimized network thread handling increase network stability and decrease native load.
- **Anti-VPN System**: Built-in anti-VPN solution with multiple API options to combat hackers and bots effectively.
- **Performance Monitoring**: Includes commands for testing compression, memory usage, and managing VPNs for better server management.

### Anti-Bot Protection

Includes various checks such as connection speed, login speed, chat-check, DNS-check, and more to detect and prevent bot attacks swiftly and efficiently.

### Spigot Anti-Exploit

Built-in anti-exploit module ensures that your Spigot instances are protected against known and potential exploits, contributing to a secure gaming environment.

### Bungeecord Anti-Exploit

Addresses vulnerabilities in Bungeecord, Netty, and Buffer, safeguarding your network against exploitation and swiftly migrating any attacks.

### Optimization

Highly optimized to squeeze out maximum performance from Bungeecord, offering several optimizations from compression to DNS resolution, while maintaining compatibility with various plugins.

### Kernel Level Country Blocking

Includes a country blocker that drops connections from potentially harmful hosts at the kernel level, providing an additional layer of defense against DoS attacks.

## 发布内容

| 文件 | 说明 |
|---|---|
| `server/OpenXCord.jar` | 编译后的代理端 jar（可直接运行） |
| `source/` | CFR 0.152 反编译还原的源码树 + 从原 jar 解出的资源 |
| `egg/egg-openxcord.json` | Pterodactyl 面板安装 egg（已移除密钥变量） |
| `PATCHES.md` | 相对原始 XCord 二进制所做的字节码与文案改动清单 |
| `CHANGELOG.md` | 本版本变更记录 |

## 关于源码与编译

- `source/` 是从原始 `XCord.jar` 反编译得到的最佳还原，**不是原始 Maven 工程**，没有依赖声明，去掉 CFR 注释后不保证能原样重新编译通过。
- 发布的 `OpenXCord.jar` 是在原始二进制上用 ASM 做最小补丁生成：禁用退出闸门、替换校验与商业文案、品牌更名、远程地址指向本地；未改动防护模块的核心逻辑。
- 被 shading 进 jar 的公开上游库（Netty、Guava、Protobuf、Trove、MySQL 驱动、JLine 等）不属于本项目源码，保留各自上游许可证，见 `source/jar-root/LICENSE` 与 `source/jar-root/licenses/`。

## 许可证

OpenXCord 新增的补丁与品牌层以开源方式发布、免费使用；BungeeCord / Waterfall / Travertine 及其余第三方组件保留其原始许可证条款，详见随附 `LICENSE` 与 `licenses/` 目录。

---

*OpenXCord · Free and open source · Dev Duotage ♡*
