# P08-15/16静态检查及安全Git摘要

P08补充调查V0.6｜2026-12-17T17:09:33+08:00｜仅P08-15/16；用户设计选型已登记，未下载/安装/锁版/运行

实际核验时间：2026-12-17T17:12:54.463240+08:00。以下检查是资料/结构/保护结果，不是游戏运行通过。

| 检查 | 实际结果与限制 |
| --- | --- |
| 旧审核包 | 233条CRC与磁盘字节一致，旧ZIP SHA b73db288d756a7a4125d0533453d9ff8f8b7e5f0d13b066fde70b8f5ed9e1fd8；原包先归档 |
| 四权威表 | 122×46 /119×24 /109×12 /70×12；旧107MOD/105MR/100MD/62MX原记录全保持 |
| 用户选型矩阵 | 125×20，S01～S13=13/13；55确认记录含46已调查项目与9仅登记名称；条件系列和分支非重复安装数 |
| 名称/身份 | 15新增为Provisional暂译；技术ID不翻译；CF项目与MR跨平台不重复编号；同modId分支互斥 |
| 依赖 | 9新增MD（6平台required/1说明required/1作者报告required/1源码optional），无注册required环/无MOD自依赖；不代表P08-19完整实际闭包 |
| Accessories | 平台声明未见不等于JAR已扫描；当前Aether内嵌Accessories记录保留，用户已排除此路线 |
| 原FR/Alpha | 193唯一FR/18领域/88Alpha；375依赖D88 F107 W18 O16 C79 S67，D/F无环，Alpha闭包88；字节保持 |
| 来源 | 452→677，旧对象不改；225新增尝试 {'Failed': 77, 'Success': 148}；全部677 {'Success': 478, 'Failed': 157, 'WebReadable': 32, 'WebFailed': 3, 'WebExcerpt': 4, 'WebPage': 3}；HTTP200不完整JSON标Failed，新增字段不引用失败作证 |
| 文件证据 | 119发行均未下载/安装/运行；平台hash非本地hash；Ashley精确assetID仍未知，Fox无发行 |
| 风险/未来验证 | 50MRK Open/31TR Open；51MV/31PV/270TC/48NFR均未执行，新增6MRK/11MV，不伪造日志 |
| 环境历史视图 | 217×25只追加S决定优先说明，其他字段保留；旧25/52/30和37组不再是当前采用名单 |
| CSV/链接 | 6 CSV经artifact-tool文本逐格回读、BOM/CRLF及所有本轮Markdown本地链接核验 |
| 报告同步 | P08-15/16各18项，聚合18项+用户12项；LatestReport逐字节等于本轮聚合历史报告；旧完成报告不改 |
| 实际文件变化 | 14新建/29更新（包外SHA计内），另重建ZIP，归档副本另计 |
| 基线/非目标 | 全部初始非目标文件SHA-256保持，包括GDD/需求/Alpha/验收/P06/P07/旧报告/旧P05/P06/P07最终包 |
| Git root/branch/HEAD | D:/MOD/MagicAdventure；main；6bbcc63efc264abe6030cd9892b98cf061aa13db；结束保持 |
| Git开始/结束 | {' M': 58, '??': 386} → {' M': 58, '??': 430}；139跟踪；全工作区包含历史修改，不归本轮 |
| Git index/暂存 | 索引SHA保持、开始/结束暂存为空；无stage/commit/push/切分支/清理/重写历史 |
| 远程与敏感数据 | 只读origin远程名，不读/输出URL/凭据；未上传外部 |
| AGENTS/.gitignore | 原字节保持；NUL路径探针：产物/运行/敏感项忽略，正式文档/CSV/代码/Gradle/Wrapper/config/data/assets保留 |
| ZIP | 247唯一相对条目；CRC、与磁盘字节、246条SHA清单核验；自身不写自哈希，最终ZIP SHA包外记录 |
| 缺失/未完成 | 要求正式交付文件缺失无；JAR/嵌入/API/锁版/许可/实际完整内容和运行证据缺口保留；P08-17/18/19/P09未执行 |

