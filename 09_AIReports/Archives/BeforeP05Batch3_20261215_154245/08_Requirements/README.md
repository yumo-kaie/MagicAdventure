# MagicAdventure 功能需求资料入口

版本：V1.1｜更新日期：2026-12-15｜阶段：P05-01～P05-06资料分析｜设计基线仍为V1.0

本目录现交付P05-01～03及本轮P05-04优先级、P05-05全量依赖、P05-06十阶分布的功能分析资料。只维护需求资料；不执行技术选型、Mod筛选、Java开发、工程创建或数值定案。所有原设计文档保持原样。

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
