# P05当前审核包实际清单

版本V1.2｜快照：2026-12-15 15:42:45 +08:00

ZIP为09_AIReports/P05_CurrentReview.zip，保留项目根目录相对路径。包含本批6份实际验收/NFR/阻塞文件，两份正式阶段报告、完整汇总报告、当前状态、全部现有功能需求及既有历史阶段报告。归档Before快照及嵌套ZIP不重复打入当前包。

包内共76份实际文件；以下75项列字节数与SHA-256，本清单自身亦在包内但不自哈希。旧67文件ZIP保留于`09_AIReports/Archives/BeforeP05Batch3_20261215_154245/09_AIReports/P05_CurrentReview.zip`。

## 本轮输出实际存在性

| 文件 | 状态/范围 |
| --- | --- |
| AcceptanceCriteria.md | 实际生成；验收/NFR/边界/阻塞分析资料 |
| TestCaseMatrix.csv | 实际生成；全部执行状态未执行 |
| NonFunctionalRequirements.md | 实际生成；验收/NFR/边界/阻塞分析资料 |
| NonFunctionalRequirementsMatrix.csv | 实际生成；全部执行状态未执行 |
| Alpha01AcceptanceDraft.md | 实际生成；验收/NFR/边界/阻塞分析资料 |
| RequirementBlockers.md | 实际生成；验收/NFR/边界/阻塞分析资料 |

功能193项/28列/359关系不变；TC 247条、NFR 48项独立统计，全未运行。91普通Alpha候选保持原集合与闭包。

## 缺失与未完成项

没有伪造已确认经验/伤害公式、职业/技能/施法完整资料、诅咒效果、实际十阶挑战物品配置、FPS/TPS/内存/耗时/容量阈值或最低硬件。全部游戏测试和NFR验证未执行。P05-08最终Alpha、P05-10最终需求验收及P06技术可行性不属于本次交付，未生成其伪成果。

## 包内实际条目

