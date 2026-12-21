# 正式确认与新增架构决策记录

架构研究V0.2｜2026-12-18T13:56:14+08:00｜P09第二批；ADR001～012按本轮确认执行，新方案待审；未工程/代码/原型/游戏验证

决策主源ArchitectureDecisionRegister.csv，本文同ID派生。P09第一批01～04已由用户确认静态审核通过，ADR001～012研究/执行方向均明确；8 Accepted/4 ValidationRequired。后四条方向确认但技术假设仍未验证。新增ADR013～024共12 Proposed，未获正式确认；全部RuntimeValidation=未执行。

| 已有ADR | 本轮登记 | 技术验证状态 |
| --- | --- | --- |
| ADR-001 | Accepted；推荐方向已确认 | 未执行，Accepted不等原型通过；ValidationRequired保持P10门槛 |
| ADR-002 | Accepted；推荐方向已确认 | 未执行，Accepted不等原型通过；ValidationRequired保持P10门槛 |
| ADR-003 | Accepted；推荐方向已确认 | 未执行，Accepted不等原型通过；ValidationRequired保持P10门槛 |
| ADR-004 | ValidationRequired；推荐方向已确认 | 未执行，Accepted不等原型通过；ValidationRequired保持P10门槛 |
| ADR-005 | ValidationRequired；推荐方向已确认 | 未执行，Accepted不等原型通过；ValidationRequired保持P10门槛 |
| ADR-006 | Accepted；推荐方向已确认 | 未执行，Accepted不等原型通过；ValidationRequired保持P10门槛 |
| ADR-007 | ValidationRequired；推荐方向已确认 | 未执行，Accepted不等原型通过；ValidationRequired保持P10门槛 |
| ADR-008 | ValidationRequired；推荐方向已确认 | 未执行，Accepted不等原型通过；ValidationRequired保持P10门槛 |
| ADR-009 | Accepted；推荐方向已确认 | 未执行，Accepted不等原型通过；ValidationRequired保持P10门槛 |
| ADR-010 | Accepted；推荐方向已确认 | 未执行，Accepted不等原型通过；ValidationRequired保持P10门槛 |
| ADR-011 | Accepted；推荐方向已确认 | 未执行，Accepted不等原型通过；ValidationRequired保持P10门槛 |
| ADR-012 | Accepted；推荐方向已确认 | 未执行，Accepted不等原型通过；ValidationRequired保持P10门槛 |


状态机制继续Proposed/Accepted/ValidationRequired/Deferred/Rejected/Superseded；Accepted须明确依据，运行状态单列；历史原件已归档，不覆盖AD游戏决定。

## ADR-001 一个主Mod内部模块化

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-001 |
| Topic | 一个主Mod内部模块化 |
| Background | 大型魔法RPG、单人Alpha优先及未来多人；本批只研究总体/框架/玩家数据 |
| KnownConstraints | GDD V1.1/AD正式原则、193需求/88Alpha/P07职责和SD01～04保持；不锁NeoForge构建/ModID/包名 |
| Options | 单体集中／内部模块化／多子项目单发行／多独立Mod |
| Recommendation | 单主Mod+内部边界+可选兼容 |
| Rationale | 降低初学者构建和发行负担；后续按真实隔离需求演进 |
| Impact | 总体/模块/平台及玩家数据；域详细算法留后续批次 |
| Risk | 候选边界或实现与实际平台差异；见AR及源证据 |
| ValidationRequirements | PV-001;PV-014；未执行，研究方向已确认；实施假设仍须P10验证 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P09第二批附件§1/3明确确认推荐方向；登记2026-12-18T13:56:14+08:00；原文SHA256 5ae22242caadf5a40413a967762abc577a85e81b183b7a30412ea5ef276cad80 |

