# PrismInstanceVerification

2026-12-21T09:53:03.949469+08:00

09:43:32 通过 Prism 12.0.0 --launch MagicAdventure-Dev-1.21.1 启动。启动器下载资源出现 QNetworkReply::TimeoutError。补齐 23 个缺失对象后重新校验 3890/3890 个资源通过。用户截图与实例日志相符。探针、全维度保存、Stopping! 和游戏进程结束均已核实。日志无 ERROR/FATAL。未取得游戏数值退出码。保留日志原始时间。运行版本 MC 1.21.1 和 NeoForge 21.1.262。重新复制的唯一测试 JAR 与源文件 SHA256 相同，均为 9fe056a907d7ad621b8536c925159fe5ff1703488a3abae3684aa5057945595f。

运行日志摘录如下。

入口有日志记录。

公共初始化有日志记录。

集成服有日志记录。

探针有日志记录。

世界保存有日志记录。

客户端关闭请求有日志记录。

```text
[21Dec2026 01:51:52.906] [modloading-worker-0/INFO] [dev.magicadventure.MagicAdventure/]: [MagicAdventure][PV-001] ENTRY_REGISTERED id=magicadventure version=0.1.0-dev
[21Dec2026 01:51:52.910] [modloading-worker-0/INFO] [net.neoforged.neoforge.common.NeoForgeMod/NEOFORGE-MOD]: NeoForge mod loading, version 21.1.262, for MC 1.21.1
[21Dec2026 01:51:54.063] [Render thread/INFO] [dev.magicadventure.MagicAdventure/]: [MagicAdventure][PV-001] COMMON_SETUP_COMPLETED version=0.1.0-dev
[21Dec2026 01:52:19.475] [Server thread/INFO] [dev.magicadventure.MagicAdventure/]: [MagicAdventure][PV-001] SERVER_STARTED dedicated=false version=0.1.0-dev
[21Dec2026 01:52:27.250] [Server thread/INFO] [dev.magicadventure.MagicAdventure/]: [MagicAdventure][PV-001] PROBE_EXECUTED version=0.1.0-dev logicalServer=true
[21Dec2026 01:52:42.777] [Server thread/INFO] [net.minecraft.server.MinecraftServer/]: Saving worlds
[21Dec2026 01:52:45.995] [Server thread/INFO] [net.minecraft.server.MinecraftServer/]: ThreadedAnvilChunkStorage: All dimensions are saved
[21Dec2026 01:52:47.062] [Render thread/INFO] [net.minecraft.client.Minecraft/]: Stopping!
```
