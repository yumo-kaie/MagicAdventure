# 最终十二类架构视图

2026-12-18T15:34:08+08:00｜只有第2视图是静态依赖图；其余是边界、运行调用、数据流或管理关系，不自动创建AMD。

## 1 系统上下文

```mermaid
flowchart LR
  Player --> Client
  Client --> Server
  Server --> CoreMod
  Server --> ThirdPartyMods
  CoreMod --> PersonalData
  CoreMod --> SharedWorld
  Launcher --> Client
```

## 2 总体模块（102活动静态依赖）

```mermaid
flowchart TD
  AM001["AM-001 公共值类型与端口契约"]
  AM002["AM-002 定义与规则快照"]
  AM003["AM-003 玩家档案与持久化端口"]
  AM004["AM-004 等级成长"]
  AM005["AM-005 属性计算与分配"]
  AM006["AM-006 魔力资源"]
  AM007["AM-007 元素与反应"]
  AM008["AM-008 法术定义与执行"]
  AM009["AM-009 研究与知识"]
  AM010["AM-010 职业与技能"]
  AM011["AM-011 装备与物品语义"]
  AM012["AM-012 战斗与伤害"]
  AM013["AM-013 挑战资格与奖励事实"]
  AM014["AM-014 仪式与阶段突破"]
  AM015["AM-015 世界与环境"]
  AM016["AM-016 诅咒契约禁忌扩展"]
  AM017["AM-017 业务用例与一致性协调"]
  AM018["AM-018 网络入口与只读投影"]
  AM019["AM-019 客户端界面与表现"]
  AM020["AM-020 NeoForge平台与装配"]
  AM021["AM-021 第三方可选兼容"]
  AM022["AM-022 测试与诊断"]
  AM002 --> AM001
  AM003 --> AM001
  AM003 --> AM002
  AM004 --> AM001
  AM004 --> AM002
  AM004 --> AM003
  AM005 --> AM001
  AM005 --> AM002
  AM005 --> AM003
  AM005 --> AM004
  AM006 --> AM001
  AM006 --> AM002
  AM006 --> AM003
  AM006 --> AM005
  AM007 --> AM001
  AM007 --> AM002
  AM007 --> AM003
  AM007 --> AM005
  AM008 --> AM001
  AM008 --> AM002
  AM008 --> AM003
  AM008 --> AM006
  AM008 --> AM007
  AM009 --> AM001
  AM009 --> AM002
  AM009 --> AM003
  AM010 --> AM001
  AM010 --> AM002
  AM010 --> AM003
  AM010 --> AM005
  AM010 --> AM009
  AM011 --> AM001
  AM011 --> AM002
  AM011 --> AM003
  AM011 --> AM005
  AM012 --> AM001
  AM012 --> AM002
  AM012 --> AM005
  AM012 --> AM006
  AM012 --> AM007
  AM012 --> AM010
  AM012 --> AM011
  AM013 --> AM001
  AM013 --> AM002
  AM013 --> AM003
  AM014 --> AM001
  AM014 --> AM002
  AM014 --> AM003
  AM014 --> AM004
  AM014 --> AM006
  AM014 --> AM013
  AM015 --> AM001
  AM015 --> AM002
  AM015 --> AM003
  AM016 --> AM001
  AM016 --> AM002
  AM016 --> AM003
  AM016 --> AM006
  AM016 --> AM007
  AM016 --> AM008
  AM017 --> AM001
  AM017 --> AM002
  AM017 --> AM003
  AM017 --> AM004
  AM017 --> AM005
  AM017 --> AM006
  AM017 --> AM008
  AM017 --> AM009
  AM017 --> AM010
  AM017 --> AM011
  AM017 --> AM012
  AM017 --> AM013
  AM017 --> AM014
  AM017 --> AM015
  AM017 --> AM016
  AM018 --> AM001
  AM018 --> AM003
  AM018 --> AM017
  AM019 --> AM001
  AM019 --> AM002
  AM020 --> AM001
  AM020 --> AM002
  AM020 --> AM003
  AM020 --> AM017
  AM020 --> AM018
  AM020 --> AM019
  AM020 --> AM021
  AM020 --> AM022
  AM021 --> AM001
  AM021 --> AM012
  AM021 --> AM013
  AM021 --> AM017
  AM022 --> AM001
  AM022 --> AM002
  AM022 --> AM003
  AM022 --> AM017
  AM008 --> AM009
  AM007 --> AM009
  AM007 --> AM015
  AM006 --> AM015
  AM009 --> AM015
  AM017 --> AM007
```

## 3 服务端与客户端

```mermaid
flowchart LR
  ClientUI[AM-019 CLIENT view] --> Intent[AM-018 request validation]
  Intent --> Usecase[AM-017 orchestration]
  Usecase --> Owner[Domain owners SERVER]
  Owner --> Projection[AM-018 filtered projection]
  Projection --> ClientUI
```

