# P06-02 玩家数据持久化及同步

P06技术研究资料V0.1｜2026-12-16 11:18:45 +08:00｜设计GDD V1.1/需求V1.4保持｜仅P06-01～04，未原型/游戏验证

本节比较候选，没有确定最终存储结构、数值类型或网络架构。以下来源均限目录所列1.21.1/Java21证据，所有运行结论待PV计划。

## 数据清单与永久性

| 数据 | 原需求 | 技术分析边界 |
| --- | --- | --- |
| RPG经验/等级、已分配属性点 | LEVEL-001/002、ATTR-001/002 | 永久权威记录；派生值可重算但不能用客户端覆盖 |
| 阶段突破/永久挑战资格 | BOSS-001/002/004 | 资格、持物与已突破分开；资格不因交易、丢物、耗物或死亡消失 |
| 待领取经验池 | LEVEL-006 | 永久且死亡保留、自动结算不需再转换；无人工上限不等于物理无限 |
| Boss保底记录 | BOSS-005 | 只分析保存可能性；记录归属/重置/概率等RQ-009尚未确认，不先选玩家或世界为所有者 |
| 元素亲和 | ELEMENT-004 | 本轮只研究记录与当前配置引用，不实现亲和成长/全部元素试炼 |
| 学派/技能永久学习 | CLASS-001、SKILL-001 | 与激活配置分开；不补职业或技能名单 |
| 永久研究成果 | RESEARCH-008 | 永久知识与可消耗样本区分；共享资料不直接授予个人能力 |
| 已学法术及符文 | SPELL-001、RESEARCH-012 | 记录稳定标识/已批准结构的候选；施法/编辑器并未在本批验证 |
| 当前激活配置 | PLAYER-002、ATTR-003、SKILL-001、CLASS-001 | 当前装备/学派/技能/元素视图与永久已学记录分开；脱战边界待AD-07 |
| 未来诅咒/契约扩展 | 原CURSE/CONTRACT需求保留 | 只讨论可扩展序列化和版本边界，功能待后续分析，不计本轮已分析/不恢复延期 |

## 保存机制候选

| 候选 | 机制 | 可能优势 | 依据 | 限制/风险 | 初判 | 决定 |
| --- | --- | --- | --- | --- | --- | --- |
| S1 | 玩家持久化AttachmentType | 与玩家实体生命周期绑定，可用Codec/序列化器，copyOnDeath或显式Clone | TS-007；TS-101；TS-102；TS-103；TS-117 | 需处理末地返回、加载异常、所有者同步、数据版本；可变对象原地修改不一定自动同步 | F2；关键恢复F4 | 未选择 |
| S2 | Overworld SavedData按玩家身份索引 | 可把跨维度项目记录归入同一世界级载体 | TS-008；TS-210；TS-211 | 不是原生每玩家保存；置脏、离线缓存、备份、身份分区及玩家背包跨文件一致性需自行处理 | F2；一致性F4 | 未选择 |
| S3 | 实体getPersistentData命名空间子区 | 原NBT保存入口可用，复活有PERSISTED_NBT_TAG子区/Clone钩子 | TS-111；TS-117；TS-122 | 不能假定所有自定义键自动死亡保留/自动同步；迁移与错误保护责任较多 | F2；生命周期F4 | 未选择 |
| S4 | 一个权威存储＋派生/显示缓存 | 可把读取视图与权威永久记录分开，按需同步 | TS-004；TS-011；TS-120 | 组合方式是工程候选，不代表批准双主存储；缓存不能成为第二份可写余额；跨文件恢复更复杂 | F4 | 未选择 |

## 生命周期及权威边界

