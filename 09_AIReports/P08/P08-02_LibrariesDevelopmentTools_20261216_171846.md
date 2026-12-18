# P08-02 基础依赖及辅助工具调查执行报告

P08调查资料V0.1｜2026-12-16 17:18:46 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜仅P08-01～03


## 1. 任务名称及编号

P08-02 基础依赖及辅助工具调查执行报告

## 2. 执行时间

2026-12-16 17:18:46 +08:00，Asia/Shanghai。外部查询各有实际时间；web观察由本轮报告时点登记，不伪造原始HTTP时间/哈希。

## 3. 执行范围

P07已由本轮任务附件§2正式批准结束，归属V0.2（含WORLD-008/BOSS-007混合职责）通过静态审核。本轮只执行P08-01～03具体候选资料调查；未批准最终Mod/组合、未安装/下载Mod JAR、未修改Prism实例、未创建工程/安装依赖/编写功能或原型代码、未运行游戏/原型/性能测试。原193需求、88正式Alpha及设计/技术/归属基线不改。31TR未关闭，31PV、270TC、48NFR仍未执行。公开项目/发行/API证据不是本项目运行兼容通过。

通用格挡/闪避/翻滚/招架/近战动作/动画/状态机优先复用；原创RPG、魔法元素伤害、职业技能、战斗状态、魔法防御/位移/反击及永久数据权威保留。无独立体力规则不改，不把第三方默认数值/附魔/技能/架势当项目设计；缺口按既有GAP处理，不自动恢复通用动作自研。
用户P08任务附件§2明确批准P07阶段结束及归属V0.2，WORLD-008/BOSS-007职责调整通过；这一审核是资料/归属静态审核，不代表实际第三方兼容/游戏通过。本轮附加中英文名称长期规范一并落实，没有重新开始或扩大P08范围。

## 4. 读取项目文件

