# P06-10 世界探索任务及Boss集成技术研究

P06技术研究资料V0.3｜2026-12-16 14:25:41 +08:00｜GDD V1.1/需求V1.4保持｜仅P06-09～12资料研究，未原型/游戏/性能验证

本轮只研究候选路径、业务边界与版本证据。F1为明确公开路径，F2组合/自主逻辑，F3较高兼容/性能风险，F4关键问题需原型，F5无可靠路径，FX原延期。E0为线索/不足，E1对应版本官方文档，E2仅API/源码基元核验，映射只有声明；E3/E4均0。F/E不是开发顺序/审批或功能完成度。全部270TC、48NFR及原型计划未执行。具体NeoForge21.1.x发行构建、网络协议、Java结构和最终架构尚未确定。

保留前两批主行及补充行所有字段，通过新任务子范围关联追加证据。原193功能、GDD V1.1、需求V1.4、375关系及88普通Alpha范围不变。不新增职业/元素/玩法，无体力/PvP；特殊力量不成为普通成长、突破或普通Alpha的强制技术依赖；6FX及赎罪/文明势力NPC继续延期。

## 集成目标与设计边界

依据WorldExploration、CombatEquipment、ProgressionDesign与AD-01/04/05/08/09。区域固定难度为主，只有Boss和对应事件按有效人数缩放；探索提供资源/证据且保留替代途径。主线非强制约束纳入普通Alpha，不要求主线剧情实装。普通成长不依赖势力/NPC/诅咒/契约/隐藏职业/节点/组队。保留40级凋灵或同阶、60级末影龙或同阶的原版Boss候选，不替换或最终确定名单。

## 世界内容接入候选

| 方向 | 候选公开机制 | 职责/风险 |
| --- | --- | --- |
| 生物群系/区域差异 | BiomeModifier或数据映射，规则表引用稳定生物群系/维度ID | BiomeModifier加载时修改feature/生成等，非项目区域难度自动实现；不改全世界随玩家等级缩放 |
| 结构/遗迹/地下城 | 数据包Structure/StructureSet/placement、Jigsaw和有限自定义结构类型 | 只核到声明与数据路径，不能据此决定模板/数量/距离；RPG事件/谜题/奖励仍需内容适配 |
| 战利品/探索证据 | 自己的loot_table、既有表GLM、受控实践/Advancement触发 | 表上下文与必要参数不同；材料/证据事实不自动授个人知识 |
| 维度/位面 | 稳定维度key、类型/世界gen数据和进入/退出接口候选 | 候选位面不等于最终新增维度名单；缺失/改名维度和玩家停留位置需迁移策略 |
| 第三方内容 | 标签/ID映射+专用公开完成/奖励接口适配 | 只做接入职责对比，不筛选Mod、Boss、结构或维度 |

