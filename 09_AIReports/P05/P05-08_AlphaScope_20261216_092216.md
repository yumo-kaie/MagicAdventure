# P05-08 Alpha 0.1开发范围分析正式执行报告

资料版本V1.3｜P05-08范围基线候选｜2026-12-16 09:22:16 +08:00｜GDD V1.0/功能V1.1/验收NFR V1.2原件保持

## 1. 任务名称及编号

P05-08：Alpha 0.1开发范围分析及交付边界规划。成果为供ChatGPT和项目负责人审核的候选基线。

## 2. 执行时间

本次续作与报告最终校验时间：2026-12-16 09:22:16 +08:00（Asia/Shanghai）。前次会话已有读取与临时分析草稿，但尚未生成本阶段交付文件；本报告按本次实际文件复核和落盘结果编制，不补造前次精确起止时间。

## 3. 执行范围

覆盖193项功能的交付主分类、附加标签、基础/I/II/突破/可选/后续子范围，M0～M7里程碑，247 TC与48 NFR适用子范围及21个RQ阻塞矩阵。保留原功能重要性、开发批次及全部编号。没有实际游戏测试、技术选型或最终批准。

## 4. 读取的项目文件

重新读取AGENTS、README、GDD、项目管理与系统设计、十阶规划、18领域需求、各需求/优先级/依赖/开发顺序/验收/NFR/阻塞文件及既有AI报告；检查当前76项ZIP与磁盘内容逐字节一致。当前活动资料读取清单如下（历史Before快照不作为当前设计决策）。

- `00_ProjectManagement/DevelopmentRoadmap.md`
- `00_ProjectManagement/FutureExpansion.md`
- `00_ProjectManagement/OpenQuestions.md`
- `00_ProjectManagement/ProjectOverview.md`
- `00_ProjectManagement/SystemDependencies.md`
- `00_ProjectManagement/VersionHistory.md`
- `01_GameDesign/01_Worldview/Worldview.md`
- `01_GameDesign/02_ElementSystem/ElementSystem.md`
- `01_GameDesign/03_ClassSystem/ClassSystem.md`
- `01_GameDesign/04_CurseSystem/CurseSystem.md`
- `01_GameDesign/05_ContractSystem/ContractSystem.md`
- `01_GameDesign/06_MagicResearch/MagicResearch.md`
- `01_GameDesign/07_SpellSystem/SpellSystem.md`
- `01_GameDesign/08_PlayerGrowth/PlayerGrowth.md`
- `01_GameDesign/09_CombatEquipment/CombatEquipment.md`
- `01_GameDesign/10_WorldExploration/WorldExploration.md`
- `02_ProgressionDesign/Multiplayer.md`
- `02_ProgressionDesign/ProgressionDesign.md`
- `08_Requirements/AcceptanceCriteria.md`
- `08_Requirements/Alpha01AcceptanceDraft.md`
- `08_Requirements/DevelopmentOrder.md`
- `08_Requirements/Domains/ATTR.md`
- `08_Requirements/Domains/BOSS.md`
- `08_Requirements/Domains/CLASS.md`
- `08_Requirements/Domains/COMBAT.md`
- `08_Requirements/Domains/CONTRACT.md`
- `08_Requirements/Domains/CORE.md`
- `08_Requirements/Domains/CURSE.md`
- `08_Requirements/Domains/ELEMENT.md`
- `08_Requirements/Domains/EQUIP.md`
- `08_Requirements/Domains/LEVEL.md`
- `08_Requirements/Domains/MAGIC.md`
- `08_Requirements/Domains/MULTI.md`
- `08_Requirements/Domains/PLAYER.md`
- `08_Requirements/Domains/RESEARCH.md`
- `08_Requirements/Domains/RITUAL.md`
- `08_Requirements/Domains/SKILL.md`
- `08_Requirements/Domains/SPELL.md`
- `08_Requirements/Domains/WORLD.md`
- `08_Requirements/FunctionalRequirements.md`
- `08_Requirements/NonFunctionalRequirements.md`
- `08_Requirements/NonFunctionalRequirementsMatrix.csv`
- `08_Requirements/OpenIssues.md`
- `08_Requirements/README.md`
- `08_Requirements/RequirementBlockers.md`
- `08_Requirements/RequirementDependencies.md`
- `08_Requirements/RequirementPriorities.md`
- `08_Requirements/RequirementsMatrix.csv`
- `08_Requirements/RequirementsOverview.md`
- `08_Requirements/StageRequirementMapping.md`
- `08_Requirements/TestCaseMatrix.csv`
- `09_AIReports/Archives/AGENTS_BeforeAIReports_20261215_143537.md`
- `09_AIReports/Archives/AIHandoffSetup_20261215_143537.md`
- `09_AIReports/Archives/P05Batch2_Execution_20261215_145956.md`
- `09_AIReports/Archives/P05Batch3_Execution_20261215_154245.md`
- `09_AIReports/CurrentStatus.md`
- `09_AIReports/LatestReport.md`
- `09_AIReports/P04/P04_InitializationReview_20261215_143537.md`
- `09_AIReports/P05/P05-01_DomainClassification_20261215_143537.md`
- `09_AIReports/P05/P05-02_FunctionalDecomposition_20261215_143537.md`
- `09_AIReports/P05/P05-03_UniqueIdentifiers_20261215_143537.md`
- `09_AIReports/P05/P05-04_PriorityAnalysis_20261215_145956.md`
- `09_AIReports/P05/P05-04_PriorityAnalysis_Status_20261215_143537.md`
- `09_AIReports/P05/P05-05_DependencyAnalysis_20261215_145956.md`
- `09_AIReports/P05/P05-05_DependencyAnalysis_Status_20261215_143537.md`
- `09_AIReports/P05/P05-06_TierDistribution_20261215_145956.md`
- `09_AIReports/P05/P05-06_TierDistribution_Status_20261215_143537.md`
- `09_AIReports/P05/P05-07_AcceptanceCriteria_20261215_154245.md`
- `09_AIReports/P05/P05-09_NonFunctionalRequirements_20261215_154245.md`
- `09_AIReports/PackageManifest.md`
- `09_AIReports/PendingDecisions.md`
- `09_AIReports/README.md`
- `AGENTS.md`
- `MagicAdventure_GDD_V1.0.md`
- `README.md`
- `WorkHandoff.md`

