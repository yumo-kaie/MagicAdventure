# 39项ADR正式方向登记

2026-12-18T16:37:55+08:00；35Accepted/4ValidationRequired，004/005/007/008仍需关键原型；完整业务运行验证不因工程加载自动通过。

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
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户第三批附件§1/3确认推荐方向；登记2026-12-18T14:55:53+08:00；附件SHA256 17b45aff70445dbcdc35dd4a67afc3f835ffc0aeef03118f387d9e6b242ca6a9 |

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
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户第三批附件§1/3确认推荐方向；登记2026-12-18T14:55:53+08:00；附件SHA256 17b45aff70445dbcdc35dd4a67afc3f835ffc0aeef03118f387d9e6b242ca6a9 |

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
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户第三批附件§1/3确认推荐方向；登记2026-12-18T14:55:53+08:00；附件SHA256 17b45aff70445dbcdc35dd4a67afc3f835ffc0aeef03118f387d9e6b242ca6a9 |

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
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户第三批附件§1/3确认推荐方向；登记2026-12-18T14:55:53+08:00；附件SHA256 17b45aff70445dbcdc35dd4a67afc3f835ffc0aeef03118f387d9e6b242ca6a9 |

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
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户第三批附件§1/3确认推荐方向；登记2026-12-18T14:55:53+08:00；附件SHA256 17b45aff70445dbcdc35dd4a67afc3f835ffc0aeef03118f387d9e6b242ca6a9 |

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
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户第三批附件§1/3确认推荐方向；登记2026-12-18T14:55:53+08:00；附件SHA256 17b45aff70445dbcdc35dd4a67afc3f835ffc0aeef03118f387d9e6b242ca6a9 |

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
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户第三批附件§1/3确认推荐方向；登记2026-12-18T14:55:53+08:00；附件SHA256 17b45aff70445dbcdc35dd4a67afc3f835ffc0aeef03118f387d9e6b242ca6a9 |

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
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户第三批附件§1/3确认推荐方向；登记2026-12-18T14:55:53+08:00；附件SHA256 17b45aff70445dbcdc35dd4a67afc3f835ffc0aeef03118f387d9e6b242ca6a9 |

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
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户第三批附件§1/3确认推荐方向；登记2026-12-18T14:55:53+08:00；附件SHA256 17b45aff70445dbcdc35dd4a67afc3f835ffc0aeef03118f387d9e6b242ca6a9 |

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
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户第三批附件§1/3确认推荐方向；登记2026-12-18T14:55:53+08:00；附件SHA256 17b45aff70445dbcdc35dd4a67afc3f835ffc0aeef03118f387d9e6b242ca6a9 |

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
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户第三批附件§1/3确认推荐方向；登记2026-12-18T14:55:53+08:00；附件SHA256 17b45aff70445dbcdc35dd4a67afc3f835ffc0aeef03118f387d9e6b242ca6a9 |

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
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户第三批附件§1/3确认推荐方向；登记2026-12-18T14:55:53+08:00；附件SHA256 17b45aff70445dbcdc35dd4a67afc3f835ffc0aeef03118f387d9e6b242ca6a9 |

## ADR-025 职业永久学习与当前激活

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-025 |
| Topic | 职业永久学习与当前激活 |
| Background | P09第三批职业/战斗装备/仪式Boss/兼容架构 |
| KnownConstraints | 193FR/88Alpha/22模块21域保持；补充突破规则已正式澄清，但技术实现仍未验证 |
| Options | 固定单职业／多学永久+当前激活分离 |
| Recommendation | 永久学习独立，单核心与单隐藏槽按原规则，技能配置另验预算 |
| Rationale | 避免数据双权威/重复结算/无依据Boss门槛，优先复用现有规则和第三方 |
| Impact | AM-010/011/012/013/014/015/017/020/021及相应接口 |
| Risk | 见新增AR，未定玩法与实际技术验证分开 |
| ValidationRequirements | PV-010;PV-012;PV-020；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 第四批用户附件§1/3明确批准推荐方向；登记2026-12-18T15:34:08+08:00；SHA256 47611b32c8255c9bef1412cb4cd396989c0eb2dc135a6442bb232eacfa439cc2 |

