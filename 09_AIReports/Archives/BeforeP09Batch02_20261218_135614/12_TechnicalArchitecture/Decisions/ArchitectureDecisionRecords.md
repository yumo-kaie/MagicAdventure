# 架构决策记录

架构研究V0.1｜2026-12-18T11:30:21+08:00｜GDD V1.1 /需求V1.4｜仅P09-01～04，候选架构待审核，未工程/代码/原型/运行

## ADR管理机制

ADR是技术建议主源；结构化字段在ArchitectureDecisionRegister.csv，本文为同ID详细视图。状态允许Proposed/Accepted/ValidationRequired/Deferred/Rejected/Superseded；Accepted须有明确负责人依据，仅表示选择接受，运行验证另列。废弃决策保留原ID并引用新ID；不得用ADR覆盖AD游戏决定。

本批12条：8 Proposed/4 ValidationRequired；Accepted=0，所有实际原型未执行。ValidationRequired表示关键假设不能靠文档批准越过。

## ADR-001 一个主Mod内部模块化

| 字段 | 内容 |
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
| ValidationRequirements | PV-001;PV-014；未执行，用户/ChatGPT架构审核另行确认 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮架构建议，尚未获最终技术方案批准 |

## ADR-002 业务域单一写入所有者

| 字段 | 内容 |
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
| ValidationRequirements | PV-002;PV-008；未执行，用户/ChatGPT架构审核另行确认 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮架构建议，尚未获最终技术方案批准 |

## ADR-003 服务端权威接入边界

| 字段 | 内容 |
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
| ValidationRequirements | PV-009;PV-028；未执行，用户/ChatGPT架构审核另行确认 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮架构建议，尚未获最终技术方案批准 |

## ADR-004 玩家永久数据载体

| 字段 | 内容 |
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
| ValidationRequirements | PV-002;PV-006;PV-008；未执行，用户/ChatGPT架构审核另行确认 |
| DecisionStatus | ValidationRequired |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮架构建议，尚未获最终技术方案批准 |

## ADR-005 死亡与末地返回单一复制路径

| 字段 | 内容 |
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
| ValidationRequirements | PV-002;PV-014；未执行，用户/ChatGPT架构审核另行确认 |
| DecisionStatus | ValidationRequired |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮架构建议，尚未获最终技术方案批准 |

## ADR-006 玩家投影同步

| 字段 | 内容 |
| --- | --- |
| ADRID | ADR-006 |
| Topic | 玩家投影同步 |
| Background | 大型魔法RPG、单人Alpha优先及未来多人；本批只研究总体/框架/玩家数据 |
| KnownConstraints | GDD V1.1/AD正式原则、193需求/88Alpha/P07职责和SD01～04保持；不锁NeoForge构建/ModID/包名 |
| Options | 手动payload／版本特定Attachment同步辅助 |
| Recommendation | 基线预留显式payload；辅助接口可用性另核，不依赖浮动分支 |
| Rationale | 官方1.21.1文档与当前源码能力有差异；最小版本未锁 |
| Impact | 总体/模块/平台及玩家数据；域详细算法留后续批次 |
| Risk | 候选边界或实现与实际平台差异；见AR及源证据 |
| ValidationRequirements | PV-009;PV-014;PV-028；未执行，用户/ChatGPT架构审核另行确认 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮架构建议，尚未获最终技术方案批准 |

## ADR-007 跨对象资源结算

| 字段 | 内容 |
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
| ValidationRequirements | PV-003;PV-004;PV-005;PV-007;PV-008；未执行，用户/ChatGPT架构审核另行确认 |
| DecisionStatus | ValidationRequired |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮架构建议，尚未获最终技术方案批准 |

## ADR-008 Schema与损坏隔离

| 字段 | 内容 |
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
| ValidationRequirements | PV-008;PV-006；未执行，用户/ChatGPT架构审核另行确认 |
| DecisionStatus | ValidationRequired |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮架构建议，尚未获最终技术方案批准 |

## ADR-009 内容定义重载

| 字段 | 内容 |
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
| ValidationRequirements | PV-015;PV-017;PV-018；未执行，用户/ChatGPT架构审核另行确认 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮架构建议，尚未获最终技术方案批准 |

## ADR-010 配置分层

| 字段 | 内容 |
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
| ValidationRequirements | PV-001;PV-009;PV-015；未执行，用户/ChatGPT架构审核另行确认 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮架构建议，尚未获最终技术方案批准 |

## ADR-011 第三方依赖隔离

| 字段 | 内容 |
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
| ValidationRequirements | PV-014;PV-023;PV-024;PV-026；未执行，用户/ChatGPT架构审核另行确认 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮架构建议，尚未获最终技术方案批准 |

## ADR-012 轻量框架与可测试性

| 字段 | 内容 |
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
| ValidationRequirements | PV-001;PV-005;PV-015；未执行，用户/ChatGPT架构审核另行确认 |
| DecisionStatus | Proposed |
| RuntimeValidation | 未执行 |
| DecisionAuthority | 本轮架构建议，尚未获最终技术方案批准 |
