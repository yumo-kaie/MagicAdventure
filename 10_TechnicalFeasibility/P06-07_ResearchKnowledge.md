# P06-07 魔法研究与永久知识技术研究

P06技术研究资料V0.2｜2026-12-16 11:47:08 +08:00｜GDD V1.1/需求V1.4保持｜仅P06-05～08资料研究，未原型或游戏验证

本轮已执行资料/版本/API及部分源码基元研究，尚未执行任何原型或游戏验证。F1为明确公开路径，F2为组合/自主逻辑，F3为较高兼容/性能风险，F4为关键问题需原型，F5无可靠路径，FX为原需求延期；F不是实现顺序或完成程度。E1为同版官方文档，E2仅所列API/源码基元核验，映射仅方法声明，不表示已拿到Minecraft函数体。E3/E4均为0。具体NeoForge发行构建、Java类结构、存储格式、协议及架构都未批准。

每份数据单一权威、永久/共享/物品/缓存分层、客户端仅显示与意图、合法性与执行分离均为研究比较原则；不升级为最终架构。主需求仍以08_Requirements为准，未增改193功能、270TC、48NFR及任何设计规则。当前研究状态不能覆盖第一批原结论，参见主矩阵及补充表。

## 已定边界与数据候选

依据MagicResearch、SpellSystem、ClassSystem、ElementSystem及Multiplayer。开放多入口知识网络、研究不会失败、证据不足提示缺项并保留进度、关键验证由玩家完成、永久成果不因材料消耗删除。实验异常是记录对象而非研究失败；不加入随机毁书/清零/强制重研。I阶段不要求完整研究教学，II基础网络/文献样本/基础法术改造与创造；全部高阶/特殊网络不作Alpha普通前置。| 候选对象 | 内容方向 | 职责边界 |
| --- | --- | --- |
| 知识节点定义 | 稳定ID、分类、来源/线索、条件组合、成果引用、定义版本 | 共享定义；不保存玩家已学状态 |
| 文献/样本/证据 | 来源ID、缺页/密文/冲突标记、观测、控制变量、对照、条件和实践记录 | 证据事实与解释/验证结果分开，未达条件保留 |
| 个人研究状态 | 已发现/阅读/采集/实验/关键验证及永久解锁ID/版本 | 个人权威；与共享资料、背包材料和设施缓存分开 |
| 设施/自动观察 | 设施定义与空间、合法采样事实、自动记录来源 | 自动收集不自动替代个人关键验证 |
| 成果引用 | 符文/结构/修饰/元素/职业技能/仪式的既有目标ID | 引用支持不自动新增强制知识锁，永久符文非实体符文 |



## 开放网络模型比较

| 候选 | 适用 | 风险/边界 |
| --- | --- | --- |
| KN-A 展示树/原版Advancement辅助 | 有限引导/实践事件触发、条件展示 | 单parent展示树不能代表开放多入口网络；不能把parent当强前置 |
| KN-B 有类型图 | 分别表示概念关联、探索线索、强制依赖和可选关系 | 概念/线索环可合理，不能一刀切禁止所有图环，也不能允许强制条件卡死 |
| KN-C AND/OR条件规则网络 | 多解锁入口、不同证据组合及可替代来源 | 需要明确组和否定/引用语义、最小已批准入口；不擅造解锁条件 |
| KN-D 自有图+原版触发证据 | 保留开放网，以criterion等收集有限实践事实 | Advancement requirements为AND-of-OR；进度撤销/奖励重发及迁移需独立核验 |