| 问题 | 已有机制 | 仍需验证 | 来源 |
| --- | --- | --- | --- |
| 退出/重新进入、正常关闭 | 实体持久化附加数据或SavedData有保存/加载路径 | 按候选方案验证实际落盘、标脏及重载；未做退出/关服实测 | TS-007；TS-008；TS-117；TS-122 |
| 死亡/重生、末地返回 | copyOnDeath、PlayerEvent.Clone及isWasDeath | 选定一种权威继承方式，避免自动复制后手动累加；普通维度不假定必换玩家对象 | TS-101；TS-103；TS-111；TS-123 |
| 身份和存档范围 | Entity.getUUID/getStringUUID、按UUID玩家文件 | 不以名字或运行实体ID作唯一成长主键；认证/迁服边界仍待项目策略 | TS-211；TS-122 |
| 集成服/独立服、逻辑端 | 同样需要服务端权威，客户端仅显示 | 独立服类加载、重连和完整多人M7验证留未来；不将M7作首个单人门槛 | TS-004；TS-011 |
| 显示同步 | 手动CustomPacketPayload或所选新构建可选附件sync | 每位接收者只获其需要视图；初次登录/重生/切维度/变更/加载后都需核对，不从默认值误同步空余额 | TS-007；TS-011；TS-101；TS-102；TS-120 |
| 版本标识/迁移 | 自定义Codec/NBT可编码版本信息 | 字段命名/数据类型未定；Minecraft DataVersion不自动迁移项目业务，未知版本/损坏不能直接默认再覆盖 | TS-006；TS-102；TS-122 |
| 重复事件/中断 | 事件入口及主线程安排可用，保存回调可观察 | 未发现提供项目跨XP/背包/玩家/世界存档“恰好一次”事务的现成API；需候选提交/恢复策略及故障注入 | TS-108；TS-113；TS-119；TS-122 |

## 两类同步路径