## ADR-002 业务域单一写入所有者

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-002 |
| Topic | 业务域单一写入所有者 |
| Background | 大型魔法RPG、单人Alpha优先及未来多人；本批只研究总体/框架/玩家数据 |
| KnownConstraints | GDD V1.1/AD正式原则、193需求/88Alpha/P07职责和SD01～04保持；不锁NeoForge构建/ModID/包名 |
| Options | 公共大对象／按域受控访问 |
| Recommendation | 按域命令和只读快照；存储负责载体不拥有业务 |
| Rationale | 消除多模块重复权威；22模块为候选粒度 |
| Impact | 总体/模块/平台及玩家数据；域详细算法留后续批次 |
| Risk | 候选边界或实现与实际平台差异；见AR及源证据 |
| ValidationRequirements | PV-002;PV-008；未执行，研究方向已确认；实施假设仍须P10验证 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P09第二批附件§1/3明确确认推荐方向；登记2026-12-18T13:56:14+08:00；原文SHA256 5ae22242caadf5a40413a967762abc577a85e81b183b7a30412ea5ef276cad80 |

## ADR-003 服务端权威接入边界

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-003 |
| Topic | 服务端权威接入边界 |
| Background | 大型魔法RPG、单人Alpha优先及未来多人；本批只研究总体/框架/玩家数据 |
| KnownConstraints | GDD V1.1/AD正式原则、193需求/88Alpha/P07职责和SD01～04保持；不锁NeoForge构建/ModID/包名 |
| Options | 客户端直接事实／客户端意图服务端裁决 |
| Recommendation | 沿既定服务端权威，以可信身份和修订号检验意图 |
| Rationale | 已确认规则沿用，具体接口和协议仍是建议 |
| Impact | 总体/模块/平台及玩家数据；域详细算法留后续批次 |
| Risk | 候选边界或实现与实际平台差异；见AR及源证据 |
| ValidationRequirements | PV-009;PV-028；未执行，研究方向已确认；实施假设仍须P10验证 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P09第二批附件§1/3明确确认推荐方向；登记2026-12-18T13:56:14+08:00；原文SHA256 5ae22242caadf5a40413a967762abc577a85e81b183b7a30412ea5ef276cad80 |

## ADR-004 玩家永久数据载体

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-004 |
| Topic | 玩家永久数据载体 |
| Background | 大型魔法RPG、单人Alpha优先及未来多人；本批只研究总体/框架/玩家数据 |
| KnownConstraints | GDD V1.1/AD正式原则、193需求/88Alpha/P07职责和SD01～04保持；不锁NeoForge构建/ModID/包名 |
| Options | Attachments／UUID SavedData档案／自定义持久化 |
| Recommendation | 优先研究按生命周期分组Attachment；损坏保全门槛不满足则比较其他载体 |
| Rationale | 生命周期契合不等读错保全已实现；需验证原始数据隔离 |
| Impact | 总体/模块/平台及玩家数据；域详细算法留后续批次 |
| Risk | 候选边界或实现与实际平台差异；见AR及源证据 |
| ValidationRequirements | PV-002;PV-006;PV-008；未执行，研究方向已确认；实施假设仍须P10验证 |
| DecisionStatus | ValidationRequired |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P09第二批附件§1/3明确确认推荐方向；登记2026-12-18T13:56:14+08:00；原文SHA256 5ae22242caadf5a40413a967762abc577a85e81b183b7a30412ea5ef276cad80 |

## ADR-005 死亡与末地返回单一复制路径

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-005 |
| Topic | 死亡与末地返回单一复制路径 |
| Background | 大型魔法RPG、单人Alpha优先及未来多人；本批只研究总体/框架/玩家数据 |
| KnownConstraints | GDD V1.1/AD正式原则、193需求/88Alpha/P07职责和SD01～04保持；不锁NeoForge构建/ModID/包名 |
| Options | copyOnDeath／手工Clone／混用 |
| Recommendation | 每域只选一条；优先研究自动复制，特殊域才独立Clone，末地不再加值 |
| Rationale | 防止重复复制/引用共享；具体策略须目标构建验证 |
| Impact | 总体/模块/平台及玩家数据；域详细算法留后续批次 |
| Risk | 候选边界或实现与实际平台差异；见AR及源证据 |
| ValidationRequirements | PV-002;PV-014；未执行，研究方向已确认；实施假设仍须P10验证 |
| DecisionStatus | ValidationRequired |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P09第二批附件§1/3明确确认推荐方向；登记2026-12-18T13:56:14+08:00；原文SHA256 5ae22242caadf5a40413a967762abc577a85e81b183b7a30412ea5ef276cad80 |

