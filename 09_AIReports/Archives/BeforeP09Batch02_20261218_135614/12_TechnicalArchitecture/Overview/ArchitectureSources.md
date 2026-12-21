# 目标版本技术来源与证据边界

架构研究V0.1｜2026-12-18T11:30:21+08:00｜GDD V1.1 /需求V1.4｜仅P09-01～04，候选架构待审核，未工程/代码/原型/运行

本表与ArchitectureSourceEvidence.json同AS编号；编号属于本架构目录，不与MS/TS或Alpha子范围混用。成功只说明实际读取到对应资料；版本族文档E1、源码基元E2均非业务运行证据。固定提交源码仍未证明与某发行构建一致，不擅自锁NeoForge。失败路径/超时如实保留，不能作为肯定结论引用。

公开git ls-remote只读查询到1.21.1分支提交 `2ffbdab6d4ef41bce895fbeb14cca0795af239f0`；查询时刻2026-12-18T11:33:09.982612+08:00，响应SHA256 `b47de6ddca063a19e5929c04aee1b99578ffb7c0161574f26033febc32047a48`。随后部分源码按该提交URL再次读取，具体成功/失败见表。研究中未对本项目fetch/切分支/提交。

| 主题 | 证据及范围 | 本轮结论/验证限制 |
| --- | --- | --- |
| 附件基本能力 | AS-007目标文档；AS-023/024分支及固定提交对应文件 | 可研究挂载/序列化/默认/复制；具体发行与损坏保全未验证 |
| 复制/末地 | AS-007/025及固定提交PlayerEvent | 死亡与非死亡区分是必要边界；单复制策略须PV002 |
| 同步差异 | AS-007手动包说明；源码AttachmentType/Holder有辅助能力 | 不推断所有21.1.x都同样支持，P10核最低版本/范围 |
| 错误/默认覆盖 | AS-024及同文件固定提交 | 异常跳过和默认建立是保护缺口；单纯catch/hasData不够 |
| 共享世界 | AS-008 SavedData | 作为世界记录载体候选，不自动具事务或玩家独立隔离 |
| 物品与编码 | AS-009/010 | Data Components用于物品；Codec/StreamCodec是编码而非存储事务 |
| 生命周期/总线 | AS-002/004/025～029成功项 | 注册/初始化/事件端与线程必须按场景分，不套其他MC版本 |
| 配置/测试/网络 | AS-011/033/034/035 | 本批定义入口/配置分层及测试职责，不锁具体网络协议/量化指标 |