证据：[TS-006 NeoForge Codecs](https://docs.neoforged.net/docs/1.21.1/datastorage/codecs/)；[TS-024 NeoForge Advancements](https://docs.neoforged.net/docs/1.21.1/resources/server/advancements/)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-215 Minecraft ResourceLocation](https://mappings.dev/1.21.1/net/minecraft/resources/ResourceLocation.html)。原版Advancement rewards.experience不可直接当项目RPG经验；未证明其文件机制满足永久研究规则或一次授予，不能替换个人能力权威。

## 引用与可达性验证方向

候选加载阶段检查ID唯一、引用存在、目标类型、候选状态与版本，再把概念/线索边和解锁条件分离。强制依赖即使无环，也可能因为缺初始证据/设施/可取得材料而不可达；AND/OR网络应从已批准入口和可获得证据求可解锁闭包，列出缺失条件及只依赖特殊分支/多人/节点的异常。带OR替代路时不能把全部分支都当必需依赖；概念环不等于语义死锁。当前没有完整节点与条件表，只有未来检查方法，不能宣称全知识网已可达。[TS-024 NeoForge Advancements](https://docs.neoforged.net/docs/1.21.1/resources/server/advancements/)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-215 Minecraft ResourceLocation](https://mappings.dev/1.21.1/net/minecraft/resources/ResourceLocation.html)。TR-022/PV-020只建立研究计划，不重新设计需求依赖375条或新增锁。

## 文献、实验与永久成果流程比较

| 环节 | 候选技术记录/触发 | 不改变的规则/待定 |
| --- | --- | --- |
| 文献来源 | ID+原始文本/片段+加密/冲突关系，引用资源定义 | 不完整/矛盾不自动判失败；具体文献和解密条件待定 |
| 观察/样本/实践 | 事件事实/样本内容/地点环境与时间上下文 | 不要每tick扫描全部设施/实体；替代来源按已确认内容 |
| 控制与对照 | 显式记录变量、对照组条件、已有样本与实验异常 | 缺少变量提示缺项并保留进度，不随机重置 |
| 玩家关键验证 | 主动操作时服务端核个人证据/设施/内容版本 | 自动采集不能直接完成核心个人验证；具体操作仍待AD-06 |
| 授予成果 | 满足已确认条件后幂等写永久ID/授权引用再更新显示 | 重复请求/事件不重复奖励；物理材料消耗不删除已学符文 |
| 加载/迁移 | 项目schema版本、稳定ID、别名/保留未知记录候选 | Codec/DataVersion不自动迁移自有语义，加载异常不准清零覆盖 |

证据：[TS-006 NeoForge Codecs](https://docs.neoforged.net/docs/1.21.1/datastorage/codecs/)；[TS-017 NeoForge Block Entities](https://docs.neoforged.net/docs/1.21.1/blockentities/)；[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-102 NeoForge AttachmentHolder](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentHolder.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-122 NeoForge PlayerDataStorage patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/level/storage/PlayerDataStorage.java.patch)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)。复用TR-003/010/012：保存/迁移失败、同权威授予与异常恢复仍未证明。研究“不失败”不表示工程异常能无条件授予知识；异常应保留记录并可诊断，待恢复或补条件后完成。

## 设施、扩展与多人边界

基础台与模块化设施可比较BlockEntity持有设施状态、世界共享记录或可重建结构缓存；不用每tick遍历全知识网。观察与采集自动化仅收集可核验事实，记录来源/版本；主动关键验证另检个人条件。成果以稳定目标ID与既有条件衔接符文、法术结构/修饰、元素、职业技能和仪式；诅咒契约独立可选网络与高阶法则只研究扩展引用，不作普通路线前置。生产研究仍辅助，不恢复RESEARCH-015延期炼金。多人共享理论/蓝图/实验记录只提供资料，接收者不会直接继承个人能力或永久知识；可比较共享记录ACL/来源版本+个人验证，需防越权改知与重复授予。共享规则/撤回/权限具体内容未定，不擅定管理员体系。[TS-008 NeoForge Saved Data](https://docs.neoforged.net/docs/1.21.1/datastorage/saveddata/)；[TS-011 NeoForge Payloads](https://docs.neoforged.net/docs/1.21.1/networking/payload/)；[TS-017 NeoForge Block Entities](https://docs.neoforged.net/docs/1.21.1/blockentities/)；[TS-021 NeoForge Capabilities resolved](https://docs.neoforged.net/docs/1.21.1/inventories/capabilities/)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-120 NeoForge AttachmentSyncHandler](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentSyncHandler.java)；[TS-131 NeoForge ChunkEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/level/ChunkEvent.java)；[TS-132 NeoForge BlockEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/level/BlockEvent.java)。AD-09：完整多人验证独立M7，不作首个单人内部门槛；个人数据权限从基础考虑，但尚未实现或验证。

## 功能追踪

| 功能ID | 记录位置/子范围ID | 本批候选与范围 | F/E | 来源 | 待定参数 |
| --- | --- | --- | --- | --- | --- |
| RESEARCH-001 | 主矩阵 | 知识ID图+AND/OR规则网络、线索图与可选进度触发器组合比较；记录加密/缺页/冲突来源而非抹掉证据；开放多入口知识/文献/证据/对照/异常记录，概念边与强依赖边分型 | F2/E2 | TS-006；TS-024；TS-125；TS-215 | AD-06；节点全集/证据条件/文献及核心验证内容待确认，不能用单父树替代开放网络 |
| RESEARCH-002 | 主矩阵 | 知识ID图+AND/OR规则网络、线索图与可选进度触发器组合比较；记录加密/缺页/冲突来源而非抹掉证据；开放多入口知识/文献/证据/对照/异常记录，概念边与强依赖边分型 | F2/E2 | TS-006；TS-024；TS-125；TS-215 | AD-06；节点全集/证据条件/文献及核心验证内容待确认，不能用单父树替代开放网络 |
| RESEARCH-003 | 主矩阵 | 知识ID图+AND/OR规则网络、线索图与可选进度触发器组合比较；记录加密/缺页/冲突来源而非抹掉证据；开放多入口知识/文献/证据/对照/异常记录，概念边与强依赖边分型 | F2/E2 | TS-006；TS-024；TS-125；TS-215 | AD-06；节点全集/证据条件/文献及核心验证内容待确认，不能用单父树替代开放网络 |
| RESEARCH-004 | 主矩阵 | 知识ID图+AND/OR规则网络、线索图与可选进度触发器组合比较；记录加密/缺页/冲突来源而非抹掉证据；开放多入口知识/文献/证据/对照/异常记录，概念边与强依赖边分型 | F2/E2 | TS-006；TS-024；TS-125；TS-215 | AD-06；节点全集/证据条件/文献及核心验证内容待确认，不能用单父树替代开放网络 |
| RESEARCH-006 | 主矩阵 | 知识ID图+AND/OR规则网络、线索图与可选进度触发器组合比较；记录加密/缺页/冲突来源而非抹掉证据；开放多入口知识/文献/证据/对照/异常记录，概念边与强依赖边分型 | F2/E2 | TS-006；TS-024；TS-125；TS-215 | AD-06；节点全集/证据条件/文献及核心验证内容待确认，不能用单父树替代开放网络 |
| RESEARCH-005 | 主矩阵 | 权威个人证据与解锁记录按稳定ID/版本保存；校验条件后幂等授予，重复实践只更新合法证据；条件不足保留进度；玩家关键验证与永久成果/符文知识；物理符文另管 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-122；TS-215 | AD-06；研究不失败已定，证据schema/关键验证内容/迁移和异常保留策略未定 |
| RESEARCH-007 | 主矩阵 | 权威个人证据与解锁记录按稳定ID/版本保存；校验条件后幂等授予，重复实践只更新合法证据；条件不足保留进度；玩家关键验证与永久成果/符文知识；物理符文另管 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-122；TS-215 | AD-06；研究不失败已定，证据schema/关键验证内容/迁移和异常保留策略未定 |
| RESEARCH-008 | SUB-RESEARCH-008-P06-07-01 | 权威个人证据与解锁记录按稳定ID/版本保存；校验条件后幂等授予，重复实践只更新合法证据；条件不足保留进度；玩家关键验证与永久成果/符文知识；物理符文另管 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-122；TS-215 | AD-06；研究不失败已定，证据schema/关键验证内容/迁移和异常保留策略未定 |
| RESEARCH-012 | SUB-RESEARCH-012-P06-07-01 | 权威个人证据与解锁记录按稳定ID/版本保存；校验条件后幂等授予，重复实践只更新合法证据；条件不足保留进度；玩家关键验证与永久成果/符文知识；物理符文另管 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-122；TS-215 | AD-06；研究不失败已定，证据schema/关键验证内容/迁移和异常保留策略未定 |
| RESEARCH-009 | 主矩阵 | BlockEntity/组件设施条件+按事件证据收集比较；自动样本来源与个人主动关键验证分栏，普通基地可用；基础/模块化设施及观察采样自动化，生产研究只现有辅助方向 | F4/E2 | TS-017；TS-021；TS-125；TS-131；TS-132 | AD-06；设施/采样/对照和生产辅助内容未定；不新增生产职业或延期炼金 |
| RESEARCH-010 | 主矩阵 | BlockEntity/组件设施条件+按事件证据收集比较；自动样本来源与个人主动关键验证分栏，普通基地可用；基础/模块化设施及观察采样自动化，生产研究只现有辅助方向 | F4/E2 | TS-017；TS-021；TS-125；TS-131；TS-132 | AD-06；设施/采样/对照和生产辅助内容未定；不新增生产职业或延期炼金 |
| RESEARCH-014 | 主矩阵 | BlockEntity/组件设施条件+按事件证据收集比较；自动样本来源与个人主动关键验证分栏，普通基地可用；基础/模块化设施及观察采样自动化，生产研究只现有辅助方向 | F4/E2 | TS-017；TS-021；TS-125；TS-131；TS-132 | AD-06；设施/采样/对照和生产辅助内容未定；不新增生产职业或延期炼金 |
| RESEARCH-011 | 主矩阵 | 节点分类/可选关系和授权条件候选，知识、激活和共享承载资源分离；不合并为必经线；仅独立特殊网络关联和高阶法则知识扩展接口；不变普通前置 | F4/E2 | TS-006；TS-101；TS-125；TS-215 | AD-08；后续诅咒契约/法则具体条件仍未定，未执行这些完整系统可行性分析 |
| RESEARCH-013 | 主矩阵 | 节点分类/可选关系和授权条件候选，知识、激活和共享承载资源分离；不合并为必经线；仅独立特殊网络关联和高阶法则知识扩展接口；不变普通前置 | F4/E2 | TS-006；TS-101；TS-125；TS-215 | AD-08；后续诅咒契约/法则具体条件仍未定，未执行这些完整系统可行性分析 |
| CLASS-003 | 主矩阵 | 成果声明式引用既有解锁条件，并对目标ID/状态/依赖类型校验；不因可关联自动增设必经研究条件；知识成果到职业/技能/元素/结构授权引用；已学与物品/当前配置分离 | F2/E2 | TS-006；TS-101；TS-125；TS-215 | AD-02/06，RQ-004/005/006；当期知识授予目标内容未定 |
| SKILL-001 | SUB-SKILL-001-P06-07-01 | 成果声明式引用既有解锁条件，并对目标ID/状态/依赖类型校验；不因可关联自动增设必经研究条件；知识成果到职业/技能/元素/结构授权引用；已学与物品/当前配置分离 | F2/E2 | TS-006；TS-101；TS-125；TS-215 | AD-02/06，RQ-004/005/006；当期知识授予目标内容未定 |
| RITUAL-012 | 主矩阵 | 成果声明式引用既有解锁条件，并对目标ID/状态/依赖类型校验；不因可关联自动增设必经研究条件；知识成果到职业/技能/元素/结构授权引用；已学与物品/当前配置分离 | F2/E2 | TS-006；TS-101；TS-125；TS-215 | AD-02/06，RQ-004/005/006；当期知识授予目标内容未定 |
| SPELL-003 | SUB-SPELL-003-P06-07-01 | 成果声明式引用既有解锁条件，并对目标ID/状态/依赖类型校验；不因可关联自动增设必经研究条件；知识成果到职业/技能/元素/结构授权引用；已学与物品/当前配置分离 | F2/E2 | TS-006；TS-101；TS-125；TS-215 | AD-02/06，RQ-004/005/006；当期知识授予目标内容未定 |
| ELEMENT-003 | SUB-ELEMENT-003-P06-07-01 | 成果声明式引用既有解锁条件，并对目标ID/状态/依赖类型校验；不因可关联自动增设必经研究条件；知识成果到职业/技能/元素/结构授权引用；已学与物品/当前配置分离 | F2/E2 | TS-006；TS-101；TS-125；TS-215 | AD-02/06，RQ-004/005/006；当期知识授予目标内容未定 |
| MULTI-003 | 主矩阵 | 共享只复制/引用经许可资料，服务端检查读写权限和来源；接收者个人条件与幂等成果独立；理论/蓝图/实验记录共享，不共享个人验证及永久能力 | F4/E2 | TS-008；TS-011；TS-119；TS-120；TS-215 | RQ-011；共享权限/范围/撤回/版本关系未定；M7独立，不作首个单人门槛 |
| MULTI-004 | 主矩阵 | 共享只复制/引用经许可资料，服务端检查读写权限和来源；接收者个人条件与幂等成果独立；理论/蓝图/实验记录共享，不共享个人验证及永久能力 | F4/E2 | TS-008；TS-011；TS-119；TS-120；TS-215 | RQ-011；共享权限/范围/撤回/版本关系未定；M7独立，不作首个单人门槛 |
| PLAYER-002 | SUB-PLAYER-002-P06-07-01 | 复用S1～S4候选；展示/线索关联允许成环，强制AND/OR解锁以实际可达闭包检查，保留替代路径；个人永久知识保存/多入口约束接口补充，不把可存储当完整研究验证 | F4/E2 | TS-006；TS-101；TS-122；TS-024 | 具体图与条件未定，无法用空定义证明可达性；需未来内容和运行样本 |
| CORE-001 | SUB-CORE-001-P06-07-01 | 复用S1～S4候选；展示/线索关联允许成环，强制AND/OR解锁以实际可达闭包检查，保留替代路径；个人永久知识保存/多入口约束接口补充，不把可存储当完整研究验证 | F4/E2 | TS-006；TS-101；TS-122；TS-024 | 具体图与条件未定，无法用空定义证明可达性；需未来内容和运行样本 |



## 衔接与资料缺口

P06-02永久保存/继承、P06-05元素学习、P06-06结构校验授权和P06-08实体符文复用同一永久成果引用候选，不产生相互授予的双主记录。RQ-004/006/007/011/012/016及AD-02/06尚有内容缺口。TR-022为新风险，迁移/授予/权限复用旧风险；PV-020/021均未执行，知识网络节点全集、运行可达性与实际共享安全未验证。