## ADR-026 统一伤害及原生桥接

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-026 |
| Topic | 统一伤害及原生桥接 |
| Background | P09第三批职业/战斗装备/仪式Boss/兼容架构 |
| KnownConstraints | 193FR/88Alpha/22模块21域保持；补充突破规则已正式澄清，但技术实现仍未验证 |
| Options | 全取消重做／原生单结算+分阶段原创贡献 |
| Recommendation | 按来源阶段明确唯一负责者，原生最终HP一次；魔法/物理和元素分离，顺序公式待定 |
| Rationale | 避免数据双权威/重复结算/无依据Boss门槛，优先复用现有规则和第三方 |
| Impact | AM-010/011/012/013/014/015/017/020/021及相应接口 |
| Risk | 见新增AR，未定玩法与实际技术验证分开 |
| ValidationRequirements | PV-011;PV-016;PV-023；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 第四批用户附件§1/3明确批准推荐方向；登记2026-12-18T15:34:08+08:00；SHA256 47611b32c8255c9bef1412cb4cd396989c0eb2dc135a6442bb232eacfa439cc2 |

## ADR-027 可靠主动防御事实

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-027 |
| Topic | 可靠主动防御事实 |
| Background | P09第三批职业/战斗装备/仪式Boss/兼容架构 |
| KnownConstraints | 193FR/88Alpha/22模块21域保持；补充突破规则已正式澄清，但技术实现仍未验证 |
| Options | 按键动画判定／可信状态及实际结算证据 |
| Recommendation | 能力分级，只有可靠成功信号才触发完美格挡/规避联动；缺口不默认自研动作 |
| Rationale | 避免数据双权威/重复结算/无依据Boss门槛，优先复用现有规则和第三方 |
| Impact | AM-010/011/012/013/014/015/017/020/021及相应接口 |
| Risk | 见新增AR，未定玩法与实际技术验证分开 |
| ValidationRequirements | PV-011;PV-023；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 第四批用户附件§1/3明确批准推荐方向；登记2026-12-18T15:34:08+08:00；SHA256 47611b32c8255c9bef1412cb4cd396989c0eb2dc135a6442bb232eacfa439cc2 |

## ADR-028 韧性控制及治疗护盾

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-028 |
| Topic | 韧性控制及治疗护盾 |
| Background | P09第三批职业/战斗装备/仪式Boss/兼容架构 |
| KnownConstraints | 193FR/88Alpha/22模块21域保持；补充突破规则已正式澄清，但技术实现仍未验证 |
| Options | 复用原生名称／原创类型状态+受控原生桥 |
| Recommendation | 012拥有原创状态，不全接管AI；实效量及来源一次，叠加/衰减政策待定 |
| Rationale | 避免数据双权威/重复结算/无依据Boss门槛，优先复用现有规则和第三方 |
| Impact | AM-010/011/012/013/014/015/017/020/021及相应接口 |
| Risk | 见新增AR，未定玩法与实际技术验证分开 |
| ValidationRequirements | PV-011;PV-026;PV-027；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 第四批用户附件§1/3明确批准推荐方向；登记2026-12-18T15:34:08+08:00；SHA256 47611b32c8255c9bef1412cb4cd396989c0eb2dc135a6442bb232eacfa439cc2 |