| 相对路径 | 读取快照SHA-256 |
| --- | --- |
| 00_ProjectManagement/DesignDecisions_P05-10.md | 51f4afc245fc5ee6e5e94d36be62e69fa96a4550ed5f075e68c4a8f5b4da5000 |
| 00_ProjectManagement/DevelopmentRoadmap.md | dbb09282e19a51971160a4453c54cab35bac84cbed63be3db4a9908f16157c18 |
| 00_ProjectManagement/FutureExpansion.md | a49fd6b20d74aa523a3d94494b622456ab2c6088f7c793b2275812caaebd13a6 |
| 00_ProjectManagement/OpenQuestions.md | feea9ee2099585d0effe88069a98b66206e30f1e08cdf7798e9d4ca4009c002b |
| 00_ProjectManagement/ProjectOverview.md | ce3350ec72f7d3c09bb46084c70a71872a91b8585f21f4b2d4bb086082226eb3 |
| 00_ProjectManagement/SystemDependencies.md | a5d46592da6c9990baa1aaa815f4dbca2cbd8f56579bde5c8342b1256881d2d3 |
| 00_ProjectManagement/VersionHistory.md | ec9528d794eca958a8e3764d0548808fb58c9e58281fdf4f273a6a06624e13f7 |
| 08_Requirements/AcceptanceCriteria.md | 9871582226c61b03d383560afb4f033ecb09a9dd42b7d9e64de58ccbfc279d7f |
| 08_Requirements/Alpha01AcceptanceBaseline.md | ffebb0e3c798ac7cc08b45f6cd4d43cc707ab7711070c5f4531bd4f547995ac2 |
| 08_Requirements/Alpha01AcceptanceDraft.md | d6a4a395dbd4ffb237d066e9c29ba9f2ddf26b15156ef4b96682816debf3b3f5 |
| 08_Requirements/Alpha01Blockers.md | e990b8eed004fefd68829585bb1416f7543012d6c5ed42d4e55ec68b2a7ba908 |
| 08_Requirements/Alpha01DeliveryPlan.md | 3cf9d1368b5ec9776ea5b48be7ff5b2ffdc5f47efcaf24c4c2efd3863547ab86 |
| 08_Requirements/Alpha01Scope.md | 1f342e2786ab98e77e16386b8d3ed0691c8fcfa4c400e500028f4a192c698659 |
| 08_Requirements/Alpha01ScopeMatrix.csv | b6dc5b9c62cb8e426249160995b0d398b1cc5cc52d7eabc4b7584fa60d8e8fee |
| 08_Requirements/DevelopmentOrder.md | 14b4d0de0d648047c574265b8cfd746d6cb70954af61a9f48d0fb3fd2322cb6a |
| 08_Requirements/Domains/ATTR.md | dd685775de39b2db83361796221f25de06307378f1612f0e93801f0b2614528c |
| 08_Requirements/Domains/BOSS.md | 7094b458301008ac54e094aa02a4936586b073461bcc65a043e1667e2f6e4eeb |
| 08_Requirements/Domains/CLASS.md | ef721704e654fd3b93ef32afeb10d2c42f6d39f38f3d9a78a18ad6cedf4df5e8 |
| 08_Requirements/Domains/COMBAT.md | 84efebe49b28b579e09cf72dc96666e5ac8be3bff73777681ffbceefb5843021 |
| 08_Requirements/Domains/CONTRACT.md | 259fb82b8ed148a2316038f02af80e61200406191169772c791264d709d1fa24 |
| 08_Requirements/Domains/CORE.md | 2e23a48ac0aa65ebf2436774fe086578645bae408b7df10796d3375b76b0f36c |
| 08_Requirements/Domains/CURSE.md | daa5db7c9cde61caa7f81675d580cf2bf19ba43e49ad11d49f428cc2d67f1716 |
| 08_Requirements/Domains/ELEMENT.md | 00fad27e04dbdf1c00104942edb386da4f014d023a52e463d90edb1c270cd689 |
| 08_Requirements/Domains/EQUIP.md | 3467b3a042559ab7a948d0111369540b13ca42cdd7a2485504118810deb5547f |
| 08_Requirements/Domains/LEVEL.md | 3b5df00d48f113d1abc11d67fa4eb2565bfdf517be8ab28f485d0c4fb36d0eae |
| 08_Requirements/Domains/MAGIC.md | 6977b376f2f3fde086f38c728d0d8496db817f79688ee127e0edb6eb69e35ecc |
| 08_Requirements/Domains/MULTI.md | b0d3ad6178f3b0251ed37e37fcb779a62aec74915651f6f38316da0eb8ae0e75 |
| 08_Requirements/Domains/PLAYER.md | 1d3d2e44535c6c303d1f20f672fd3b3576be6f2b4ed447454b434f5e5a4db972 |
| 08_Requirements/Domains/RESEARCH.md | d8aa2f2c471552d99a0b6b61016d783e79c887df6c026c95310a040010906740 |
| 08_Requirements/Domains/RITUAL.md | b447da8543b185e76a4565ac344fd0d6cf36046bbb616277f0465dd717c4f638 |
| 08_Requirements/Domains/SKILL.md | 8b2672bc7d64b01dcd834cab1958fa9d2df4adb77a4e3966410f3b0f9038f0d7 |
| 08_Requirements/Domains/SPELL.md | 39831d02391198b3e5d1bc8ec8c721575969081b250d50b2918b0069af4254eb |
| 08_Requirements/Domains/WORLD.md | 52e8a05fb361dd844273d77543370f21bfed7a105ac66357ca80311a94d81897 |
| 08_Requirements/FunctionalRequirements.md | 3002ab737c13ccf5aa5aeb54b158bca36ee46a9b30943bbf807fe8eb6b251ed1 |
| 08_Requirements/NonFunctionalRequirements.md | a0048ca973cccb2aa7356d512079c7fce1fa40c763473386bb2bb9cb52b205e9 |
| 08_Requirements/NonFunctionalRequirementsMatrix.csv | 20e91c885be960ffef61745cb7a66c3b48c5cb04d6cd378fb740c9d83278753f |
| 08_Requirements/OpenIssues.md | e648a96801cc3d105d536bc2ea5f5d8b04eb22a7bce359a929b978a314483ad4 |
| 08_Requirements/P06InputPackage.md | 893149d1d2d9243dceed72a95a97d4952e86d38760e6dbf0c5fdb22117c58fb9 |
| 08_Requirements/README.md | d9b6f0842f0aa0622fe057037650ae342f42c4fad8bc784718a1ecdec50d8f48 |
| 08_Requirements/RequirementBlockers.md | f7761d01eb1d66f16b18f171b09fc313a085b383b7249a984ea8510450c7213f |
| 08_Requirements/RequirementDependencies.md | 1231238f01c687358bf27c2f227d8e6babe5bda0621047de65abff6137553a2f |
| 08_Requirements/RequirementPriorities.md | 8ec402bbdb7a4fe4930d08281112b3505ab26fc465122939a8f771bdf5b9411c |
| 08_Requirements/RequirementsMatrix.csv | ec098c9af67f11eb2d7dc27d21c61bb05717e7cbb52a3297e32a7bf6ead5a2d9 |
| 08_Requirements/RequirementsOverview.md | 357c6f8905ecf989363203ca4d15ef647e411ecf2be1b619485cc79fd993f878 |
| 08_Requirements/StageRequirementMapping.md | 82bfe9f1e67df98a2a3abbd673c4ffeb3674a800999f17b2888139e164622032 |
| 08_Requirements/TestCaseMatrix.csv | 9ddabc3cb157930bdc8a3043ffb2f110e3009872ccd89b02d01a12806cdac145 |
| 09_AIReports/P05CompletionReport.md | 99f04f1bbcff66f23f6c04b3004f7bdb7261f4205c96f23ceaec8702c9b02b98 |
| 09_AIReports/P06CompletionReport.md | 427a45f44156e54276c1779e3f459ae63b004af86d4319d2a04089c3f1c5a923 |
| 09_AIReports/P07CompletionReport.md | 54381557c3491ee54143b12550fdadce04451ff48487d67e8ed7e80dc916e276 |
| 09_AIReports/PendingDecisions.md | d2c74b39103564515f4a152a068d1551025c3a0848cc80c44abac27739481410 |
| 10_TechnicalFeasibility/P06-01_PlatformCapabilities.md | 146e1006adbbd00ee7d902f4fd502120cb1dc8275862541b573a5e33409393e8 |
| 10_TechnicalFeasibility/P06-02_PlayerData.md | 2ea8ca36844488d0a0933253a2b95d9ed413b68e1f7bc5c6420e3d46d3cc0dc1 |
| 10_TechnicalFeasibility/P06-03_LevelExperience.md | 6bbad4b1bc1b0c867fcd72cc204e5abd63e300f84ada842628d31a5141c65dc1 |
| 10_TechnicalFeasibility/P06-04_AttributesDamage.md | 88ab2c752ae2c20d1e5f7a338176b0abb86070c65d0804330ce705c86cb29877 |
| 10_TechnicalFeasibility/P06-05_ElementsMana.md | 2983265122b218df67d148869294554f971d3f1e1944bc6f9b6e13ebba1f55e6 |
| 10_TechnicalFeasibility/P06-06_SpellArchitecture.md | 89694248ee1784dcf7340e0a6662b8238a28d9b6fda463a9d6bf1867fb2a1b50 |
| 10_TechnicalFeasibility/P06-07_ResearchKnowledge.md | 4dadb2dd9359345c6a1bc92f8497c4709939f50445292c15489b335b30560c76 |
| 10_TechnicalFeasibility/P06-08_RitualBreakthrough.md | 62bbe6294b9d05c626e12082a19ad5d4f2d69328111801bd29fa7daef7ea8d3a |
| 10_TechnicalFeasibility/P06-09_CombatEquipmentClassSkill.md | c5ae871872c13813347d27714ca640f5c83be5c1a1bab0fbdc38c8e61127374e |
| 10_TechnicalFeasibility/P06-10_WorldQuestBoss.md | 6f7e9fe0ac7712e42365601d1e1385e94bd31b21cac45c0b1649941c7e790e1d |
| 10_TechnicalFeasibility/P06-11_MultiplayerAuthority.md | eb09f7e6893382479f004c702af938637e7a0e06696060c74470ab38ab781a9d |
| 10_TechnicalFeasibility/P06-12_PerformanceExtensibility.md | 983373e4c98fdef13466b0a3872f1a2de3cdf2c535dec95b4c914394a5c2b95b |
| 10_TechnicalFeasibility/P06-12_SpecialPowerExtension.md | c8d5b37f372e749f1fddc8dc94da71f85f09850df88432805673e0906e53ccc5 |
| 10_TechnicalFeasibility/P06-13_RiskAndPrototypeReview.md | a7a9e8ee48c0de55826af6627b193459a2823b129f58a755d2d7f15973d6fb11 |
| 10_TechnicalFeasibility/P06-14_FeasibilityConclusion.md | 22edb1c65aed13d013d76362acb135ce0ed8e87b49781dccdbfc0df817ee7339 |
| 10_TechnicalFeasibility/P07InputPackage.md | af5383eeb40e20a8ed5af657a521c89aecd1e8f54c70c48396892d41b13013b1 |
| 10_TechnicalFeasibility/PrototypeExecutionRoadmap.md | 9a1de7ba4d616d8c3a95dd686db96440563fc4d6453aec8aeab1bc9e95e579f9 |
| 10_TechnicalFeasibility/PrototypeValidationPlan.md | 4a7a8e81bb1f9425314e3548ee7a548d9d1852c1ec623648c627411639f2886e |
| 10_TechnicalFeasibility/README.md | f2a715ed5d3e2f1c52c5d5849db6386bf8e6e27f711ef7896192f4f9c2e24081 |
| 10_TechnicalFeasibility/SourceEvidence.json | 50e04e38c2433a86742d57ddc2a0c88a0e1ff107a466a977b72cc8d1e3adbe58 |
| 10_TechnicalFeasibility/TechnicalFeasibilityMatrix.csv | 3772f3dfe26b62b5ce9cde1752c7e5b95ce0f53347747589ebae0c09fa60d704 |
| 10_TechnicalFeasibility/TechnicalFeasibilityOverview.md | 68f4f9d6f9c5e083003de744e680b789ace93d6137f3d0b0542fc7a36da7c508 |
| 10_TechnicalFeasibility/TechnicalRiskRegister.md | 1f1e1b89a1bbffaa04455d8709d1ec5bf6a9fad20922c9e52339bcb2ba545d2c |
| 10_TechnicalFeasibility/TechnicalSources.md | a9bb9e1adeee5f7c18ac5a66cccc64033d44f12fe9169b5f5898924f762f5505 |
| 10_TechnicalFeasibility/TechnicalSubrangeTracking.csv | 72f31f0e4e7faea008a341be1b9148c9899f8a2313cc5e140bd91c538fd1ab85 |
| 11_ImplementationAllocation/Alpha01ImplementationBoundary.md | 1655912859e1563f53d05c26f28675cee28a9f576c105e050773958af502bf41 |
| 11_ImplementationAllocation/CapabilityGapAndFallback.md | d329780ee4faf9f5051dc5bbe3380adeab68b98240fdf3ef32539e38dfb2d501 |
| 11_ImplementationAllocation/CompatibilityRequirements.md | a6c95b2057df3073fde94f144b5b0a99c9c3ffb46ab082281936abc681c4223a |
| 11_ImplementationAllocation/DevelopmentWorkPackageMatrix.csv | 8bb632e6afe0af5eab4bb9d90424e054cfb1829021fc0c792f29ff2700bb0533 |
| 11_ImplementationAllocation/DevelopmentWorkPackages.md | c8860289825c7013c5c72a2688a283a8f1c72164f67b3cd3ace53481496e2c80 |
| 11_ImplementationAllocation/ImplementationAllocationMatrix.csv | 60d88e9596c8aa4031c1fa656e3d965882dfd983fafe78ddaac55841575f86eb |
| 11_ImplementationAllocation/ImplementationPrinciples.md | 9aa359f1aacd97595e6a5ac67bc29113dfe67119eca6d24c81d3f41dfec8276d |
| 11_ImplementationAllocation/OriginalDevelopmentScope.md | 561b94e7f45ee20eb1ca96e649b4331ded369ccdddc21764ee27cd1ff836e57d |
| 11_ImplementationAllocation/P07AllocationConclusion.md | 7a4f457cb213137e22b935aefc96647d01d4848a14c3b8a3214ad89d78063509 |
| 11_ImplementationAllocation/P08InputPackage.md | a79f4f9e91e58c1fbd54708ee2b95d981fd0d4eeb16bdfcd8aac32b4846fabd1 |
| 11_ImplementationAllocation/README.md | a09adf49d4e5d70039ed2be95ae5ffd636366fbff1d67545b13064463a9d0eb4 |
| 11_ImplementationAllocation/ThirdPartyCapabilityMatrix.csv | bde1a2ef76863786070864454711e2dac7f0d68ed4ffbdd4b092f34fa2deae39 |
| 11_ImplementationAllocation/ThirdPartyCapabilityRequirements.md | f87f5049391fbb9a9cc1f6d4e264a193e3b557323e2ef3f7588b3250bcae0c6c |
| 11_ImplementationAllocation/ThirdPartySelectionCriteria.md | 0a1d2fd4af7a60db79a9fa6860d624145a3031f3064ab03114e6e23899e55a25 |
| AGENTS.md | f6008cf28bed1d3a2020387abd478054ac57055d3e22c692cabf38067afd9786 |
| MagicAdventure_GDD_V1.1.md | 3a88b0128f28481305943d657ec591aaf3b192666ea404ff0440276f4328ca56 |
| README.md | 72df842b34eec33b2804dd21311a326cf78c989eb31eae569d053f02b4e09386 |
| WorkHandoff.md | c2eb4b361cf04ae48173594f9b371ef29319b7db36da4e914bff537a3970f9d9 |

