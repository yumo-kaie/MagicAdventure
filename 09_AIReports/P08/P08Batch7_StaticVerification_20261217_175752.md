# 第七批静态检查及安全Git摘要

P08 V0.6第七批补充｜2026-12-17T17:57:52+08:00｜仅P08-17/18静态调查；保留V0.6历史基线，未下载/安装/锁版/运行

实际检查时间：2026-12-17T17:59:56.099222+08:00。以下是资料/保护检查结果，不是游戏运行通过。

| 检查 | 实际结果与限制 |
| --- | --- |
| 旧包与原件 | 初始247条CRC、磁盘字节已一致；旧ZIP SHA 7453bcd78489c2f3517605ad58e104f9759fc308a86677d3602f5f4992fc3c45；29原件与旧包先归档 |
| 本轮文件 | 16新建/29更新（含包外SHA），另重建ZIP；所有具体路径见读改索引 |
| 四权威表 | 156×46/151×24/149×12/80×12；旧122MOD/119MR/109MD/70MX逐字段全保持 |
| 身份/目标 | 34新项目、32发行；累计148项目有目标元数据、8 Deferred。新增2无目标不造MR，不以同名或相同MC替代身份 |
| 用户选型 | 140×20，原125US ID/主状态保持；19项S11/12补身份，其余旧项原值保持；新7助手候选不批准，8条件库不自动安装 |
| RS联合视图 | RSA9×22，核心MOD-135/MR-132/2.0.9与附属MOD/MR/MS投影一致；范围交集不等运行通过 |
| Accessories初查 | AA34×10覆盖全部新增项目；SBP compileOnly/条件代码与required/内嵌分开，所有目标JAR实际嵌入仍未知 |
| 依赖 | 旧109不改+新40：21平台required/12optional/3SourceTagRequired/1嵌入Java库/1CompileOnlyOptional/1用途可选/1SourceTagOptional；无注册required环/自引用/无效MOD。P08-19实际闭包未执行 |
| 功能基线 | 193唯一FR/18领域/88Alpha；375依赖D88/F107/W18/O16/C79/S67，D/F无环，Alpha闭包88；原字节保护 |
| 风险/验证 | 61MRK/31TR Open；69MV/31PV/270TC/48NFR未执行；新增11风险/18未来验证，无伪造日志 |
| 来源 | 旧677对象保持，新298=238成功/60失败，累计975=716成功/259失败；只HTTP响应摘要，非JAR哈希。403/失败不作成功字段证据 |
| CSV/引用 | 7CSV UTF-8 BOM/CRLF、artifact-tool文本逐格回读；源/发行归属、MOD/MR/MS/FR及本地Markdown链接检查通过 |
| 报告 | 2阶段+聚合各18项；聚合追加用户17项；Latest逐字节等于本批聚合历史报告；旧P08CompletionReport及历史报告不改 |
| 冻结/非目标 | 所有初始非目标SHA-256保持，包括AGENTS/.gitignore/GDD/193FR/88Alpha/原验收/P06/P07/旧报告与P05/06/07最终包、旧217环境矩阵与Alex专项 |
| Git root/branch/HEAD | D:/MOD/MagicAdventure / main / 6bbcc63efc264abe6030cd9892b98cf061aa13db；结束保持 |
| Git开始/结束 | {' M': 58, '??': 430} → {' M': 58, '??': 476}；139跟踪，工作区包含历史用户修改，不将全diff归本轮 |
| index/暂存/远程 | 索引SHA保持、开始结束暂存空；只读origin名，不读URL/凭据；无stage/commit/push/切分支/重置清理 |
| 忽略规则 | AGENTS/.gitignore原字节保持；实际探针验证产物/运行/敏感项忽略，正式文档/CSV/Java/Gradle/Wrapper/config/data/assets保留 |
| 包安全 | 263唯一安全相对条目；仅旧包4份Archives历史Markdown白名单保留，不嵌套本轮原件或历史ZIP；无.git/JAR/缓存/无关运行文件/第三方源码全文，凭据模式扫描通过 |
| ZIP校验 | CRC、目录清单与磁盘逐字节匹配；清单262条字节/SHA（不含自身哈希），包外记录最终ZIP SHA |
| 缺失与停止边界 | 要求正式交付文件缺失无；实际文件/ModID/嵌入/许可/API/运行缺口保留；无安装/任务配置/代码/原型/游戏/性能，19/20/P09未执行 |

