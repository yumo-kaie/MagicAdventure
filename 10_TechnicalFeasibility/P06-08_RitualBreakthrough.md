# P06-08 仪式设施与阶段突破技术研究

P06技术研究资料V0.2｜2026-12-16 11:47:08 +08:00｜GDD V1.1/需求V1.4保持｜仅P06-05～08资料研究，未原型或游戏验证

本轮已执行资料/版本/API及部分源码基元研究，尚未执行任何原型或游戏验证。F1为明确公开路径，F2为组合/自主逻辑，F3为较高兼容/性能风险，F4为关键问题需原型，F5无可靠路径，FX为原需求延期；F不是实现顺序或完成程度。E1为同版官方文档，E2仅所列API/源码基元核验，映射仅方法声明，不表示已拿到Minecraft函数体。E3/E4均为0。具体NeoForge发行构建、Java类结构、存储格式、协议及架构都未批准。

每份数据单一权威、永久/共享/物品/缓存分层、客户端仅显示与意图、合法性与执行分离均为研究比较原则；不升级为最终架构。主需求仍以08_Requirements为准，未增改193功能、270TC、48NFR及任何设计规则。当前研究状态不能覆盖第一批原结论，参见主矩阵及补充表。

## 正式设计输入与前两阶边界

依据PlayerGrowth、SpellSystem、AD-04/05、Alpha范围及P06-03。经验转换、突破仪式、自由仪式构筑分开管理；RITUAL-011完整设计保留但不是Alpha普通必需。I/II各自的经验仪式和10/20突破需要指定法阵与主动执行；20突破只验证III权限/新上限交接和待领取自动结算，不开发III内容。普通合法突破满足条件必成功，条件不足不耗关键物品，不新增随机失败或世界魔力成本。

## 结构识别候选比较

| 候选 | 可表达 | 风险/需补逻辑 |
| --- | --- | --- |
| RI-A 固定有限相对坐标/旋转谓词 | 固定阵、方向/层、物理符文位置 | 需要自己实现边界/方向、合法方块标签和错误定位 |
| RI-B BlockPattern/Builder | 多层符号谓词与方向匹配 | 1.21.1仅声明；BlockInWorld有loadChunks标记，不保证扫描无强制加载 |
| RI-C 核心方块实体+设施部件 | 记录设施身份、预览/状态和有限缓存 | BlockEntity标脏/载入不等于玩家资源事务；部件变更/卸载要失效 |
| RI-D 数据定义+结构适配 | 定义条件/效果可改，识别器作为受控类型入口 | 重载后旧预览/缓存失效；不开放任意代码或自由仪式语言 |