外部来源索引见03_ModManagement/ModSourceRegister.md/SourceEvidence.json；本轮用户附件：425b9a31-1dea-4589-87bf-bc8642f03f21/已粘贴的文本.txt。

## 5. 新建及修改文件

| 操作 | 项目相对路径 |
| --- | --- |
| 新建 | 03_ModManagement/Alpha01/CandidateMods.md |
| 新建 | 03_ModManagement/CandidateRiskRegister.md |
| 新建 | 03_ModManagement/Categories/Combat.md |
| 新建 | 03_ModManagement/Categories/DevelopmentTools.md |
| 新建 | 03_ModManagement/Categories/Libraries.md |
| 新建 | 03_ModManagement/CombatCandidateComparison.md |
| 新建 | 03_ModManagement/CombatIntegrationOptions.md |
| 新建 | 03_ModManagement/ModCatalog.csv |
| 新建 | 03_ModManagement/ModCatalogFields.md |
| 新建 | 03_ModManagement/ModCompatibilityMatrix.csv |
| 新建 | 03_ModManagement/ModDependencyMatrix.csv |
| 新建 | 03_ModManagement/ModReleaseMatrix.csv |
| 新建 | 03_ModManagement/ModSelectionCriteria.md |
| 新建 | 03_ModManagement/ModSelectionPrinciples.md |
| 新建 | 03_ModManagement/ModSourceRegister.md |
| 新建 | 03_ModManagement/README.md |
| 新建 | 03_ModManagement/SourceEvidence.json |
| 新建 | 03_ModManagement/Validation/ModValidationPlan.md |
| 新建 | 09_AIReports/P08/P08-01_CatalogManagement_20261216_171846.md |
| 新建 | 09_AIReports/P08/P08-02_LibrariesDevelopmentTools_20261216_171846.md |
| 新建 | 09_AIReports/P08/P08-03_CombatCandidateScreening_20261216_171846.md |
| 新建 | 09_AIReports/P08/P08Batch1_Execution_20261216_171846.md |
| 先归档后更新 | AGENTS.md |
| 先归档后更新 | README.md |
| 先归档后更新 | WorkHandoff.md |
| 先归档后更新 | 00_ProjectManagement/DevelopmentRoadmap.md |
| 先归档后更新 | 00_ProjectManagement/VersionHistory.md |
| 先归档后更新 | 09_AIReports/README.md |
| 先归档后更新 | 09_AIReports/CurrentStatus.md |
| 先归档后更新 | 09_AIReports/LatestReport.md |
| 先归档后更新 | 09_AIReports/PendingDecisions.md |
| 先归档后更新 | 09_AIReports/PackageManifest.md |
| 新建审核包 | 09_AIReports/P08_CurrentReview.zip |