## 独立磁盘验证

```json
{
  "result": "PASS",
  "mode": "disk",
  "matrices": "156x46/151x24/149x12/80x12",
  "new_projects": 34,
  "new_releases": 32,
  "new_dependencies": 40,
  "new_compatibility": 10,
  "old_records": "122MOD/119MR/109MD/70MX/677MS unchanged",
  "US": "140x20; original125 IDs and selection statuses retained;19 identities resolved",
  "RSA": "9x22",
  "AccessoriesAudit": "34x10; embedded unknown",
  "FR": 193,
  "Alpha": 88,
  "FR_dependencies": {
    "D": 88,
    "F": 107,
    "W": 18,
    "O": 16,
    "C": 79,
    "S": 67
  },
  "Alpha_closure": 88,
  "TC": 270,
  "NFR": 48,
  "MRK": 61,
  "MV": 69,
  "TR": 31,
  "PV": 31,
  "registered_required_graph_acyclic": true,
  "all_runtime": "NOT_EXECUTED",
  "full_actual_dependency_closure": "P08-19 NOT_EXECUTED",
  "P08_20_P09": "NOT_EXECUTED",
  "CSV": "UTF8 BOM/CRLF/all text roundtrip",
  "local_links": "PASS",
  "credential_scan": "PASS"
}
```

## 相对开始新增Git状态

| 状态 | 项目相对路径 |
| --- | --- |
| ?? | 03_ModManagement/AccessoriesDependencyAudit.csv |
| ?? | 03_ModManagement/BasicEnergySolutionComparison.md |
| ?? | 03_ModManagement/ChunkLoaderComparison.md |
| ?? | 03_ModManagement/CorpseCompatibilityInvestigation.md |
| ?? | 03_ModManagement/EarlyStorageRewardProposal.md |
| ?? | 03_ModManagement/InventoryManagementComparison.md |
| ?? | 03_ModManagement/LootrCompatibilityInvestigation.md |
| ?? | 03_ModManagement/RefinedStorageAddonMatrix.csv |
| ?? | 03_ModManagement/RefinedStorageCompatibilityPlan.md |
| ?? | 03_ModManagement/StorageProcessingInvestigation.md |
| ?? | 03_ModManagement/SurvivalUtilityInvestigation.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/00_ProjectManagement/OpenQuestions.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/Alpha01/AlphaCandidateSelection.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/Alpha01/CandidateMods.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/Alpha01/CandidateVersionConstraints.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/Alpha01/DevelopmentEnvironmentCandidates.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/CandidateRiskRegister.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/ModCatalog.csv |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/ModCatalogFields.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/ModCompatibilityMatrix.csv |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/ModDependencyMatrix.csv |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/ModReleaseMatrix.csv |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/ModSelectionDecisionSummary.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/ModSourceRegister.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/P08SupplementaryRoadmap.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/README.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/SelectionDecisionHistory.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/SourceEvidence.json |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/SpecialIntegrationRequirements.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/UserModSelectionBaseline.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/UserModSelectionMatrix.csv |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/Validation/ModValidationExecutionRoadmap.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/03_ModManagement/Validation/ModValidationPlan.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/09_AIReports/CurrentStatus.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/09_AIReports/LatestReport.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/09_AIReports/P08_CurrentReview.zip.sha256 |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/09_AIReports/PackageManifest.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/09_AIReports/PendingDecisions.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/ArchiveManifest.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/README.md |
| ?? | 09_AIReports/Archives/BeforeP08Batch7_20261217_175752/WorkHandoff.md |
| ?? | 09_AIReports/P08/P08-17_SurvivalUtility_20261217_175752.md |
| ?? | 09_AIReports/P08/P08-18_StorageEnergy_20261217_175752.md |
| ?? | 09_AIReports/P08/P08Batch7_Execution_20261217_175752.md |
| ?? | 09_AIReports/P08/P08Batch7_ReadAndChangeIndex_20261217_175752.md |
| ?? | 09_AIReports/P08/P08Batch7_StaticVerification_20261217_175752.md |

