# P06-12 特殊力量扩展预研

P06技术研究资料V0.3｜2026-12-16 14:25:41 +08:00｜GDD V1.1/需求V1.4保持｜仅P06-09～12资料研究，未原型/游戏/性能验证

本轮只研究候选路径、业务边界与版本证据。F1为明确公开路径，F2组合/自主逻辑，F3较高兼容/性能风险，F4关键问题需原型，F5无可靠路径，FX原延期。E0为线索/不足，E1对应版本官方文档，E2仅API/源码基元核验，映射只有声明；E3/E4均0。F/E不是开发顺序/审批或功能完成度。全部270TC、48NFR及原型计划未执行。具体NeoForge21.1.x发行构建、网络协议、Java结构和最终架构尚未确定。

保留前两批主行及补充行所有字段，通过新任务子范围关联追加证据。原193功能、GDD V1.1、需求V1.4、375关系及88普通Alpha范围不变。不新增职业/元素/玩法，无体力/PvP；特殊力量不成为普通成长、突破或普通Alpha的强制技术依赖；6FX及赎罪/文明势力NPC继续延期。

## 任务归属与限制

本文件是P06-12附篇，不新增P06任务或原功能ID。依据CurseSystem、ContractSystem、PlayerGrowth、GDD V1.1与AD-08。只预研数据模型、业务边界和长期扩展接口；不定义具体诅咒/契约类型、数值/惩罚/条款语法，不实现完整执行器。特殊力量不作普通Alpha/突破前置，开局自选完整游戏设计保留，未把现有功能标Deferred；6FX和赎罪/V0.13继续延期。

## 通用候选分层

| 候选记录 | 用途 | 不得混同 |
| --- | --- | --- |
| 稳定定义ID/版本 | 诅咒/契约对象类型/条款/禁术和受控条件效果引用 | 定义不是个人已获得，四高阶法则不是新基础元素 |
| 个人永久/持续状态 | 已获得诅咒、合约实例/生命周期与历史、永久资格 | 临时抑制/失控/表现不覆盖永久成果；诅咒死亡保留 |
| 当前运行/派生来源 | 活动效果、稳定性/承载输入、属性元素投影、结束原因 | 不保存两份相互更新的真值，不因重建叠加永久收益 |
| 债务/权益记录 | 有限资源义务/履约或补偿事实、待结算状态、版本 | 不把UI显示/物品配置作债务权威，不因解除合约默认清债 |
| 客户端预览 | 选择前代价、当前效果/风险的经认可视图 | 不由客户端自己计算/确认付款或永久写入 |