## ADR-029 装备实例固定词条与贡献

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-029 |
| Topic | 装备实例固定词条与贡献 |
| Background | P09第三批职业/战斗装备/仪式Boss/兼容架构 |
| KnownConstraints | 193FR/88Alpha/22模块21域保持；补充突破规则已正式澄清，但技术实现仍未验证 |
| Options | 随机重生成／稳定定义和实例组件 |
| Recommendation | 固定词条为主，原生/原创贡献区分，套装来源去重；有限重构边界另审 |
| Rationale | 避免数据双权威/重复结算/无依据Boss门槛，优先复用现有规则和第三方 |
| Impact | AM-010/011/012/013/014/015/017/020/021及相应接口 |
| Risk | 见新增AR，未定玩法与实际技术验证分开 |
| ValidationRequirements | PV-010;PV-024；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 第四批用户附件§1/3明确批准推荐方向；登记2026-12-18T15:34:08+08:00；SHA256 47611b32c8255c9bef1412cb4cd396989c0eb2dc135a6442bb232eacfa439cc2 |

## ADR-030 装备进阶与仪式操作

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-030 |
| Topic | 装备进阶与仪式操作 |
| Background | P09第三批职业/战斗装备/仪式Boss/兼容架构 |
| KnownConstraints | 193FR/88Alpha/22模块21域保持；补充突破规则已正式澄清，但技术实现仍未验证 |
| Options | 多处直接变更／显式计划/来源/恢复 |
| Recommendation | 011/014各拥有规则与计划，017只协调020原生操作及权利收据；不得宣称跨文件原子 |
| Rationale | 避免数据双权威/重复结算/无依据Boss门槛，优先复用现有规则和第三方 |
| Impact | AM-010/011/012/013/014/015/017/020/021及相应接口 |
| Risk | 见新增AR，未定玩法与实际技术验证分开 |
| ValidationRequirements | PV-007;PV-008;PV-022;PV-024；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 第四批用户附件§1/3明确批准推荐方向；登记2026-12-18T15:34:08+08:00；SHA256 47611b32c8255c9bef1412cb4cd396989c0eb2dc135a6442bb232eacfa439cc2 |

## ADR-031 统一挑战与路线化突破

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-031 |
| Topic | 统一挑战与路线化突破 |
| Background | P09第三批职业/战斗装备/仪式Boss/兼容架构 |
| KnownConstraints | 193FR/88Alpha/22模块21域保持；补充突破规则已正式澄清，但技术实现仍未验证 |
| Options | Boss死亡开阶／可信挑战+个人资格+主动路线仪式 |
| Recommendation | Boss/任务事实与个人资格由013；014检查完整AND/OR路线并提交阶段，非Boss路线无默认Boss/材料 |
| Rationale | 避免数据双权威/重复结算/无依据Boss门槛，优先复用现有规则和第三方 |
| Impact | AM-010/011/012/013/014/015/017/020/021及相应接口 |
| Risk | 见新增AR，未定玩法与实际技术验证分开 |
| ValidationRequirements | PV-004;PV-007;PV-026；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 第四批用户附件§1/3明确批准推荐方向；登记2026-12-18T15:34:08+08:00；SHA256 47611b32c8255c9bef1412cb4cd396989c0eb2dc135a6442bb232eacfa439cc2 |

## ADR-032 个人权益贡献及保底

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-032 |
| Topic | 个人权益贡献及保底 |
| Background | P09第三批职业/战斗装备/仪式Boss/兼容架构 |
| KnownConstraints | 193FR/88Alpha/22模块21域保持；补充突破规则已正式澄清，但技术实现仍未验证 |
| Options | 末击或队伍全授／实际贡献与个人权益 |
| Recommendation | 缩放/个人资格/战利品资格分开；随机结果持久化不重抽；阈值/归属/兑换参数待定 |
| Rationale | 避免数据双权威/重复结算/无依据Boss门槛，优先复用现有规则和第三方 |
| Impact | AM-010/011/012/013/014/015/017/020/021及相应接口 |
| Risk | 见新增AR，未定玩法与实际技术验证分开 |
| ValidationRequirements | PV-005;PV-026;PV-027；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 第四批用户附件§1/3明确批准推荐方向；登记2026-12-18T15:34:08+08:00；SHA256 47611b32c8255c9bef1412cb4cd396989c0eb2dc135a6442bb232eacfa439cc2 |