## 全工作区diff（包含既有修改）

```text
M	.gitignore
M	00_ProjectManagement/DevelopmentRoadmap.md
M	00_ProjectManagement/OpenQuestions.md
M	00_ProjectManagement/ProjectOverview.md
M	00_ProjectManagement/VersionHistory.md
M	01_GameDesign/04_CurseSystem/CurseSystem.md
M	01_GameDesign/05_ContractSystem/ContractSystem.md
M	01_GameDesign/07_SpellSystem/SpellSystem.md
M	01_GameDesign/08_PlayerGrowth/PlayerGrowth.md
M	01_GameDesign/09_CombatEquipment/CombatEquipment.md
M	02_ProgressionDesign/Multiplayer.md
M	02_ProgressionDesign/ProgressionDesign.md
M	08_Requirements/AcceptanceCriteria.md
M	08_Requirements/Alpha01AcceptanceBaseline.md
M	08_Requirements/Alpha01AcceptanceDraft.md
M	08_Requirements/Alpha01Blockers.md
M	08_Requirements/Alpha01DeliveryPlan.md
M	08_Requirements/Alpha01Scope.md
M	08_Requirements/Alpha01ScopeMatrix.csv
M	08_Requirements/DevelopmentOrder.md
M	08_Requirements/Domains/ATTR.md
M	08_Requirements/Domains/BOSS.md
M	08_Requirements/Domains/CLASS.md
M	08_Requirements/Domains/COMBAT.md
M	08_Requirements/Domains/CONTRACT.md
M	08_Requirements/Domains/CORE.md
M	08_Requirements/Domains/CURSE.md
M	08_Requirements/Domains/ELEMENT.md
M	08_Requirements/Domains/EQUIP.md
M	08_Requirements/Domains/LEVEL.md
M	08_Requirements/Domains/MAGIC.md
M	08_Requirements/Domains/MULTI.md
M	08_Requirements/Domains/PLAYER.md
M	08_Requirements/Domains/RESEARCH.md
M	08_Requirements/Domains/RITUAL.md
M	08_Requirements/Domains/SKILL.md
M	08_Requirements/Domains/SPELL.md
M	08_Requirements/Domains/WORLD.md
M	08_Requirements/FunctionalRequirements.md
M	08_Requirements/NonFunctionalRequirements.md
M	08_Requirements/NonFunctionalRequirementsMatrix.csv
M	08_Requirements/OpenIssues.md
M	08_Requirements/README.md
M	08_Requirements/RequirementBlockers.md
M	08_Requirements/RequirementDependencies.md
M	08_Requirements/RequirementPriorities.md
M	08_Requirements/RequirementsMatrix.csv
M	08_Requirements/RequirementsOverview.md
M	08_Requirements/StageRequirementMapping.md
M	08_Requirements/TestCaseMatrix.csv
M	09_AIReports/CurrentStatus.md
M	09_AIReports/LatestReport.md
M	09_AIReports/PackageManifest.md
M	09_AIReports/PendingDecisions.md
M	09_AIReports/README.md
M	AGENTS.md
M	README.md
M	WorkHandoff.md
```

## 全工作区numstat（不等本轮净改动）