旧10管理文件及P07最终包副本归档`09_AIReports/Archives/BeforeP08Batch1_20261216_171846`；P07/P06/P05最终包原位保持，不覆盖历史阶段报告。

## 6. 实际完成

| 口径 | 实际结果 |
| --- | --- |
| 独立调查登记项目 | 27 |
| 已逐字段核验目标发行 | 23 |
| 有目标1.21.1/NeoForge文件证据的项目 | 23 |
| 仅平台发布哈希，未本地比对 | 21 |
| 无可靠发布哈希 | 2 |
| 依赖关系 | 17 |
| 兼容/重叠/身份关系 | 12 |
| 候选风险/未来验证场景 | 12 / 12 |
| Approved/Installed/Validated | 0 / 0 / 0 |

| 候选状态 | 项目数 |
| --- | --- |
| Candidate | 11 |
| Conditional | 8 |
| Deferred | 4 |
| Shortlisted | 4 |

| 完成报告要求 | 实际结果/边界 |
| --- | --- |
| 1 调查项目数 | 27 |
| 2 具体发行数 | 23，项目各一份目标文件元数据；不是所有列表版本都逐个研究 |
| 3 目标文件证据项目 | 23：21 Modrinth+2 CurseForge；元数据匹配非运行 |
| 4 候选状态 | {"Conditional": 8, "Shortlisted": 4, "Candidate": 11, "Deferred": 4} |
| 5 前置及辅助 | Cloth/playerAnimator/MezzConfig/Rhino由真实依赖驱动；查询/HUD/配置/脚本/诊断按用途候选 |
| 6 战斗候选 | 10当前战斗项目，另2旧/同名战斗参考；初始9种子均独立核身份，Drullkus同名另列 |
| 7 淘汰/延期 | Rejected0；Deferred4（MOD-011/012/026/027），各有版本/身份/范围原因 |
| 8 能力覆盖 | TPC-001～004有候选资料，TPC-012/015基础辅助；没有任何TPC宣告运行满足；不筛Boss/世界/完整优化 |
| 9 三类组合 | OPT-A综合框架有条件、OPT-B模块化优先补证、OPT-C原版增强基线/备用，均未批准或测试 |
| 10 体力冲突 | Epic/ParCool有体力，完全关闭证据不足；技能树可关闭不等体力可关闭；CR另有饥饿/冷却默认 |
| 11 原创兼容 | 属性/魔法/职业/MP/状态/资格/永久数据原创权威，不能用第三方技能/架势/回充替代 |
| 12 公开接口 | BC目标2.4.0 CombatFlags及JSON/WeaponAttributes；CR同版号开始翻滚；Flexible仅声明DodgeEvent/PerfectDodgeEvent；ParCool当前Wiki注册API和客户端体力边界 |
| 13 未确认语义 | 完整成功攻击/防御/闪避公共契约与版本绑定、真实ModID、关闭额外机制、端与许可部分待核 |
| 14 依赖 | MD17关系；{"required": 9, "optional": 6, "DescriptionRequired": 2}，精确范围/外部未解ID明示 |
| 15 风险 | 12 MRK Open、12 MX追踪；既有31TR/9ALQ不关闭，公开旧版本问题不外推新版本实测 |
| 16 许可 | 平台字段保留，Epic代码与资产分层；ARR/CC非商业等按实际分发证据核，Shield&amp;Parry作者整包允许声明记录 |
| 17 来源 | MS117来源记录，HTTP成功/失败及web补证分开；源码非发行字节、平台JAR哈希非本地核验 |
| 18 资料缺口 | 部分API504/404和CF直连/关系页失败；两CF目标文件web补证；Configured端/依赖、未读JAR ModID等保留 |
| 19 原型要求 | 12 MV候选场景关联现有PV，全部未执行；第三方Boss/多人分支待对象/范围授权 |
| 20 待负责人确认 | MSQ001～006：优先调查顺序、体力/额外机制边界、工具用途、许可/身份补证、后续隔离验证授权；不是最终采用 |