证据：[TS-006 NeoForge Codecs](https://docs.neoforged.net/docs/1.21.1/datastorage/codecs/)；[TS-008 NeoForge Saved Data](https://docs.neoforged.net/docs/1.21.1/datastorage/saveddata/)；[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-103 NeoForge PlayerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/player/PlayerEvent.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-122 NeoForge PlayerDataStorage patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/level/storage/PlayerDataStorage.java.patch)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-203 Minecraft 1.21.1映射 AttributeInstance](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/AttributeInstance.html)；[TS-215 Minecraft ResourceLocation](https://mappings.dev/1.21.1/net/minecraft/resources/ResourceLocation.html)；[TS-225 Minecraft MobEffectInstance](https://mappings.dev/1.21.1/net/minecraft/world/effect/MobEffectInstance.html)。附件/SavedData/物品组件/运行缓存分别比较，未选字段类型/格式/类结构。存档未知版本与缺定义需保留原始记录而非默认清零，跨文件事务仍TR-010。

## 诅咒数据、效果与演化

| 方向 | 候选接口研究 | 规格缺口 |
| --- | --- | --- |
| 开局选择/游玩获得 | 先显示批准代价、服务端核获取事实，再写持续ID/来源/版本候选 | 七案例效果/获取/代价仍未定；不扩充类型 |
| 多重/承载/稳定 | 共享承载输入、多个状态引用和合法组合条件候选 | 数量/负载/稳定/相互作用算法未定，不能把候选六分类当正式类型注册全表 |
| 属性/元素/触发效果 | 稳定来源修饰器或自有派生+有界条件触发，复用伤害/反应责任阶段 | 不递归造成无限收益，不全局接管普通法术或原版伤害 |
| 抑制/解除/接受/反转/融合异变 | 受控生命周期变更+效果重建/清理候选 | 演化条件/代价/效果未知；解除不自动最优，不造紧急安全按钮或赎罪 |
| 死亡/重连/异常 | 选定单一继承路径、永久与短期效果分开恢复 | 死亡不清除；安全处理必须避免永久软锁但具体方式等设计，不用工程默认抹除诅咒 |

证据：[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-103 NeoForge PlayerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/player/PlayerEvent.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-203 Minecraft 1.21.1映射 AttributeInstance](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/AttributeInstance.html)；[TS-225 Minecraft MobEffectInstance](https://mappings.dev/1.21.1/net/minecraft/world/effect/MobEffectInstance.html)。诅咒和学派/法则/契约共享承载如何分配、派生容量变化后的超预算如何处理均待定；不能因API可设置属性就假定负载已解决。研究不失败/永久成果保留在特殊分支同样有效。

## 契约对象、条款与生命周期候选

| 候选 | 适合 | 限制 |
| --- | --- | --- |
| CT-A 预设定义+白名单条款组合 | 稳定对象/已研究条款引用、有限条件与效果 | 不是任意脚本；具体组合合法性和条款语法未定，不能自动增加契约内容 |
| CT-B 声明式条件/效果网络 | 多资源、相互抑制/补偿/融合和生命周期前置 | 需类型/可达/冲突/递归/资源套利检查，不能仅禁止所有概念图环 |
| CT-C 受控行为类型扩展 | 无法纯数据描述的后续效果适配 | 需公开版本/权限/资源责任契约，非本轮最终架构或完整执行器 |

对象ID需区分定义身份与运行引用：实体UUID/定义ID、遗物物品实例、维度位置、自身玩家等只是候选表示；实体卸载/死亡、物品转移、维度缺失不能自动解释为违约或解除。多合约记录与条款冲突、共享承载/稳定分开；终止/深化/重构/独立化各有前后版本和待履行义务候选，具体结果未知。契约可联动诅咒但不能无条件消除所有代价。[TS-006 NeoForge Codecs](https://docs.neoforged.net/docs/1.21.1/datastorage/codecs/)；[TS-008 NeoForge Saved Data](https://docs.neoforged.net/docs/1.21.1/datastorage/saveddata/)；[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-215 Minecraft ResourceLocation](https://mappings.dev/1.21.1/net/minecraft/resources/ResourceLocation.html)。预设自我契约先开放、后期重构的原方向保留，不补对象名单/完整语法。

## 有限多资源与债务恢复

资源类型ID、计量/精度、义务来源/期限（如正式设计需要）、履约/补偿事实、待结算操作和版本可作候选字段，但是否存在期限/违约如何处理仍未确定，不通过字段建议新增玩法。比较在一份权威记录内描述结算意图与可恢复操作、或为外部资源适配建立验证/提交/恢复职责；背包/MP/等级/世界状态不天然同文件，单主线程也不能保证跨保存原子性。不可擅定固定资源顺序、超额债务惩罚、负余额、解除清债、离线计费或默认回滚第三方资源。未来应在批准有限资源集合后测试部分扣除、重复补偿、多合约同时结算、重构/解除后旧请求和加载失败，避免漏债/双扣/资源复制；欠债持久化大小和精度待技术设计，不能用无证据的无限精度说法。[TS-006 NeoForge Codecs](https://docs.neoforged.net/docs/1.21.1/datastorage/codecs/)；[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-113 NeoForge PayloadRegistrar](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/registration/PayloadRegistrar.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-122 NeoForge PlayerDataStorage patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/level/storage/PlayerDataStorage.java.patch)；[TS-301 Java21 BigInteger](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigInteger.html)；[TS-303 Java21 Math exact arithmetic](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html)。TR-031聚焦多合约义务语义与部分资源，底层跨文件不一致沿用TR-010；本轮没有实际债务计算或故障注入。

## 禁忌魔法与普通合法施法分离

预设/研究禁术的知识来源仅引用既有任务/探索/诅咒/契约/实验网络，不改为普通成长必经线。比较给既有法术定义/执行上下文附加经批准的可选代偿/风险条件、独立临时状态及补偿引用；法术合法性/结构预算/权限与批准禁术风险是不同层，技术异常不能被随机风险吞掉。禁忌失控只临时负面，不随机授永久诅咒、不删研究；普通合法法术无随机失败，不能把通用安全校验变成全体随机失控。临时状态开始/持续/清理、退出/死亡/重载/重启如何处理及资源结算顺序都待规格；不默认死亡清空债务或重连清风险。[TS-006 NeoForge Codecs](https://docs.neoforged.net/docs/1.21.1/datastorage/codecs/)；[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-122 NeoForge PlayerDataStorage patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/level/storage/PlayerDataStorage.java.patch)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-130 NeoForge ServerTickEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/tick/ServerTickEvent.java)；[TS-225 Minecraft MobEffectInstance](https://mappings.dev/1.21.1/net/minecraft/world/effect/MobEffectInstance.html)。实际概率/持续/效果/资源一律未定，PV-030/031只是方向。

## 依赖与未验证结论

可以研究公共稳定ID、个人永久记录、有限资源接口/效果来源和版本诊断等基础能力，但不能为未来扩展要求普通Alpha先实现完整特殊条件语言/契约执行器。应在未来内容依赖检查中确认普通施法/经验/研究/突破不需要CURSE/CONTRACT执行路径；可选网络独立，缺分支定义不应误封普通路线。本轮28项均F4，只证明所列API基元及指出业务缺口，不证明详细机制可行；AD-08已批准方向不等于具体特殊内容已确定。统一风险排序与原型合并留P06-13，不执行。

## 特殊力量功能索引

| 功能ID | 原功能名 | 本轮界限 | F/E | 关键规格 |
| --- | --- | --- | --- | --- |
| CURSE-001 | 自选与游玩获得诅咒 | 仅诅咒稳定定义/永久状态/可选演化和临时效果接口；非完整执行器 | F4/E2 | AD-08/RQ-007；七例效果、承载/稳定、代价与紧急处理/演化条件均未定；死亡不清除，非Alpha普通必需 |
| CURSE-002 | 诅咒死亡保留 | 仅诅咒稳定定义/永久状态/可选演化和临时效果接口；非完整执行器 | F4/E2 | AD-08/RQ-007；七例效果、承载/稳定、代价与紧急处理/演化条件均未定；死亡不清除，非Alpha普通必需 |
| CURSE-003 | 多重诅咒负载 | 仅诅咒稳定定义/永久状态/可选演化和临时效果接口；非完整执行器 | F4/E2 | AD-08/RQ-007；七例效果、承载/稳定、代价与紧急处理/演化条件均未定；死亡不清除，非Alpha普通必需 |
| CURSE-004 | 选择前代价展示 | 仅诅咒稳定定义/永久状态/可选演化和临时效果接口；非完整执行器 | F4/E2 | AD-08/RQ-007；七例效果、承载/稳定、代价与紧急处理/演化条件均未定；死亡不清除，非Alpha普通必需 |
| CURSE-005 | 诅咒紧急安全处理 | 仅诅咒稳定定义/永久状态/可选演化和临时效果接口；非完整执行器 | F4/E2 | AD-08/RQ-007；七例效果、承载/稳定、代价与紧急处理/演化条件均未定；死亡不清除，非Alpha普通必需 |
| CURSE-006 | 解除诅咒结局 | 仅诅咒稳定定义/永久状态/可选演化和临时效果接口；非完整执行器 | F4/E2 | AD-08/RQ-007；七例效果、承载/稳定、代价与紧急处理/演化条件均未定；死亡不清除，非Alpha普通必需 |
| CURSE-007 | 抑制诅咒结局 | 仅诅咒稳定定义/永久状态/可选演化和临时效果接口；非完整执行器 | F4/E2 | AD-08/RQ-007；七例效果、承载/稳定、代价与紧急处理/演化条件均未定；死亡不清除，非Alpha普通必需 |
| CURSE-008 | 接受诅咒结局 | 仅诅咒稳定定义/永久状态/可选演化和临时效果接口；非完整执行器 | F4/E2 | AD-08/RQ-007；七例效果、承载/稳定、代价与紧急处理/演化条件均未定；死亡不清除，非Alpha普通必需 |
| CURSE-009 | 反转诅咒结局 | 仅诅咒稳定定义/永久状态/可选演化和临时效果接口；非完整执行器 | F4/E2 | AD-08/RQ-007；七例效果、承载/稳定、代价与紧急处理/演化条件均未定；死亡不清除，非Alpha普通必需 |
| CURSE-010 | 单一诅咒成长 | 仅诅咒稳定定义/永久状态/可选演化和临时效果接口；非完整执行器 | F4/E2 | AD-08/RQ-007；七例效果、承载/稳定、代价与紧急处理/演化条件均未定；死亡不清除，非Alpha普通必需 |
| CURSE-011 | 后期诅咒融合异变 | 仅诅咒稳定定义/永久状态/可选演化和临时效果接口；非完整执行器 | F4/E2 | AD-08/RQ-007；七例效果、承载/稳定、代价与紧急处理/演化条件均未定；死亡不清除，非Alpha普通必需 |
| CURSE-012 | 诅咒分类互动候选 | 仅诅咒稳定定义/永久状态/可选演化和临时效果接口；非完整执行器 | F4/E2 | AD-08/RQ-007；七例效果、承载/稳定、代价与紧急处理/演化条件均未定；死亡不清除，非Alpha普通必需 |
| CURSE-013 | 既有诅咒案例效果 | 仅诅咒稳定定义/永久状态/可选演化和临时效果接口；非完整执行器 | F4/E2 | AD-08/RQ-007；七例效果、承载/稳定、代价与紧急处理/演化条件均未定；死亡不清除，非Alpha普通必需 |
| CONTRACT-001 | 契约对象范围 | 仅契约对象/条款/多契约/生命周期/冲突与有限债务代偿接口 | F4/E2 | RQ-007；对象/语法/资源/债务/违约及终止后义务未定；不得随终止抹债或自行设计惩罚，非Alpha普通必需 |
| CONTRACT-002 | 预设契约 | 仅契约对象/条款/多契约/生命周期/冲突与有限债务代偿接口 | F4/E2 | RQ-007；对象/语法/资源/债务/违约及终止后义务未定；不得随终止抹债或自行设计惩罚，非Alpha普通必需 |
| CONTRACT-003 | 研究所得自定义条款 | 仅契约对象/条款/多契约/生命周期/冲突与有限债务代偿接口 | F4/E2 | RQ-007；对象/语法/资源/债务/违约及终止后义务未定；不得随终止抹债或自行设计惩罚，非Alpha普通必需 |
| CONTRACT-004 | 多契约与冲突 | 仅契约对象/条款/多契约/生命周期/冲突与有限债务代偿接口 | F4/E2 | RQ-007；对象/语法/资源/债务/违约及终止后义务未定；不得随终止抹债或自行设计惩罚，非Alpha普通必需 |
| CONTRACT-005 | 有限多资源债务代偿 | 仅契约对象/条款/多契约/生命周期/冲突与有限债务代偿接口 | F4/E2 | RQ-007；对象/语法/资源/债务/违约及终止后义务未定；不得随终止抹债或自行设计惩罚，非Alpha普通必需 |
| CONTRACT-006 | 契约解除 | 仅契约对象/条款/多契约/生命周期/冲突与有限债务代偿接口 | F4/E2 | RQ-007；对象/语法/资源/债务/违约及终止后义务未定；不得随终止抹债或自行设计惩罚，非Alpha普通必需 |
| CONTRACT-007 | 契约深化 | 仅契约对象/条款/多契约/生命周期/冲突与有限债务代偿接口 | F4/E2 | RQ-007；对象/语法/资源/债务/违约及终止后义务未定；不得随终止抹债或自行设计惩罚，非Alpha普通必需 |
| CONTRACT-008 | 契约重构 | 仅契约对象/条款/多契约/生命周期/冲突与有限债务代偿接口 | F4/E2 | RQ-007；对象/语法/资源/债务/违约及终止后义务未定；不得随终止抹债或自行设计惩罚，非Alpha普通必需 |
| CONTRACT-009 | 契约力量独立化 | 仅契约对象/条款/多契约/生命周期/冲突与有限债务代偿接口 | F4/E2 | RQ-007；对象/语法/资源/债务/违约及终止后义务未定；不得随终止抹债或自行设计惩罚，非Alpha普通必需 |
| CONTRACT-010 | 自我契约成长 | 仅契约对象/条款/多契约/生命周期/冲突与有限债务代偿接口 | F4/E2 | RQ-007；对象/语法/资源/债务/违约及终止后义务未定；不得随终止抹债或自行设计惩罚，非Alpha普通必需 |
| CONTRACT-011 | 契约与诅咒联动 | 仅契约对象/条款/多契约/生命周期/冲突与有限债务代偿接口 | F4/E2 | RQ-007；对象/语法/资源/债务/违约及终止后义务未定；不得随终止抹债或自行设计惩罚，非Alpha普通必需 |
| CONTRACT-012 | 条款债务违约细则 | 仅契约对象/条款/多契约/生命周期/冲突与有限债务代偿接口 | F4/E2 | RQ-007；对象/语法/资源/债务/违约及终止后义务未定；不得随终止抹债或自行设计惩罚，非Alpha普通必需 |
| CONTRACT-013 | 预设与研究禁术获取 | 仅禁术知识引用、有限多资源补偿/债务及临时失控边界扩展 | F4/E2 | RQ-007/AD-08；风险概率、持续、具体代偿/补偿条件和时序未定；不扩散到普通法术、不恢复赎罪 |
| CONTRACT-014 | 禁忌有限代偿资源 | 仅禁术知识引用、有限多资源补偿/债务及临时失控边界扩展 | F4/E2 | RQ-007/AD-08；风险概率、持续、具体代偿/补偿条件和时序未定；不扩散到普通法术、不恢复赎罪 |
| CONTRACT-015 | 禁忌失控临时负面边界 | 仅禁术知识引用、有限多资源补偿/债务及临时失控边界扩展 | F4/E2 | RQ-007/AD-08；风险概率、持续、具体代偿/补偿条件和时序未定；不扩散到普通法术、不恢复赎罪 |