## ADR-006 玩家投影同步

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-006 |
| Topic | 玩家投影同步 |
| Background | 大型魔法RPG、单人Alpha优先及未来多人；本批只研究总体/框架/玩家数据 |
| KnownConstraints | GDD V1.1/AD正式原则、193需求/88Alpha/P07职责和SD01～04保持；不锁NeoForge构建/ModID/包名 |
| Options | 手动payload／版本特定Attachment同步辅助 |
| Recommendation | 显式Payload及服务端只读投影；版本特定辅助接口不作为未经核验的最低平台假设 |
| Rationale | 官方1.21.1文档与当前源码能力有差异；最小版本未锁 |
| Impact | 总体/模块/平台及玩家数据；域详细算法留后续批次 |
| Risk | 候选边界或实现与实际平台差异；见AR及源证据 |
| ValidationRequirements | PV-009;PV-014;PV-028；未执行，研究方向已确认；实施假设仍须P10验证 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P09第二批附件§1/3明确确认推荐方向；登记2026-12-18T13:56:14+08:00；原文SHA256 5ae22242caadf5a40413a967762abc577a85e81b183b7a30412ea5ef276cad80 |

## ADR-007 跨对象资源结算

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-007 |
| Topic | 跨对象资源结算 |
| Background | 大型魔法RPG、单人Alpha优先及未来多人；本批只研究总体/框架/玩家数据 |
| KnownConstraints | GDD V1.1/AD正式原则、193需求/88Alpha/P07职责和SD01～04保持；不锁NeoForge构建/ModID/包名 |
| Options | 主线程直接改／受控计划与幂等恢复／通用事务框架 |
| Recommendation | 小范围用例计划+唯一操作记录+恢复决策，P10验证持久化边界 |
| Rationale | 不将主线程/markDirty当磁盘跨对象原子提交 |
| Impact | 总体/模块/平台及玩家数据；域详细算法留后续批次 |
| Risk | 候选边界或实现与实际平台差异；见AR及源证据 |
| ValidationRequirements | PV-003;PV-004;PV-005;PV-007;PV-008；未执行，研究方向已确认；实施假设仍须P10验证 |
| DecisionStatus | ValidationRequired |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P09第二批附件§1/3明确确认推荐方向；登记2026-12-18T13:56:14+08:00；原文SHA256 5ae22242caadf5a40413a967762abc577a85e81b183b7a30412ea5ef276cad80 |

## ADR-008 Schema与损坏隔离

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-008 |
| Topic | Schema与损坏隔离 |
| Background | 大型魔法RPG、单人Alpha优先及未来多人；本批只研究总体/框架/玩家数据 |
| KnownConstraints | GDD V1.1/AD正式原则、193需求/88Alpha/P07职责和SD01～04保持；不锁NeoForge构建/ModID/包名 |
| Options | 失败给默认值／原数据保全并隔离／全自动猜测迁移 |
| Recommendation | 显式版本迁移，保留原始封套/隔离读写，失败不覆盖成长 |
| Rationale | 平台可能吞反序列化异常；仅业务层try-catch不足 |
| Impact | 总体/模块/平台及玩家数据；域详细算法留后续批次 |
| Risk | 候选边界或实现与实际平台差异；见AR及源证据 |
| ValidationRequirements | PV-008;PV-006；未执行，研究方向已确认；实施假设仍须P10验证 |
| DecisionStatus | ValidationRequired |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P09第二批附件§1/3明确确认推荐方向；登记2026-12-18T13:56:14+08:00；原文SHA256 5ae22242caadf5a40413a967762abc577a85e81b183b7a30412ea5ef276cad80 |