| AS | URL | 查询时刻 | 状态/HTTP | 响应SHA256 | 证据级别 |
| --- | --- | --- | --- | --- | --- |
| AS-001 | https://docs.neoforged.net/docs/1.21.1/concepts/modlifecycle/ | 2026-12-18T11:25:19.950950+08:00 | Failed/0 | e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855 | E0（失败，不作肯定依据） |
| AS-002 | https://docs.neoforged.net/docs/1.21.1/concepts/events/ | 2026-12-18T11:25:19.951949+08:00 | Success/200 | 8093f3dc2ee5d594283f70b7c50187e762feb972417e269c07406d0bf653f753 | E1（1.21.1官方文档） |
| AS-003 | https://docs.neoforged.net/docs/1.21.1/concepts/sides/ | 2026-12-18T11:25:19.951949+08:00 | Failed/0 | e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855 | E0（失败，不作肯定依据） |
| AS-004 | https://docs.neoforged.net/docs/1.21.1/concepts/registries/ | 2026-12-18T11:25:19.952947+08:00 | Success/200 | 5106aee94aae7632bab77e04a9f9a87d4d7c26349790f5e2e2c5b6c3e3829e06 | E1（1.21.1官方文档） |
| AS-005 | https://docs.neoforged.net/docs/1.21.1/misc/config/ | 2026-12-18T11:25:19.952947+08:00 | Failed/0 | e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855 | E0（失败，不作肯定依据） |
| AS-006 | https://docs.neoforged.net/docs/1.21.1/misc/gametest/ | 2026-12-18T11:25:19.952947+08:00 | Failed/0 | e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855 | E0（失败，不作肯定依据） |
| AS-007 | https://docs.neoforged.net/docs/1.21.1/datastorage/attachments/ | 2026-12-18T11:25:21.449202+08:00 | Success/200 | 0a5130bf6af6d21faa431c8aa7dbf259b353418ad848e2d9b9d6ee2f3c001e94 | E1（1.21.1官方文档） |
| AS-008 | https://docs.neoforged.net/docs/1.21.1/datastorage/saveddata/ | 2026-12-18T11:25:23.168153+08:00 | Success/200 | 6b0711a8ec8da523fde8bcd8865f7f048b9ea59c718c1cf880b3ccf954e92412 | E1（1.21.1官方文档） |
| AS-009 | https://docs.neoforged.net/docs/1.21.1/datastorage/codecs/ | 2026-12-18T11:25:24.996830+08:00 | Success/200 | f5b8e5cd3c8e2a79d23140da30f01faf691151baab93fac715ec4890cd3730e1 | E1（1.21.1官方文档） |
| AS-010 | https://docs.neoforged.net/docs/1.21.1/items/datacomponents/ | 2026-12-18T11:25:25.031804+08:00 | Success/200 | 7c353e27ecef34451f81c0f96f8d27a35bf528a7bf4d102cee99a91fb426b2a8 | E1（1.21.1官方文档） |
| AS-011 | https://docs.neoforged.net/docs/1.21.1/networking/payload/ | 2026-12-18T11:25:25.043141+08:00 | Success/200 | 67a75fd44afa86e2f56cf741a5402369dddbb1d0c2f5d7640b083b463cf1b7a4 | E1（1.21.1官方文档） |
| AS-012 | https://docs.neoforged.net/docs/1.21.1/resources/server/ | 2026-12-18T11:25:25.053541+08:00 | Failed/404 | 5e517eafcb370a6d3c091a6fb7e7a803de61315f2b2390eee5a95f8d3bb8a172 | E0（失败，不作肯定依据） |
| AS-013 | https://raw.githubusercontent.com/neoforged/NeoForge/21.1.262/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java | 2026-12-18T11:25:25.681795+08:00 | Failed/404 | d5558cd419c8d46bdc958064cb97f963d1ea793866414c025906ec15033512ed | E0（失败，不作肯定依据） |
| AS-014 | https://raw.githubusercontent.com/neoforged/NeoForge/21.1.262/src/main/java/net/neoforged/neoforge/attachment/AttachmentHolder.java | 2026-12-18T11:25:26.160826+08:00 | Failed/404 | d5558cd419c8d46bdc958064cb97f963d1ea793866414c025906ec15033512ed | E0（失败，不作肯定依据） |
| AS-015 | https://raw.githubusercontent.com/neoforged/NeoForge/21.1.262/src/main/java/net/neoforged/neoforge/event/entity/player/PlayerEvent.java | 2026-12-18T11:25:26.315854+08:00 | Failed/404 | d5558cd419c8d46bdc958064cb97f963d1ea793866414c025906ec15033512ed | E0（失败，不作肯定依据） |
| AS-016 | https://raw.githubusercontent.com/neoforged/NeoForge/21.1.262/src/main/java/net/neoforged/neoforge/event/server/ServerStartedEvent.java | 2026-12-18T11:25:27.751017+08:00 | Failed/404 | d5558cd419c8d46bdc958064cb97f963d1ea793866414c025906ec15033512ed | E0（失败，不作肯定依据） |
| AS-017 | https://raw.githubusercontent.com/neoforged/NeoForge/21.1.262/src/main/java/net/neoforged/neoforge/event/server/ServerStoppingEvent.java | 2026-12-18T11:25:27.824148+08:00 | Failed/404 | d5558cd419c8d46bdc958064cb97f963d1ea793866414c025906ec15033512ed | E0（失败，不作肯定依据） |
| AS-018 | https://raw.githubusercontent.com/neoforged/NeoForge/21.1.262/src/main/java/net/neoforged/neoforge/event/level/LevelEvent.java | 2026-12-18T11:25:27.955291+08:00 | Failed/404 | d5558cd419c8d46bdc958064cb97f963d1ea793866414c025906ec15033512ed | E0（失败，不作肯定依据） |
| AS-019 | https://raw.githubusercontent.com/neoforged/NeoForge/21.1.262/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java | 2026-12-18T11:25:27.979343+08:00 | Failed/404 | d5558cd419c8d46bdc958064cb97f963d1ea793866414c025906ec15033512ed | E0（失败，不作肯定依据） |
| AS-020 | https://raw.githubusercontent.com/neoforged/NeoForge/21.1.262/src/main/java/net/neoforged/neoforge/network/registration/PayloadRegistrar.java | 2026-12-18T11:25:28.564075+08:00 | Failed/404 | d5558cd419c8d46bdc958064cb97f963d1ea793866414c025906ec15033512ed | E0（失败，不作肯定依据） |
| AS-021 | https://raw.githubusercontent.com/neoforged/NeoForge/21.1.262/src/main/java/net/neoforged/neoforge/registries/DeferredRegister.java | 2026-12-18T11:25:28.832467+08:00 | Failed/404 | d5558cd419c8d46bdc958064cb97f963d1ea793866414c025906ec15033512ed | E0（失败，不作肯定依据） |
| AS-022 | https://api.github.com/repos/neoforged/NeoForge/commits/1.21.1 | 2026-12-18T11:26:55.385106+08:00 | Failed/0 | e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855 | E0（失败，不作肯定依据） |
| AS-023 | https://raw.githubusercontent.com/neoforged/NeoForge/1.21.1/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java | 2026-12-18T11:26:56.604907+08:00 | Success/200 | 6523656f878551c36b54297df3e7e5f0da7d111920f983b0c4c3079313de4984 | E2（目标版本族分支源码，非具体发行构建） |
| AS-024 | https://raw.githubusercontent.com/neoforged/NeoForge/1.21.1/src/main/java/net/neoforged/neoforge/attachment/AttachmentHolder.java | 2026-12-18T11:26:56.799706+08:00 | Success/200 | 8a39c4a4cd669c60fc1a4666a4d4a4728af8724ad7aae48e1bafacb66bef1abe | E2（目标版本族分支源码，非具体发行构建） |
| AS-025 | https://raw.githubusercontent.com/neoforged/NeoForge/1.21.1/src/main/java/net/neoforged/neoforge/event/entity/player/PlayerEvent.java | 2026-12-18T11:26:56.708194+08:00 | Success/200 | a251597e9990e596186f9997614a8950154ed9bcb1759e92cd2f0df5a92e85f6 | E2（目标版本族分支源码，非具体发行构建） |
| AS-026 | https://raw.githubusercontent.com/neoforged/NeoForge/1.21.1/src/main/java/net/neoforged/neoforge/event/server/ServerStartedEvent.java | 2026-12-18T11:26:57.486296+08:00 | Success/200 | 2a07c31b46d3deeb4f3ab7827e1df39c852611aeb1229ab3a378f7e0994f7c17 | E2（目标版本族分支源码，非具体发行构建） |
| AS-027 | https://raw.githubusercontent.com/neoforged/NeoForge/1.21.1/src/main/java/net/neoforged/neoforge/event/server/ServerStoppingEvent.java | 2026-12-18T11:27:01.106219+08:00 | Success/200 | ca8be23a05f6c84a58dcf90010331acd0e739983673370f8ee312492ef06de3a | E2（目标版本族分支源码，非具体发行构建） |
| AS-028 | https://raw.githubusercontent.com/neoforged/NeoForge/1.21.1/src/main/java/net/neoforged/neoforge/event/level/LevelEvent.java | 2026-12-18T11:26:57.470624+08:00 | Success/200 | 03e3ce8f132bb0679d08b4e979287e93d6f5f1e5b5fac2236abc44fd824591c7 | E2（目标版本族分支源码，非具体发行构建） |
| AS-029 | https://raw.githubusercontent.com/neoforged/NeoForge/1.21.1/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java | 2026-12-18T11:26:57.604637+08:00 | Success/200 | b310ab89f217ca9070b0006da7b9cfbd482d8e8c32c226e8459380a265d1d03a | E2（目标版本族分支源码，非具体发行构建） |
| AS-030 | https://raw.githubusercontent.com/neoforged/NeoForge/1.21.1/src/main/java/net/neoforged/neoforge/network/registration/PayloadRegistrar.java | 2026-12-18T11:27:02.206935+08:00 | Success/200 | 13cb3618443703abdc3d4daf63a174ea599ee125ef2ee3fdeade636ff1fdab84 | E2（目标版本族分支源码，非具体发行构建） |
| AS-031 | https://raw.githubusercontent.com/neoforged/NeoForge/1.21.1/src/main/java/net/neoforged/neoforge/registries/DeferredRegister.java | 2026-12-18T11:27:01.828654+08:00 | Failed/0 | e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855 | E0（失败，不作肯定依据） |
| AS-032 | https://docs.neoforged.net/docs/1.21.1/concepts/modlifecycle/ | 2026-12-18T11:26:58.715676+08:00 | Failed/404 | 5e517eafcb370a6d3c091a6fb7e7a803de61315f2b2390eee5a95f8d3bb8a172 | E0（失败，不作肯定依据） |
| AS-033 | https://docs.neoforged.net/docs/1.21.1/concepts/sides/ | 2026-12-18T11:26:58.730679+08:00 | Success/200 | 0b6c0d93754acd982ca430acb2bf6affbc6b7f89d3d8d257cd6a90b2d7ab38cb | E1（1.21.1官方文档） |
| AS-034 | https://docs.neoforged.net/docs/1.21.1/misc/config/ | 2026-12-18T11:27:00.343091+08:00 | Success/200 | 5fcd4d3402bcabab30bc9fcee9e65671f3f2053c852a27de3919b5145d20a95f | E1（1.21.1官方文档） |
| AS-035 | https://docs.neoforged.net/docs/1.21.1/misc/gametest/ | 2026-12-18T11:27:08.268644+08:00 | Success/200 | 044486e1b0bc3f21e005c0a2a1412e9498520b96bbf15a172a8d1b48493669da | E1（1.21.1官方文档） |
| AS-036 | https://raw.githubusercontent.com/neoforged/NeoForge/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java | 2026-12-18T11:33:25.065477+08:00 | Success/200 | 6523656f878551c36b54297df3e7e5f0da7d111920f983b0c4c3079313de4984 | E2（目标版本族分支源码，非具体发行构建） |
| AS-037 | https://raw.githubusercontent.com/neoforged/NeoForge/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentHolder.java | 2026-12-18T11:33:25.066986+08:00 | Success/200 | 8a39c4a4cd669c60fc1a4666a4d4a4728af8724ad7aae48e1bafacb66bef1abe | E2（目标版本族分支源码，非具体发行构建） |
| AS-038 | https://raw.githubusercontent.com/neoforged/NeoForge/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/player/PlayerEvent.java | 2026-12-18T11:33:25.066986+08:00 | Success/200 | a251597e9990e596186f9997614a8950154ed9bcb1759e92cd2f0df5a92e85f6 | E2（目标版本族分支源码，非具体发行构建） |
| AS-039 | https://raw.githubusercontent.com/neoforged/NeoForge/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/server/ServerStartedEvent.java | 2026-12-18T11:33:25.066986+08:00 | Success/200 | 2a07c31b46d3deeb4f3ab7827e1df39c852611aeb1229ab3a378f7e0994f7c17 | E2（目标版本族分支源码，非具体发行构建） |
| AS-040 | https://raw.githubusercontent.com/neoforged/NeoForge/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/server/ServerStoppingEvent.java | 2026-12-18T11:33:25.067993+08:00 | Success/200 | ca8be23a05f6c84a58dcf90010331acd0e739983673370f8ee312492ef06de3a | E2（目标版本族分支源码，非具体发行构建） |
| AS-041 | https://raw.githubusercontent.com/neoforged/NeoForge/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/level/LevelEvent.java | 2026-12-18T11:33:25.067993+08:00 | Success/200 | 03e3ce8f132bb0679d08b4e979287e93d6f5f1e5b5fac2236abc44fd824591c7 | E2（目标版本族分支源码，非具体发行构建） |
| AS-042 | https://raw.githubusercontent.com/neoforged/NeoForge/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java | 2026-12-18T11:33:26.165892+08:00 | Failed/0 | e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855 | E0（失败，不作肯定依据） |
| AS-043 | https://raw.githubusercontent.com/neoforged/NeoForge/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/registration/PayloadRegistrar.java | 2026-12-18T11:33:26.167059+08:00 | Failed/0 | e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855 | E0（失败，不作肯定依据） |


公开官方入口：[1.21.1附件](https://docs.neoforged.net/docs/1.21.1/datastorage/attachments/)、[SavedData](https://docs.neoforged.net/docs/1.21.1/datastorage/saveddata/)、[注册与事件](https://docs.neoforged.net/docs/1.21.1/concepts/events/)、[配置](https://docs.neoforged.net/docs/1.21.1/misc/config/)、[GameTest](https://docs.neoforged.net/docs/1.21.1/misc/gametest/)。不复制第三方源码全文；仅记录URL、响应摘要和自主分析。
