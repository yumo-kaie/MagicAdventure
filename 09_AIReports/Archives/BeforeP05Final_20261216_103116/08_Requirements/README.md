# MagicAdventure 功能需求资料入口

资料版本：V1.2｜生成时间：2026-12-15 15:42:45 +08:00｜功能矩阵基线：V1.1（193项/28字段，保持不变）｜设计基线：GDD V1.0

本目录保留P05-01～06功能分析，并新增P05-07验收设计与P05-09非功能需求。只维护需求资料；不执行技术选型、Mod筛选、Java开发、工程创建或数值定案。所有原设计文档保持原样。

## 文件与维护关系

| 文件 | 职责 |
| --- | --- |
| [需求概览](RequirementsOverview.md) | 领域职责、统计、来源快照、跨领域关系、检查及进度记录。 |
| [功能需求主记录](FunctionalRequirements.md) | 唯一需求维护主源；每项包含原14列及14个分析字段，共28列，保留13个必需字段。 |
| [CSV矩阵](RequirementsMatrix.csv) | 与主记录逐字段一致的UTF-8 BOM交换视图，Windows常见CSV工具可读取。 |
| [未决事项](OpenIssues.md) | 既有问题、来源缺口、歧义及延期边界，不代替设计决定。 |
| Domains/CORE.md等18份文档 | 按领域展示主记录的完整投影，不能独立修改设计状态或创建第二套编号。 |

后续维护先核对设计决策，再更新主记录，同批同步CSV、领域视图和统计，检查逐字段相同后一起交付。临时不一致时暂停发布，以设计来源和主记录核对，不能择一采用更激进规则。编号分配后永久保留，删除/否决留历史、不复用、不重排。

## 字段与状态约定

| 字段 | 约定 |
| --- | --- |
| 设计状态 | Confirmed已确定；Proposed候选；Pending待确认；Deferred延期；Rejected已否决。状态不表示已开发。 |
| 初步优先级 | P0基础必需、P1核心玩法、P2体验完善、P3辅助可选、P4后续扩展；本轮全部为建议值。 |
| 推荐游玩阶段 | I至X对应既有十阶；全程、终局及后续扩展照原设计使用。推荐不是新增硬锁。 |
| 已知前置依赖 | 以数据/功能/流程/条件/约束/规格六类引用编号；不是技术模块图，不把所有关联当成无条件解锁。 |
| 初步验收条件 | 是需求验收草案；尚未进行游戏内测试。候选仅做评审，Pending需先确认，Deferred仅核验延期范围。 |
| 开发状态 | 本轮均未开发或延期未开发，不声称需求记录已经实现。 |
| 原文定位 | 相对项目根目录路径、行号、章节及原文摘录；完整源文件快照位于概览。 |

## 领域入口

| 领域 | 名称 | 需求数 |
| --- | --- | --- |
| [CORE](Domains/CORE.md) | 核心基础 | 7 |
| [PLAYER](Domains/PLAYER.md) | 玩家管理 | 5 |
| [ATTR](Domains/ATTR.md) | 属性系统 | 8 |
| [LEVEL](Domains/LEVEL.md) | 等级系统 | 7 |
| [RITUAL](Domains/RITUAL.md) | 仪式系统 | 12 |
| [ELEMENT](Domains/ELEMENT.md) | 元素系统 | 12 |
| [CLASS](Domains/CLASS.md) | 职业系统 | 8 |
| [SKILL](Domains/SKILL.md) | 技能系统 | 6 |
| [MAGIC](Domains/MAGIC.md) | 魔力系统 | 7 |
| [SPELL](Domains/SPELL.md) | 法术系统 | 18 |
| [RESEARCH](Domains/RESEARCH.md) | 研究系统 | 15 |
| [CURSE](Domains/CURSE.md) | 诅咒系统 | 13 |
| [CONTRACT](Domains/CONTRACT.md) | 契约与禁忌魔法 | 15 |
| [COMBAT](Domains/COMBAT.md) | 战斗系统 | 10 |
| [EQUIP](Domains/EQUIP.md) | 装备系统 | 9 |
| [WORLD](Domains/WORLD.md) | 世界与探索 | 20 |
| [BOSS](Domains/BOSS.md) | Boss与阶段突破 | 10 |
| [MULTI](Domains/MULTI.md) | 多人系统 | 11 |