| 相对项目路径 | 字节数 | SHA-256 |
| --- | --- | --- |
| 00_ProjectManagement/DevelopmentRoadmap.md | 1301 | df664e683df40a1470a8ef962343662ddb007cfa3c84de0754ba9160c7ed8b41 |
| 00_ProjectManagement/FutureExpansion.md | 812 | a49fd6b20d74aa523a3d94494b622456ab2c6088f7c793b2275812caaebd13a6 |
| 00_ProjectManagement/OpenQuestions.md | 2098 | c5607a52a8dee7be85b242fa815cfd69b4213d0d40db2e952fd8c3c098d2549d |
| 00_ProjectManagement/ProjectOverview.md | 1721 | 3946b6dac0976e3bb2d344be41933c129c39e0c9a27ee74daf1214de8c897422 |
| 00_ProjectManagement/SystemDependencies.md | 1219 | a5d46592da6c9990baa1aaa815f4dbca2cbd8f56579bde5c8342b1256881d2d3 |
| 00_ProjectManagement/VersionHistory.md | 801 | ac606833b23b3d64538121844b4d2891cb352518685e0e3208d39ee55fc7f84a |
| 01_GameDesign/01_Worldview/Worldview.md | 1730 | dcd5a2868f37c649cd637f6369f0abaf48aa795c3540a0b5a8e22de14b26dbc8 |
| 01_GameDesign/02_ElementSystem/ElementSystem.md | 1663 | ac6cef675db8cae7650418f849900e1ec021d17fc76a94c10e45a3ff6a936a96 |
| 01_GameDesign/03_ClassSystem/ClassSystem.md | 1519 | c47e58cca79b891e3b5fc72412b06dc8f47953462c6295aa44df4241205fe8bc |
| 01_GameDesign/04_CurseSystem/CurseSystem.md | 1150 | adae0911d6fdaecc24be181473c5c75620c9254b57d8cb1e141845544a47b5e6 |
| 01_GameDesign/05_ContractSystem/ContractSystem.md | 1089 | 7ce21f99d0fb6ca35814671e7f622886ce4dcc41f457851739e12aa0a89fee28 |
| 01_GameDesign/06_MagicResearch/MagicResearch.md | 1247 | 6b7b3bd671ea2b747a11c89f91edd8bbad29bb1569b53987163579416f91502c |
| 01_GameDesign/07_SpellSystem/SpellSystem.md | 1409 | d4acd06e2204ba1f487c0a12461b35e096524dcb10ca0db35a479f48f19098e1 |
| 01_GameDesign/08_PlayerGrowth/PlayerGrowth.md | 2015 | 524e977b4c8d8a1361bdbc2854e06bad8a162b1302f81cccb26a0adfd2d1534f |
| 01_GameDesign/09_CombatEquipment/CombatEquipment.md | 1360 | 4880635c790ddbfe2269608d0098317f08f5db63330da8da8f517322167f1081 |
| 01_GameDesign/10_WorldExploration/WorldExploration.md | 2002 | 48e13aac844d5336786b1afbde07574b6d717d9f1c1fd5cd2c2c01896700ceab |
| 02_ProgressionDesign/Multiplayer.md | 724 | cb7388ab1751cd01dc506f6a0e43f1f6b76cdb8960622b745e435b8d3f0e2d50 |
| 02_ProgressionDesign/ProgressionDesign.md | 6042 | ed620160c215b567488aa38ded7650b70a0c5853557ae5890f4649f765b6f17e |
| 08_Requirements/AcceptanceCriteria.md | 453898 | 515409457e98d593ad3082231ae55946198c2ed1702c5b861bb803a16151d8cc |
| 08_Requirements/Alpha01AcceptanceDraft.md | 39549 | 639baed15a74ae34c829d74bdd0c53360ae55bb621df3047b49ba86a72678ac9 |
| 08_Requirements/DevelopmentOrder.md | 49286 | 778a7550a12148502b78af4600fca718818513945a7773b63f621b0f3f2741c2 |
| 08_Requirements/Domains/ATTR.md | 21939 | 4c112ffabaadfeff19597f418eee8bfeb131731112a2b0323fd6facfab7c6203 |
| 08_Requirements/Domains/BOSS.md | 28579 | 6d9f25ee0c24e796db13d8e7bcda58bb2b9f838ae962bcca02ad2b51918d24a4 |
| 08_Requirements/Domains/CLASS.md | 22774 | f781209a44fb824eb646381800024bb222456b1884ba7784937b063d25b16342 |
| 08_Requirements/Domains/COMBAT.md | 25840 | cad02a4c9463b5aac8d13ba20e301dd3d771cbb3d34c2b8c5dc0fd1d3c75b28c |
| 08_Requirements/Domains/CONTRACT.md | 40940 | eaefa479947273a4e9f3796924b7d6ca37f0d2f05355c3d49f4520e9e27192dc |
| 08_Requirements/Domains/CORE.md | 20724 | 0ec71133556fb2069b11738e3f38457e0eee78c4bff312da66e181abb20eeab3 |
| 08_Requirements/Domains/CURSE.md | 35201 | c96902918c3de3931286e3b7d4b0e06c1afdf08df1b8894f9ffe2d86e88877eb |
| 08_Requirements/Domains/ELEMENT.md | 33749 | b60b7fe4c3ab6febffb064854a564f1c50514f50b1e2b10bf77b7f7dc5db4afa |
| 08_Requirements/Domains/EQUIP.md | 23925 | 86dc6cbb5ae7c5aa2dc3c1f3840382c84dd3d9eeeaacae3bae60dd858127166d |
| 08_Requirements/Domains/LEVEL.md | 19490 | ca828bf48921e4cdb85e9e60eadfb2943a8bfbed64e76e1d57af59d31c9e89e7 |
| 08_Requirements/Domains/MAGIC.md | 19045 | 08668d93f36ed165e90f386ab957c21f5ff36bb6b77b17c859fd684b2409f92c |
| 08_Requirements/Domains/MULTI.md | 30941 | 309eae7f38728bb0f8114f59b3dd380ec6efaf6ea16453e30265a36f1e253e9b |
| 08_Requirements/Domains/PLAYER.md | 13873 | d9e96b7b17d85daa90ce96335351f627bf872c09df5a1e078104f91725742111 |
| 08_Requirements/Domains/RESEARCH.md | 40884 | 48a54e006b2932e275edfb839625392e29181353c9d9545990e14d69eed69840 |
| 08_Requirements/Domains/RITUAL.md | 34081 | fc74e81af5488adb4cef7352a54464c438706eb3e8fe9d1d739c39468aed920f |
| 08_Requirements/Domains/SKILL.md | 16325 | 75399fe40e1d4e677e9ae86924947992e9445b02015c24f507d462064fcb041d |
| 08_Requirements/Domains/SPELL.md | 48603 | 1df80f134d5a1cb7d6a191b70091e6e17d07ece5839b25e4fef44f7d15c1202b |
| 08_Requirements/Domains/WORLD.md | 54081 | fdb35f93658ce4174019044f88bfdaf133ad84039d7d1afc75e3e6b60f0d381c |
| 08_Requirements/FunctionalRequirements.md | 491599 | d17ef332c31ae88b0296a4f6cdba7fb0e948f29135e28c4394ada92b9c363543 |
| 08_Requirements/NonFunctionalRequirements.md | 78664 | 6f4bdbe01f3ac2502062145898339fd67c44d550387cb7a413741f8b5974bc1e |
| 08_Requirements/NonFunctionalRequirementsMatrix.csv | 57771 | 18fa4d84fcd6cd1f6b87e3e5af1384bae4effc9dae71fc0f223f8f4bd6815c9c |
| 08_Requirements/OpenIssues.md | 11295 | 3009b39aa948896cf986922a8bdd2061a75848c4b747b985f3a41a48a3f9097e |
| 08_Requirements/README.md | 6173 | 729bb5bd7144affdf87ad0873e00734a9e74bee4ea7ca802a64e38b986a659e5 |
| 08_Requirements/RequirementBlockers.md | 24323 | ddc93a3fb7a06ff955ad37eb19ca2e8a8031abb13012ce4c6402b7aaa30ca44c |
| 08_Requirements/RequirementDependencies.md | 160180 | 95c61a19cf13acdc10769eb062ad25f90221b0465406792eb7810028451bcaf4 |
| 08_Requirements/RequirementPriorities.md | 60208 | 148db1fd355d2e76a4a048d8440fd9db630a23491c77c6d90d38e6e63efe1b83 |
| 08_Requirements/RequirementsMatrix.csv | 331995 | 16be0659a0dda33755bf266814f08c46d9dfd89f4524dbff48f663c55e715079 |
| 08_Requirements/RequirementsOverview.md | 9638 | 2be8560c559c3f4d1e0fcd48c98dc08e925e57d4946afd1eb044321ee4125b26 |
| 08_Requirements/StageRequirementMapping.md | 52948 | 8bfb5607204e20eeacb79d054588733d420b02853fc4cbfea45d4515a1186895 |
| 08_Requirements/TestCaseMatrix.csv | 296191 | 976f86bc820f59f5f465689c8b1469123f1776a67dbd17c39d4350c0b26e79cf |
| 09_AIReports/Archives/AGENTS_BeforeAIReports_20261215_143537.md | 858 | 131447e20b4be93f246797d4fdc4d8ab58bb12ea53e01bf8d7e81c37fc4984b6 |
| 09_AIReports/Archives/AIHandoffSetup_20261215_143537.md | 8889 | 612ab269a161f54dc57334444e9e109871e875d3c71eac73d48f2b7b13d24368 |
| 09_AIReports/Archives/P05Batch2_Execution_20261215_145956.md | 7655 | e28905d34a4f4f29c316300ddeb207f3910d937fd9578bf60bee84c36446ecda |
| 09_AIReports/Archives/P05Batch3_Execution_20261215_154245.md | 10273 | 096e095a48003906c405ac4ae1a1ca13260750291245ff5e8ee8e168fea93f19 |
| 09_AIReports/CurrentStatus.md | 2766 | 5a54453efc5e057c08610b499ff089a95576f127bab64f2fac431b4fa168c8f8 |
| 09_AIReports/LatestReport.md | 10273 | 096e095a48003906c405ac4ae1a1ca13260750291245ff5e8ee8e168fea93f19 |
| 09_AIReports/P04/P04_InitializationReview_20261215_143537.md | 7437 | 16d400eb8907802e0d310cbb2e94bc314a99052d56fe48b44e6b0a60d6347568 |
| 09_AIReports/P05/P05-01_DomainClassification_20261215_143537.md | 7123 | d01a0ae04adc9879e28d47b967528cbcf07b109a4dbf41ffeda3507c0960d6d9 |
| 09_AIReports/P05/P05-02_FunctionalDecomposition_20261215_143537.md | 7142 | 79c4d6b235d4cb32ae460c602322bb0420d85e8db9ea2d4194630870d7dce907 |
| 09_AIReports/P05/P05-03_UniqueIdentifiers_20261215_143537.md | 7037 | 17de08e35fe0e4c64141ce839263833f779521cbab9af1c7bbd430523bb9d3b2 |
| 09_AIReports/P05/P05-04_PriorityAnalysis_20261215_145956.md | 7696 | 670bea0552a3034cc6b63c7dc7dfe976faf3cebdd4481e18dca6d65188ab075a |
| 09_AIReports/P05/P05-04_PriorityAnalysis_Status_20261215_143537.md | 7224 | 4b3e9207d6ac3630a87d8e1a6171878cf6c6b8fdcc8bf82da404b5ad2507fa34 |
| 09_AIReports/P05/P05-05_DependencyAnalysis_20261215_145956.md | 7724 | f37fe82fb33ca1dd1167e0b2671ce72ebe5ec1f9d8b0713135f3ee593e21cda7 |
| 09_AIReports/P05/P05-05_DependencyAnalysis_Status_20261215_143537.md | 7269 | f700d66347ab28a751613aba12e78c513cabe12e0606368fbe97b89510c9faeb |
| 09_AIReports/P05/P05-06_TierDistribution_20261215_145956.md | 7680 | fc3fb13715894fef84189a3fd81bd3f9ab2f5bd3467b30100b05eef125208fd9 |
| 09_AIReports/P05/P05-06_TierDistribution_Status_20261215_143537.md | 7255 | b9d780c66eef7c14bec2bbeee60204d7b6d87180e7351e1df2ba3c9690a5d68d |
| 09_AIReports/P05/P05-07_AcceptanceCriteria_20261215_154245.md | 10357 | 2f70fc3a27dfc189a1eed4a721d933903370e59a1547a7162509ce7279684531 |
| 09_AIReports/P05/P05-09_NonFunctionalRequirements_20261215_154245.md | 10308 | 406a55bd2b03a5ba87d32d30b8e468e0febdf907c879d7104bc7116f278678ac |
| 09_AIReports/PendingDecisions.md | 35977 | 53e51006c40cd9c02d4607a8f63475bf5ff8b5bf0ec4a9eed9f87c06a20242a0 |
| 09_AIReports/README.md | 6603 | fb81c1501be628dd5c1ed7759bf3647cb3eb33806b300aef3f5d0147dbfd1713 |
| AGENTS.md | 3215 | f6008cf28bed1d3a2020387abd478054ac57055d3e22c692cabf38067afd9786 |
| MagicAdventure_GDD_V1.0.md | 28849 | 2b64c1f3b799e9bf07fbf026980ed63f306072c3eafb01e4c1f81f3d993a8fdf |
| README.md | 2075 | 0bd9f0d0529791dccccbb492f7d2c5efeabb290e86e8276b420471c667a551ad |
| WorkHandoff.md | 682 | ec3507eddd54e5cb8fc800fbbbded2ebf89599b7fd061cf9b045bd1b86ef7649 |

## 校验口径

生成后核对实际名单无重复、无上级路径、无嵌套旧ZIP；CRC测试通过，每项包内字节与磁盘当前文件一致、哈希匹配。LatestReport与本次不可变汇总报告字节一致。检查仅针对资料与打包，不改变TC/NFR未执行状态，也不声明游戏或Alpha验收通过。