原审核包SHA-256：`494391bdc4bdbf00b01d94ffee6639ea3f2ed3ab295fd58167712f489b291306`。

## 5. 新建及修改的文件

本次主交付新建6份（另保留最终校验前的同阶段报告09_AIReports/P05/P05-08_AlphaScope_20261216_091952.md，共7份新增资料）：

- `08_Requirements/Alpha01Scope.md`
- `08_Requirements/Alpha01ScopeMatrix.csv`
- `08_Requirements/Alpha01DeliveryPlan.md`
- `08_Requirements/Alpha01AcceptanceBaseline.md`
- `08_Requirements/Alpha01Blockers.md`
- `09_AIReports/P05/P05-08_AlphaScope_20261216_092216.md`

更新9份：

- `08_Requirements/README.md`
- `08_Requirements/RequirementsOverview.md`
- `08_Requirements/OpenIssues.md`
- `08_Requirements/Alpha01AcceptanceDraft.md`
- `09_AIReports/README.md`
- `09_AIReports/CurrentStatus.md`
- `09_AIReports/LatestReport.md`
- `09_AIReports/PendingDecisions.md`
- `09_AIReports/PackageManifest.md`

重建：`09_AIReports/P05_CurrentReview.zip`。修改前9份文件及76项旧包全部原样备份于`09_AIReports/Archives/BeforeP05Scope_20261216_091952`，附SnapshotManifest。原始GDD/专题/功能矩阵/领域文档/TC/NFR及已有历史报告不改。

## 6. 实际完成的工作

