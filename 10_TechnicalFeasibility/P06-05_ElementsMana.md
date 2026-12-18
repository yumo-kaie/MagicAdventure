# P06-05 元素及魔力技术研究

P06技术研究资料V0.2｜2026-12-16 11:47:08 +08:00｜GDD V1.1/需求V1.4保持｜仅P06-05～08资料研究，未原型或游戏验证

本轮已执行资料/版本/API及部分源码基元研究，尚未执行任何原型或游戏验证。F1为明确公开路径，F2为组合/自主逻辑，F3为较高兼容/性能风险，F4为关键问题需原型，F5无可靠路径，FX为原需求延期；F不是实现顺序或完成程度。E1为同版官方文档，E2仅所列API/源码基元核验，映射仅方法声明，不表示已拿到Minecraft函数体。E3/E4均为0。具体NeoForge发行构建、Java类结构、存储格式、协议及架构都未批准。

每份数据单一权威、永久/共享/物品/缓存分层、客户端仅显示与意图、合法性与执行分离均为研究比较原则；不升级为最终架构。主需求仍以08_Requirements为准，未增改193功能、270TC、48NFR及任何设计规则。当前研究状态不能覆盖第一批原结论，参见主矩阵及补充表。

## 设计与Alpha边界

依据ElementSystem、PlayerGrowth、WorldExploration、GDD V1.1、十阶规划和AD-01/08。正式十二元素保持：基础火焰、水流、风暴、大地；衍生冰霜、雷霆、自然、奥术；特殊圣光、暗影、空间、混沌。灵魂、时间、因果、命运为高阶法则，秘传为隐藏性质，均不新添基础元素。I阶只需选择/基础施法所需支持；II阶基础亲和及反应，III/V复合深化及全部最高亲和不提前交付。魔力普遍存在、普通基地可研究施法、节点不强制，普通施法不过度枯竭区域。

## 元素定义候选比较

| 候选 | 适用能力 | 优势 | 限制/需验证 |
| --- | --- | --- | --- |
| EL-A 代码注册表 | 固定十二元素类型及扩展行为入口 | RegistryBuilder/NewRegistryEvent配合稳定ID、标签 | 启动注册，不能推断运行时增删；内容修改需迁移 |
| EL-B 数据包注册表 | Codec描述知识/反应等定义引用 | 可选networkCodec；世界加载可读JSON条目 | 加载时机与重载不同；/reload不能据此承诺增删元素注册项 |
| EL-C 自有重载定义快照 | 参数/规则定义按资源准备、引用校验、应用 | AddReloadListenerEvent每次重载可挂监听器 | 开发自己的schema/验证/同步及失败保留策略；不得后台改玩家 |
| EL-D 标签与Data Maps | 标签分组，给已注册对象附加数据 | Data Maps可/reload并支持冲突合并/覆盖 | 标签不表达完整反应规则；Data Maps不新建注册项或执行算法 |