```text
117	1	.gitignore
44	0	00_ProjectManagement/DevelopmentRoadmap.md
20	4	00_ProjectManagement/OpenQuestions.md
6	0	00_ProjectManagement/ProjectOverview.md
44	0	00_ProjectManagement/VersionHistory.md
7	1	01_GameDesign/04_CurseSystem/CurseSystem.md
7	1	01_GameDesign/05_ContractSystem/ContractSystem.md
7	1	01_GameDesign/07_SpellSystem/SpellSystem.md
7	3	01_GameDesign/08_PlayerGrowth/PlayerGrowth.md
7	1	01_GameDesign/09_CombatEquipment/CombatEquipment.md
7	1	02_ProgressionDesign/Multiplayer.md
15	1	02_ProgressionDesign/ProgressionDesign.md
1076	500	08_Requirements/AcceptanceCriteria.md
329	313	08_Requirements/Alpha01AcceptanceBaseline.md
4	112	08_Requirements/Alpha01AcceptanceDraft.md
39	58	08_Requirements/Alpha01Blockers.md
30	33	08_Requirements/Alpha01DeliveryPlan.md
1862	1900	08_Requirements/Alpha01Scope.md
193	193	08_Requirements/Alpha01ScopeMatrix.csv
202	421	08_Requirements/DevelopmentOrder.md
35	68	08_Requirements/Domains/ATTR.md
80	123	08_Requirements/Domains/BOSS.md
35	71	08_Requirements/Domains/CLASS.md
43	79	08_Requirements/Domains/COMBAT.md
65	109	08_Requirements/Domains/CONTRACT.md
42	80	08_Requirements/Domains/CORE.md
55	94	08_Requirements/Domains/CURSE.md
51	90	08_Requirements/Domains/ELEMENT.md
39	72	08_Requirements/Domains/EQUIP.md
59	89	08_Requirements/Domains/LEVEL.md
31	61	08_Requirements/Domains/MAGIC.md
47	89	08_Requirements/Domains/MULTI.md
37	62	08_Requirements/Domains/PLAYER.md
65	105	08_Requirements/Domains/RESEARCH.md
108	157	08_Requirements/Domains/RITUAL.md
27	55	08_Requirements/Domains/SKILL.md
77	128	08_Requirements/Domains/SPELL.md
92	143	08_Requirements/Domains/WORLD.md
946	1204	08_Requirements/FunctionalRequirements.md
55	83	08_Requirements/NonFunctionalRequirements.md
3	3	08_Requirements/NonFunctionalRequirementsMatrix.csv
27	84	08_Requirements/OpenIssues.md
15	88	08_Requirements/README.md
61	253	08_Requirements/RequirementBlockers.md
381	641	08_Requirements/RequirementDependencies.md
205	215	08_Requirements/RequirementPriorities.md
193	193	08_Requirements/RequirementsMatrix.csv
15	162	08_Requirements/RequirementsOverview.md
8	2	08_Requirements/StageRequirementMapping.md
74	51	08_Requirements/TestCaseMatrix.csv
17	21	09_AIReports/CurrentStatus.md
122	233	09_AIReports/LatestReport.md
2	107	09_AIReports/PackageManifest.md
391	289	09_AIReports/PendingDecisions.md
44	0	09_AIReports/README.md
19	0	AGENTS.md
82	2	README.md
61	1	WorkHandoff.md
```

## 忽略探针

| 路径 | 结果 |
| --- | --- |
| 09_AIReports/P08_CurrentReview.zip | ignored |
| mods/example.jar | ignored |
| build/test.class | ignored |
| .gradle/cache.bin | ignored |
| run/saves/test/level.dat | ignored |
| .minecraft/options.txt | ignored |
| .env | ignored |
| AGENTS.md | kept |
| 09_AIReports/P08/example.md | kept |
| 08_Requirements/RequirementsMatrix.csv | kept |
| src/main/java/example/Test.java | kept |
| build.gradle | kept |
| gradlew.bat | kept |
| gradle/wrapper/gradle-wrapper.jar | kept |
| configs/example.toml | kept |
| data/example.json | kept |
| assets/example.json | kept |