## ADR-009 内容定义重载

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-009 |
| Topic | 内容定义重载 |
| Background | 大型魔法RPG、单人Alpha优先及未来多人；本批只研究总体/框架/玩家数据 |
| KnownConstraints | GDD V1.1/AD正式原则、193需求/88Alpha/P07职责和SD01～04保持；不锁NeoForge构建/ModID/包名 |
| Options | 就地变动／校验后不可变快照发布 |
| Recommendation | 先解析校验再单次切换版本，在途操作保留旧快照或拒绝重试 |
| Rationale | 不能让一半新定义决定同次仪式或施法 |
| Impact | 总体/模块/平台及玩家数据；域详细算法留后续批次 |
| Risk | 候选边界或实现与实际平台差异；见AR及源证据 |
| ValidationRequirements | PV-015;PV-017;PV-018；未执行，研究方向已确认；实施假设仍须P10验证 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P09第二批附件§1/3明确确认推荐方向；登记2026-12-18T13:56:14+08:00；原文SHA256 5ae22242caadf5a40413a967762abc577a85e81b183b7a30412ea5ef276cad80 |

## ADR-010 配置分层

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-010 |
| Topic | 配置分层 |
| Background | 大型魔法RPG、单人Alpha优先及未来多人；本批只研究总体/框架/玩家数据 |
| KnownConstraints | GDD V1.1/AD正式原则、193需求/88Alpha/P07职责和SD01～04保持；不锁NeoForge构建/ModID/包名 |
| Options | 统一COMMON／客户端服务端与数据包分层 |
| Recommendation | 按所有权分层；COMMON不等服务端同步规则；热更受变更分类控制 |
| Rationale | 保护权威规则和RS E1两端整合一致性 |
| Impact | 总体/模块/平台及玩家数据；域详细算法留后续批次 |
| Risk | 候选边界或实现与实际平台差异；见AR及源证据 |
| ValidationRequirements | PV-001;PV-009;PV-015；未执行，研究方向已确认；实施假设仍须P10验证 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P09第二批附件§1/3明确确认推荐方向；登记2026-12-18T13:56:14+08:00；原文SHA256 5ae22242caadf5a40413a967762abc577a85e81b183b7a30412ea5ef276cad80 |

## ADR-011 第三方依赖隔离

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-011 |
| Topic | 第三方依赖隔离 |
| Background | 大型魔法RPG、单人Alpha优先及未来多人；本批只研究总体/框架/玩家数据 |
| KnownConstraints | GDD V1.1/AD正式原则、193需求/88Alpha/P07职责和SD01～04保持；不锁NeoForge构建/ModID/包名 |
| Options | 核心直接依赖全部82／可选端口适配 |
| Recommendation | 仅实际需要适配，外部类型封在兼容层，其余配置/内容复用 |
| Rationale | 最小原创环境不装主82；Curios唯一框架和魔法优先不变 |
| Impact | 总体/模块/平台及玩家数据；域详细算法留后续批次 |
| Risk | 候选边界或实现与实际平台差异；见AR及源证据 |
| ValidationRequirements | PV-014;PV-023;PV-024;PV-026；未执行，研究方向已确认；实施假设仍须P10验证 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P09第二批附件§1/3明确确认推荐方向；登记2026-12-18T13:56:14+08:00；原文SHA256 5ae22242caadf5a40413a967762abc577a85e81b183b7a30412ea5ef276cad80 |

## ADR-012 轻量框架与可测试性

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-012 |
| Topic | 轻量框架与可测试性 |
| Background | 大型魔法RPG、单人Alpha优先及未来多人；本批只研究总体/框架/玩家数据 |
| KnownConstraints | GDD V1.1/AD正式原则、193需求/88Alpha/P07职责和SD01～04保持；不锁NeoForge构建/ModID/包名 |
| Options | 全局单例事件总线／显式接口装配／通用服务容器 |
| Recommendation | 显式注入和局部直接调用，提交后通知只作观察 |
| Rationale | 不默认事件总线、不让监听顺序决定正确性、不引入大型框架 |
| Impact | 总体/模块/平台及玩家数据；域详细算法留后续批次 |
| Risk | 候选边界或实现与实际平台差异；见AR及源证据 |
| ValidationRequirements | PV-001;PV-005;PV-015；未执行，研究方向已确认；实施假设仍须P10验证 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P09第二批附件§1/3明确确认推荐方向；登记2026-12-18T13:56:14+08:00；原文SHA256 5ae22242caadf5a40413a967762abc577a85e81b183b7a30412ea5ef276cad80 |