## 7. 功能需求总量

193原功能/88普通Alpha集合及P07归属保持；不把27Mod项目、23文件或17依赖当新增玩法功能。所有候选未Approved/Installed/Validated。

## 8. 功能领域及候选分类

| 原领域 | 功能数 |
| --- | --- |
| ATTR：属性系统 | 8 |
| BOSS：Boss与阶段突破 | 10 |
| CLASS：职业系统 | 8 |
| COMBAT：战斗系统 | 10 |
| CONTRACT：契约与禁忌魔法 | 15 |
| CORE：核心基础 | 7 |
| CURSE：诅咒系统 | 13 |
| ELEMENT：元素系统 | 12 |
| EQUIP：装备系统 | 9 |
| LEVEL：等级系统 | 7 |
| MAGIC：魔力系统 | 7 |
| MULTI：多人系统 | 11 |
| PLAYER：玩家管理 | 5 |
| RESEARCH：研究系统 | 15 |
| RITUAL：仪式系统 | 12 |
| SKILL：技能系统 | 6 |
| SPELL：法术系统 | 18 |
| WORLD：世界与探索 | 20 |

| 候选分类 | 独立项目数 |
| --- | --- |
| Combat | 10 |
| DependencyReference | 1 |
| DevelopmentTools | 9 |
| IdentityReference | 3 |
| Libraries | 4 |