## ADR-033 可选能力适配与降级

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-033 |
| Topic | 可选能力适配与降级 |
| Background | P09第三批职业/战斗装备/仪式Boss/兼容架构 |
| KnownConstraints | 193FR/88Alpha/22模块21域保持；补充突破规则已正式澄清，但技术实现仍未验证 |
| Options | 全项目硬依赖／中立能力+条件装配 |
| Recommendation | 内容配置优先，必要时可选版本适配；双端类隔离；核心必需能力缺失必须阻塞不静默降级 |
| Rationale | 避免数据双权威/重复结算/无依据Boss门槛，优先复用现有规则和第三方 |
| Impact | AM-010/011/012/013/014/015/017/020/021及相应接口 |
| Risk | 见新增AR，未定玩法与实际技术验证分开 |
| ValidationRequirements | PV-001;PV-014;PV-023;PV-024；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 第四批用户附件§1/3明确批准推荐方向；登记2026-12-18T15:34:08+08:00；SHA256 47611b32c8255c9bef1412cb4cd396989c0eb2dc135a6442bb232eacfa439cc2 |

## ADR-034 任务及脚本权威边界

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-034 |
| Topic | 任务及脚本权威边界 |
| Background | P09第三批职业/战斗装备/仪式Boss/兼容架构 |
| KnownConstraints | 193FR/88Alpha/22模块21域保持；补充突破规则已正式澄清，但技术实现仍未验证 |
| Options | 脚本并列RPG真值／可信意图接入原创域 |
| Recommendation | FTB团队任务/个人领取分开，KubeJS/LootJS仅内容配置或受控意图，原域唯一永久权威 |
| Rationale | 避免数据双权威/重复结算/无依据Boss门槛，优先复用现有规则和第三方 |
| Impact | AM-010/011/012/013/014/015/017/020/021及相应接口 |
| Risk | 见新增AR，未定玩法与实际技术验证分开 |
| ValidationRequirements | PV-005;PV-007;PV-020;PV-026；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 第四批用户附件§1/3明确批准推荐方向；登记2026-12-18T15:34:08+08:00；SHA256 47611b32c8255c9bef1412cb4cd396989c0eb2dc135a6442bb232eacfa439cc2 |

## ADR-035 网络协议与私有版本投影

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-035 |
| Topic | 网络协议与私有版本投影 |
| Background | P09-13/14网络/性能/扩展综合分析 |
| KnownConstraints | 沿已确认34ADR/ACR001、193FR/88Alpha及P09-11-DC-01，未定指标不批准 |
| Options | 全档广播／仅事件／域快照+增量+显式意图 |
| Recommendation | 推荐按域初始快照/增量、会话修订和权限视图；有限类型意图，经服务端最终校验；注册名/数字协议值未锁 |
| Rationale | 避免并列权威/不可观测失败/越权与规模风险，最小真实用途优先 |
| Impact | AM002/003/008/017/018/019/020/021/022及相关域 |
| Risk | 见AR031～036，实际线程/同步/恢复/容量未验证 |
| ValidationRequirements | PV-009;PV-028；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P10第一批附件§1/3正式批准；登记2026-12-18T16:37:55+08:00；SHA256 77f8956d0da24ba713785cdd42be1219866398a7044f83116786386f2d4f272a |

## ADR-036 分域活跃调度与层级预算

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-036 |
| Topic | 分域活跃调度与层级预算 |
| Background | P09-13/14网络/性能/扩展综合分析 |
| KnownConstraints | 沿已确认34ADR/ACR001、193FR/88Alpha及P09-11-DC-01，未定指标不批准 |
| Options | 每对象Tick／全局超级Tick／分域活跃队列混合 |
| Recommendation | 推荐状态触发/活跃队列/有限周期混合；法术实例-玩家-并发-服务器预算共同约束，域资源分权 |
| Rationale | 避免并列权威/不可观测失败/越权与规模风险，最小真实用途优先 |
| Impact | AM002/003/008/017/018/019/020/021/022及相关域 |
| Risk | 见AR031～036，实际线程/同步/恢复/容量未验证 |
| ValidationRequirements | PV-013;PV-018;PV-029；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P10第一批附件§1/3正式批准；登记2026-12-18T16:37:55+08:00；SHA256 77f8956d0da24ba713785cdd42be1219866398a7044f83116786386f2d4f272a |