## ADR-013 经验曲线表达

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-013 |
| Topic | 经验曲线表达 |
| Background | P09第二批四系统详细逻辑架构；以193FR/88Alpha和第一批已确认方向为边界 |
| KnownConstraints | 不新增玩法/职业/基础属性/常规元素；不定经验曲线、属性/魔力/成本数值；100级/十阶及永久成果保持 |
| Options | 逐级表／数学函数／分阶函数／分阶表与函数组合 |
| Recommendation | 建议分阶定义+显式物化逐级阈值快照；可选受限函数在发布时物化并验证 |
| Rationale | 百级十阶覆盖、调参可审计；旧玩家不自动降级，迁移策略待定 |
| Impact | AM002/003/004/005/006/007/008/009/017/018/019/020及协作边界 |
| Risk | 见AR011～020；正确数据流不代表崩溃恢复/实际兼容已经验证 |
| ValidationRequirements | PV-003;PV-004;PV-006;PV-008；本轮未执行 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮新增架构建议，待ChatGPT/负责人审核 |

## ADR-014 原创与原版属性桥接

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-014 |
| Topic | 原创与原版属性桥接 |
| Background | P09第二批四系统详细逻辑架构；以193FR/88Alpha和第一批已确认方向为边界 |
| KnownConstraints | 不新增玩法/职业/基础属性/常规元素；不定经验曲线、属性/魔力/成本数值；100级/十阶及永久成果保持 |
| Options | 独立全套／纯Minecraft Attribute／混合 |
| Recommendation | 建议逐属性声明聚合所有者；原创六属性/MP等自身权威，原版属性只输出自有贡献并由原生聚合 |
| Rationale | 防止读有效值再回写形成反馈，不擅把Armor等同魔法防御 |
| Impact | AM002/003/004/005/006/007/008/009/017/018/019/020及协作边界 |
| Risk | 见AR011～020；正确数据流不代表崩溃恢复/实际兼容已经验证 |
| ValidationRequirements | PV-010;PV-011;PV-024；本轮未执行 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮新增架构建议，待ChatGPT/负责人审核 |

## ADR-015 修饰器计算与来源

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-015 |
| Topic | 修饰器计算与来源 |
| Background | P09第二批四系统详细逻辑架构；以193FR/88Alpha和第一批已确认方向为边界 |
| KnownConstraints | 不新增玩法/职业/基础属性/常规元素；不定经验曲线、属性/魔力/成本数值；100级/十阶及永久成果保持 |
| Options | 监听器各自增减／统一可追踪贡献管线 |
| Recommendation | 建议来源键/修饰器键稳定化，固定值/比例/有限乘区/最终约束分阶段，但具体顺序仅建议 |
| Rationale | 统一replace/removeOwn与缓存修订；不把候选公式当规则 |
| Impact | AM002/003/004/005/006/007/008/009/017/018/019/020及协作边界 |
| Risk | 见AR011～020；正确数据流不代表崩溃恢复/实际兼容已经验证 |
| ValidationRequirements | PV-010;PV-012;PV-024；本轮未执行 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮新增架构建议，待ChatGPT/负责人审核 |

## ADR-016 MP结算与调度

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-016 |
| Topic | MP结算与调度 |
| Background | P09第二批四系统详细逻辑架构；以193FR/88Alpha和第一批已确认方向为边界 |
| KnownConstraints | 不新增玩法/职业/基础属性/常规元素；不定经验曲线、属性/魔力/成本数值；100级/十阶及永久成果保持 |
| Options | 预扣／分段／持续／结算式 |
| Recommendation | 建议受控资源计划及收据，按施法类型选策略；活跃玩家集中调度，未定退款/离线恢复不默认 |
| Rationale | 资源只有AM006写，执行器不能任意改全部资源 |
| Impact | AM002/003/004/005/006/007/008/009/017/018/019/020及协作边界 |
| Risk | 见AR011～020；正确数据流不代表崩溃恢复/实际兼容已经验证 |
| ValidationRequirements | PV-005;PV-012;PV-018；本轮未执行 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮新增架构建议，待ChatGPT/负责人审核 |

