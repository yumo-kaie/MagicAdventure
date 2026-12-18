# P08第三方Mod候选管理入口

P08调查资料V0.2｜2026-12-16 17:52:58 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜P08-04～06

用户本轮已授权P08-04～06与Git管理，P08-01～03通过资料及静态结构审核；不是运行通过。本批未批准任何最终候选、组合、Boss名单或装备数值。193功能/88正式Alpha及设计、技术、归属基线不改；31TR未关闭，31PV/270TC/48NFR与全部MV均未执行。

普通单人成长不依赖诅咒、契约、禁忌、隐藏职业、势力/NPC、远距节点、强制主线或多人。第一阶快速过渡，2～4小时仍为候选预算；第二阶展开基础研究与法术改造。第三方提供内容/界面，原创六大属性、职业收益、元素法术、研究成果、经验封顶/待领取、个人资格/保底/突破仪式保持原创权威。通用动作优先复用，不恢复通用动作自研，无独立体力规则不改。

| 统计口径 | 当前实际数 |
| --- | --- |
| 独立项目/本轮新增 | 56 / 29 |
| 具体发行/本轮新增 | 52 / 29 |
| 有目标1.21.1+NeoForge文件的项目 | 52 |
| 平台哈希/未取得可靠哈希 | 46 / 6 |
| 依赖/兼容关系 | 55 / 29 |
| 来源/MRK/MV/MSQ | 226 / 24 / 22 / 13 |
| 候选状态 | {"Conditional": 22, "Shortlisted": 5, "Candidate": 25, "Deferred": 4} |
| 译名状态 | {"Community": 8, "Provisional": 23, "Official": 1, "Untranslated": 24} |
| Approved/Installed/Validated | 0 / 0 / 0 |

## 数据权威及入口

项目[ModCatalog.csv](ModCatalog.csv)、文件[ModReleaseMatrix.csv](ModReleaseMatrix.csv)、[依赖](ModDependencyMatrix.csv)、[兼容](ModCompatibilityMatrix.csv)、[来源](ModSourceRegister.md)/[机器证据](SourceEvidence.json)分别为唯一相应主记录；比较/分类是引用视图。旧27项目/23发行/17依赖/12兼容/117来源及原MRK/MV/MSQ均保留。既有空目录不删除，无新管理根。

本批：[装备](Categories/Equipment.md)/[比较](EquipmentCandidateComparison.md)、[Boss](Categories/Bosses.md)/[比较](BossCandidateComparison.md)、[任务](Categories/Quests.md)/[比较](QuestCandidateComparison.md)、[Alpha候选](Alpha01/CandidateMods.md)、[风险](CandidateRiskRegister.md)、[未来验证](Validation/ModValidationPlan.md)。第一批[战斗比较](CombatCandidateComparison.md)、[OPT-A/B/C](CombatIntegrationOptions.md)、[前置库](Categories/Libraries.md)、[工具](Categories/DevelopmentTools.md)保留。

[原则](ModSelectionPrinciples.md)/[条件](ModSelectionCriteria.md)/[字段](ModCatalogFields.md)继续执行中英文名称与稳定身份规则。Features是中文功能说明，与中文名/官方名分列，CSV UTF-8 BOM。目标ModID、CF依赖、未读API与许可条件继续待核，未伪造。所有仅项目级依赖均未推定最低范围，所有MR“最新”只是调查样本。

## 历史与下一步

V0.1为P08-01～03，已通过用户转述的ChatGPT资料审核；本轮V0.2仅04～06，待审核。P08-07世界与探索后续建议先确认少量I/II来源/旧区块生成及研究证据替代来源，再调查具体项目；本轮不执行07。修改前原件和上一179文件包归档，详见09_AIReports/PackageManifest.md。