较早/文档路径：[TS-007 NeoForge Data Attachments](https://docs.neoforged.net/docs/1.21.1/datastorage/attachments/)；[TS-011 NeoForge Payloads](https://docs.neoforged.net/docs/1.21.1/networking/payload/)支持自行定义服务端到客户端负载。固定提交路径：[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-120 NeoForge AttachmentSyncHandler](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentSyncHandler.java)支持注册选择性sync，但最低引入构建尚未核验；可变对象原地修改需考虑syncData，加载附加数据也不保证自动发送。两者均需服务端鉴权、私有视图和重放防护，不能自动推导出最终协议。

## 大数及无人工上限

纯int/long固定宽度不能证明满足无限期增长；double不适合保证大额经验精确。候选包括Java21 BigInteger加自定义NBT字符串/字节编码，或在精度获批后研究可扩展定点/十进制表示。若讨论long，必须同时论证溢出前的可升级表示和无损迁移，不能以Long.MAX_VALUE饱和、截断或清空作为玩法上限。[TS-209 Minecraft 1.21.1映射 CompoundTag](https://mappings.dev/1.21.1/net/minecraft/nbt/CompoundTag.html)；[TS-301 Java21 BigInteger](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigInteger.html)；[TS-303 Java21 Math exact arithmetic](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html)。

BigInteger不表示物理内存/磁盘/网络无限。应区分有效余额与每条消息/解码成本的工程保护；不得通过消息长度保护偷偷限制玩家可持有的合法池余额。大池可以只向客户端提供批准视图的候选，但完整权威余额须无损保存。整数还是小数、精度、结构、恢复策略全部未定。

## 异常保存的关键限制

[TS-102 NeoForge AttachmentHolder](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentHolder.java)源码在附件读写失败时记录日志并跳过，不能据“有序列化器”宣告存档安全。[TS-122 NeoForge PlayerDataStorage patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/level/storage/PlayerDataStorage.java.patch)有玩家文件替换和保存/加载事件，但不保证玩家数据与SavedData/物品的跨文件一致性。正常关服、崩溃/断电、坏档与迁移是不同测试，不相互替代。PV-002/006/007/008/009/014仅计划，未执行。


## 本轮功能子范围追踪

共有18项。原功能完整需求保持，不把本表的底层技术研究当整项实装；全部候选未获最终技术验收。

| 功能ID | 技术途径/本轮子范围 | F | E | 来源 | 风险 | 未来计划 |
| --- | --- | --- | --- | --- | --- | --- |
| PLAYER-001 | 角色初始/身份的服务端记录与附加数据候选；不选择身份或预设清单 | F2 | E2 | TS-101；TS-103；TS-211 | TR-002；TR-005；TR-012 | PV-002；PV-008 |
| PLAYER-002 | 比较玩家附件、SavedData按身份索引、持久NBT及单权威存储＋视图，未定结构 | F2 | E2 | TS-101；TS-102；TS-008；TS-117；TS-122 | TR-002；TR-003；TR-004；TR-006；TR-010；TR-012 | PV-002；PV-008；PV-009 |
| PLAYER-003 | copyOnDeath/Clone和权威永久记录有路径；组合继承、异常与末地去重需原型 | F4 | E2 | TS-101；TS-103；TS-111；TS-123 | TR-002；TR-003；TR-010 | PV-002；PV-007；PV-008 |
| PLAYER-004 | 只研究原版经验死亡与玩家克隆入口，具体损失/遗留物方案等待RQ-018 | F4 | E2 | TS-103；TS-111；TS-201 | TR-002；TR-007 | PV-002；PV-003 |
| PLAYER-005 | 角色初始/身份的服务端记录与附加数据候选；不选择身份或预设清单 | F2 | E2 | TS-101；TS-103；TS-211 | TR-002；TR-005；TR-012 | PV-002；PV-008 |
| ELEMENT-004 | 只分析亲和/学派/技能/永久研究/已学法术符文的保存、版本标识及视图，与当前激活/物理物品区分；不代表对应玩法技术已完整分析 | F2 | E2 | TS-101；TS-102；TS-006；TS-209 | TR-003；TR-006；TR-012；TR-016 | PV-002；PV-008；PV-009 |
| CLASS-001 | 只分析亲和/学派/技能/永久研究/已学法术符文的保存、版本标识及视图，与当前激活/物理物品区分；不代表对应玩法技术已完整分析 | F2 | E2 | TS-101；TS-102；TS-006；TS-209 | TR-003；TR-006；TR-012；TR-016 | PV-002；PV-008；PV-009 |
| SKILL-001 | 只分析亲和/学派/技能/永久研究/已学法术符文的保存、版本标识及视图，与当前激活/物理物品区分；不代表对应玩法技术已完整分析 | F2 | E2 | TS-101；TS-102；TS-006；TS-209 | TR-003；TR-006；TR-012；TR-016 | PV-002；PV-008；PV-009 |
| SPELL-001 | 只分析亲和/学派/技能/永久研究/已学法术符文的保存、版本标识及视图，与当前激活/物理物品区分；不代表对应玩法技术已完整分析 | F2 | E2 | TS-101；TS-102；TS-006；TS-209 | TR-003；TR-006；TR-012；TR-016 | PV-002；PV-008；PV-009 |
| RESEARCH-008 | 只分析亲和/学派/技能/永久研究/已学法术符文的保存、版本标识及视图，与当前激活/物理物品区分；不代表对应玩法技术已完整分析 | F2 | E2 | TS-101；TS-102；TS-006；TS-209 | TR-003；TR-006；TR-012；TR-016 | PV-002；PV-008；PV-009 |
| RESEARCH-012 | 只分析亲和/学派/技能/永久研究/已学法术符文的保存、版本标识及视图，与当前激活/物理物品区分；不代表对应玩法技术已完整分析 | F2 | E2 | TS-101；TS-102；TS-006；TS-209 | TR-003；TR-006；TR-012；TR-016 | PV-002；PV-008；PV-009 |
| BOSS-002 | 永久个人资格与已突破记录用权威玩家数据及复制生命周期表达；不把持物当资格 | F2 | E2 | TS-101；TS-103；TS-111；TS-123 | TR-002；TR-005；TR-010 | PV-002；PV-007 |
| BOSS-004 | 永久个人资格与已突破记录用权威玩家数据及复制生命周期表达；不把持物当资格 | F2 | E2 | TS-101；TS-103；TS-111；TS-123 | TR-002；TR-005；TR-010 | PV-002；PV-007 |
| BOSS-005 | 仅比较保底记录/关键奖励/成功耗物的保存与恢复可能性；记录归属、重置及概率未定，不实现Boss奖励算法 | F4 | E2 | TS-101；TS-008；TS-122 | TR-004；TR-010；TR-012 | PV-007；PV-008 |
| MULTI-002 | 仅研究未来个人隔离/登录重连显示与身份数据，未进行M7多人运行验收 | F2 | E2 | TS-103；TS-101；TS-119；TS-120；TS-211 | TR-001；TR-002；TR-005；TR-006 | PV-002；PV-009；PV-014 |
| MULTI-006 | 仅研究个人关键奖励/重复事件的持久化与权威防重候选，贡献/周期算法未确认，多人运行独立 | F4 | E2 | TS-103；TS-119；TS-122 | TR-006；TR-010；TR-012 | PV-007；PV-009；PV-014 |
| MULTI-009 | 仅研究未来个人隔离/登录重连显示与身份数据，未进行M7多人运行验收 | F2 | E2 | TS-103；TS-101；TS-119；TS-120；TS-211 | TR-001；TR-002；TR-005；TR-006 | PV-002；PV-009；PV-014 |
| MULTI-010 | 仅研究个人关键奖励/重复事件的持久化与权威防重候选，贡献/周期算法未确认，多人运行独立 | F4 | E2 | TS-103；TS-119；TS-122 | TR-006；TR-010；TR-012 | PV-007；PV-009；PV-014 |

