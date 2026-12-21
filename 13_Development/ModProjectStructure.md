# 原创Mod工程结构

2026-12-18T16:44:55+08:00｜P10-B1，仅最小工程；后续业务未授权。

工程MagicAdventureMod，无已有工程冲突、无嵌套Git。ModName MagicAdventure；ModID/artifact magicadventure；package/group dev.magicadventure；version0.1.0-dev。

- src/main/java/dev/magicadventure/MagicAdventure.java：唯一Mod入口、公共生命周期日志、服务端启动日志及permission2工程探针magicadventure_probe。
- src/main/templates/META-INF/neoforge.mods.toml：构建展开的元数据。
- src/main/resources/pack.mcmeta：资源声明。
- src/test/java/dev/magicadventure/EngineeringBaselineTest.java：工程元数据/字节码侧隔离检查及受控失败夹具。
- build.gradle/settings.gradle/gradle.properties与官方Wrapper：构建入口；runs/client、server、gametest隔离。

未为22逻辑模块建立22独立Mod或空服务；AM/PDD业务逐步建立。探针是工程测试夹具，不是新玩法。模板MIT仅适用模板材料，原创许可仍待负责人决定，元数据使用LicenseRef-MagicAdventure-Pending；未伪造作者、URL或正式许可证。