## 版本与进度

| 版本 | 日期 | 进度 |
| --- | --- | --- |
| V1.0 | 2026-12-15 | 本轮分类、拆解、编号完成；后续需求评审、参数确认、技术实现均未开始。 |

本轮的P05阶段与旧设计OpenQuestions中的P05问题不是同一编号空间，见[问题清单](OpenIssues.md)RQ-017。需求分类不决定未来代码模块或独立Mod数量。

## 本轮新增分析入口

| 文件 | 职责 |
| --- | --- |
| [RequirementPriorities.md](RequirementPriorities.md) | 193项重要性及理由，和开发顺序分开。 |
| [RequirementDependencies.md](RequirementDependencies.md) | 全量分类关系、语义回指、Alpha/单人/普通路线检查和未验证内容。 |
| [DevelopmentOrder.md](DevelopmentOrder.md) | B0～B7工作包、参考拓扑序和Alpha阶段子范围。 |
| [StageRequirementMapping.md](StageRequirementMapping.md) | 193×12阶段矩阵及十个突破节点潜在软锁检查。 |

本轮版本V1.1：P05-04～06已实际执行静态分析。原V1.0进度行是历史记录，不代表当前仍未开始。编号、设计状态、验收草案与开发状态保持原样；P05-07、P06未执行。

## P05第三批验收与非功能资料

资料版本：V1.2｜生成时间：2026-12-15 15:42:45 +08:00｜功能矩阵基线：V1.1（193项/28字段，保持不变）｜设计基线：GDD V1.0

| 文件 | 用途 |
| --- | --- |
| [AcceptanceCriteria.md](AcceptanceCriteria.md) | 193项功能追踪及完整TC草案。 |
| [TestCaseMatrix.csv](TestCaseMatrix.csv) | 247条未执行用例的逐字段交换视图。 |
| [NonFunctionalRequirements.md](NonFunctionalRequirements.md) | 12领域48项独立NFR，区分已定定性边界与工程候选。 |
| [NonFunctionalRequirementsMatrix.csv](NonFunctionalRequirementsMatrix.csv) | NFR逐字段矩阵；不混入193项功能矩阵。 |
| [Alpha01AcceptanceDraft.md](Alpha01AcceptanceDraft.md) | 严格沿用91项普通Alpha候选，拆分I/II验收子范围与后续保留。 |
| [RequirementBlockers.md](RequirementBlockers.md) | 21个RQ的问题分类、前两阶影响及TC追踪。 |

功能主记录、RequirementsMatrix及Domains原28字段保持V1.1不变；本次增加独立追踪索引，不在功能字段内混入测试或NFR。AcceptanceCriteria与TestCaseMatrix同源同步；NonFunctionalRequirements与其CSV同源同步。三套编号分别维护，不能相互重编号。全部TC/NFR计划未执行，不因本轮静态检查通过而改成已测。

当前资料分析V1.2仅表示P05-07/P05-09已形成文档；P05-08、P05-10和P06未执行。前批P05-04～06的资料静态审核已由用户明确通过，不代表游戏运行或本批成果验收。

## P05-08当前交付范围候选更新

资料版本V1.3｜P05-08范围基线候选｜2026-12-16 09:19:52 +08:00｜GDD V1.0/功能V1.1/验收NFR V1.2原件保持

新增[Alpha01Scope](Alpha01Scope.md)与[范围矩阵](Alpha01ScopeMatrix.csv)、[交付计划](Alpha01DeliveryPlan.md)、[验收基线候选](Alpha01AcceptanceBaseline.md)、[阻塞分析](Alpha01Blockers.md)。本轮193项全部分类，A0/A1/A2共81的D/F闭包81；原91为历史输入，9项建议A3、RITUAL-011建议后续A5。原功能重要性/批次及193/247/48追溯原件保持。

A1主类23、A2主类20；I支持/必需闭包65不等于65项玩家教学。RITUAL-011仅Alpha取舍，经验/突破仪式仍必需。RQ-002四边界及已有待领取线索继续待确认。M0～M7是候选管理，M7是否单人Alpha发布门槛待审。当前不是最终批准，也未进入P05-10/P06。