已执行：全部功能交付分类及子范围分析、原91项取舍追踪、8个里程碑、验收执行分类和阻塞分析、报告维护及审核包生成。已验证：编号/引用/字段同步、D/F无环与闭包、原件哈希不变、CSV编码、ZIP CRC/条目/哈希和LatestReport副本一致性。已验收：按用户陈述记录P05-04～06及P05-07/09通过先前文档和静态结构审核；本轮P05-08候选尚待审核，未获负责人最终批准；游戏运行与NFR验证均未执行。

## 7. 功能需求数量统计

原193项/193唯一编号/18领域/28字段保持，原TC247条/19字段、NFR48项/14字段保持原字节及未执行状态。独立AS范围193行/27字段；AV仅引用已有247 TC和48 NFR，不增加测试或功能。21个RQ全部保留；AD-01～11仅管理审核事项，不混入RQ或功能。

| 主分类 | 含义 | 数量 |
| --- | --- | --- |
| A0 | 基础支持 | 38 |
| A1 | 第一阶必需功能 | 23 |
| A2 | 第二阶必需功能 | 20 |
| A3 | 可选及体验完善 | 25 |
| A4 | 多人验证及合作适配 | 8 |
| A5 | 后续阶段或延期 | 49 |
| A6 | 规格阻塞待确认 | 30 |

## 8. 各功能领域统计

| 功能领域 | 原功能数 | 普通必交付候选数 |
| --- | --- | --- |
| CORE：核心基础 | 7 | 6 |
| PLAYER：玩家管理 | 5 | 4 |
| ATTR：属性系统 | 8 | 3 |
| LEVEL：等级系统 | 7 | 4 |
| RITUAL：仪式系统 | 12 | 8 |
| ELEMENT：元素系统 | 12 | 6 |
| CLASS：职业系统 | 8 | 2 |
| SKILL：技能系统 | 6 | 4 |
| MAGIC：魔力系统 | 7 | 4 |
| SPELL：法术系统 | 18 | 8 |
| RESEARCH：研究系统 | 15 | 8 |
| CURSE：诅咒系统 | 13 | 0 |
| CONTRACT：契约与禁忌魔法 | 15 | 0 |
| COMBAT：战斗系统 | 10 | 7 |
| EQUIP：装备系统 | 9 | 3 |
| WORLD：世界与探索 | 20 | 6 |
| BOSS：Boss与阶段突破 | 10 | 8 |
| MULTI：多人系统 | 11 | 0 |

## 9. 各设计状态统计

| 设计状态 | 数量 |
| --- | --- |
| Confirmed | 157 |
| Proposed | 17 |
| Pending | 13 |
| Deferred | 6 |


81项普通必交付候选均Confirmed；30项Proposed/Pending列A6，6项Deferred保留A5。设计确认与Alpha范围批准属于不同维度。

## 10. 各优先级统计

| 原重要性建议 | 数量 |
| --- | --- |
| P0（建议） | 37 |
| P1（建议） | 98 |
| P2（建议） | 18 |
| P3（建议） | 34 |
| P4（建议） | 6 |


P0～P4与B0～B7原字段、开发顺序文件不修改；A0～A6是交付分类，M0～M7是候选里程碑，不视为技术架构。

## 11. 功能依赖检查结果

359条分类关系保持：D85/F106/W15/O16/C70/S67。无无效ID、自引用，数据及功能依赖合并图无环。原91候选闭包91；本轮A0/A1/A2共81项、D/F闭包81，无CURSE/CONTRACT/MULTI/隐藏职业/Deferred/RITUAL-011硬前置。A0+A1为61项，I阶段原图闭包65，额外4项RESEARCH-001/002、SKILL-001、SPELL-004只取数据/基础提供子集，不转为I完整玩法。跨阶段标签142项；原功能级无环并不证明实际内容无卡死。

## 12. 需求编号一致性检查

193功能编号及全部原字段逐字节不变；193 AS与原FR一一对应；247 TC、48 NFR全部唯一且有效；所有新范围关联TC/NFR/RQ均引用已有记录。未重编号、未新建玩法需求。

