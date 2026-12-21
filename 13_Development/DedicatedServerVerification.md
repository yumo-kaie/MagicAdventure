# 独立服验证

用户明确接受 EULA 后，仅将 runs/server/eula.txt 设为 true。实测监听 127.0.0.1:25585，正版验证开启，Query 和 RCON 关闭。首次控制台输入未生效，向隔离服单独发送 Ctrl+C 后保存了全部维度，Gradle 返回 1。第二次使用临时输入转发脚本，服务端确认 dedicated=true，探针成功，save-all 和 stop 均有回执，全部维度保存，退出码 0。未改项目构建配置。

复现时在 MagicAdventureMod 下运行 gradlew.bat runServer --offline -I ../Evidence/stdin.gradle，待启动完成后依次输入 magicadventure_probe、save-all、stop。

~~~text
dedicated_server 2026-12-21T09:54:53.490084+08:00 → 2026-12-21T09:56:03.546545+08:00 exit=1
[09:55:16] [modloading-worker-0/INFO] [de.ma.MagicAdventure/]: [MagicAdventure][PV-001] ENTRY_REGISTERED id=magicadventure version=0.1.0-dev
[09:55:16] [modloading-worker-0/INFO] [ne.ne.ne.co.NeoForgeMod/NEOFORGE-MOD]: NeoForge mod loading, version 21.1.262, for MC 1.21.1
[09:55:17] [modloading-sync-worker/INFO] [de.ma.MagicAdventure/]: [MagicAdventure][PV-001] COMMON_SETUP_COMPLETED version=0.1.0-dev
[09:55:18] [Server thread/INFO] [minecraft/DedicatedServer]: Starting Minecraft server on 127.0.0.1:25585
[09:55:19] [Server thread/INFO] [minecraft/DedicatedServer]: Preparing level "p10-b1-isolated"
[09:55:23] [Server thread/INFO] [minecraft/DedicatedServer]: Done (4.761s)! For help, type "help"
[09:55:23] [Server thread/INFO] [de.ma.MagicAdventure/]: [MagicAdventure][PV-001] SERVER_STARTED dedicated=true version=0.1.0-dev
[09:56:01] [Server thread/INFO] [minecraft/MinecraftServer]: Stopping server
[09:56:02] [Server thread/INFO] [minecraft/MinecraftServer]: ThreadedAnvilChunkStorage: All dimensions are saved
BUILD FAILED in 1m 9s

server_retry 2026-12-21T09:56:12.557808+08:00 → 2026-12-21T09:56:41.615064+08:00 exit=0
[09:56:33] [modloading-worker-0/INFO] [de.ma.MagicAdventure/]: [MagicAdventure][PV-001] ENTRY_REGISTERED id=magicadventure version=0.1.0-dev
[09:56:33] [modloading-worker-0/INFO] [ne.ne.ne.co.NeoForgeMod/NEOFORGE-MOD]: NeoForge mod loading, version 21.1.262, for MC 1.21.1
[09:56:33] [modloading-sync-worker/INFO] [de.ma.MagicAdventure/]: [MagicAdventure][PV-001] COMMON_SETUP_COMPLETED version=0.1.0-dev
[09:56:35] [Server thread/INFO] [minecraft/DedicatedServer]: Starting Minecraft server on 127.0.0.1:25585
[09:56:35] [Server thread/INFO] [minecraft/DedicatedServer]: Preparing level "p10-b1-isolated"
[09:56:36] [Server thread/INFO] [minecraft/DedicatedServer]: Done (1.162s)! For help, type "help"
[09:56:36] [Server thread/INFO] [de.ma.MagicAdventure/]: [MagicAdventure][PV-001] SERVER_STARTED dedicated=true version=0.1.0-dev
[09:56:39] [Server thread/INFO] [minecraft/MinecraftServer]: MagicAdventure 0.1.0-dev | PV-001 engineering fixture | logicalServer=true
[09:56:39] [Server thread/INFO] [de.ma.MagicAdventure/]: [MagicAdventure][PV-001] PROBE_EXECUTED version=0.1.0-dev logicalServer=true
[09:56:39] [Server thread/INFO] [minecraft/MinecraftServer]: Saved the game
[09:56:39] [Server thread/INFO] [minecraft/MinecraftServer]: Stopping the server
[09:56:39] [Server thread/INFO] [minecraft/MinecraftServer]: Stopping server
[09:56:39] [Server thread/INFO] [minecraft/MinecraftServer]: ThreadedAnvilChunkStorage: All dimensions are saved
BUILD SUCCESSFUL in 27s
~~~