证据：[TS-018 NeoForge Resources](https://docs.neoforged.net/docs/1.21.1/resources/)；[TS-022 NeoForge Tags](https://docs.neoforged.net/docs/1.21.1/resources/server/tags/)；[TS-023 NeoForge Data Maps](https://docs.neoforged.net/docs/1.21.1/resources/server/datamaps/)；[TS-024 NeoForge Advancements](https://docs.neoforged.net/docs/1.21.1/resources/server/advancements/)；[TS-026 NeoForge Loot Tables](https://docs.neoforged.net/docs/1.21.1/resources/server/loottables/)；[TS-027 NeoForge Global Loot Modifiers](https://docs.neoforged.net/docs/1.21.1/resources/server/loottables/glm/)；[TS-028 NeoForge Biome Modifiers](https://docs.neoforged.net/docs/1.21.1/worldgen/biomemodifier/)；[TS-147 NeoForge BiomeModifier](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/common/world/BiomeModifier.java)；[TS-230 Minecraft Structure](https://mappings.dev/1.21.1/net/minecraft/world/level/levelgen/structure/Structure.html)；[TS-231 Minecraft StructureSet](https://mappings.dev/1.21.1/net/minecraft/world/level/levelgen/structure/StructureSet.html)；[TS-232 Minecraft JigsawStructure](https://mappings.dev/1.21.1/net/minecraft/world/level/levelgen/structure/structures/JigsawStructure.html)。1.21.1数据目录使用loot_table等对应版本路径，不搬旧版复数目录。BiomeModifier重复添加feature或同阶段顺序不一致可能形成feature cycle而崩溃；不同系统“数据驱动”不等于同一重载生命周期。

## 新旧存档和生成成本

比较仅新生成区域生效、明示内容缺失/旧区域保留、经授权的离线迁移等策略；本轮不选择，不承诺旧区块自动回填或安全回滚。稳定ID和固定包覆盖次序可帮助复现，但不能消除生成冲突。检查结构/维度/biome引用、feature依赖、同名数据覆盖及所需注册项，保留缺失内容原记录，不能自动把缺失维度玩家迁入任意地点。预生成、生成距离、并行化或扫描参数均仅未来候选，不能本轮执行或擅定资源预算。[TS-018 NeoForge Resources](https://docs.neoforged.net/docs/1.21.1/resources/)；[TS-028 NeoForge Biome Modifiers](https://docs.neoforged.net/docs/1.21.1/worldgen/biomemodifier/)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-131 NeoForge ChunkEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/level/ChunkEvent.java)；[TS-143 NeoForge EntityJoinLevelEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/EntityJoinLevelEvent.java)；[TS-147 NeoForge BiomeModifier](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/common/world/BiomeModifier.java)；[TS-230 Minecraft Structure](https://mappings.dev/1.21.1/net/minecraft/world/level/levelgen/structure/Structure.html)；[TS-231 Minecraft StructureSet](https://mappings.dev/1.21.1/net/minecraft/world/level/levelgen/structure/StructureSet.html)。区块/实体加载通知可能早于FULL，不在其中立即扫描邻区；TR-027/PV-025加入生成/旧档样本，TR-016/023/024沿用查询/缓存成本与加载副作用。

## Boss身份与有效完成适配

| 候选身份/事实 | 用途 | 不能替代 |
| --- | --- | --- |
| Boss定义ID/实体类型或标签 | 识别是哪种挑战及可用适配器 | 同类型多个Boss不是同一场；标签只是分类 |
| 挑战实例ID+参与者上下文 | 把多阶段/多实体/重连/重复事件归为一次挑战候选 | 实体运行ID会变；UUID也只是实体身份，不自动代表完整战斗 |
| 死亡尝试事件 | 可获得DamageSource与候选终态线索 | LivingDeath可取消；最早回调不可直接永久发资格，多阶段假死/换体要适配 |
| 第三方公开结束接口/受控适配 | 从其状态机取最终成功/失败事实 | 不是每个第三方都有公开接口，不能假设全Boss统一死亡识别 |
| 移除/掉落/任务结束 | 清理/关联证据或独立任务路线 | EntityLeave可能卸载/换维度，掉落可以取消，均不天然等于获胜 |

证据：[TS-022 NeoForge Tags](https://docs.neoforged.net/docs/1.21.1/resources/server/tags/)；[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-137 NeoForge LivingDeathEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingDeathEvent.java)；[TS-138 NeoForge LivingDropsEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingDropsEvent.java)；[TS-143 NeoForge EntityJoinLevelEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/EntityJoinLevelEvent.java)；[TS-144 NeoForge EntityLeaveLevelEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/EntityLeaveLevelEvent.java)；[TS-229 Minecraft EntityType](https://mappings.dev/1.21.1/net/minecraft/world/entity/EntityType.html)。有效完成应以所选Boss路径的终局语义、服务器事实与批准有效贡献共同确认；取消/事件优先级/第三方旁路全部需未来样本。原版及第三方Boss不必强改机制，只研究相应挑战职责和完成入口；多解/前摇/弱点/反制窗口是内容验收，不由实体注册证明。

## 个人资格、物品和保底分层

| 对象 | 批准规则 | 候选技术关系/待定 |
| --- | --- | --- |
| 个人有效挑战资格 | 允许提前且永久；与持物不同 | 用个人稳定资格记录引用有效完成证据；交易物品不能代替资格 |
| 关键物品/任务凭证 | 对应阶段；成功突破才耗，丢物不丢资格 | 物品实例/掉落与个人资格/已突破记录分开；任务凭证形态待定 |
| Boss随机递增最终保底 | 连续符合有效奖励条件未获得时递增并最终保底 | 候选保底账与奖励权利记录；概率/次数/记录归属/重置不能自行定 |
| 普通战利品 | 多人分配尚未确定 | GLM/掉落实体不是自动个人保底或奖励邮箱，不擅自选分配方案 |
| 已完成突破/待领取池 | AD-05成功耗物且永久、AD-04新上限自动结算 | 复用P06-08/03，不在Boss监听再做一套突破结算，100最终池仍待定 |

证据：AD-05/04和[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-122 NeoForge PlayerDataStorage patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/level/storage/PlayerDataStorage.java.patch)；[TS-137 NeoForge LivingDeathEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingDeathEvent.java)；[TS-138 NeoForge LivingDropsEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingDropsEvent.java)；[TS-026 NeoForge Loot Tables](https://docs.neoforged.net/docs/1.21.1/resources/server/loottables/)；[TS-027 NeoForge Global Loot Modifiers](https://docs.neoforged.net/docs/1.21.1/resources/server/loottables/glm/)；[TS-146 NeoForge IGlobalLootModifier](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/common/loot/IGlobalLootModifier.java)。GLM先摇原表再按顺序处理，后续修饰器仍可改变输出；getRandomItemsRaw绕过GLM。直接整表覆盖或全局GLM无上下文授个人保底都不可靠，需比较表/上下文适配和独立个人奖励结算，不重复插入同一关键物。重复挑战合法与网络/事件重放是两回事；幂等键范围/领奖周期尚未确定。

## 等价任务与直接RPG奖励

比较自有任务完成事实/受控条件定义、原版Advancement辅助实践证据、未来公开任务API适配。所有结果由服务端确认个人任务实例、已批准条件与奖励权利，客户端只能请求查看/领取，不能发“任务已完成”直接涨经验。任务完成、凭证发放、个人资格、RPG奖励和待领取池各自有事实关联与重试恢复候选；不强制用同一种数据源或确定最终存储。原版Advancement rewards.experience是原版经验，不是项目RPG经验；任务直接RPG奖励不吃仪式倍率，超阶段部分进持久池，不设人工上限/死亡保留、不重复，突破后结算新上限不跳突破。不能因存在任务路线将主线剧情设为普通前置。等价难度/任务名单/凭证与奖励周期都等RQ-009确认。[TS-024 NeoForge Advancements](https://docs.neoforged.net/docs/1.21.1/resources/server/advancements/)；[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-113 NeoForge PayloadRegistrar](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/registration/PayloadRegistrar.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-122 NeoForge PlayerDataStorage patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/level/storage/PlayerDataStorage.java.patch)。TR-010沿用跨文件防重/恢复，TR-026只新增终态识别问题，PV-026联动旧PV-007/008而非声称解决事务。

## 公理、有限规则与普通路线审查

八条基础公理保留原文，不从工程接口补充未定世界法则解释。WORLD-011仅研究有限作用域/权限/恢复的候选上下文；原版GameRules是世界级规则声明，不能当局部重构执行器，也不允许借时间机制回滚背包或全世界。内容图需检查奖励/证据替代来源、Boss或等价任务均可完成、主线可选、无必需NPC/势力/多人/特殊力量/节点依赖；仅有存储或375需求依赖图无环不能证明具体世界内容可达。WORLD-016时长/数量候选不作为代码硬任务或性能指标；前两阶闭环及20突破III权限交接不要求III玩法。

## 逐功能技术追踪（派生视图）

| 功能ID | 记录位置/子范围ID | 本批候选与边界 | F/E | 来源 | 待确认 |
| --- | --- | --- | --- | --- | --- |
| WORLD-004 | 主矩阵 | 数据包worldgen/StructureSet/Jigsaw及BiomeModifier、战利品/证据适配入口比较；稳定资源键及缺失依赖诊断；探索证据替代路径/固定区域难度/结构及基本维度候选；数量时长不定案 | F4/E2 | TS-018；TS-022；TS-026；TS-027；TS-028；TS-147；TS-230；TS-231；TS-232 | RQ-009/010/012/014；结构/维度名单、数量/映射未定，40/60候选保留，不自动回填旧区块 |
| WORLD-007 | 主矩阵 | 数据包worldgen/StructureSet/Jigsaw及BiomeModifier、战利品/证据适配入口比较；稳定资源键及缺失依赖诊断；探索证据替代路径/固定区域难度/结构及基本维度候选；数量时长不定案 | F4/E2 | TS-018；TS-022；TS-026；TS-027；TS-028；TS-147；TS-230；TS-231；TS-232 | RQ-009/010/012/014；结构/维度名单、数量/映射未定，40/60候选保留，不自动回填旧区块 |
| WORLD-008 | 主矩阵 | 数据包worldgen/StructureSet/Jigsaw及BiomeModifier、战利品/证据适配入口比较；稳定资源键及缺失依赖诊断；探索证据替代路径/固定区域难度/结构及基本维度候选；数量时长不定案 | F4/E2 | TS-018；TS-022；TS-026；TS-027；TS-028；TS-147；TS-230；TS-231；TS-232 | RQ-009/010/012/014；结构/维度名单、数量/映射未定，40/60候选保留，不自动回填旧区块 |
| WORLD-015 | 主矩阵 | 数据包worldgen/StructureSet/Jigsaw及BiomeModifier、战利品/证据适配入口比较；稳定资源键及缺失依赖诊断；探索证据替代路径/固定区域难度/结构及基本维度候选；数量时长不定案 | F4/E2 | TS-018；TS-022；TS-026；TS-027；TS-028；TS-147；TS-230；TS-231；TS-232 | RQ-009/010/012/014；结构/维度名单、数量/映射未定，40/60候选保留，不自动回填旧区块 |
| WORLD-016 | 主矩阵 | 数据包worldgen/StructureSet/Jigsaw及BiomeModifier、战利品/证据适配入口比较；稳定资源键及缺失依赖诊断；探索证据替代路径/固定区域难度/结构及基本维度候选；数量时长不定案 | F4/E2 | TS-018；TS-022；TS-026；TS-027；TS-028；TS-147；TS-230；TS-231；TS-232 | RQ-009/010/012/014；结构/维度名单、数量/映射未定，40/60候选保留，不自动回填旧区块 |
| WORLD-009 | 主矩阵 | 内容前置图静态审查，区域权限/作用域/到期恢复与世界级规则分离候选；禁止全世界或背包时间回滚，不新增公理解释；主线非强制/八公理和有限重构规则的集成约束；非完整主线或终局实现 | F4/E2 | TS-006；TS-024；TS-119；TS-125；TS-234 | RQ-010/012；公理具体行为/可重构规则表未定，不能仅靠GameRules实现局部规则 |
| WORLD-010 | 主矩阵 | 内容前置图静态审查，区域权限/作用域/到期恢复与世界级规则分离候选；禁止全世界或背包时间回滚，不新增公理解释；主线非强制/八公理和有限重构规则的集成约束；非完整主线或终局实现 | F4/E2 | TS-006；TS-024；TS-119；TS-125；TS-234 | RQ-010/012；公理具体行为/可重构规则表未定，不能仅靠GameRules实现局部规则 |
| WORLD-011 | 主矩阵 | 内容前置图静态审查，区域权限/作用域/到期恢复与世界级规则分离候选；禁止全世界或背包时间回滚，不新增公理解释；主线非强制/八公理和有限重构规则的集成约束；非完整主线或终局实现 | F4/E2 | TS-006；TS-024；TS-119；TS-125；TS-234 | RQ-010/012；公理具体行为/可重构规则表未定，不能仅靠GameRules实现局部规则 |
| BOSS-007 | 主矩阵 | Boss定义ID+挑战实例ID+实体UUID/阶段关系候选；死亡/专用完成接口/任务证据适配比较，完成事实和随机掉落/持物分开；多来源Boss/多解机制/多阶段有效完成与个人资格、保底接口 | F4/E2 | TS-022；TS-101；TS-119；TS-137；TS-138；TS-143；TS-144；TS-229；TS-026；TS-146 | RQ-009/011；死亡可取消/换阶段/移除不等于胜利；具体Boss、贡献、保底概率/归属/重置未定 |
| BOSS-008 | 主矩阵 | Boss定义ID+挑战实例ID+实体UUID/阶段关系候选；死亡/专用完成接口/任务证据适配比较，完成事实和随机掉落/持物分开；多来源Boss/多解机制/多阶段有效完成与个人资格、保底接口 | F4/E2 | TS-022；TS-101；TS-119；TS-137；TS-138；TS-143；TS-144；TS-229；TS-026；TS-146 | RQ-009/011；死亡可取消/换阶段/移除不等于胜利；具体Boss、贡献、保底概率/归属/重置未定 |
| BOSS-009 | 主矩阵 | Boss定义ID+挑战实例ID+实体UUID/阶段关系候选；死亡/专用完成接口/任务证据适配比较，完成事实和随机掉落/持物分开；多来源Boss/多解机制/多阶段有效完成与个人资格、保底接口 | F4/E2 | TS-022；TS-101；TS-119；TS-137；TS-138；TS-143；TS-144；TS-229；TS-026；TS-146 | RQ-009/011；死亡可取消/换阶段/移除不等于胜利；具体Boss、贡献、保底概率/归属/重置未定 |
| BOSS-001 | SUB-BOSS-001-P06-10-01 | Boss定义ID+挑战实例ID+实体UUID/阶段关系候选；死亡/专用完成接口/任务证据适配比较，完成事实和随机掉落/持物分开；多来源Boss/多解机制/多阶段有效完成与个人资格、保底接口 | F4/E2 | TS-022；TS-101；TS-119；TS-137；TS-138；TS-143；TS-144；TS-229；TS-026；TS-146 | RQ-009/011；死亡可取消/换阶段/移除不等于胜利；具体Boss、贡献、保底概率/归属/重置未定 |
| BOSS-002 | SUB-BOSS-002-P06-10-01 | Boss定义ID+挑战实例ID+实体UUID/阶段关系候选；死亡/专用完成接口/任务证据适配比较，完成事实和随机掉落/持物分开；多来源Boss/多解机制/多阶段有效完成与个人资格、保底接口 | F4/E2 | TS-022；TS-101；TS-119；TS-137；TS-138；TS-143；TS-144；TS-229；TS-026；TS-146 | RQ-009/011；死亡可取消/换阶段/移除不等于胜利；具体Boss、贡献、保底概率/归属/重置未定 |
| BOSS-003 | SUB-BOSS-003-P06-10-01 | Boss定义ID+挑战实例ID+实体UUID/阶段关系候选；死亡/专用完成接口/任务证据适配比较，完成事实和随机掉落/持物分开；多来源Boss/多解机制/多阶段有效完成与个人资格、保底接口 | F4/E2 | TS-022；TS-101；TS-119；TS-137；TS-138；TS-143；TS-144；TS-229；TS-026；TS-146 | RQ-009/011；死亡可取消/换阶段/移除不等于胜利；具体Boss、贡献、保底概率/归属/重置未定 |
| BOSS-004 | SUB-BOSS-004-P06-10-01 | Boss定义ID+挑战实例ID+实体UUID/阶段关系候选；死亡/专用完成接口/任务证据适配比较，完成事实和随机掉落/持物分开；多来源Boss/多解机制/多阶段有效完成与个人资格、保底接口 | F4/E2 | TS-022；TS-101；TS-119；TS-137；TS-138；TS-143；TS-144；TS-229；TS-026；TS-146 | RQ-009/011；死亡可取消/换阶段/移除不等于胜利；具体Boss、贡献、保底概率/归属/重置未定 |
| BOSS-005 | SUB-BOSS-005-P06-10-01 | Boss定义ID+挑战实例ID+实体UUID/阶段关系候选；死亡/专用完成接口/任务证据适配比较，完成事实和随机掉落/持物分开；多来源Boss/多解机制/多阶段有效完成与个人资格、保底接口 | F4/E2 | TS-022；TS-101；TS-119；TS-137；TS-138；TS-143；TS-144；TS-229；TS-026；TS-146 | RQ-009/011；死亡可取消/换阶段/移除不等于胜利；具体Boss、贡献、保底概率/归属/重置未定 |
| BOSS-006 | SUB-BOSS-006-P06-10-01 | Boss定义ID+挑战实例ID+实体UUID/阶段关系候选；死亡/专用完成接口/任务证据适配比较，完成事实和随机掉落/持物分开；多来源Boss/多解机制/多阶段有效完成与个人资格、保底接口 | F4/E2 | TS-022；TS-101；TS-119；TS-137；TS-138；TS-143；TS-144；TS-229；TS-026；TS-146 | RQ-009/011；死亡可取消/换阶段/移除不等于胜利；具体Boss、贡献、保底概率/归属/重置未定 |
| BOSS-010 | SUB-BOSS-010-P06-10-01 | Boss定义ID+挑战实例ID+实体UUID/阶段关系候选；死亡/专用完成接口/任务证据适配比较，完成事实和随机掉落/持物分开；多来源Boss/多解机制/多阶段有效完成与个人资格、保底接口 | F4/E2 | TS-022；TS-101；TS-119；TS-137；TS-138；TS-143；TS-144；TS-229；TS-026；TS-146 | RQ-009/011；死亡可取消/换阶段/移除不等于胜利；具体Boss、贡献、保底概率/归属/重置未定 |
| PLAYER-002 | SUB-PLAYER-002-P06-10-01 | 服务端确认任务实例/奖励权利来源；候选幂等发奖/恢复记录衔接AD-04/05，图审查确保不依赖主线/NPC/势力/特殊力量/组队/节点；等价任务/直接RPG奖励与待领取池、防重及普通单人闭环约束 | F4/E2 | TS-006；TS-024；TS-101；TS-119；TS-122 | RQ-001/002/009/010；等价难度/任务内容/凭证与精度未定；任务RPG奖励不吃仪式倍率，100最终池未定 |
| LEVEL-006 | SUB-LEVEL-006-P06-10-01 | 服务端确认任务实例/奖励权利来源；候选幂等发奖/恢复记录衔接AD-04/05，图审查确保不依赖主线/NPC/势力/特殊力量/组队/节点；等价任务/直接RPG奖励与待领取池、防重及普通单人闭环约束 | F4/E2 | TS-006；TS-024；TS-101；TS-119；TS-122 | RQ-001/002/009/010；等价难度/任务内容/凭证与精度未定；任务RPG奖励不吃仪式倍率，100最终池未定 |
| RITUAL-010 | SUB-RITUAL-010-P06-10-01 | 服务端确认任务实例/奖励权利来源；候选幂等发奖/恢复记录衔接AD-04/05，图审查确保不依赖主线/NPC/势力/特殊力量/组队/节点；等价任务/直接RPG奖励与待领取池、防重及普通单人闭环约束 | F4/E2 | TS-006；TS-024；TS-101；TS-119；TS-122 | RQ-001/002/009/010；等价难度/任务内容/凭证与精度未定；任务RPG奖励不吃仪式倍率，100最终池未定 |
| RESEARCH-002 | SUB-RESEARCH-002-P06-10-01 | 服务端确认任务实例/奖励权利来源；候选幂等发奖/恢复记录衔接AD-04/05，图审查确保不依赖主线/NPC/势力/特殊力量/组队/节点；等价任务/直接RPG奖励与待领取池、防重及普通单人闭环约束 | F4/E2 | TS-006；TS-024；TS-101；TS-119；TS-122 | RQ-001/002/009/010；等价难度/任务内容/凭证与精度未定；任务RPG奖励不吃仪式倍率，100最终池未定 |
| MULTI-006 | SUB-MULTI-006-P06-10-01 | 服务端确认任务实例/奖励权利来源；候选幂等发奖/恢复记录衔接AD-04/05，图审查确保不依赖主线/NPC/势力/特殊力量/组队/节点；等价任务/直接RPG奖励与待领取池、防重及普通单人闭环约束 | F4/E2 | TS-006；TS-024；TS-101；TS-119；TS-122 | RQ-001/002/009/010；等价难度/任务内容/凭证与精度未定；任务RPG奖励不吃仪式倍率，100最终池未定 |
| MULTI-010 | SUB-MULTI-010-P06-10-01 | 服务端确认任务实例/奖励权利来源；候选幂等发奖/恢复记录衔接AD-04/05，图审查确保不依赖主线/NPC/势力/特殊力量/组队/节点；等价任务/直接RPG奖励与待领取池、防重及普通单人闭环约束 | F4/E2 | TS-006；TS-024；TS-101；TS-119；TS-122 | RQ-001/002/009/010；等价难度/任务内容/凭证与精度未定；任务RPG奖励不吃仪式倍率，100最终池未定 |
| CORE-001 | SUB-CORE-001-P06-10-01 | 服务端确认任务实例/奖励权利来源；候选幂等发奖/恢复记录衔接AD-04/05，图审查确保不依赖主线/NPC/势力/特殊力量/组队/节点；等价任务/直接RPG奖励与待领取池、防重及普通单人闭环约束 | F4/E2 | TS-006；TS-024；TS-101；TS-119；TS-122 | RQ-001/002/009/010；等价难度/任务内容/凭证与精度未定；任务RPG奖励不吃仪式倍率，100最终池未定 |
| CORE-003 | SUB-CORE-003-P06-10-01 | 服务端确认任务实例/奖励权利来源；候选幂等发奖/恢复记录衔接AD-04/05，图审查确保不依赖主线/NPC/势力/特殊力量/组队/节点；等价任务/直接RPG奖励与待领取池、防重及普通单人闭环约束 | F4/E2 | TS-006；TS-024；TS-101；TS-119；TS-122 | RQ-001/002/009/010；等价难度/任务内容/凭证与精度未定；任务RPG奖励不吃仪式倍率，100最终池未定 |
| CORE-004 | SUB-CORE-004-P06-10-01 | 服务端确认任务实例/奖励权利来源；候选幂等发奖/恢复记录衔接AD-04/05，图审查确保不依赖主线/NPC/势力/特殊力量/组队/节点；等价任务/直接RPG奖励与待领取池、防重及普通单人闭环约束 | F4/E2 | TS-006；TS-024；TS-101；TS-119；TS-122 | RQ-001/002/009/010；等价难度/任务内容/凭证与精度未定；任务RPG奖励不吃仪式倍率，100最终池未定 |
| CORE-005 | SUB-CORE-005-P06-10-01 | 服务端确认任务实例/奖励权利来源；候选幂等发奖/恢复记录衔接AD-04/05，图审查确保不依赖主线/NPC/势力/特殊力量/组队/节点；等价任务/直接RPG奖励与待领取池、防重及普通单人闭环约束 | F4/E2 | TS-006；TS-024；TS-101；TS-119；TS-122 | RQ-001/002/009/010；等价难度/任务内容/凭证与精度未定；任务RPG奖励不吃仪式倍率，100最终池未定 |
| CORE-006 | SUB-CORE-006-P06-10-01 | 服务端确认任务实例/奖励权利来源；候选幂等发奖/恢复记录衔接AD-04/05，图审查确保不依赖主线/NPC/势力/特殊力量/组队/节点；等价任务/直接RPG奖励与待领取池、防重及普通单人闭环约束 | F4/E2 | TS-006；TS-024；TS-101；TS-119；TS-122 | RQ-001/002/009/010；等价难度/任务内容/凭证与精度未定；任务RPG奖励不吃仪式倍率，100最终池未定 |