## 13. 文档与需求矩阵一致性检查

Alpha01Scope.md的193组27字段与新CSV完全一致；CSV为UTF-8 BOM/CRLF，可由Windows Import-Csv读取。Alpha01AcceptanceBaseline逐条收录247 TC和48 NFR分类，源状态不变。新范围、计划、阻塞、汇总与报告统计一致。原91及旧Alpha草案保留为历史输入，并明确当前交付子范围候选入口。当前审核包83项，82项列SHA-256，清单自身不自哈希；CRC、实际文件清单与各条目字节一致。

## 14. 发现的设计冲突

没有擅自解决既有冲突。保留RQ-008固定词条与有限重构关系、RQ-020核心与隐藏槽关系、RQ-021界面并存关系等。旧资料曾把自由仪式列原91输入且在II验证，本轮按最新指令建议RITUAL-011转A5，不改变完整游戏规则。RQ-014历史“采用2～4小时”与候选口径，以最新明确指令保持仅候选预算；历史原文不覆盖。RQ-002现有“暂存/待领取”均为候选线索，未发现足以确定采用方案及顺序的决策原件。

## 15. 待确认事项

21个RQ继续追溯；具体影响与最小子集见Alpha01Blockers。M0重点审核普通81项/25项可选取舍、前两阶现有角色学派技能子集、当期参数与转换四边界、挑战和关键物品保底、II研究与模块子集、操作和脱战边界、可选力量安全、M7是否为发布门槛。AD-01～11给出最小决策清单，未生成最终方案。

| 审核记录 | 主题 | 最小需要明确 | 关联RQ | 时点 |
| --- | --- | --- | --- | --- |
| AD-01 | 候选范围与模式取舍 | 审核81项普通必交付子范围、25项A3取舍及RITUAL-011后续建议；不是整项批准 | RQ-010 | M0 |
| AD-02 | 前两阶既有角色/学派/技能清单 | 只确认初始方向、II核心和技能子集，不补职业或要求全集 | RQ-004；RQ-016 | M0/M1/M4前 |
| AD-03 | 1–20经验和基础战斗数值口径 | 当前曲线、I/II比例、属性/HP/MP/基础伤害及必要预算，不定100级全集 | RQ-001；RQ-003；RQ-005 | 对应M1～M5前 |
| AD-04 | 封顶直接奖励与转换四边界 | 区分任务溢出、转换可用输入、突破后领取顺序、异常保护；检查关键物品互锁 | RQ-002 | M3/M5前 |
| AD-05 | 两阶挑战和保底来源 | 合法Boss或同难度任务、本阶必要物品与资格、保底领取，不筛Mod | RQ-009 | M3/M5前 |
| AD-06 | II研究/符文/模块子集 | 文献样本、基础台、验证条件、当期媒介与串联修饰成本上限；无需自由仪式 | RQ-005；RQ-006；RQ-012 | M4前 |
| AD-07 | 当期操作和状态边界 | 格挡/闪避/完美格挡/反制、脱战配置及必要入口；不选UI架构或新费用 | RQ-019；RQ-021 | M2/M4前 |
| AD-08 | 可选诅咒/契约安全交付 | 选择有完整确认代价和安全的子范围，或将其Alpha交付延后待审；不能删完整游戏自选权 | RQ-007 | 相应可选内容纳入前 |
| AD-09 | 多人范围与发布门槛 | 确认M7是否单人Alpha强制门槛，再确认合作贡献/奖励/重连语义 | RQ-011；RQ-013 | M0取舍，M7前细化 |
| AD-10 | 当期装备与原版死亡行为 | 基础固定装备/专属收益和原版损失/遗留物子集；不前置七品质或重构 | RQ-008；RQ-018 | 对应内容开发前 |
| AD-11 | 质量档和未来判据 | 实际内容/设备档与观测口径，量化阈值待测；32GB不等同最低配置 | RQ-013 | M0规划/M6执行前 |