## ADR-017 元素反应表达

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-017 |
| Topic | 元素反应表达 |
| Background | P09第二批四系统详细逻辑架构；以193FR/88Alpha和第一批已确认方向为边界 |
| KnownConstraints | 不新增玩法/职业/基础属性/常规元素；不定经验曲线、属性/魔力/成本数值；100级/十阶及永久成果保持 |
| Options | 固定表／有序匹配／条件定义／处理器 |
| Recommendation | 建议类型化有序条件定义+受控效果请求；匹配/附着消耗与战斗结算分离 |
| Rationale | 有限链/深度/去重；稳定复合与实验记录分开，不新增反应表 |
| Impact | AM002/003/004/005/006/007/008/009/017/018/019/020及协作边界 |
| Risk | 见AR011～020；正确数据流不代表崩溃恢复/实际兼容已经验证 |
| ValidationRequirements | PV-015;PV-016;PV-011；本轮未执行 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮新增架构建议，待ChatGPT/负责人审核 |

## ADR-018 元素环境查询

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-018 |
| Topic | 元素环境查询 |
| Background | P09第二批四系统详细逻辑架构；以193FR/88Alpha和第一批已确认方向为边界 |
| KnownConstraints | 不新增玩法/职业/基础属性/常规元素；不定经验曲线、属性/魔力/成本数值；100级/十阶及永久成果保持 |
| Options | 全区块常扫／按需查询／局部索引缓存 |
| Recommendation | 建议维度默认→生物群系→已登记区域/结构修饰，按查询与失效事件更新 |
| Rationale | 普遍魔力保持；可选节点不变普通路线前置；不造动态事件 |
| Impact | AM002/003/004/005/006/007/008/009/017/018/019/020及协作边界 |
| Risk | 见AR011～020；正确数据流不代表崩溃恢复/实际兼容已经验证 |
| ValidationRequirements | PV-019;PV-025；本轮未执行 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮新增架构建议，待ChatGPT/负责人审核 |

## ADR-019 法术可编辑结构

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-019 |
| Topic | 法术可编辑结构 |
| Background | P09第二批四系统详细逻辑架构；以193FR/88Alpha和第一批已确认方向为边界 |
| KnownConstraints | 不新增玩法/职业/基础属性/常规元素；不定经验曲线、属性/魔力/成本数值；100级/十阶及永久成果保持 |
| Options | 线性／AST／DAG／任意回边／结构化控制流 |
| Recommendation | 建议可编辑结构化类型图/树+显式有界Loop区域；数据定义与内部计划分离 |
| Rationale | 模块依赖DAG不等法术完全无环；任意图回边拒绝而有限循环保留 |
| Impact | AM002/003/004/005/006/007/008/009/017/018/019/020及协作边界 |
| Risk | 见AR011～020；正确数据流不代表崩溃恢复/实际兼容已经验证 |
| ValidationRequirements | PV-017;PV-018；本轮未执行 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮新增架构建议，待ChatGPT/负责人审核 |

## ADR-020 法术计划执行与缓存

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-020 |
| Topic | 法术计划执行与缓存 |
| Background | P09第二批四系统详细逻辑架构；以193FR/88Alpha和第一批已确认方向为边界 |
| KnownConstraints | 不新增玩法/职业/基础属性/常规元素；不定经验曲线、属性/魔力/成本数值；100级/十阶及永久成果保持 |
| Options | 直接解释／预解析／动态字节码／预解析缓存 |
| Recommendation | 建议校验后预解析计划与安全解释器；缓存按定义/规则/知识条件版本失效 |
| Rationale | 不执行任意Java/脚本，不把缓存当权限，不要求动态字节码 |
| Impact | AM002/003/004/005/006/007/008/009/017/018/019/020及协作边界 |
| Risk | 见AR011～020；正确数据流不代表崩溃恢复/实际兼容已经验证 |
| ValidationRequirements | PV-017;PV-018;PV-015；本轮未执行 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮新增架构建议，待ChatGPT/负责人审核 |