## 独立磁盘检查结果

```json
{
  "result": "PASS",
  "mode": "disk",
  "matrices": "122x46/119x24/109x12/70x12",
  "old_records_preserved": "107MOD/105MR/100MD/62MX/452MS",
  "user_decisions": "S01-S13 13/13; 125US; 46 investigated+9 deferred-investigation names confirmed",
  "source_records": 677,
  "FR": 193,
  "Alpha": 88,
  "FR_dependency_counts": {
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
  "MRK": 50,
  "MV": 51,
  "TR": 31,
  "PV": 31,
  "required_graph_acyclic": true,
  "runtime": "NOT_EXECUTED",
  "full_actual_dependency_closure": "P08-19 NOT_EXECUTED",
  "csv": "BOM/CRLF/text-cell roundtrip",
  "markdown_links": "PASS"
}
```

## 相对开始新增Git状态

| 状态 | 相对路径 |
| --- | --- |
| ?? | 03_ModManagement/AlexCavesDimensionMigrationFeasibility.md |
| ?? | 03_ModManagement/AlexSeriesInvestigation.md |
| ?? | 03_ModManagement/AlexSeriesPrototypeValidationPlan.md |
| ?? | 03_ModManagement/LegendaryMonstersInvestigation.md |
| ?? | 03_ModManagement/P08SupplementaryRoadmap.md |
| ?? | 03_ModManagement/SelectionDecisionHistory.md |
| ?? | 03_ModManagement/SpecialIntegrationRequirements.md |
| ?? | 03_ModManagement/UserModSelectionBaseline.md |
| ?? | 03_ModManagement/UserModSelectionMatrix.csv |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/00_ProjectManagement/OpenQuestions.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/Alpha01/AlphaCandidateSelection.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/Alpha01/CandidateMods.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/Alpha01/CandidateVersionConstraints.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/Alpha01/DevelopmentEnvironmentCandidates.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/Alpha01/ModEnvironmentMatrix.csv |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/CandidateRiskRegister.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/ModCatalog.csv |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/ModCatalogFields.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/ModCompatibilityMatrix.csv |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/ModDependencyMatrix.csv |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/ModReleaseMatrix.csv |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/ModSelectionCriteria.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/ModSelectionDecisionSummary.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/ModSelectionPrinciples.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/ModSourceRegister.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/P08SelectionConclusion.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/P09InputPackage.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/README.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/SourceEvidence.json |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/Validation/ModValidationExecutionRoadmap.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/03_ModManagement/Validation/ModValidationPlan.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/09_AIReports/CurrentStatus.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/09_AIReports/LatestReport.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/09_AIReports/P08_CurrentReview.zip.sha256 |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/09_AIReports/PackageManifest.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/09_AIReports/PendingDecisions.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/ArchiveManifest.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/README.md |
| ?? | 09_AIReports/Archives/BeforeP08Supplement_20261217_170933/WorkHandoff.md |
| ?? | 09_AIReports/P08/P08-15_UserSelections_20261217_170933.md |
| ?? | 09_AIReports/P08/P08-16_AlexInvestigation_20261217_170933.md |
| ?? | 09_AIReports/P08/P08Supplement_Execution_20261217_170933.md |
| ?? | 09_AIReports/P08/P08Supplement_ReadAndChangeIndex_20261217_170933.md |
| ?? | 09_AIReports/P08/P08Supplement_StaticVerification_20261217_170933.md |

## 全工作区diff（含历史修改）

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

## 全工作区numstat（不等于本轮净改动）

```text
117	1	.gitignore
44	0	00_ProjectManagement/DevelopmentRoadmap.md
14	4	00_ProjectManagement/OpenQuestions.md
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
16	21	09_AIReports/CurrentStatus.md
116	232	09_AIReports/LatestReport.md
226	76	09_AIReports/PackageManifest.md
372	289	09_AIReports/PendingDecisions.md
44	0	09_AIReports/README.md
19	0	AGENTS.md
74	2	README.md
53	1	WorkHandoff.md
```

## 忽略探针

| 路径 | 实际结果 |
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
