# MagicAdventure 最小开发工程

P10-B1：Minecraft 1.21.1 / NeoForge 21.1.262 研究构建 / Java 21 / ModDevGradle 2.0.150 / Gradle 9.2.1。
Mod ID/group/package 为 magicadventure / dev.magicadventure / dev.magicadventure；版本0.1.0-dev。研究构建不等整合包最终锁版。

`gradlew.bat build` 构建；`gradlew.bat test` 工程包装测试；`gradlew.bat verifyFailureSignal` 故意失败以核验退出码，不能当业务失败。
`gradlew.bat runClient` 使用 runs/client；`gradlew.bat runServer` 使用 runs/server，Minecraft EULA 必须由负责人自行确认后才继续。
`magicadventure_probe` 是权限2的工程诊断夹具，只输出加载版本与逻辑服务端，不属于正式玩法。

无RPG经验、永久数据、突破、MP、法术或研究业务；没有为22逻辑模块建立空壳。GameTest入口已配置但无GameTest实现/运行。