## 9. 设计及候选状态

| 原设计状态 | 数量 |
| --- | --- |
| Confirmed | 159 |
| Deferred | 6 |
| Pending | 12 |
| Proposed | 16 |

| 候选状态 | 项目数 |
| --- | --- |
| Candidate | 11 |
| Conditional | 8 |
| Deferred | 4 |
| Shortlisted | 4 |

| 译名状态 | 项目数 |
| --- | --- |
| Community | 3 |
| Official | 1 |
| Provisional | 15 |
| Untranslated | 8 |

Official只为作者页提供中文名的MOD-010；同中文名的MOD-007仍Provisional，名字不能做身份。

## 10. 优先级与评价

原P0～P4：{"P0": 37, "P1": 98, "P2": 18, "P3": 34, "P4": 6}；原A/B/F/E/IM基线不改。本轮仅定性比较和建议调查顺序，无精确评分/排名、性能数据或工时承诺。

## 11. 依赖检查

原375分类关系/D88/F107图及88闭包保持；P08 MD平台required/optional及DescriptionRequired区分，外部未解引用保留原ID，不冒造目标候选。硬依赖只在采用对应来源时生效；空数组不作无依赖证明。单人不因候选双方安装要求而变多人合作前置。

## 12. 编号一致性

原193FR/15TPC/8CP/9ALQ/31TR/31PV/270TC/48NFR不变；新MOD27/MR23/MD17/MX12/MRK12/MV12/MSQ6均各自唯一，主表和派生清单一一引用；来源MS独立命名，不混P06 TS。

