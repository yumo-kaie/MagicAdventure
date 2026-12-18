# P06-06 法术构筑、执行与扩展技术研究

P06技术研究资料V0.2｜2026-12-16 11:47:08 +08:00｜GDD V1.1/需求V1.4保持｜仅P06-05～08资料研究，未原型或游戏验证

本轮已执行资料/版本/API及部分源码基元研究，尚未执行任何原型或游戏验证。F1为明确公开路径，F2为组合/自主逻辑，F3为较高兼容/性能风险，F4为关键问题需原型，F5无可靠路径，FX为原需求延期；F不是实现顺序或完成程度。E1为同版官方文档，E2仅所列API/源码基元核验，映射仅方法声明，不表示已拿到Minecraft函数体。E3/E4均为0。具体NeoForge发行构建、Java类结构、存储格式、协议及架构都未批准。

每份数据单一权威、永久/共享/物品/缓存分层、客户端仅显示与意图、合法性与执行分离均为研究比较原则；不升级为最终架构。主需求仍以08_Requirements为准，未增改193功能、270TC、48NFR及任何设计规则。当前研究状态不能覆盖第一批原结论，参见主矩阵及补充表。

## 设计范围与Alpha内容

依据SpellSystem、ElementSystem、ClassSystem、PlayerGrowth及十阶规划。I预设模板，II预设改造/简单自由创造/基础串联与修饰；III双元素、简单并联/条件，后期分层、有限循环、转换和法则修饰仍保留。不得为了技术候选把长期结构删减，也不得提前把全部结构/媒介当Alpha交付。普通合法法术满足条件无随机失败，有限徒手、多媒介、完整结构计费不变。八类完整施法名单仍缺，不自行补齐。

## 概念数据与权威来源

| 概念 | 候选数据 | 权威/不等价关系 |
| --- | --- | --- |
| 模板定义 | 稳定ID、模块/符文引用、结构、参数类型、媒介条件、版本 | 共享定义候选；配置热重载与注册项加载分开 |
| 改造/自创记录 | 模板来源/自定义结构、合法性结果、结构版本、名称外观 | 个人保存候选；客户端提交结构不自动成为合法计划 |
| 已学习/熟练/知识 | 玩家能力来源、已学法术/符文及个人验证 | 个人永久记录；不能因获得法杖副本自动获永久能力 |
| 物品媒介 | Data Components存物品携带模板ID/可复制配置和版本 | 物品所有权/消耗与玩家资格分离；第三方物品能力只作互操作候选 |
| 施法运行实例 | 施法上下文、所有者、目标/阶段、成本状态、结束原因 | 短期执行状态与永久定义分开；跨tick恢复是否保存未选 |
| 客户端视图 | 选择项、可用性摘要、冷却/MP显示、认可的颜色/粒子参数 | 不接收客户端权威伤害/成本/资格，不以粒子实体作逻辑结果 |