证据：[TS-002 NeoForge Registries](https://docs.neoforged.net/docs/1.21.1/concepts/registries/)；[TS-022 NeoForge Tags](https://docs.neoforged.net/docs/1.21.1/resources/server/tags/)；[TS-023 NeoForge Data Maps](https://docs.neoforged.net/docs/1.21.1/resources/server/datamaps/)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-126 NeoForge DataPackRegistryEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/registries/DataPackRegistryEvent.java)；[TS-127 NeoForge NewRegistryEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/registries/NewRegistryEvent.java)；[TS-134 NeoForge DataMapType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/registries/datamaps/DataMapType.java)；[TS-215 Minecraft ResourceLocation](https://mappings.dev/1.21.1/net/minecraft/resources/ResourceLocation.html)。候选可组合，但未选组合。存档候选保存命名空间ID、定义版本、必要的已知内容追溯；不保存会变化的数字注册ID作永久身份。删除/改名定义应比较别名迁移、保留未知原记录与兼容错误提示，不能让加载失败静默变0。

## 亲和与配置的权威边界

| 候选记录 | 性质 | 写入/校验 | 变化边界 |
| --- | --- | --- | --- |
| 每元素亲和/试炼/永久学习ID | 个人永久 | 服务端依据已确认试炼/研究来源更新；当前只有数据接口研究 | 不由主副切换删除；全部最高亲和为长期目标 |
| 有顺序的主/副元素及专精 | 个人当前配置 | 校验所学/资格与脱战；UI仅提交选择意图 | 是否允许空副项、专精形式及切换细节等由当期规格决定，不造规则 |
| 派生抗性/成本输入与显示 | 可重建缓存/只读视图 | 复用P06-04来源修饰器和P06-02权限同步候选 | 配置、装备、定义版本变化后失效；不能把缓存反写永久亲和 |

证据：[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-103 NeoForge PlayerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/player/PlayerEvent.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-120 NeoForge AttachmentSyncHandler](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentSyncHandler.java)；[TS-203 Minecraft 1.21.1映射 AttributeInstance](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/AttributeInstance.html)。死亡/末地继承复用第一批PV-002，不能自动copyOnDeath与手动累加同时使用。可变附件原地修改不假设自动同步；内建sync最低21.1.x仍未知。RQ-003/005/019未关闭。

## 附着与反应候选执行

| 候选 | 支持点 | 代价/风险 |
| --- | --- | --- |
| RE-A 数据反应表+有界规则执行 | 按输入元素顺序、条件、消耗和输出声明，易校验引用 | 优先级/冲突/同目标并发消耗需要设计，不新增配方 |
| RE-B 自主附着状态 | 记录来源、持续、顺序/层、消耗前态，可与伤害分离 | 保存/同步/过期/死亡、跨维度策略需要自管，不能按原版效果名字推定 |
| RE-C 原版MobEffect适配 | 时长/实例/显示基元可复用 | 原版叠加覆盖未证明匹配项目顺序消耗，不作为天然反应引擎 |

候选处理链：服务端确认命中/附着事实→获取目标前态→匹配已批准配方与条件→同一次反应确定消耗→去重后产生结果/有限后续事件→伤害责任处结算。单次施法/目标/触发上下文标识、已访问反应边或预算队列是去重与有限链候选；既要拦递归/传播自环，也不能误删合法重复施法。附着与伤害独立，反应不重复暴击，不能在多个Pre/Post各套一次抗性或递归hurt补伤。[TS-105 NeoForge LivingIncomingDamageEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingIncomingDamageEvent.java)；[TS-106 NeoForge LivingDamageEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingDamageEvent.java)；[TS-110 NeoForge LivingEntity patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/entity/LivingEntity.java.patch)；[TS-130 NeoForge ServerTickEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/tick/ServerTickEvent.java)；[TS-225 Minecraft MobEffectInstance](https://mappings.dev/1.21.1/net/minecraft/world/effect/MobEffectInstance.html)。实际反应表、倍率、持续、层数、传播范围和预算均未定；测试必须等批准样本，TR-019/PV-016。

## MP权威结算与当前资源

| 环节 | 候选路径 | 尚未确定/不可宣称 |
| --- | --- | --- |
| 容量与当前值 | 自定义Attribute容量+独立当前值；或自主派生两者比较 | MAGIC-006公式仍候选；RangedAttribute硬限非玩法软上限 |
| 恢复 | 服务端时间/事件驱动恢复，只在需要时更新显示 | 恢复倍率、战斗内外和离线/死亡行为无规格，不选默认值 |
| 消耗与重复请求 | 整体结构成本绑定当前定义/配置，验证MP并去重提交 | 主线程只提供顺序，不保证存档/物品/世界效果原子性 |
| 取消与异常 | 比较开始预留、结束扣款、持续分段结算等候选 | 未选择退款/部分消耗语义，不能伪造普通法术随机失败 |
| 容量变化 | 重配/装备变化后重建派生容量，再按批准策略处理当前量 | 保持绝对值/比例/截断等均未决定，不擅定免费治疗或资源丢失 |
| 保存/显示 | 永久层与当前资源/派生/显示分开比较，增量同步候选 | 当前MP是否及何时持久化需语义确认；不每tick全量广播 |

证据：[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-113 NeoForge PayloadRegistrar](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/registration/PayloadRegistrar.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-120 NeoForge AttachmentSyncHandler](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentSyncHandler.java)；[TS-203 Minecraft 1.21.1映射 AttributeInstance](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/AttributeInstance.html)；[TS-205 Minecraft 1.21.1映射 Attribute](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/Attribute.html)；[TS-212 Minecraft 1.21.1 RangedAttribute](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/RangedAttribute.html)；[TS-130 NeoForge ServerTickEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/tick/ServerTickEvent.java)。复用TR-010/015而不新增同义MP风险，PV-018只计划取消/并发/重连故障观察。

## 区域魔力按需查询与缓存

| 候选 | 适用 | 生命周期及限制 |
| --- | --- | --- |
| RG-A 规则基线查询 | 维度/生物群系/位置条件→区域摘要 | 可用Data Maps补生物群系数据；不是把所有位置注册成对象 |
| RG-B 基线+稀疏局部状态 | 仅对实际需要局部容量/流速/恢复的设施区域记录变化 | 是否需要及时间积分语义待设计；不要求每块/每区块持续模拟 |
| RG-C 查询缓存 | 维度+区域键+定义/标签版本→摘要 | 只缓存已查询范围，卸载/重载失效或安全清理；不持有失效Level/Chunk强引用 |

证据：[TS-023 NeoForge Data Maps](https://docs.neoforged.net/docs/1.21.1/resources/server/datamaps/)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-129 NeoForge TagsUpdatedEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/TagsUpdatedEvent.java)；[TS-131 NeoForge ChunkEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/level/ChunkEvent.java)；[TS-220 Minecraft LevelReader](https://mappings.dev/1.21.1/net/minecraft/world/level/LevelReader.html)；[TS-222 Minecraft BiomeManager](https://mappings.dev/1.21.1/net/minecraft/world/level/biome/BiomeManager.html)。LevelReader加载状态与Biome查询只有声明；ChunkEvent.Load可能早于FULL，事件中立即相邻查询可死锁，不能为了查魔力主动加载世界。区域分辨率、局部恢复算法、TTL及同步频率未定，PV-019需观察冷/热查询成本和卸载。0～4及环境映射仍候选，0不是无魔力。MAGIC-007深度网络/净化仍FX，WORLD-014只是背景数据接口。

## 本批功能追踪

| 功能ID | 记录位置/子范围ID | 本批候选与范围 | F/E | 来源 | 待定参数 |
| --- | --- | --- | --- | --- | --- |
| ELEMENT-001 | 主矩阵 | 静态自定义注册表、世界加载数据包注册表、可重载定义快照比较；稳定命名空间ID及标签分类；十二元素定义/隐藏性质分类；高阶法则独立扩展，不增加元素 | F2/E2 | TS-002；TS-022；TS-125；TS-126；TS-127；TS-215 | 元素名单已定，ID迁移/加载生命周期及秘传内容未选 |
| ELEMENT-012 | 主矩阵 | 静态自定义注册表、世界加载数据包注册表、可重载定义快照比较；稳定命名空间ID及标签分类；十二元素定义/隐藏性质分类；高阶法则独立扩展，不增加元素 | F2/E2 | TS-002；TS-022；TS-125；TS-126；TS-127；TS-215 | 元素名单已定，ID迁移/加载生命周期及秘传内容未选 |
| ELEMENT-002 | 主矩阵 | 复用玩家权威记录候选，持久知识ID与当期配置分离；服务端验证个人资格后只同步必要视图；永久亲和/学习与有序主副配置分离；脱战验证；不把最高亲和当Alpha目标 | F2/E2 | TS-006；TS-101；TS-103；TS-119；TS-120；TS-215 | RQ-003/005/019；亲和增长/试炼和脱战细则未定 |
| ELEMENT-003 | 主矩阵 | 复用玩家权威记录候选，持久知识ID与当期配置分离；服务端验证个人资格后只同步必要视图；永久亲和/学习与有序主副配置分离；脱战验证；不把最高亲和当Alpha目标 | F2/E2 | TS-006；TS-101；TS-103；TS-119；TS-120；TS-215 | RQ-003/005/019；亲和增长/试炼和脱战细则未定 |
| ELEMENT-004 | SUB-ELEMENT-004-P06-05-01 | 复用玩家权威记录候选，持久知识ID与当期配置分离；服务端验证个人资格后只同步必要视图；永久亲和/学习与有序主副配置分离；脱战验证；不把最高亲和当Alpha目标 | F2/E2 | TS-006；TS-101；TS-103；TS-119；TS-120；TS-215 | RQ-003/005/019；亲和增长/试炼和脱战细则未定 |
| ELEMENT-005 | 主矩阵 | 复用玩家权威记录候选，持久知识ID与当期配置分离；服务端验证个人资格后只同步必要视图；永久亲和/学习与有序主副配置分离；脱战验证；不把最高亲和当Alpha目标 | F2/E2 | TS-006；TS-101；TS-103；TS-119；TS-120；TS-215 | RQ-003/005/019；亲和增长/试炼和脱战细则未定 |
| ELEMENT-006 | 主矩阵 | 数据反应表+受控规则执行、自主附着状态或原版效果适配比较；事件上下文去重，伤害责任单处结算；附着独立于伤害；顺序/条件/消耗和有限链传播，后期复合仅接口 | F4/E2 | TS-006；TS-105；TS-106；TS-110；TS-125；TS-130；TS-225 | RQ-005；反应配方/消耗顺序/持续和有限边界未定，禁止重复暴击 |
| ELEMENT-007 | 主矩阵 | 数据反应表+受控规则执行、自主附着状态或原版效果适配比较；事件上下文去重，伤害责任单处结算；附着独立于伤害；顺序/条件/消耗和有限链传播，后期复合仅接口 | F4/E2 | TS-006；TS-105；TS-106；TS-110；TS-125；TS-130；TS-225 | RQ-005；反应配方/消耗顺序/持续和有限边界未定，禁止重复暴击 |
| ELEMENT-008 | 主矩阵 | 数据反应表+受控规则执行、自主附着状态或原版效果适配比较；事件上下文去重，伤害责任单处结算；附着独立于伤害；顺序/条件/消耗和有限链传播，后期复合仅接口 | F4/E2 | TS-006；TS-105；TS-106；TS-110；TS-125；TS-130；TS-225 | RQ-005；反应配方/消耗顺序/持续和有限边界未定，禁止重复暴击 |
| ELEMENT-009 | 主矩阵 | 数据反应表+受控规则执行、自主附着状态或原版效果适配比较；事件上下文去重，伤害责任单处结算；附着独立于伤害；顺序/条件/消耗和有限链传播，后期复合仅接口 | F4/E2 | TS-006；TS-105；TS-106；TS-110；TS-125；TS-130；TS-225 | RQ-005；反应配方/消耗顺序/持续和有限边界未定，禁止重复暴击 |
| ELEMENT-010 | 主矩阵 | 用定义状态标记隔离候选与有效数据；缺参数阻止部署该内容，不补默认正式数值；候选复合及未定参数的模式/引用校验，不确认任何配方 | F4/E2 | TS-006；TS-125；TS-215 | RQ-005；24复合仅候选，亲和阈值/反应全表缺失 |
| ELEMENT-011 | 主矩阵 | 用定义状态标记隔离候选与有效数据；缺参数阻止部署该内容，不补默认正式数值；候选复合及未定参数的模式/引用校验，不确认任何配方 | F4/E2 | TS-006；TS-125；TS-215 | RQ-005；24复合仅候选，亲和阈值/反应全表缺失 |
| MAGIC-001 | SUB-MAGIC-001-P06-05-01 | 原版自定义属性表达容量或自主派生容量+独立当前MP比较；串行校验资源版本、来源ID和显示同步；MP当前量/容量/恢复/消耗权威关系，候选公式不实装 | F4/E2 | TS-101；TS-113；TS-119；TS-120；TS-203；TS-205；TS-212；TS-130 | AD-03/07；MP/恢复公式、容量下降当前值及取消结算未定 |
| MAGIC-006 | 主矩阵 | 原版自定义属性表达容量或自主派生容量+独立当前MP比较；串行校验资源版本、来源ID和显示同步；MP当前量/容量/恢复/消耗权威关系，候选公式不实装 | F4/E2 | TS-101；TS-113；TS-119；TS-120；TS-203；TS-205；TS-212；TS-130 | AD-03/07；MP/恢复公式、容量下降当前值及取消结算未定 |
| ATTR-004 | SUB-ATTR-004-P06-05-01 | 原版自定义属性表达容量或自主派生容量+独立当前MP比较；串行校验资源版本、来源ID和显示同步；MP当前量/容量/恢复/消耗权威关系，候选公式不实装 | F4/E2 | TS-101；TS-113；TS-119；TS-120；TS-203；TS-205；TS-212；TS-130 | AD-03/07；MP/恢复公式、容量下降当前值及取消结算未定 |
| MAGIC-002 | 主矩阵 | 构筑时估算和服务端施法时复核分开；成本计划绑定定义/个人配置版本，并发/重放需资源请求防重；整体结构成本与MP结算接口；不按单节点成本替代整体 | F4/E2 | TS-006；TS-113；TS-119；TS-130 | RQ-006/AD-06；完整成本及取消退款语义待定 |
| MAGIC-003 | 主矩阵 | 资源种类扩展与通用MP分开；个人可选记录，不增加全民体力或普通路线前置；仅研究特殊资源命名/类型扩展接口，不分析完整特殊力量玩法 | F2/E2 | TS-006；TS-101；TS-215 | AD-08；专用资源细节留后，未执行诅咒契约独立可行性分析 |
| MAGIC-004 | 主矩阵 | 按需查询维度/生物群系/位置+有限局部状态或规则基线+缓存比较；区块卸载清理运行引用；普遍魔力与区域查询；普通基地可用，节点可选；不模拟全世界每块 | F3/E2 | TS-023；TS-125；TS-129；TS-131；TS-220；TS-222 | RQ-012；区域分辨率/局部容量流速恢复及有限共鸣数值未定，节点不作入口 |
| MAGIC-005 | 主矩阵 | 按需查询维度/生物群系/位置+有限局部状态或规则基线+缓存比较；区块卸载清理运行引用；普遍魔力与区域查询；普通基地可用，节点可选；不模拟全世界每块 | F3/E2 | TS-023；TS-125；TS-129；TS-131；TS-220；TS-222 | RQ-012；区域分辨率/局部容量流速恢复及有限共鸣数值未定，节点不作入口 |
| WORLD-001 | 主矩阵 | 按需查询维度/生物群系/位置+有限局部状态或规则基线+缓存比较；区块卸载清理运行引用；普遍魔力与区域查询；普通基地可用，节点可选；不模拟全世界每块 | F3/E2 | TS-023；TS-125；TS-129；TS-131；TS-220；TS-222 | RQ-012；区域分辨率/局部容量流速恢复及有限共鸣数值未定，节点不作入口 |
| WORLD-002 | 主矩阵 | 按需查询维度/生物群系/位置+有限局部状态或规则基线+缓存比较；区块卸载清理运行引用；普遍魔力与区域查询；普通基地可用，节点可选；不模拟全世界每块 | F3/E2 | TS-023；TS-125；TS-129；TS-131；TS-220；TS-222 | RQ-012；区域分辨率/局部容量流速恢复及有限共鸣数值未定，节点不作入口 |
| WORLD-003 | 主矩阵 | 按需查询维度/生物群系/位置+有限局部状态或规则基线+缓存比较；区块卸载清理运行引用；普遍魔力与区域查询；普通基地可用，节点可选；不模拟全世界每块 | F3/E2 | TS-023；TS-125；TS-129；TS-131；TS-220；TS-222 | RQ-012；区域分辨率/局部容量流速恢复及有限共鸣数值未定，节点不作入口 |
| WORLD-005 | 主矩阵 | 按需查询维度/生物群系/位置+有限局部状态或规则基线+缓存比较；区块卸载清理运行引用；普遍魔力与区域查询；普通基地可用，节点可选；不模拟全世界每块 | F3/E2 | TS-023；TS-125；TS-129；TS-131；TS-220；TS-222 | RQ-012；区域分辨率/局部容量流速恢复及有限共鸣数值未定，节点不作入口 |
| WORLD-006 | 主矩阵 | Data Maps可映射已注册生物群系，额外区域规则用可重载快照；显示只读摘要，背景分类不变成模拟任务；区域候选模型/映射/节点背景和只读显示接口；不开发地脉网络 | F4/E2 | TS-023；TS-134；TS-128；TS-220；TS-222 | RQ-012/021；0～4仅候选、0非绝对无魔力，信息粒度与节点数据未定 |
| WORLD-012 | 主矩阵 | Data Maps可映射已注册生物群系，额外区域规则用可重载快照；显示只读摘要，背景分类不变成模拟任务；区域候选模型/映射/节点背景和只读显示接口；不开发地脉网络 | F4/E2 | TS-023；TS-134；TS-128；TS-220；TS-222 | RQ-012/021；0～4仅候选、0非绝对无魔力，信息粒度与节点数据未定 |
| WORLD-013 | 主矩阵 | Data Maps可映射已注册生物群系，额外区域规则用可重载快照；显示只读摘要，背景分类不变成模拟任务；区域候选模型/映射/节点背景和只读显示接口；不开发地脉网络 | F4/E2 | TS-023；TS-134；TS-128；TS-220；TS-222 | RQ-012/021；0～4仅候选、0非绝对无魔力，信息粒度与节点数据未定 |
| WORLD-014 | 主矩阵 | Data Maps可映射已注册生物群系，额外区域规则用可重载快照；显示只读摘要，背景分类不变成模拟任务；区域候选模型/映射/节点背景和只读显示接口；不开发地脉网络 | F4/E2 | TS-023；TS-134；TS-128；TS-220；TS-222 | RQ-012/021；0～4仅候选、0非绝对无魔力，信息粒度与节点数据未定 |
| PLAYER-002 | SUB-PLAYER-002-P06-05-01 | 复用P06-02存储比较和P06-04重配接口，主副元素切换不删除任何永久记录；永久记录/多学派来源/脱战配置接口；仅与元素MP衔接 | F4/E2 | TS-101；TS-103；TS-119；TS-120 | AD-02/07，RQ-019/020；不核定职业技能全集 |
| CLASS-001 | SUB-CLASS-001-P06-05-01 | 复用P06-02存储比较和P06-04重配接口，主副元素切换不删除任何永久记录；永久记录/多学派来源/脱战配置接口；仅与元素MP衔接 | F4/E2 | TS-101；TS-103；TS-119；TS-120 | AD-02/07，RQ-019/020；不核定职业技能全集 |
| SKILL-003 | 主矩阵 | 复用P06-02存储比较和P06-04重配接口，主副元素切换不删除任何永久记录；永久记录/多学派来源/脱战配置接口；仅与元素MP衔接 | F4/E2 | TS-101；TS-103；TS-119；TS-120 | AD-02/07，RQ-019/020；不核定职业技能全集 |



## 衔接、阻塞及未来验证

P06-02永久记录/P06-04派生属性与伤害责任继续复用，不覆盖旧证据。RQ-003/005/012/019/021及AD-03/06/07/11的当期内容/数值需确认。TR-019/023新增、TR-006/010/012/014/015/016/017复用。PV-015/016/018/019仅计划；所有TC/NFR未执行。定义可编码并不证明元素玩法或魔力流动模型完整可行。