## 13. 文档矩阵一致性

ModCatalog项目主源/Release文件主源分离，依赖/兼容与中文名称各字段一致；分类文档/比较/Alpha均派生。179文件审核包重开CRC、178非自引用哈希与磁盘字节；LatestReport与本汇总完整一致。冻结GDD/P05/P06/P07矩阵/阶段原报告及包不改。

## 14. 设计冲突及证据不足

独立体力/外部技能、额外架势/真实反伤/跌落招架/充能、伤害重结算、客户端体力权威等均记录MRK/MX和ALQ，未擅自采纳/关闭；默认数值不转正式。旧1.20.1问题与目标版本证据分开；4Deferred不当资料不足淘汰，具体Mod无最终失败或通过结论。

## 15. 待确认事项

| 问题编号 | 主题 | 当前结论/候选 | 相关设计/归属依据 | 最小待确认事项 | 影响/责任与状态 |
| --- | --- | --- | --- | --- | --- |
| MSQ-001 | 下一轮战斗深入验证优先路线 | 方案B先补证较易分离职责；A保留有条件；C保留原版基线与备用。此为调查顺序建议，非最终采用 | ALQ-001 ALQ-002 | 是否同意先补B路线的服务端成功语义、资源/窗口和分发证据；不要求现在批准组合 | 相应候选定案/开发或验收前；负责人/ChatGPT确认，Codex补资料/验证；Open |
| MSQ-002 | A及ParCool无体力合规 | 没有充分证据证明完全移除体力并保留必要动作，不关闭ALQ | ALQ-001 ALQ-002 | 若无公开合规配置/有限适配路径，按GAP顺序比较替代，不自动自研或改设计 | 相应候选定案/开发或验收前；负责人/ChatGPT确认，Codex补资料/验证；Open |
| MSQ-003 | 第三方额外招架/架势/跌落招架/附魔 | 都是组件现有功能，不是已批准MagicAdventure玩法 | AD-07 ALQ-001 ALQ-002 | 对应组件开发前明确需保留的最小动作及如何关闭额外规则，不要求一次批准全部 | 相应候选定案/开发或验收前；负责人/ChatGPT确认，Codex补资料/验证；Open |
| MSQ-004 | 查询与开发工具采用边界 | JEI与EMI为替代候选；Jade可选；KubeJS/ProbeJS不是默认原创技术架构 | ALQ-005 ALQ-007 | 确定所需查询/信息与开发用途后再取舍；真实required依赖随所选文件走 | 相应候选定案/开发或验收前；负责人/ChatGPT确认，Codex补资料/验证；Open |
| MSQ-005 | 许可证/源码/实际ModID等证据缺口 | 发行元数据不等于已批准重分发，未核ModID保留待核验 | ALQ-001 ALQ-009 | 采用/安装前补目标文件内元数据、许可与所需分发方式，不能同名项目互套 | 相应候选定案/开发或验收前；负责人/ChatGPT确认，Codex补资料/验证；Open |
| MSQ-006 | 后续验证授权与候选版本固定 | 本轮不安装、不运行原型或游戏/性能测试 | AD-09 ALQ-001 ALQ-009 | 先审核本批资料；后续具体候选/隔离环境/最小规格确定后另行授权验证，不自动P08-04 | 相应候选定案/开发或验收前；负责人/ChatGPT确认，Codex补资料/验证；Open |

既有RQ21/TD14/ALQ9及六待定AD继续追溯。用户新名称管理要求是正式协作指令，已落实，不转待确认。

## 16. 未完成事项

P08本批最终审核、具体候选/组合批准、未核ModID/端/依赖/许可与接口、所有安装/原型/游戏/性能/多人验证；P08-04及后续未执行。27候选不是已安装数量，23发行元数据不是实际启动结果。

## 17. 遇到的问题与处理

优先复用03空目录与P07需求主源；发现多个Shield Parry/Configured身份，分别登记；部分GitHub/CF访问失败保留，web官方页补证有范围限制。源码读取只为资料，未写或执行游戏代码；CSV复用现有artifact-tool，不安装依赖。哈希区分响应/平台发行/本地审核包，未生成假JAR哈希。

## 18. 后续工作建议与停止

由用户主动上传P08_CurrentReview.zip供ChatGPT审核，按MSQ确认调查优先级/最小规格和后续验证授权。当前停止，不自动P08-04/11，不安装Mod/改Prism或运行原型，也不默认恢复通用动作自研。

