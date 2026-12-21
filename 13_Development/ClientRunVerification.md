# ClientRunVerification

2026-12-21T09:53:03.949469+08:00

原 PID 32328 已结束，旧记录 Running 已失效，退出码未知。确认无活动客户端后重启 runClient。用户截图与 09:47:05 探针日志一致。09:47:18 保存所有维度，09:47:47 关闭，09:47:48 Gradle 退出码 0。使用 Prism 缓存补齐资源，按索引 17 核对 3890/3890 个 SHA1。

运行日志摘录如下。

入口有日志记录。

公共初始化有日志记录。

集成服有日志记录。

探针有日志记录。

世界保存有日志记录。

客户端关闭请求有日志记录。

```text
Downloaded 3855 files with a total size of 44 MiB
[09:46:13] [modloading-worker-0/INFO] [de.ma.MagicAdventure/]: [MagicAdventure][PV-001] ENTRY_REGISTERED id=magicadventure version=0.1.0-dev
[09:46:13] [modloading-worker-0/INFO] [ne.ne.ne.co.NeoForgeMod/NEOFORGE-MOD]: NeoForge mod loading, version 21.1.262, for MC 1.21.1
[09:46:14] [Render thread/INFO] [de.ma.MagicAdventure/]: [MagicAdventure][PV-001] COMMON_SETUP_COMPLETED version=0.1.0-dev
[09:46:53] [Server thread/INFO] [de.ma.MagicAdventure/]: [MagicAdventure][PV-001] SERVER_STARTED dedicated=false version=0.1.0-dev
[09:47:05] [Server thread/INFO] [de.ma.MagicAdventure/]: [MagicAdventure][PV-001] PROBE_EXECUTED version=0.1.0-dev logicalServer=true
[09:47:15] [Server thread/INFO] [minecraft/MinecraftServer]: Saving worlds
[09:47:18] [Server thread/INFO] [minecraft/MinecraftServer]: ThreadedAnvilChunkStorage: All dimensions are saved
[09:47:47] [Render thread/INFO] [minecraft/Minecraft]: Stopping!
BUILD SUCCESSFUL in 4m 9s
```