## 4 平台接入

```mermaid
flowchart LR
  Native[NeoForge native APIs] --> Host[AM-020 platform]
  Host --> Boundary[AM-001 neutral ports]
  Host --> Network[AM-018 ingress]
  Host --> Adapters[AM-021 optional adapters]
  Boundary --> Usecases[AM-017]
```

## 5 业务协作

```mermaid
flowchart TD
  AM017[AM-017 narrow usecase] --> AM004[AM-004 growth]
  AM017 --> AM013[AM-013 qualification]
  AM017 --> AM014[AM-014 ritual and stage]
  AM017 --> NativePort[AM-001 item port / AM-020 host]
  AM014 --> CommitReceipt
  CommitReceipt --> AM004
```

## 6 数据所有权（21域）

```mermaid
flowchart LR
  AM003 --> PDD001["PDD-001 档案身份与版本"]
  AM004 --> PDD002["PDD-002 RPG等级及经验"]
  AM013 --> PDD003["PDD-003 阶段挑战资格"]
  AM004 --> PDD004["PDD-004 待结算任务经验池"]
  AM005 --> PDD005["PDD-005 属性分配记录"]
  AM007 --> PDD006["PDD-006 元素亲和及专精"]
  AM006 --> PDD007["PDD-007 当前魔力资源"]
  AM010 --> PDD008["PDD-008 已学职业与专精"]
  AM010 --> PDD009["PDD-009 已学技能和激活配置"]
  AM009 --> PDD010["PDD-010 永久知识与研究"]
  AM008 --> PDD011["PDD-011 个人法术定义及配置"]
  AM008 --> PDD012["PDD-012 法术快捷栏"]
  AM013 --> PDD013["PDD-013 挑战/保底来源记录"]
  AM017 --> PDD014["PDD-014 领取/结算幂等账"]
  AM016 --> PDD015["PDD-015 特殊力量后续状态"]
  AM012 --> PDD016["PDD-016 临时战斗与施法态"]
  AM005 --> PDD017["PDD-017 派生属性缓存"]
  AM015 --> PDD018["PDD-018 世界共享规则与理论引用"]
  AM011 --> PDD019["PDD-019 物品实例状态"]
  AM019 --> PDD020["PDD-020 客户端展示投影"]
  AM014 --> PDD021["PDD-021 成功突破及阶段记录"]
```

## 7 命令与事件

```mermaid
flowchart LR
  Intent --> Validate --> DomainPlan --> ControlledCommit
  ControlledCommit --> Receipt
  Receipt --> ReadOnlyProjection
  Receipt --> CacheInvalidation
  Receipt --> Diagnostics
```

## 8 持久化与恢复

```mermaid
flowchart TD
  RawEnvelope --> VersionGate
  VersionGate --> DecodeCopy --> Validate --> Ready
  VersionGate --> Quarantine
  Validate --> RecoveryCheck
  RecoveryCheck --> Ready
  RecoveryCheck --> Quarantine
  Ready --> DomainCommit --> OperationReceipt
  OperationReceipt --> ConsistentBackupReview
```

## 9 网络同步

```mermaid
sequenceDiagram
  participant C as Client
  participant N as AM018
  participant U as AM017
  C->>N: bounded intent + expected revision
  N->>U: trusted actor + validated intent
  U-->>N: domain result / rejection / recovery
  N-->>C: filtered snapshot or delta
  C->>N: bounded resync on gap
  N-->>C: new authorized baseline
```

## 10 第三方兼容

```mermaid
flowchart LR
  SelectedMods --> AdapterGate[AM-021 existence version side capabilities]
  AdapterGate --> NeutralFact
  NeutralFact --> AM017[AM-017]
  AM017 --> DomainOwners
  AdapterGate --> OptionalDisabled
  AdapterGate --> RequiredBlocked
```

## 11 运行调度

```mermaid
flowchart LR
  PlatformClock[AM-020 clock] --> ManaQueue[AM-006 active players]
  PlatformClock --> SpellQueue[AM-008 active instances]
  PlatformClock --> CombatQueue[AM-012 active states]
  DomainChanges --> AttributeRefresh[AM-005 source diff]
  DomainChanges --> QueryCaches
  SharedBudgetLease --> SpellQueue
  SpellQueue --> BoundedProvenance
```

## 12 开发与测试环境

```mermaid
flowchart LR
  P09Candidate --> ReviewGate
  ReviewGate --> P10PlanOnly
  P10PlanOnly --> FutureAuthorization
  FutureAuthorization --> IsolatedBuild
  IsolatedBuild --> UnitAndPorts
  IsolatedBuild --> GameTestAndPlatform
  IsolatedBuild --> DedicatedAndIntegration
  DedicatedAndIntegration --> FaultAndPerformance
```
