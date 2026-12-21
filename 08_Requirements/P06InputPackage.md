> 当前正式需求V1.5 / GDD V1.2（2026-12-18T16:37:55+08:00），9原ID最小修订见BaselinePublication_P10-B1；本文件保留原分析/历史层，当前资格/材料/最终仪式按新基线解释。193/88/270/48保持，未运行的业务测试仍未执行。

# P06技术可行性分析输入清单

资料版本V1.5｜2026-12-18正式发布｜当前设计：GDD V1.2（原V1.4/GDD V1.1登记与原件见本轮归档）｜P05-10静态审查，未运行游戏测试

本文件只整理已有输入与待研究问题。未启动P06、具体Mod选择、Java架构或原型。建议在ChatGPT审核本轮P05且用户明确授权后进入；数值/内容问题可按当期子集确认，不要求一次定完100级。

| 输入类别 | 实际路径 | 范围/状态 |
| --- | --- | --- |
| 当前设计与批准原文 | MagicAdventure_GDD_V1.1.md；00_ProjectManagement/DesignDecisions_P05-10.md | GDD V1.0历史不改；五项批准、六项待定 |
| 功能基线 | 08_Requirements/FunctionalRequirements.md；08_Requirements/RequirementsMatrix.csv；08_Requirements/Domains/ | 193/28字段；159确认/16候选/12待定/6延期 |
| Alpha正式交付范围 | 08_Requirements/Alpha01Scope.md；08_Requirements/Alpha01ScopeMatrix.csv | 88普通范围/闭包88；I支持72；M7非首个单人门槛 |
| 依赖与顺序 | 08_Requirements/RequirementDependencies.md；08_Requirements/RequirementPriorities.md；08_Requirements/DevelopmentOrder.md；08_Requirements/StageRequirementMapping.md | 375关系，D/F无环；优先级和批次建议保持 |
| 交付及验收 | 08_Requirements/Alpha01DeliveryPlan.md；08_Requirements/AcceptanceCriteria.md；08_Requirements/TestCaseMatrix.csv；08_Requirements/Alpha01AcceptanceBaseline.md | 270TC全未执行；四模式/池/资格耗物覆盖 |
| 质量边界 | 08_Requirements/NonFunctionalRequirements.md；08_Requirements/NonFunctionalRequirementsMatrix.csv | 48NFR全未执行；16定性/32工程候选，无量化阈值 |
| 未定设计 | 08_Requirements/OpenIssues.md；08_Requirements/RequirementBlockers.md；08_Requirements/Alpha01Blockers.md；09_AIReports/PendingDecisions.md | 21RQ保留；六AD按当期子集解决 |
| 最终需求静态审查 | 09_AIReports/P05/P05-10_RequirementsReview_20261216_103116.md；09_AIReports/P05CompletionReport.md | 等待ChatGPT最终审核，不等同P06开始或游戏验收 |

## 后续需要研究的问题（尚未开展）

| 系统 | 关联功能 | 待研究问题 | 设计确认时点 |
| --- | --- | --- | --- |
| 个人成长/存档 | PLAYER-002/003、LEVEL-006、BOSS-004 | 如何可靠保存无人工上限待领取经验及永久资格，识别重复事件与异常恢复；数据类型/容量未定 | RQ-002/RQ-013；后续P06及数据设计 |
| 经验计算 | LEVEL-005、RITUAL-001～006 | 四模式、精度/取整、保留等级与当前上限如何实现一致预览；不能先定未批准曲线 | AD-03/RQ-001/002；计算实现前 |
| Boss/任务奖励 | BOSS-001～005、RITUAL-010 | 个人有效资格校验、递增保底参数/归属/重置与成功耗物的可靠性；不选物品Mod | RQ-009；内容/奖励系统设计前 |
| 研究/法术/战斗 | CLASS/SKILL/RESEARCH/SPELL/COMBAT | 缺原职业技能/媒介模块内容，不能为技术方便发明名单或机制 | AD-02/06/07；对应功能开发前 |
| 未来多人 | MULTI领域及个人基础记录 | 考虑权威数据校验、同步与隔离；M7独立验证，宣称多人前完成；未选网络架构 | RQ-011/013；多人设计/验证前 |
| 兼容/性能/发布 | CORE-007及48NFR | Minecraft1.21.1/NeoForge/Java21，具体版本组合/规模/内存/FPS/TPS/启动耗时均未测 | AD-11/RQ-013；后续技术验证 |
| 终局 | LEVEL-006/007、BOSS-006 | 100级最终池处理缺设计，不以实现便利增加等级或清空经验 | RQ-002；终局内容设计前 |

## 进入条件

ChatGPT完成P05最终静态审核；负责人针对P06明确授权；区分已定规则与六AD未定子集；保留参数阻塞、设备与环境记录。正式游戏可玩和多人宣称需后续实际验证，不能由本输入包代替。