## ADR-021 法术执行预算

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-021 |
| Topic | 法术执行预算 |
| Background | P09第二批四系统详细逻辑架构；以193FR/88Alpha和第一批已确认方向为边界 |
| KnownConstraints | 不新增玩法/职业/基础属性/常规元素；不定经验曲线、属性/魔力/成本数值；100级/十阶及永久成果保持 |
| Options | 无界运行／仅运行时截断／前置及运行双层 |
| Recommendation | 建议构筑/施法前预算预检+运行时确定性安全守卫，分类反馈 |
| Rationale | 安全不是随机失败/新游戏代价；数值全待P10，不臆设节点上限 |
| Impact | AM002/003/004/005/006/007/008/009/017/018/019/020及协作边界 |
| Risk | 见AR011～020；正确数据流不代表崩溃恢复/实际兼容已经验证 |
| ValidationRequirements | PV-013;PV-017;PV-018;PV-029；本轮未执行 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮新增架构建议，待ChatGPT/负责人审核 |

## ADR-022 施法状态与取消

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-022 |
| Topic | 施法状态与取消 |
| Background | P09第二批四系统详细逻辑架构；以193FR/88Alpha和第一批已确认方向为边界 |
| KnownConstraints | 不新增玩法/职业/基础属性/常规元素；不定经验曲线、属性/魔力/成本数值；100级/十阶及永久成果保持 |
| Options | 统一成功失败／明确业务和技术终态 |
| Recommendation | 建议请求/验证/准备/资源/执行/持续/完成及主动取消/外部中断/拒绝/异常分型 |
| Rationale | 消耗按已选策略及收据核算；不自动退款或引入随机失控 |
| Impact | AM002/003/004/005/006/007/008/009/017/018/019/020及协作边界 |
| Risk | 见AR011～020；正确数据流不代表崩溃恢复/实际兼容已经验证 |
| ValidationRequirements | PV-018;PV-005;PV-008；本轮未执行 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮新增架构建议，待ChatGPT/负责人审核 |

## ADR-023 开放知识关系图

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-023 |
| Topic | 开放知识关系图 |
| Background | P09第二批四系统详细逻辑架构；以193FR/88Alpha和第一批已确认方向为边界 |
| KnownConstraints | 不新增玩法/职业/基础属性/常规元素；不定经验曲线、属性/魔力/成本数值；100级/十阶及永久成果保持 |
| Options | 线性树／全DAG／多入口多类型图 |
| Recommendation | 建议强制与替代前置、概念线索、验证及奖励边分型；只查真实硬锁/可达性 |
| Rationale | 概念网络允许环；OR替代分支存在时不把所有引用合成强制边 |
| Impact | AM002/003/004/005/006/007/008/009/017/018/019/020及协作边界 |
| Risk | 见AR011～020；正确数据流不代表崩溃恢复/实际兼容已经验证 |
| ValidationRequirements | PV-020;PV-021;PV-015；本轮未执行 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮新增架构建议，待ChatGPT/负责人审核 |

## ADR-024 研究条件与实验模型

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-024 |
| Topic | 研究条件与实验模型 |
| Background | P09第二批四系统详细逻辑架构；以193FR/88Alpha和第一批已确认方向为边界 |
| KnownConstraints | 不新增玩法/职业/基础属性/常规元素；不定经验曲线、属性/魔力/成本数值；100级/十阶及永久成果保持 |
| Options | 研究点消耗／任意脚本／受限类型条件组合 |
| Recommendation | 建议AND/OR与数量/文献/知识/样本/设施/个人实践条件的受限表达 |
| Rationale | 研究不失败；技术异常/尚未完成不是随机失败或进度惩罚 |
| Impact | AM002/003/004/005/006/007/008/009/017/018/019/020及协作边界 |
| Risk | 见AR011～020；正确数据流不代表崩溃恢复/实际兼容已经验证 |
| ValidationRequirements | PV-020;PV-021;PV-015；本轮未执行 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮新增架构建议，待ChatGPT/负责人审核 |