证据：[TS-006 NeoForge Codecs](https://docs.neoforged.net/docs/1.21.1/datastorage/codecs/)；[TS-009 NeoForge Data Components](https://docs.neoforged.net/docs/1.21.1/items/datacomponents/)；[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-215 Minecraft ResourceLocation](https://mappings.dev/1.21.1/net/minecraft/resources/ResourceLocation.html)；[TS-227 Minecraft ItemStack](https://mappings.dev/1.21.1/net/minecraft/world/item/ItemStack.html)。上述为候选字段职责，非Java类/最终schema。序列化可实现不等于知识授权、构筑安全或存档迁移已解决。

## 结构表示比较

| 候选 | 适合 | 不适合/新增责任 |
| --- | --- | --- |
| SP-A 树/嵌套结构 | 基础串联、分层、显式有限重复块，Alpha较易审阅 | 共享子结构和并联汇合可能重复展开；需定义求值及成本语义 |
| SP-B 带类型图/DAG+显式循环节点 | 并联/条件/转换、端口类型和共享引用 | 裸DAG不表达真实循环；显式有限循环节点可承载次数，不能允许任意回边 |
| SP-C 指令序列/中间表示 | 将已验证结构转成可估算执行计划，减少重复遍历 | 编译器/验证器/版本/源映射与计划缓存需维护；并联语义不等于CPU多线程 |
| SP-D 解释定义并配事件节点 | 快速对照原始结构、触发/状态联动 | 每次遍历/递归成本及副作用控制需预算；不能让事件嵌套无限触发 |

原版并无已核验的项目法术图执行器；只核到Codec/重载、tick与实体基元，[TS-006 NeoForge Codecs](https://docs.neoforged.net/docs/1.21.1/datastorage/codecs/)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-130 NeoForge ServerTickEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/tick/ServerTickEvent.java)；[TS-221 Minecraft ServerLevel](https://mappings.dev/1.21.1/net/minecraft/server/level/ServerLevel.html)。这些模型可组合，尚未作最终选择。串联先后、并联消耗/汇合、条件求值、层作用域、有限循环次数、转换输入输出和双元素顺序都需AD-06给当期语义；不能靠某种表示的限制替代设计。

## 构筑校验和施法校验分离

| 时点 | 需比较的校验 | 失败/异常边界 |
| --- | --- | --- |
| 解码入口 | ID/版本/字段/有限集合/数值有限性/类型 | 超长/损坏/伪造输入拒绝并说明；不覆盖已保存合法原记录 |
| 构筑提交/定义加载 | 节点和端口类型、引用、知识/媒介/元素条件、起点/可达、无效孤立节点 | 未批准模块/候选配方不能静默激活；缺内容列阻塞 |
| 图与复杂度 | 回边/强连通检测、显式有限循环、嵌套展开成本、递归深度和资源产生闭环 | 只有有限循环还不保证负载可控；循环次数/节点/触发/实体/包量均需候选预算 |
| 施法前服务端 | 当前个人资格、核心/技能配置、手持/距离/目标/维度、MP、冷却、定义版本 | 旧客户端成本及旧缓存不可信；合法普通法术不抽签失败 |
| 持续执行 | 目标/所有者有效性、每段资源、触发去重、实体生命周期与当tick预算 | 中断/断线/卸载/重载导致的终止与结算需明确，不随机删除研究/学习 |
| 效果完成/恢复 | 只一次结算、结束标记、剩余引用清理、异常可诊断 | 逻辑线程不保证磁盘原子性，不能无证据宣称恰好一次 |

证据：[TS-006 NeoForge Codecs](https://docs.neoforged.net/docs/1.21.1/datastorage/codecs/)；[TS-012 NeoForge Stream Codecs](https://docs.neoforged.net/docs/1.21.1/networking/streamcodecs/)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-130 NeoForge ServerTickEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/tick/ServerTickEvent.java)；[TS-221 Minecraft ServerLevel](https://mappings.dev/1.21.1/net/minecraft/server/level/ServerLevel.html)。TR-020用于图/预算，TR-006复用非法客户端，TR-010复用MP防重与恢复。保护机制是合法性与资源保护，不新增普通法术随机失控；没有确定最终复杂度/实体数量/频率上限。

## 执行路径比较及API边界

| 候选 | 适用 | API/限制 |
| --- | --- | --- |
| EX-A 同tick解释 | 已验证的短时基础效果，便于核对定义 | Codec只读数据，不能阻塞事件线程；复杂图需工作量边界 |
| EX-B 预生成计划/节点执行 | 反复施放的合法结构、预估成本及定点断续执行 | 计划缓存须绑定定义/个人配置版本，不能把旧预算当当前资源 |
| EX-C 事件驱动 | 命中/状态/手动触发的联动和反应 | ProjectileImpactEvent原版覆盖，自定义须主动接入；取消撞击继续飞行 |
| EX-D 跨tick持续上下文 | 持续效果/多段结构/有限循环 | ServerTickEvent Pre/Post提供调度时点，hasTime非预算保证；不是异步改世界 |
| EX-E 投射物/范围效果/自定义持续实体 | 有位置/归属/寿命的效果表现 | Projectile/AreaEffectCloud声明可用，不等于任意图支持；需选生命周期、命中去重、退出清理 |

证据：[TS-130 NeoForge ServerTickEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/tick/ServerTickEvent.java)；[TS-133 NeoForge ProjectileImpactEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/ProjectileImpactEvent.java)；[TS-221 Minecraft ServerLevel](https://mappings.dev/1.21.1/net/minecraft/server/level/ServerLevel.html)；[TS-223 Minecraft Projectile](https://mappings.dev/1.21.1/net/minecraft/world/entity/projectile/Projectile.html)；[TS-224 Minecraft AreaEffectCloud](https://mappings.dev/1.21.1/net/minecraft/world/entity/AreaEffectCloud.html)；[TS-225 Minecraft MobEffectInstance](https://mappings.dev/1.21.1/net/minecraft/world/effect/MobEffectInstance.html)。ProjectileImpactEvent取消后不会自动销毁，需防孤儿实体。复杂并联不意味着并行线程；世界和资源效果在所选安全服务端上下文执行。DamageType与Pre/Post复用第一批，避免所有伤害默认接管或再hurt导致抗性/暴击重复。

## MP、冷却、取消及恢复的候选契约

候选执行顺序为意图校验→基于当前定义/知识/媒介产生合法计划→核资源→开始/推进→结算→清理。起手扣款、资源预留、按段扣款各有取消和重连歧义，暂不选择；需AD-06/07先确认当期取消/退款及冷却语义，再比较幂等操作记录/统一权威更新。ItemCooldowns.addCooldown(Item,int)是按物品类型的接口声明，不能直接当按法术ID的独立冷却；按法术、技能或媒介的边界需要后续设计。持续实例需要所有者身份、目标、阶段/结束原因、定义版本等追溯候选，断线、死亡、跨维度、区块卸载、reload及服务端重启分别规划清理/恢复，不擅自选恢复继续或取消。[TS-113 NeoForge PayloadRegistrar](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/registration/PayloadRegistrar.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-122 NeoForge PlayerDataStorage patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/level/storage/PlayerDataStorage.java.patch)；[TS-130 NeoForge ServerTickEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/tick/ServerTickEvent.java)；[TS-228 Minecraft ItemCooldowns](https://mappings.dev/1.21.1/net/minecraft/world/item/ItemCooldowns.html)。PV-018未执行，TR-021专指运行实例生命周期，不重复TR-010资源提交风险。

## 媒介、操作及视觉

Item.use/useOn/onUseTick/releaseUsing与物品Data Components可作媒介候选。法杖/其他媒介只携带配置，不替代个人已学和授权；第三方物品可比较Capability/适配入口，但本轮不选Mod或固定接口。有限徒手的内容边界、八类枚举、快捷栏/书/轮盘关系仍RQ-006/021。按键是客户端选择意图，服务端核验当前手持、资格、MP和冷却；不由客户端发“造成多少伤害”。外观名称要转义/长度保护，颜色/粒子只允许认可范围，重要战斗预警不能隐藏；客户端ParticleProvider只表现，ServerLevel.sendParticles仅声明。粒子数量和网络/帧耗阈值待测，不能把32GB设为最低配置。[TS-009 NeoForge Data Components](https://docs.neoforged.net/docs/1.21.1/items/datacomponents/)；[TS-014 NeoForge Screens](https://docs.neoforged.net/docs/1.21.1/gui/screens/)；[TS-015 NeoForge Key Mappings](https://docs.neoforged.net/docs/1.21.1/misc/keymappings/)；[TS-021 NeoForge Capabilities resolved](https://docs.neoforged.net/docs/1.21.1/inventories/capabilities/)；[TS-025 NeoForge Particles](https://docs.neoforged.net/docs/1.21.1/resources/client/particles/)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-221 Minecraft ServerLevel](https://mappings.dev/1.21.1/net/minecraft/server/level/ServerLevel.html)；[TS-226 Minecraft Item](https://mappings.dev/1.21.1/net/minecraft/world/item/Item.html)；[TS-227 Minecraft ItemStack](https://mappings.dev/1.21.1/net/minecraft/world/item/ItemStack.html)；[TS-228 Minecraft ItemCooldowns](https://mappings.dev/1.21.1/net/minecraft/world/item/ItemCooldowns.html)

## 功能追踪

| 功能ID | 记录位置/子范围ID | 本批候选与范围 | F/E | 来源 | 待定参数 |
| --- | --- | --- | --- | --- | --- |
| SPELL-001 | SUB-SPELL-001-P06-06-01 | 树、带类型有向图、指令序列/执行计划比较；模块ID/参数/边/媒介/版本/知识引用声明；模板/改造/创造定义与基础和高级结构分层；I模板、II改造/简单串联创造 | F4/E2 | TS-006；TS-125；TS-126；TS-215；TS-130 | AD-06/RQ-006；基础模块/结构语义、复杂度及成本未定，不用候选结构缩减设计 |
| SPELL-002 | 主矩阵 | 树、带类型有向图、指令序列/执行计划比较；模块ID/参数/边/媒介/版本/知识引用声明；模板/改造/创造定义与基础和高级结构分层；I模板、II改造/简单串联创造 | F4/E2 | TS-006；TS-125；TS-126；TS-215；TS-130 | AD-06/RQ-006；基础模块/结构语义、复杂度及成本未定，不用候选结构缩减设计 |
| SPELL-003 | 主矩阵 | 树、带类型有向图、指令序列/执行计划比较；模块ID/参数/边/媒介/版本/知识引用声明；模板/改造/创造定义与基础和高级结构分层；I模板、II改造/简单串联创造 | F4/E2 | TS-006；TS-125；TS-126；TS-215；TS-130 | AD-06/RQ-006；基础模块/结构语义、复杂度及成本未定，不用候选结构缩减设计 |
| SPELL-004 | 主矩阵 | 树、带类型有向图、指令序列/执行计划比较；模块ID/参数/边/媒介/版本/知识引用声明；模板/改造/创造定义与基础和高级结构分层；I模板、II改造/简单串联创造 | F4/E2 | TS-006；TS-125；TS-126；TS-215；TS-130 | AD-06/RQ-006；基础模块/结构语义、复杂度及成本未定，不用候选结构缩减设计 |
| SPELL-016 | 主矩阵 | 树、带类型有向图、指令序列/执行计划比较；模块ID/参数/边/媒介/版本/知识引用声明；模板/改造/创造定义与基础和高级结构分层；I模板、II改造/简单串联创造 | F4/E2 | TS-006；TS-125；TS-126；TS-215；TS-130 | AD-06/RQ-006；基础模块/结构语义、复杂度及成本未定，不用候选结构缩减设计 |
| SPELL-005 | 主矩阵 | 图强连通/可达及有限循环显式边界、展开成本/深度/实体/触发/网络预算候选；拒绝非法输入并保留已学法术；构筑期类型/结构校验与运行期权威资源/预算分开；无随机失败 | F4/E2 | TS-006；TS-012；TS-119；TS-130；TS-221 | RQ-006；具体复杂度数值和资源异常补偿未定；技术拒绝不等于随机失控 |
| SPELL-006 | 主矩阵 | 图强连通/可达及有限循环显式边界、展开成本/深度/实体/触发/网络预算候选；拒绝非法输入并保留已学法术；构筑期类型/结构校验与运行期权威资源/预算分开；无随机失败 | F4/E2 | TS-006；TS-012；TS-119；TS-130；TS-221 | RQ-006；具体复杂度数值和资源异常补偿未定；技术拒绝不等于随机失控 |
| SPELL-017 | 主矩阵 | 图强连通/可达及有限循环显式边界、展开成本/深度/实体/触发/网络预算候选；拒绝非法输入并保留已学法术；构筑期类型/结构校验与运行期权威资源/预算分开；无随机失败 | F4/E2 | TS-006；TS-012；TS-119；TS-130；TS-221 | RQ-006；具体复杂度数值和资源异常补偿未定；技术拒绝不等于随机失控 |
| SPELL-007 | 主矩阵 | Data Components保存物品法术配置，个人永久学习独立；按键发选择意图，服务端复核手持/知识/资源/状态；媒介及有限徒手；快捷栏/轮盘/书入口候选；八类完整名单仍缺 | F4/E2 | TS-009；TS-011；TS-014；TS-015；TS-021；TS-119；TS-226；TS-227；TS-228 | RQ-006/021，AD-02/07；不补八类、不选键位或最终界面，物品冷却不当法术冷却 |
| SPELL-008 | 主矩阵 | Data Components保存物品法术配置，个人永久学习独立；按键发选择意图，服务端复核手持/知识/资源/状态；媒介及有限徒手；快捷栏/轮盘/书入口候选；八类完整名单仍缺 | F4/E2 | TS-009；TS-011；TS-014；TS-015；TS-021；TS-119；TS-226；TS-227；TS-228 | RQ-006/021，AD-02/07；不补八类、不选键位或最终界面，物品冷却不当法术冷却 |
| SPELL-010 | 主矩阵 | Data Components保存物品法术配置，个人永久学习独立；按键发选择意图，服务端复核手持/知识/资源/状态；媒介及有限徒手；快捷栏/轮盘/书入口候选；八类完整名单仍缺 | F4/E2 | TS-009；TS-011；TS-014；TS-015；TS-021；TS-119；TS-226；TS-227；TS-228 | RQ-006/021，AD-02/07；不补八类、不选键位或最终界面，物品冷却不当法术冷却 |
| SPELL-009 | 主矩阵 | 法术实例/模板ID+定义版本+玩家掌握记录候选；名称独立显示字段并校验编码/长度与转义；个人法术成长及自定义名称数据接口，不选熟练公式 | F2/E2 | TS-006；TS-101；TS-119；TS-215 | AD-06；熟练来源/成长及显示长度策略未定，未新增具体玩法 |
| SPELL-011 | 主矩阵 | 法术实例/模板ID+定义版本+玩家掌握记录候选；名称独立显示字段并校验编码/长度与转义；个人法术成长及自定义名称数据接口，不选熟练公式 | F2/E2 | TS-006；TS-101；TS-119；TS-215 | AD-06；熟练来源/成长及显示长度策略未定，未新增具体玩法 |
| SPELL-012 | 主矩阵 | 服务端认可效果摘要→客户端ParticleProvider；用户外观参数白名单/有界编码候选，预警可读性另验；有限颜色/粒子表现且不掩盖预警；客户端视觉不决定伤害 | F3/E2 | TS-025；TS-012；TS-119；TS-221 | RQ-006/AD-11；可用外观集/预警边界、包量和帧耗阈值未定 |
| SPELL-013 | 主矩阵 | 服务端认可效果摘要→客户端ParticleProvider；用户外观参数白名单/有界编码候选，预警可读性另验；有限颜色/粒子表现且不掩盖预警；客户端视觉不决定伤害 | F3/E2 | TS-025；TS-012；TS-119；TS-221 | RQ-006/AD-11；可用外观集/预警边界、包量和帧耗阈值未定 |
| SPELL-014 | 主矩阵 | 同步解释、节点计划、事件触发及跨tick任务比较；归属/取消/目标集合和重复命中需清晰生命周期；手动连招/状态联动和持续施法上下文；不自动发明连招内容 | F4/E2 | TS-130；TS-133；TS-221；TS-223；TS-224；TS-225 | AD-06/07；联动时序/冷却及取消退款、持续实例恢复语义未定 |
| SPELL-015 | 主矩阵 | 同步解释、节点计划、事件触发及跨tick任务比较；归属/取消/目标集合和重复命中需清晰生命周期；手动连招/状态联动和持续施法上下文；不自动发明连招内容 | F4/E2 | TS-130；TS-133；TS-221；TS-223；TS-224；TS-225 | AD-06/07；联动时序/冷却及取消退款、持续实例恢复语义未定 |
| SPELL-018 | 主矩阵 | 与十二常见元素分开建概念引用，能力条件引用个人永久成果/共享承载预算候选，不实现时间回滚；仅高阶法则修饰器扩展数据/校验接口；非Alpha高级内容交付 | F4/E2 | TS-006；TS-125；TS-215 | 高阶具体修饰和承载数值待后期设计，未分析四法则完整玩法可行性 |
| MAGIC-002 | SUB-MAGIC-002-P06-06-01 | 服务端解析当前权威配置快照，已学与可激活分开，复用伤害流水和MP结算，不把研究引用变新锁；施法成本/附着/反应/当前核心/技能激活及通用资格接口 | F4/E2 | TS-101；TS-105；TS-106；TS-119；TS-130 | AD-02/03/06/07，RQ-019/020；预算/节点/脱战和隐藏槽关系未定 |
| ELEMENT-006 | SUB-ELEMENT-006-P06-06-01 | 服务端解析当前权威配置快照，已学与可激活分开，复用伤害流水和MP结算，不把研究引用变新锁；施法成本/附着/反应/当前核心/技能激活及通用资格接口 | F4/E2 | TS-101；TS-105；TS-106；TS-119；TS-130 | AD-02/03/06/07，RQ-019/020；预算/节点/脱战和隐藏槽关系未定 |
| ELEMENT-008 | SUB-ELEMENT-008-P06-06-01 | 服务端解析当前权威配置快照，已学与可激活分开，复用伤害流水和MP结算，不把研究引用变新锁；施法成本/附着/反应/当前核心/技能激活及通用资格接口 | F4/E2 | TS-101；TS-105；TS-106；TS-119；TS-130 | AD-02/03/06/07，RQ-019/020；预算/节点/脱战和隐藏槽关系未定 |
| CLASS-002 | 主矩阵 | 服务端解析当前权威配置快照，已学与可激活分开，复用伤害流水和MP结算，不把研究引用变新锁；施法成本/附着/反应/当前核心/技能激活及通用资格接口 | F4/E2 | TS-101；TS-105；TS-106；TS-119；TS-130 | AD-02/03/06/07，RQ-019/020；预算/节点/脱战和隐藏槽关系未定 |
| SKILL-002 | 主矩阵 | 服务端解析当前权威配置快照，已学与可激活分开，复用伤害流水和MP结算，不把研究引用变新锁；施法成本/附着/反应/当前核心/技能激活及通用资格接口 | F4/E2 | TS-101；TS-105；TS-106；TS-119；TS-130 | AD-02/03/06/07，RQ-019/020；预算/节点/脱战和隐藏槽关系未定 |
| SKILL-003 | SUB-SKILL-003-P06-06-01 | 服务端解析当前权威配置快照，已学与可激活分开，复用伤害流水和MP结算，不把研究引用变新锁；施法成本/附着/反应/当前核心/技能激活及通用资格接口 | F4/E2 | TS-101；TS-105；TS-106；TS-119；TS-130 | AD-02/03/06/07，RQ-019/020；预算/节点/脱战和隐藏槽关系未定 |
| SKILL-004 | 主矩阵 | 服务端解析当前权威配置快照，已学与可激活分开，复用伤害流水和MP结算，不把研究引用变新锁；施法成本/附着/反应/当前核心/技能激活及通用资格接口 | F4/E2 | TS-101；TS-105；TS-106；TS-119；TS-130 | AD-02/03/06/07，RQ-019/020；预算/节点/脱战和隐藏槽关系未定 |
| CORE-007 | SUB-CORE-007-P06-06-01 | 公共代码仅服务端权威逻辑，客户端UI/VFX独立；复用玩家存储/同步比较，未验证独立服；运行端隔离、个人法术保存/显示和输入权限接口 | F2/E2 | TS-004；TS-101；TS-119；TS-120；TS-025 | 具体NeoForge21.1.x构建和协议未选；不以多人完整验收反向阻塞单人内部版 |
| PLAYER-002 | SUB-PLAYER-002-P06-06-01 | 公共代码仅服务端权威逻辑，客户端UI/VFX独立；复用玩家存储/同步比较，未验证独立服；运行端隔离、个人法术保存/显示和输入权限接口 | F2/E2 | TS-004；TS-101；TS-119；TS-120；TS-025 | 具体NeoForge21.1.x构建和协议未选；不以多人完整验收反向阻塞单人内部版 |
| MULTI-002 | SUB-MULTI-002-P06-06-01 | 公共代码仅服务端权威逻辑，客户端UI/VFX独立；复用玩家存储/同步比较，未验证独立服；运行端隔离、个人法术保存/显示和输入权限接口 | F2/E2 | TS-004；TS-101；TS-119；TS-120；TS-025 | 具体NeoForge21.1.x构建和协议未选；不以多人完整验收反向阻塞单人内部版 |



## 待验证与跨批衔接

复用P06-02个人数据及授权、P06-04属性伤害、P06-05完整结构成本/MP/反应。图校验和定义更新加入TR-020/023，持续实例加入TR-021；PV-017/018和旧PV-009/011仅未来计划。Alpha只取前两阶实际结构，不预支全部高级法则或强制特殊力量。TC、NFR、独立服、兼容和性能都未执行。