## ADR-037 缓存所有权及生命周期

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-037 |
| Topic | 缓存所有权及生命周期 |
| Background | P09-13/14网络/性能/扩展综合分析 |
| KnownConstraints | 沿已确认34ADR/ACR001、193FR/88Alpha及P09-11-DC-01，未定指标不批准 |
| Options | 全局共享对象缓存／分域带版本只读缓存 |
| Recommendation | 各缓存显式所有者/键/容量/失效/清理；实体引用不跨生命周期，清缓存不删成长 |
| Rationale | 避免并列权威/不可观测失败/越权与规模风险，最小真实用途优先 |
| Impact | AM002/003/008/017/018/019/020/021/022及相关域 |
| Risk | 见AR031～036，实际线程/同步/恢复/容量未验证 |
| ValidationRequirements | PV-008;PV-015;PV-019;PV-028;PV-029；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P10第一批附件§1/3正式批准；登记2026-12-18T16:37:55+08:00；SHA256 77f8956d0da24ba713785cdd42be1219866398a7044f83116786386f2d4f272a |

## ADR-038 受限扩展及定义清单

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-038 |
| Topic | 受限扩展及定义清单 |
| Background | P09-13/14网络/性能/扩展综合分析 |
| KnownConstraints | 沿已确认34ADR/ACR001、193FR/88Alpha及P09-11-DC-01，未定指标不批准 |
| Options | 全自定义Registry／任意脚本／普通定义+原生对象+可信处理器 |
| Recommendation | 普通业务定义用版本清单，需原生注册对象才登记；处理器/条件扩展不能绕资源权限和预算，沿ADR009原子发布 |
| Rationale | 避免并列权威/不可观测失败/越权与规模风险，最小真实用途优先 |
| Impact | AM002/003/008/017/018/019/020/021/022及相关域 |
| Risk | 见AR031～036，实际线程/同步/恢复/容量未验证 |
| ValidationRequirements | PV-015;PV-017;PV-020；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P10第一批附件§1/3正式批准；登记2026-12-18T16:37:55+08:00；SHA256 77f8956d0da24ba713785cdd42be1219866398a7044f83116786386f2d4f272a |

## ADR-039 测试分层与诊断证据

| 字段 | 记录 |
| --- | --- |
| ADRID | ADR-039 |
| Topic | 测试分层与诊断证据 |
| Background | P09-13/14网络/性能/扩展综合分析 |
| KnownConstraints | 沿已确认34ADR/ACR001、193FR/88Alpha及P09-11-DC-01，未定指标不批准 |
| Options | 只看静态DAG／仅GameTest／多层证据分离 |
| Recommendation | 单元/端口/编解码/GameTest/平台/专项/独立服/多人/故障/性能分层，操作收据与脱敏诊断可追溯，不把计划当结果 |
| Rationale | 避免并列权威/不可观测失败/越权与规模风险，最小真实用途优先 |
| Impact | AM002/003/008/017/018/019/020/021/022及相关域 |
| Risk | 见AR031～036，实际线程/同步/恢复/容量未验证 |
| ValidationRequirements | PV-001;PV-007;PV-008;PV-014;PV-029；未执行 |
| DecisionStatus | Accepted |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 用户P10第一批附件§1/3正式批准；登记2026-12-18T16:37:55+08:00；SHA256 77f8956d0da24ba713785cdd42be1219866398a7044f83116786386f2d4f272a |

