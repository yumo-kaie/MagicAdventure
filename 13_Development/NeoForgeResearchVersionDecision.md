# NeoForge研究构建选择

2026-12-18T16:44:55+08:00｜P10-B1，仅最小工程；后续业务未授权。

研究构建Minecraft1.21.1、NeoForge21.1.262、Java21、Gradle9.2.1、ModDevGradle2.0.150。

使用官方1.21.1 ModDevGradle MDK固定提交6440947d1b46d8eab8a29258ab3be4d3bbf43caf；模板默认NeoForge21.1.268，经P06/P09研究线索及P08部分已核范围[21.1.262,21.2)选择262作最小API对照构建。P08建议268→264→262属于整合环境验证顺序，本轮不安装整合包、不宣布完整闭包兼容；未知发行范围未消除，API差异/Attachments/网络/生命周期仍按后续PV逐项验证。

官方来源：[MDK固定提交](https://github.com/NeoForgeMDKs/MDK-1.21.1-ModDevGradle/tree/6440947d1b46d8eab8a29258ab3be4d3bbf43caf)、[NeoForge POM](https://maven.neoforged.net/releases/net/neoforged/neoforge/21.1.262/neoforge-21.1.262.pom)、[Gradle发行校验](https://services.gradle.org/distributions/gradle-9.2.1-bin.zip.sha256)。

模板Wrapper JAR散列不匹配Gradle9.2.1官方发布值，已改取Gradle官方v9.2.1 Wrapper并核验；实际SHA256423cb469ccc0ecc31f0e4e1c309976198ccb734cdcbb7029d4bda0f18f57e8d9，发行包SHA25672f44c9f8ebcb1af43838f45ee5c4aa9c5444898b3468ab3f4af7b6076c5bc3f写入wrapper配置。差异与源下载收据见Evidence/scaffold_receipt.json。构建版本不冻结最终整合包版本。