证据：[TS-017 NeoForge Block Entities](https://docs.neoforged.net/docs/1.21.1/blockentities/)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-217 Minecraft BlockPattern](https://mappings.dev/1.21.1/net/minecraft/world/level/block/state/pattern/BlockPattern.html)；[TS-218 Minecraft BlockPatternBuilder](https://mappings.dev/1.21.1/net/minecraft/world/level/block/state/pattern/BlockPatternBuilder.html)；[TS-219 Minecraft BlockInWorld](https://mappings.dev/1.21.1/net/minecraft/world/level/block/state/pattern/BlockInWorld.html)；[TS-220 Minecraft LevelReader](https://mappings.dev/1.21.1/net/minecraft/world/level/LevelReader.html)。上述可组合，未选扫描机制、缓存分辨率或结构规模。实体符文是世界材料对象，永久符文知识是个人能力；不因材料消耗/阵被拆而删除永久知识。

## 跨区块与缓存生命周期

| 触发 | 候选处理 | 重要限制 |
| --- | --- | --- |
| 玩家查看/主动使用 | 检查边界区块已加载，在有限包围范围匹配并产生服务端预览 | 不为了检查主动强制加载区块；缺区块表示暂不可校验，如何继续/暂停需规格 |
| 放置/破坏/工具/流体变更 | 监听已知BlockEvent失效相关设施缓存 | 不是所有程序化/第三方修改均发该事件；不能只靠事件维持永久有效 |
| 使用前最终核验 | 按当前位置/方向/结构/定义版本/玩家/资源重核 | 预览只是快照，不能沿用旧“有效”直接扣款 |
| 区块Load/Unload | 延后到安全上下文重建或清理缓存与世界对象引用 | Load可能早于FULL，直接交互可能死锁；未验证无额外加载 |
| reload/重启/退出 | 使受影响预览/计划失效，按候选恢复状态重核 | 保存设施与玩家/背包跨文件不原子，恢复需要PV故障样本 |

证据：[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-129 NeoForge TagsUpdatedEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/TagsUpdatedEvent.java)；[TS-131 NeoForge ChunkEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/level/ChunkEvent.java)；[TS-132 NeoForge BlockEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/level/BlockEvent.java)；[TS-219 Minecraft BlockInWorld](https://mappings.dev/1.21.1/net/minecraft/world/level/block/state/pattern/BlockInWorld.html)；[TS-220 Minecraft LevelReader](https://mappings.dev/1.21.1/net/minecraft/world/level/LevelReader.html)。避免每个设施每tick扫描大范围世界，候选按交互/局部失效/有限复核；不预设具体扫描周期/TTL。TR-024新登记跨区块/缓存覆盖缺口，旧TR-009继续覆盖预览过期，TR-016覆盖规模性能。

## 仪式定义与执行边界

候选定义包括稳定ID/版本、仪式类型、玩家/等级/个人资格/资源/结构/环境条件及受控效果引用。数据包注册表或可重载自有定义比较，不能把全部注册项都当/reload热更新。候选执行过程：解析定义→只读条件检查/缺项提示→预览→玩家主动请求→服务端重核并处理重放→效果及成功结算→记录结果/恢复上下文→必要显示同步。材料、经验、永久资格和设施状态各有权威候选，预览不预先消耗关键物品；正常全部条件满足的合法普通突破不能再抽取成功率。条件不足与异常中断分开，后者如何安全恢复需比较，而非新加随机失败。[TS-006 NeoForge Codecs](https://docs.neoforged.net/docs/1.21.1/datastorage/codecs/)；[TS-017 NeoForge Block Entities](https://docs.neoforged.net/docs/1.21.1/blockentities/)；[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-113 NeoForge PayloadRegistrar](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/registration/PayloadRegistrar.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-126 NeoForge DataPackRegistryEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/registries/DataPackRegistryEvent.java)；[TS-215 Minecraft ResourceLocation](https://mappings.dev/1.21.1/net/minecraft/resources/ResourceLocation.html)

## 四种经验转换与P06-03接口

| 模式 | 界面输入/结算约束 | 尚未确定 |
| --- | --- | --- |
| 指定数量 | 输入原版经验点；按余额、指定数和当前阶段允许范围交集 | 整数/小数精度、取整及比例 |
| 全部经验 | 尝试可用原版经验，但只扣达到当前阶段上限所需部分 | 原版等级/float进度真余额重建及事件取消/改量 |
| 保留原版等级 | 保留指定原版等级所需部分后再按阶段截断 | 级内进度/边界和最低可转值的精确语义 |
| 目标RPG等级 | 目标不能超过当前阶段上限，按实际所需转换 | 曲线、比例、目标可达预览及事件实际量核验 |

AD-04已确认超额原版经验不转不扣，阶段封顶仍可保有原版经验；普通转换不能制造越阶RPG池，不消耗世界魔力。同一经验仪式在不同设施效率相同，各阶独立比例但不擅定方向。设施接口只提交已验证仪式/位置/定义版本和用户模式意图，不在设施另算一套RPG账；复用P06-03候选X1～X3及PV-003/004/005，不能把totalExperience的int累计当余额，XpChange取消/改量后不能按请求发RPG奖励。[TS-108 NeoForge PlayerXpEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/player/PlayerXpEvent.java)；[TS-109 NeoForge Player patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/entity/player/Player.java.patch)；[TS-201 Minecraft 1.21.1映射 Player](https://mappings.dev/1.21.1/net/minecraft/world/entity/player/Player.html)；[TS-202 Minecraft 1.21.1映射 ServerPlayer](https://mappings.dev/1.21.1/net/minecraft/server/level/ServerPlayer.html)。本轮未重新确定AD-04或补任何曲线函数体。

## AD-05四条件及成功后数据关系

| 对象/步骤 | 批准规则 | 候选接口/未定 |
| --- | --- | --- |
| 个人资格 | Boss或等价特殊任务，可提前；资格永久 | 保存挑战来源/个人有效事实，与可交易物品分离；有效贡献/等价任务内容未定 |
| 关键物品/任务凭证 | 持有不替代个人资格，丢失不删除资格 | 在服务端按对应阶段/物品语义核验，任务凭证形态未选 |
| 等级与主动意图 | 当前阶段封顶+主动指定仪式 | 根据当前权威阶段及资格复核，旧界面或重复消息不越阶 |
| 成功结算 | 仅成功突破耗关键物品；资格和突破记录永久 | 比较同权威提交/可恢复操作记录等，不宣称跨背包/玩家/世界事务已解决 |
| 自动结算待领取 | 新阶段上限内自动结算，余量保留，不跳任何突破 | 按原AD-04调用，任务奖励池不需要再次转换且无人工上限 |
| 保底数据 | 符合有效奖励未得时概率递增最终保底，任务路线不强套随机掉落 | 保底计数/资格/物品/已突破是不同事实；概率/次数/归属/重置仍待定 |
| 100级最终 | 独立最终试炼，不增加等级 | 最终池处理未知显式阻塞，禁止自动增加101级 |

证据：批准AD-04/05和[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-113 NeoForge PayloadRegistrar](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/registration/PayloadRegistrar.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-122 NeoForge PlayerDataStorage patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/level/storage/PlayerDataStorage.java.patch)。只有数据可保存不证明全部Boss奖励功能可行；P06-08只研究接口，不核定Boss、物品、任务或保底数字。PV-007/008继续覆盖耗物/突破/自动结算中断点，PV-022增加设施过期/跨区块条件，全部未执行。

## 未来扩展、故障与验收边界

自由仪式只保留受材料/知识/结构约束的定义/条件/效果扩展位置，不设计完整语言或允许客户端上传脚本，不作Alpha必需。中断需区分校验前、提交中、物品扣除后、突破写入后、自动结算中、客户端响应丢失等故障点，候选操作ID/前后态/恢复重核应验证不会双耗/双发/假成功；合法普通突破保证成功不等于可以忽略磁盘异常。单人路线不能依赖特殊力量、隐藏职业、节点、NPC、主线或组队；多人个人资格防重考虑接口，完整M7独立安排。引用既有TC/NFR，原全部记录均未执行，不宣称运行验收。

## 功能追踪

| 功能ID | 记录位置/子范围ID | 本批候选与范围 | F/E | 来源 | 待定参数 |
| --- | --- | --- | --- | --- | --- |
| RITUAL-001 | SUB-RITUAL-001-P06-08-01 | 固定结构或数据定义条件→服务端预览→主动请求时重核结构/版本/余额→复用P06-03结算；仅实际所需XP扣款；四种转换/预览/阶段截断与设施接口补充；不重新推导经验公式 | F4/E2 | TS-017；TS-108；TS-109；TS-113；TS-119；TS-125；TS-217；TS-218；TS-219 | AD-03/RQ-001/002/009；精度/倍率/法阵具体内容和跨文件恢复待定 |
| RITUAL-002 | SUB-RITUAL-002-P06-08-01 | 固定结构或数据定义条件→服务端预览→主动请求时重核结构/版本/余额→复用P06-03结算；仅实际所需XP扣款；四种转换/预览/阶段截断与设施接口补充；不重新推导经验公式 | F4/E2 | TS-017；TS-108；TS-109；TS-113；TS-119；TS-125；TS-217；TS-218；TS-219 | AD-03/RQ-001/002/009；精度/倍率/法阵具体内容和跨文件恢复待定 |
| RITUAL-003 | SUB-RITUAL-003-P06-08-01 | 固定结构或数据定义条件→服务端预览→主动请求时重核结构/版本/余额→复用P06-03结算；仅实际所需XP扣款；四种转换/预览/阶段截断与设施接口补充；不重新推导经验公式 | F4/E2 | TS-017；TS-108；TS-109；TS-113；TS-119；TS-125；TS-217；TS-218；TS-219 | AD-03/RQ-001/002/009；精度/倍率/法阵具体内容和跨文件恢复待定 |
| RITUAL-004 | SUB-RITUAL-004-P06-08-01 | 固定结构或数据定义条件→服务端预览→主动请求时重核结构/版本/余额→复用P06-03结算；仅实际所需XP扣款；四种转换/预览/阶段截断与设施接口补充；不重新推导经验公式 | F4/E2 | TS-017；TS-108；TS-109；TS-113；TS-119；TS-125；TS-217；TS-218；TS-219 | AD-03/RQ-001/002/009；精度/倍率/法阵具体内容和跨文件恢复待定 |
| RITUAL-005 | SUB-RITUAL-005-P06-08-01 | 固定结构或数据定义条件→服务端预览→主动请求时重核结构/版本/余额→复用P06-03结算；仅实际所需XP扣款；四种转换/预览/阶段截断与设施接口补充；不重新推导经验公式 | F4/E2 | TS-017；TS-108；TS-109；TS-113；TS-119；TS-125；TS-217；TS-218；TS-219 | AD-03/RQ-001/002/009；精度/倍率/法阵具体内容和跨文件恢复待定 |
| RITUAL-006 | SUB-RITUAL-006-P06-08-01 | 固定结构或数据定义条件→服务端预览→主动请求时重核结构/版本/余额→复用P06-03结算；仅实际所需XP扣款；四种转换/预览/阶段截断与设施接口补充；不重新推导经验公式 | F4/E2 | TS-017；TS-108；TS-109；TS-113；TS-119；TS-125；TS-217；TS-218；TS-219 | AD-03/RQ-001/002/009；精度/倍率/法阵具体内容和跨文件恢复待定 |
| RITUAL-007 | SUB-RITUAL-007-P06-08-01 | 固定结构或数据定义条件→服务端预览→主动请求时重核结构/版本/余额→复用P06-03结算；仅实际所需XP扣款；四种转换/预览/阶段截断与设施接口补充；不重新推导经验公式 | F4/E2 | TS-017；TS-108；TS-109；TS-113；TS-119；TS-125；TS-217；TS-218；TS-219 | AD-03/RQ-001/002/009；精度/倍率/法阵具体内容和跨文件恢复待定 |
| RITUAL-008 | SUB-RITUAL-008-P06-08-01 | 固定结构或数据定义条件→服务端预览→主动请求时重核结构/版本/余额→复用P06-03结算；仅实际所需XP扣款；四种转换/预览/阶段截断与设施接口补充；不重新推导经验公式 | F4/E2 | TS-017；TS-108；TS-109；TS-113；TS-119；TS-125；TS-217；TS-218；TS-219 | AD-03/RQ-001/002/009；精度/倍率/法阵具体内容和跨文件恢复待定 |
| RITUAL-009 | SUB-RITUAL-009-P06-08-01 | 固定结构或数据定义条件→服务端预览→主动请求时重核结构/版本/余额→复用P06-03结算；仅实际所需XP扣款；四种转换/预览/阶段截断与设施接口补充；不重新推导经验公式 | F4/E2 | TS-017；TS-108；TS-109；TS-113；TS-119；TS-125；TS-217；TS-218；TS-219 | AD-03/RQ-001/002/009；精度/倍率/法阵具体内容和跨文件恢复待定 |
| RITUAL-010 | SUB-RITUAL-010-P06-08-01 | 将个人资格、背包物品/任务凭证、阶段和主动请求分别复核；同权威提交或可恢复操作记录候选比较；AD-05四条件→成功耗物/永久突破→AD-04新上限待领取自动结算接口 | F4/E2 | TS-101；TS-113；TS-119；TS-122；TS-128；TS-217 | RQ-002/009/011；保底归属/有效条件/重置及具体凭证未定；100最终池独立待定 |
| BOSS-001 | SUB-BOSS-001-P06-08-01 | 将个人资格、背包物品/任务凭证、阶段和主动请求分别复核；同权威提交或可恢复操作记录候选比较；AD-05四条件→成功耗物/永久突破→AD-04新上限待领取自动结算接口 | F4/E2 | TS-101；TS-113；TS-119；TS-122；TS-128；TS-217 | RQ-002/009/011；保底归属/有效条件/重置及具体凭证未定；100最终池独立待定 |
| BOSS-002 | SUB-BOSS-002-P06-08-01 | 将个人资格、背包物品/任务凭证、阶段和主动请求分别复核；同权威提交或可恢复操作记录候选比较；AD-05四条件→成功耗物/永久突破→AD-04新上限待领取自动结算接口 | F4/E2 | TS-101；TS-113；TS-119；TS-122；TS-128；TS-217 | RQ-002/009/011；保底归属/有效条件/重置及具体凭证未定；100最终池独立待定 |
| BOSS-003 | SUB-BOSS-003-P06-08-01 | 将个人资格、背包物品/任务凭证、阶段和主动请求分别复核；同权威提交或可恢复操作记录候选比较；AD-05四条件→成功耗物/永久突破→AD-04新上限待领取自动结算接口 | F4/E2 | TS-101；TS-113；TS-119；TS-122；TS-128；TS-217 | RQ-002/009/011；保底归属/有效条件/重置及具体凭证未定；100最终池独立待定 |
| BOSS-004 | SUB-BOSS-004-P06-08-01 | 将个人资格、背包物品/任务凭证、阶段和主动请求分别复核；同权威提交或可恢复操作记录候选比较；AD-05四条件→成功耗物/永久突破→AD-04新上限待领取自动结算接口 | F4/E2 | TS-101；TS-113；TS-119；TS-122；TS-128；TS-217 | RQ-002/009/011；保底归属/有效条件/重置及具体凭证未定；100最终池独立待定 |
| BOSS-005 | SUB-BOSS-005-P06-08-01 | 将个人资格、背包物品/任务凭证、阶段和主动请求分别复核；同权威提交或可恢复操作记录候选比较；AD-05四条件→成功耗物/永久突破→AD-04新上限待领取自动结算接口 | F4/E2 | TS-101；TS-113；TS-119；TS-122；TS-128；TS-217 | RQ-002/009/011；保底归属/有效条件/重置及具体凭证未定；100最终池独立待定 |
| LEVEL-006 | SUB-LEVEL-006-P06-08-01 | 将个人资格、背包物品/任务凭证、阶段和主动请求分别复核；同权威提交或可恢复操作记录候选比较；AD-05四条件→成功耗物/永久突破→AD-04新上限待领取自动结算接口 | F4/E2 | TS-101；TS-113；TS-119；TS-122；TS-128；TS-217 | RQ-002/009/011；保底归属/有效条件/重置及具体凭证未定；100最终池独立待定 |
| RITUAL-011 | 主矩阵 | 数据定义条件和效果的扩展入口候选，禁止任意脚本上传；完整构筑语义/预算未来单独研究；仅材料/知识/结构扩展位置；不展开自由仪式语言，不作Alpha普通必需 | F4/E2 | TS-006；TS-125；TS-215 | RQ-006；自由仪式具体规则未定，完整范围保留而非删需求 |
| RITUAL-012 | SUB-RITUAL-012-P06-08-01 | 有限相对坐标/旋转谓词表、BlockPattern或方块实体协调比较；物理符文消耗/回收不推导知识删除；实体符文/方向/结构识别和永久知识的引用接口 | F4/E2 | TS-017；TS-217；TS-218；TS-219；TS-131；TS-132 | AD-06/RQ-006/009；符文物理数据与法阵形式未定，不能擅定材料数量 |
| BOSS-006 | SUB-BOSS-006-P06-08-01 | 突破状态与等级封顶分开，待领取池未知处理显式规格阻塞；不得复用普通阶段逻辑增加101级；只衔接100级独立试炼接口/不增等级边界，不分析具体终局战斗 | F4/E2 | TS-006；TS-101；TS-122 | 100级最终池及独立试炼内容待定；非Alpha必需 |
| PLAYER-002 | SUB-PLAYER-002-P06-08-01 | 个人操作关联ID和前后态恢复候选，普通突破条件不引用诅咒/契约/隐藏职业/多人/节点/主线；权威保存/重复领取及普通路线独立约束补充 | F4/E2 | TS-101；TS-113；TS-119；TS-122 | 恢复方案未选；无运行证据，不新增普通路线强制条件 |
| MULTI-010 | SUB-MULTI-010-P06-08-01 | 个人操作关联ID和前后态恢复候选，普通突破条件不引用诅咒/契约/隐藏职业/多人/节点/主线；权威保存/重复领取及普通路线独立约束补充 | F4/E2 | TS-101；TS-113；TS-119；TS-122 | 恢复方案未选；无运行证据，不新增普通路线强制条件 |
| CORE-003 | SUB-CORE-003-P06-08-01 | 个人操作关联ID和前后态恢复候选，普通突破条件不引用诅咒/契约/隐藏职业/多人/节点/主线；权威保存/重复领取及普通路线独立约束补充 | F4/E2 | TS-101；TS-113；TS-119；TS-122 | 恢复方案未选；无运行证据，不新增普通路线强制条件 |



## 剩余问题

RQ-001/002/006/009/011/019及AD-03/06/07/10/11当期精度、内容、交互和工程阈值仍待确认。数据类型/跨文件恢复/结构加载副作用要后续原型；本轮不进入P06-09、开发工程或Mixin。