## 16. 未完成事项

本轮Alpha候选最终批准未完成；P05-10、P06未执行。前两阶实际内容/参数与技术实现未完成；247 TC及48 NFR验证未执行；完整十阶/全部职业元素/高阶法则不属于Alpha本次交付。没有新增Mod清单、Java代码、工程、依赖或最低硬件。M7与可选诅咒/契约交付取舍仍待确认。

## 17. 执行过程中遇到的问题

前次工作停留临时草稿，续作按实际原件重检而非假定已完成。功能级依赖并不区分跨阶段子集，若整体照搬会把I数据支持扩大成研究/编辑器完整体验；已分栏并保留65/81的不同口径。现有任务待领取顺序没有已确认规则，也没有针对最终未知方案的完整专用测试，不能以转换重试测试冒充待领取验收；TC-LEVEL-006-01记录阻塞。历史P04报告为补录，精确原执行时间仍未知。无文件访问权限阻塞。

## 18. 后续工作建议

由用户将本次审核ZIP上传ChatGPT，先审核P05-08候选及AD最小清单；收到明确意见后再维护对应文档。先确认I/II必要子集，无需一次定完100级所有参数。完成本任务后停止，不自动进入P05-10或P06。

## 19. Alpha交付及验收细分统计

| 附加标签 | 唯一功能数 |
| --- | --- |
| II阶段重点 | 33 |
| I仅基础提供子集 | 4 |
| I基础或必需子范围 | 61 |
| I阶段重点 | 22 |
| 不等于经验或突破仪式 | 1 |
| 原91分析输入 | 91 |
| 原91范围调整建议 | 10 |
| 原Deferred | 6 |
| 可选体验 | 25 |
| 可选规格 | 4 |
| 后续保留 | 49 |
| 后续规格 | 4 |
| 多人单列 | 11 |
| 普通必交付候选 | 81 |
| 特殊路线非强制 | 28 |
| 突破相关 | 10 |
| 自由仪式后续 | 1 |
| 跨阶段分栏 | 142 |
| 需子规格确认 | 151 |
| 静态规则约束 | 11 |

| 执行分类 | TC数量 | NFR数量 |
| --- | --- | --- |
| T0 Alpha必需执行候选 | 99 | 23 |
| T1 可选执行 | 29 | 2 |
| T2 多人执行（M7待确认） | 15 | 7 |
| T3 静态规则检查 | 11 | 10 |
| T4 规格阻塞待确认 | 32 | 1 |
| T5 后续阶段执行 | 61 | 5 |

A1主类23项、A2主类20项；第一阶阶段重点22项、第二阶阶段重点33项是重叠标签，不能相加当需求总数。81项包含基础支持，不能称为81项教学；65项为第一阶支持闭包。A3共25项，A4共8项；另11项带多人单列标签（含规格待定及后续），不反向阻塞单人。A5共49项，其中6项原Deferred。142项跨阶段记录均有基础/I/II/突破/可选/后续与TC/NFR分栏。全部193项已建立范围追踪，无漏项。

TC主执行分类：99必需候选、29可选、15多人、11静态、32规格阻塞、61后续；NFR为23必需候选、2可选、7多人、10静态、1规格阻塞、5后续。不同类型均可能有进一步参数阻塞；静态分类是未来验收方式，不表示已执行这些游戏断言。NFR保留16已确定定性边界/32候选工程指标；没有新确定量化阈值。所有长期用例仅选I/II适用断言，不要求完整长期TC全部通过。

I风险：关键奖励与封顶经验互锁、物品锁在下一阶、错误强制完整研究/多学派；II风险：研究产出反作自身前置、20突破依赖III内容、将唯一反应/职业设为必过解。共同风险：普通路线依赖可选力量/主线/NPC/节点/多人、预览过期或中断重复扣除。均记录为待审风险，未称实际已发生或已通过运行验证。

