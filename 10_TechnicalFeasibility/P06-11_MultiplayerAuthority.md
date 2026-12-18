# P06-11 多人兼容与服务端权威技术研究

P06技术研究资料V0.3｜2026-12-16 14:25:41 +08:00｜GDD V1.1/需求V1.4保持｜仅P06-09～12资料研究，未原型/游戏/性能验证

本轮只研究候选路径、业务边界与版本证据。F1为明确公开路径，F2组合/自主逻辑，F3较高兼容/性能风险，F4关键问题需原型，F5无可靠路径，FX原延期。E0为线索/不足，E1对应版本官方文档，E2仅API/源码基元核验，映射只有声明；E3/E4均0。F/E不是开发顺序/审批或功能完成度。全部270TC、48NFR及原型计划未执行。具体NeoForge21.1.x发行构建、网络协议、Java结构和最终架构尚未确定。

保留前两批主行及补充行所有字段，通过新任务子范围关联追加证据。原193功能、GDD V1.1、需求V1.4、375关系及88普通Alpha范围不变。不新增职业/元素/玩法，无体力/PvP；特殊力量不成为普通成长、突破或普通Alpha的强制技术依赖；6FX及赎罪/文明势力NPC继续延期。

## 单人与多人验收边界

依据Multiplayer及AD-09：单人集成服务端也需要逻辑服务端权威，物理客户端运行并不意味着可让客户端结算；独立服务端不得加载客户端UI/粒子类。完整M7及合作运行独立安排，不作首个单人内部可玩版门槛；正式宣称支持多人前须验证。无PvP保留；友伤、召唤物/区域/间接伤害归属细则未定，不能只设一个全局PvP开关就宣称全部覆盖。[TS-004 NeoForge Sides](https://docs.neoforged.net/docs/1.21.1/concepts/sides/)；[TS-025 NeoForge Particles](https://docs.neoforged.net/docs/1.21.1/resources/client/particles/)；[TS-236 Minecraft MinecraftServer](https://mappings.dev/1.21.1/net/minecraft/server/MinecraftServer.html)

## 每类写操作的服务器核验

| 意图 | 需核验的权威输入候选 | 不能相信的客户端结果 |
| --- | --- | --- |
| 角色/重配/元素技能配置 | 连接玩家、合法永久学习/预算、战斗状态、当前配置版本 | 自报UUID、学派/技能全集、脱战时间、余额或有效属性 |
| 经验仪式 | 法阵/位置/定义版本、个人阶段、原版实际经验/预留模式、四模式边界 | 自报转换结果/倍率/已扣款；MAIN不等于持久事务 |
| 法术/MP/物品 | 个人资格、结构合法性、手持媒介、冷却/状态、资源与目标/空间条件 | 自报伤害/命中/扣MP/已生成实体；客户端外观参数也需有限编码 |
| Boss/任务/突破 | 服务端有效完成及个人资格、物品/凭证、阶段与主动请求 | 客户端完成信号、物品截图/名称或其他玩家资格 |
| 研究/共享 | 个人证据/主动验证、共享读写权限/来源版本 | 接收资料即直接继承能力、越权修改他人永久知识 |
| 区域规则/后续特殊力量 | 身份权限/作用域、已批准条件/资源和现有状态 | 客户端任意脚本/区域规则/欠债清零或永久诅咒写入 |

证据：[TS-006 NeoForge Codecs](https://docs.neoforged.net/docs/1.21.1/datastorage/codecs/)；[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-103 NeoForge PlayerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/player/PlayerEvent.java)；[TS-113 NeoForge PayloadRegistrar](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/registration/PayloadRegistrar.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-120 NeoForge AttachmentSyncHandler](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentSyncHandler.java)；[TS-122 NeoForge PlayerDataStorage patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/level/storage/PlayerDataStorage.java.patch)；[TS-148 NeoForge PacketDistributor](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/PacketDistributor.java)。包处理注册入口/主线程安排不提供业务授权、幂等或跨存档原子提交；必须把逻辑排队、防重复与落盘恢复分别验证。

## 通信与视图候选比较

| 候选 | 用途 | 限制 |
| --- | --- | --- |
| NW-A 自定义快照/增量负载 | 登录/重连/代次切换快照、变更同步及客户端意图 | Codec/StreamCodec只编解码；消息长度/集合规模/速率/解码成本需控制，不能限制合法经验池持有量 |
| NW-B 可选附件sync | 所选构建支持时给所有者同步必要字段 | 固定提交有sync，最低引入21.1.x未知；可变对象原地改动/反序列化不假设自动同步 |
| NW-C 菜单/属性/物品原生同步 | 有限菜单槽、属性投影或物品组件视图 | 不是所有RPG数据的通用协议，永久成长主记录不从这些客户端副本反写 |
| NW-D 接收范围路由 | PacketDistributor单玩家/跟踪实体/区块/附近等 | 路由不是权限；私有经验/知识/债务不发无关跟踪者，公共表现与个人视图分开 |

证据：[TS-007 NeoForge Data Attachments](https://docs.neoforged.net/docs/1.21.1/datastorage/attachments/)；[TS-011 NeoForge Payloads](https://docs.neoforged.net/docs/1.21.1/networking/payload/)；[TS-012 NeoForge Stream Codecs](https://docs.neoforged.net/docs/1.21.1/networking/streamcodecs/)；[TS-013 NeoForge Menus](https://docs.neoforged.net/docs/1.21.1/gui/menus/)；[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-120 NeoForge AttachmentSyncHandler](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentSyncHandler.java)；[TS-148 NeoForge PacketDistributor](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/PacketDistributor.java)。未决定最终协议/包布局/同步频率。比较服务端状态版本、连接/玩家实体代次、请求关联和全量重同步候选。TR-029指应用层快照/增量生命周期和异步完成次序，不声称同一TCP流天然乱序；旧实体/旧定义响应不能覆盖当前视图，丢基线/重连时需重同步策略。

## 身份与生命周期/持续状态

| 场景 | 候选检查 | 未证明部分 |
| --- | --- | --- |
| 登录/退出/重连 | UUID和世界/认证范围、所有者快照，拒绝旧连接请求 | 认证模式变更/迁服不保证同UUID，不能按名字合并记录 |
| 死亡/末地/维度 | 选定一种永久继承路径，代次更新后重建派生/当前视图 | 自动copyOnDeath与手动Clone不能叠加，普通维度不一定替换对象 |
| 并发/重放 | 服务端依当前前态校验并关联请求/结果候选 | 同tick多人操作依然会跨共享设施/物品/资源；幂等范围不能误删合法重复施法/挑战 |
| 退出/卸载/持续效果 | 区分个人永久状态与短期法术/临时风险/任务上下文清理 | 继续/暂停/取消与资源退款未定，不能重连无限复制效果或偷偷清债 |
| 保存异常 | 复用可恢复操作/前后态候选和原始失败样本保留 | 主线程顺序和safeReplaceFile不保证跨玩家/世界/背包事务 |

证据：[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-102 NeoForge AttachmentHolder](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentHolder.java)；[TS-103 NeoForge PlayerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/player/PlayerEvent.java)；[TS-111 NeoForge ServerPlayer patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/server/level/ServerPlayer.java.patch)；[TS-113 NeoForge PayloadRegistrar](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/registration/PayloadRegistrar.java)；[TS-120 NeoForge AttachmentSyncHandler](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentSyncHandler.java)；[TS-122 NeoForge PlayerDataStorage patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/level/storage/PlayerDataStorage.java.patch)；[TS-130 NeoForge ServerTickEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/tick/ServerTickEvent.java)；[TS-131 NeoForge ChunkEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/level/ChunkEvent.java)。旧TR-002/004/005/006/010/021沿用，不新增同义“网络重放风险”；PV-028为端/版本视图样本，未做服务器部署或网络测量。

## 贡献、缩放与个人奖励

有效参战人数和贡献不能只按在线/附近人数、末击或伤害占比判定，具体采用何种规则待RQ-011。比较挑战实例参与记录+有来源的实际生效伤害/治疗/防御/辅助事实，记录对象、阶段和取消/改量后值；LivingHealEvent是可改量/可取消治疗请求，过量治疗不自动等于有效治疗。盾统计存在未复现问题线索，不能直接把getBlockedDamage算防御贡献；还要区分归属、有效对象、召唤/持续来源与可能刷贡献。加入/退出/断线、缩放更新时点、辅助类别/阈值及防蹭算法都不擅定。只有Boss及对应事件缩放，普通区域固定难度方向不改。个人资格、保底权利、实际物品与普通共享战利品分开；普通分配方案仍Pending，GLM与物品实体不自动实现个人奖励系统。[TS-106 NeoForge LivingDamageEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingDamageEvent.java)；[TS-136 NeoForge LivingShieldBlockEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingShieldBlockEvent.java)；[TS-138 NeoForge LivingDropsEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingDropsEvent.java)；[TS-139 NeoForge LivingHealEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingHealEvent.java)；[TS-148 NeoForge PacketDistributor](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/PacketDistributor.java)；[TS-402 NeoForge issue3739 shield statistic report](https://api.github.com/repos/neoforged/NeoForge/issues/3739)。合作共享理论/蓝图/实验记录不直接授予接收者永久能力，个人关键验证独立。PV-027/028仅计划，无人数/延迟/带宽合格线。

## 权限与安全验证方向

比较服务端内置权限谓词、来源授权与按作用域条件组合，不决定最终角色/ACL或管理员产品流程。限制输入类型、ID存在/状态、集合/递归/图规模和速率，校验目标身份/维度/距离及合法资源；记录关联ID和可诊断拒绝原因，日志不默认公开私人完整知识/经验/债务。区分不可信输入和合法未知版本存档：前者拒绝，后者保留原始数据并显式迁移/恢复，不将错误默认值写回。具体保护阈值待测，不把工程保护偷偷变成游戏储量上限或随机失败机制。

## 逐功能技术追踪（派生视图）

| 功能ID | 记录位置/子范围ID | 本批候选与边界 | F/E | 来源 | 待确认 |
| --- | --- | --- | --- | --- | --- |
| MULTI-001 | 主矩阵 | 逻辑服务端权威校验+有界自定义负载+按接收者视图及版本增量比较；共享资料不共享个人永久能力，贡献事实单独归因；集成/独立服、个人资格/共享资料、贡献/缩放及权限；M7独立 | F4/E2 | TS-004；TS-011；TS-012；TS-103；TS-119；TS-120；TS-139；TS-148；TS-236 | RQ-011/AD-09；有效参战/加入退出/贡献/普通分配/权限细则和网络指标未定，无PvP不等于已定全部友伤 |
| MULTI-002 | SUB-MULTI-002-P06-11-01 | 逻辑服务端权威校验+有界自定义负载+按接收者视图及版本增量比较；共享资料不共享个人永久能力，贡献事实单独归因；集成/独立服、个人资格/共享资料、贡献/缩放及权限；M7独立 | F4/E2 | TS-004；TS-011；TS-012；TS-103；TS-119；TS-120；TS-139；TS-148；TS-236 | RQ-011/AD-09；有效参战/加入退出/贡献/普通分配/权限细则和网络指标未定，无PvP不等于已定全部友伤 |
| MULTI-003 | SUB-MULTI-003-P06-11-01 | 逻辑服务端权威校验+有界自定义负载+按接收者视图及版本增量比较；共享资料不共享个人永久能力，贡献事实单独归因；集成/独立服、个人资格/共享资料、贡献/缩放及权限；M7独立 | F4/E2 | TS-004；TS-011；TS-012；TS-103；TS-119；TS-120；TS-139；TS-148；TS-236 | RQ-011/AD-09；有效参战/加入退出/贡献/普通分配/权限细则和网络指标未定，无PvP不等于已定全部友伤 |
| MULTI-004 | SUB-MULTI-004-P06-11-01 | 逻辑服务端权威校验+有界自定义负载+按接收者视图及版本增量比较；共享资料不共享个人永久能力，贡献事实单独归因；集成/独立服、个人资格/共享资料、贡献/缩放及权限；M7独立 | F4/E2 | TS-004；TS-011；TS-012；TS-103；TS-119；TS-120；TS-139；TS-148；TS-236 | RQ-011/AD-09；有效参战/加入退出/贡献/普通分配/权限细则和网络指标未定，无PvP不等于已定全部友伤 |
| MULTI-005 | 主矩阵 | 逻辑服务端权威校验+有界自定义负载+按接收者视图及版本增量比较；共享资料不共享个人永久能力，贡献事实单独归因；集成/独立服、个人资格/共享资料、贡献/缩放及权限；M7独立 | F4/E2 | TS-004；TS-011；TS-012；TS-103；TS-119；TS-120；TS-139；TS-148；TS-236 | RQ-011/AD-09；有效参战/加入退出/贡献/普通分配/权限细则和网络指标未定，无PvP不等于已定全部友伤 |
| MULTI-006 | SUB-MULTI-006-P06-11-01 | 逻辑服务端权威校验+有界自定义负载+按接收者视图及版本增量比较；共享资料不共享个人永久能力，贡献事实单独归因；集成/独立服、个人资格/共享资料、贡献/缩放及权限；M7独立 | F4/E2 | TS-004；TS-011；TS-012；TS-103；TS-119；TS-120；TS-139；TS-148；TS-236 | RQ-011/AD-09；有效参战/加入退出/贡献/普通分配/权限细则和网络指标未定，无PvP不等于已定全部友伤 |
| MULTI-007 | 主矩阵 | 逻辑服务端权威校验+有界自定义负载+按接收者视图及版本增量比较；共享资料不共享个人永久能力，贡献事实单独归因；集成/独立服、个人资格/共享资料、贡献/缩放及权限；M7独立 | F4/E2 | TS-004；TS-011；TS-012；TS-103；TS-119；TS-120；TS-139；TS-148；TS-236 | RQ-011/AD-09；有效参战/加入退出/贡献/普通分配/权限细则和网络指标未定，无PvP不等于已定全部友伤 |
| MULTI-008 | 主矩阵 | 逻辑服务端权威校验+有界自定义负载+按接收者视图及版本增量比较；共享资料不共享个人永久能力，贡献事实单独归因；集成/独立服、个人资格/共享资料、贡献/缩放及权限；M7独立 | F4/E2 | TS-004；TS-011；TS-012；TS-103；TS-119；TS-120；TS-139；TS-148；TS-236 | RQ-011/AD-09；有效参战/加入退出/贡献/普通分配/权限细则和网络指标未定，无PvP不等于已定全部友伤 |
| MULTI-009 | SUB-MULTI-009-P06-11-01 | 逻辑服务端权威校验+有界自定义负载+按接收者视图及版本增量比较；共享资料不共享个人永久能力，贡献事实单独归因；集成/独立服、个人资格/共享资料、贡献/缩放及权限；M7独立 | F4/E2 | TS-004；TS-011；TS-012；TS-103；TS-119；TS-120；TS-139；TS-148；TS-236 | RQ-011/AD-09；有效参战/加入退出/贡献/普通分配/权限细则和网络指标未定，无PvP不等于已定全部友伤 |
| MULTI-010 | SUB-MULTI-010-P06-11-01 | 逻辑服务端权威校验+有界自定义负载+按接收者视图及版本增量比较；共享资料不共享个人永久能力，贡献事实单独归因；集成/独立服、个人资格/共享资料、贡献/缩放及权限；M7独立 | F4/E2 | TS-004；TS-011；TS-012；TS-103；TS-119；TS-120；TS-139；TS-148；TS-236 | RQ-011/AD-09；有效参战/加入退出/贡献/普通分配/权限细则和网络指标未定，无PvP不等于已定全部友伤 |
| MULTI-011 | 主矩阵 | 逻辑服务端权威校验+有界自定义负载+按接收者视图及版本增量比较；共享资料不共享个人永久能力，贡献事实单独归因；集成/独立服、个人资格/共享资料、贡献/缩放及权限；M7独立 | F4/E2 | TS-004；TS-011；TS-012；TS-103；TS-119；TS-120；TS-139；TS-148；TS-236 | RQ-011/AD-09；有效参战/加入退出/贡献/普通分配/权限细则和网络指标未定，无PvP不等于已定全部友伤 |
| PLAYER-001 | SUB-PLAYER-001-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| PLAYER-002 | SUB-PLAYER-002-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| PLAYER-003 | SUB-PLAYER-003-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| CORE-002 | SUB-CORE-002-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| CORE-007 | SUB-CORE-007-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| BOSS-002 | SUB-BOSS-002-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| BOSS-004 | SUB-BOSS-004-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| BOSS-005 | SUB-BOSS-005-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| RITUAL-001 | SUB-RITUAL-001-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| RITUAL-010 | SUB-RITUAL-010-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| LEVEL-006 | SUB-LEVEL-006-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| MAGIC-001 | SUB-MAGIC-001-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| RESEARCH-008 | SUB-RESEARCH-008-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| SPELL-003 | SUB-SPELL-003-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |
| EQUIP-001 | SUB-EQUIP-001-P06-11-01 | 从连接身份取得操作者，校验状态/内容版本/资格/手持/资源/距离；去重请求、服务端序号视图和重连快照候选，客户端不自报结果；所有永久成长/经验/MP/物品/突破写入的C2S核验与生命周期接口 | F4/E2 | TS-004；TS-101；TS-103；TS-113；TS-119；TS-120；TS-122；TS-148 | 协议/存储/权限架构未选；MAIN非磁盘事务，有效重复玩法不能被传输去重误删，M7不反作首个单人门槛 |



