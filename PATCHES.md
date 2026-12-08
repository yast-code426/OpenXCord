# OpenXCord 补丁清单（相对原始 XCord.jar）

发布 jar 在原始二进制上用 ASM 做了以下最小改动；源码树 `source/src/` 中对应文件已同步标注。

## 1. 移除密钥校验闸门
- `g`（原 license 校验调度类）构造方法中，`java/lang/System.exit(I)V` 调用被替换为 `pop`（空操作），无效/未授权响应不再终止代理进程。
- 不再根据远程校验结果进入 trial / 退出分支；校验异常路径与正常路径等价，代理始终继续启动。
- 配置项 `license-key` 默认值置空；该字段保留仅为兼容旧配置，运行时不再参与任何拦截。

## 2. 远程地址本地化
- 校验接口与全局黑名单 / DoS 黑名单下载地址中的主机 `xcord.minebuilders.org` 改为 `127.0.0.1`，不再连接原商业服务端；连接失败走原有容错分支，不影响代理启动。

## 3. 文案与品牌
| 原始 | 改动后 |
|---|---|
| `XCord`（F3 显示名默认值） | `OpenXCord` |
| `XCord is running license validation...` | `OpenXCord is starting - free and open source, no license key required.` |
| trial-mode / mc-market / Discord 授权警告 | `OpenXCord: free and open source. Dev Duotage ♡` |
| `XCord has been successfully validated...` | `OpenXCord has started. Dev Duotage ♡` |
| 校验失败容错提示 | `OpenXCord: license validation disabled.` |
| 401 授权错误提示（全局黑名单 / DoS 黑名单） | `OpenXCord: this feature runs without a license.` |
| `license-key` 配置注释 | `OpenXCord: free and open source; no license key required.` |
| User-Agent `XCord-Client` / `XCord-Blacklist-Fetcher` | `OpenXCord-Client` / `OpenXCord-Fetcher` |
| 日志前缀 `[XCord]` | `[OpenXCord]` |

## 4. 未改动
- 反机器人、反代理、反 VPN、IPSet 集成、原生压缩、黑名单/白名单等防护模块逻辑保持原样。
- 包名 `me.minebuilders.xcordapi`、类名 `XCordNativeZLib` 等内部标识未改，避免反射与 JNI 查找失效。
- 协议常量与 packet 处理未改动（见 README “版本与协议支持”）。