| 里程碑 | 交付主题 | 候选范围 | 边界/未完成 | 相关功能 |
| --- | --- | --- | --- | --- |
| M0 | Alpha规格确认及基础准备 | 审核A0～A6、当期已有内容和RQ子集；确认基础转换入口、可选取舍及M7门槛 | 本轮只形成候选，批准仍待负责人；不要求100级所有参数 | CORE-006；LEVEL-005；LEVEL-006；CLASS-007；SKILL-006；SPELL-017 |
| M1 | 基础数据、角色、属性、等级 | 个人记录、初始方向/元素、六属性、HP/MP/等级与资格语义 | 不选择存储/Java架构，不把记录支持变I教学 | PLAYER-001；PLAYER-002；ATTR-001；ATTR-002；LEVEL-001；LEVEL-002 |
| M2 | 基础魔力、施法、战斗及装备 | 已有预设、媒介、普通施法、攻击格挡闪避、固定基础装备和简单探索 | 不要求II编辑器、高级战斗、复杂反应或完整七品质 | MAGIC-001；MAGIC-002；SPELL-001；COMBAT-001；COMBAT-002；COMBAT-003；EQUIP-001；WORLD-008 |
| M3 | 第一阶完整成长闭环 | I经验转换、预览、资源一致、10级有效挑战/保底/仪式与II交接 | 以M0相关规格和本阶可得物品为条件；2–4小时仅候选 | RITUAL-001；RITUAL-006；BOSS-001；BOSS-003；BOSS-005；RITUAL-010 |
| M4 | 第二阶研究、符文和法术创造 | 基础知识网络、文献样本、关键验证、符文、改造/简单创造和基础串联修饰 | 不含自由仪式编辑、V高级设施、VI循环转换、全职业或全试炼 | RESEARCH-001；RESEARCH-002；RESEARCH-007；RESEARCH-012；SPELL-002；SPELL-003；SPELL-004 |
| M5 | 第二阶完整成长及突破 | II仪式、亲和反应/学派技能基础、完美格挡反制、遗迹地下城、20级突破与III状态交接 | 不要求开发III内容；是否即时升21/领取顺序仍受RQ-002 | ELEMENT-004；ELEMENT-007；CLASS-002；SKILL-003；COMBAT-004；COMBAT-005；BOSS-001；RITUAL-010 |
| M6 | 联合测试、存档安全及稳定性验证 | 已选I/II用例子范围、死亡永久记录、资源/保存异常和质量观测 | 全部当前未执行；不将候选FPS/TPS等写为固定阈值 | PLAYER-003；RESEARCH-008；RITUAL-006；BOSS-004 |
| M7 | 多人适配及合作验证 | 前两阶个人隔离、允许共享、有效贡献/关键奖励、重连与重试 | 是否单人Alpha强制发布门槛待确认；不前置M1～M6单人开发，不要求终局重构 | MULTI-002；MULTI-003；MULTI-004；MULTI-005；MULTI-006；MULTI-009；MULTI-010 |


## 20. 最终静态校验修正记录

2026-12-16 09:19:52 +08:00的首版报告在领域明细表中使用英文领域代码匹配带中文标签的原字段，导致普通候选领域数错误显示0；总数81及范围矩阵正确。最终独立核对发现后，改为直接按原领域字段统计，本报告明细合计81。首版时间戳报告原字节保留，仅作为最终校验前历史；LatestReport完整同步本份最新报告。没有修改功能范围、分类、编号或游戏规则。

再次修改前的活动状态文件、阻塞表标题及82文件审核包完整归档于`09_AIReports/Archives/BeforeP05ScopeVerification_20261216_092216`；最初76文件审核包仍保存在BeforeP05Scope_20261216_091952。当前83文件包包括两份本阶段时间戳报告，审阅时以本报告为最新；早期报告的82项清单属于当时快照。阻塞表“主题”更正为“原始问题来源”，数据内容未变。全量引用、193行27字段Markdown/CSV一致性、Windows CSV读取、原件不变和ZIP哈希再检通过，游戏运行测试仍未执行。
