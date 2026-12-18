# P07-02 193项逐项归属分析执行报告

P07归属分析V0.1｜2026-12-16 15:30:37 +08:00｜GDD V1.1/需求V1.4/P06技术V0.4保持｜仅P07-01～04候选归属分析，未开发/原型/游戏验证


## 1. 任务名称及编号

P07-02 193项逐项归属分析执行报告

## 2. 执行时间

2026-12-16 15:30:37 +08:00（Asia/Shanghai）；本轮输出/归档时间，不编造更早操作日志。

## 3. 执行范围

仅P07-01～04；原则、193项主归属、88Alpha边界、15能力/8兼容语义。用户本轮P07附件§2明确“批准P06技术可行性研究阶段结束，进入P07”。该批准仅限P06资料及静态结构审核；不代表最终架构、原型、游戏功能、第三方兼容或性能通过。旧P06完成报告中的“待审核/P07未开始”保留当时时态，当前以本轮明确结论为准。本批归属仍待审核，不执行05～08/P08或任何原型/开发。

## 4. 读取文件

| 项目相对路径 | 读取快照SHA-256 |
| --- | --- |
| 00_ProjectManagement/DesignDecisions_P05-10.md | 51f4afc245fc5ee6e5e94d36be62e69fa96a4550ed5f075e68c4a8f5b4da5000 |
| 00_ProjectManagement/DevelopmentRoadmap.md | 14c359594ddc56a17ff444405dd5a10892b5c162935cce0d641bafa5ca8be3d4 |
| 00_ProjectManagement/FutureExpansion.md | a49fd6b20d74aa523a3d94494b622456ab2c6088f7c793b2275812caaebd13a6 |
| 00_ProjectManagement/OpenQuestions.md | feea9ee2099585d0effe88069a98b66206e30f1e08cdf7798e9d4ca4009c002b |
| 00_ProjectManagement/ProjectOverview.md | ce3350ec72f7d3c09bb46084c70a71872a91b8585f21f4b2d4bb086082226eb3 |
| 00_ProjectManagement/SystemDependencies.md | a5d46592da6c9990baa1aaa815f4dbca2cbd8f56579bde5c8342b1256881d2d3 |
| 00_ProjectManagement/VersionHistory.md | fcd257242549e21806a610f9196c139ef3643aaa2482ddf5d805d0d1ba5c3724 |
| 01_GameDesign/01_Worldview/Worldview.md | dcd5a2868f37c649cd637f6369f0abaf48aa795c3540a0b5a8e22de14b26dbc8 |
| 01_GameDesign/02_ElementSystem/ElementSystem.md | ac6cef675db8cae7650418f849900e1ec021d17fc76a94c10e45a3ff6a936a96 |
| 01_GameDesign/03_ClassSystem/ClassSystem.md | c47e58cca79b891e3b5fc72412b06dc8f47953462c6295aa44df4241205fe8bc |
| 01_GameDesign/04_CurseSystem/CurseSystem.md | 36a8da37c4c964f07a480436f1865baa0fd7ddc74adfe9ed0b931235eef43601 |
| 01_GameDesign/05_ContractSystem/ContractSystem.md | 42a5a4406a490f1c171d20cbebfe4579ccf2a82668a5c26b944f229e31936f85 |
| 01_GameDesign/06_MagicResearch/MagicResearch.md | 6b7b3bd671ea2b747a11c89f91edd8bbad29bb1569b53987163579416f91502c |
| 01_GameDesign/07_SpellSystem/SpellSystem.md | d66b7c49ec5fb56db4c5e50cb2de114ff10e0f69798477e9ea480d5032f5245b |
| 01_GameDesign/08_PlayerGrowth/PlayerGrowth.md | e16957ee8a3369b957a730298024d60d7f8c37a7217c942b5bf4363664657a12 |
| 01_GameDesign/09_CombatEquipment/CombatEquipment.md | 32121c989bc66d230ef4968cbf5cf352a3a1ec5d4969c8c633098e4a048a18cd |
| 01_GameDesign/10_WorldExploration/WorldExploration.md | 48e13aac844d5336786b1afbde07574b6d717d9f1c1fd5cd2c2c01896700ceab |
| 02_ProgressionDesign/Multiplayer.md | 4720de2f3def4626d8ae5250862a1ea1eba3697aa4dade6b677c162837292919 |
| 02_ProgressionDesign/ProgressionDesign.md | 3e9211a29f3734e26418939f440bee42bfc0e01fbbc8507b16be9e926b84447f |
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
| 09_AIReports/CurrentStatus.md | a78d9e43b1ca59b80d8b01d914edb74d201fe189c811470e046cbcf6c559cd10 |
| 09_AIReports/LatestReport.md | e1fedf5f8d23553872ee6bc865e3c26d792a370dfcb21ef50baece16186a7bd1 |
| 09_AIReports/P05CompletionReport.md | 99f04f1bbcff66f23f6c04b3004f7bdb7261f4205c96f23ceaec8702c9b02b98 |
| 09_AIReports/P06CompletionReport.md | 427a45f44156e54276c1779e3f459ae63b004af86d4319d2a04089c3f1c5a923 |
| 09_AIReports/PackageManifest.md | 98b801d32f5def5487d2e66d95a05cf0a994f0b1f2d28636ee0033a02521c46e |
| 09_AIReports/PendingDecisions.md | ed5bb26a9164d7f78967d5a7ccc16fe9d434a36267404716df6d32a44f0b28bd |
| 09_AIReports/README.md | b124568fa5c10ae3d2f9a6fddd67ec7c4e5606230f875afd6d192418a7c503bc |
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
| AGENTS.md | f6008cf28bed1d3a2020387abd478054ac57055d3e22c692cabf38067afd9786 |
| MagicAdventure_GDD_V1.1.md | 3a88b0128f28481305943d657ec591aaf3b192666ea404ff0440276f4328ca56 |
| README.md | 701806ff2a6fd1dea72acdc0c4a2bb0295daa7f1b3ce80ec0ff8760890d88f4d |
| WorkHandoff.md | dad5066c9c012e33abe49c3ca6b1bf8af8e8fa2ecf4c224fcaeed3256ed8d114 |

附件原文SHA-256 `87181ed9682846ff35771ace59d1efcc3e9beadbd1363402ff3976bfc4b8cc5b`；根目录/03_ModManagement已检查，无等价归属台账。本轮无外部候选查询/新技术证据。

## 5. 文件变更

| 类别 | 路径 |
| --- | --- |
| 新建 | 11_ImplementationAllocation/README.md |
| 新建 | 11_ImplementationAllocation/ImplementationPrinciples.md |
| 新建 | 11_ImplementationAllocation/ImplementationAllocationMatrix.csv |
| 新建 | 11_ImplementationAllocation/Alpha01ImplementationBoundary.md |
| 新建 | 11_ImplementationAllocation/ThirdPartyCapabilityRequirements.md |
| 新建 | 11_ImplementationAllocation/ThirdPartyCapabilityMatrix.csv |
| 新建 | 11_ImplementationAllocation/CompatibilityRequirements.md |
| 新建 | 09_AIReports/P07/P07-01_ImplementationPrinciples_20261216_153037.md |
| 新建 | 09_AIReports/P07/P07-02_FunctionAllocation_20261216_153037.md |
| 新建 | 09_AIReports/P07/P07-03_AlphaImplementationBoundary_20261216_153037.md |
| 新建 | 09_AIReports/P07/P07-04_CapabilityCompatibility_20261216_153037.md |
| 新建 | 09_AIReports/P07/P07Batch1_Execution_20261216_153037.md |
| 更新/先存原件 | 09_AIReports/CurrentStatus.md |
| 更新/先存原件 | 09_AIReports/LatestReport.md |
| 更新/先存原件 | 09_AIReports/PendingDecisions.md |
| 更新/先存原件 | 09_AIReports/PackageManifest.md |
| 更新/先存原件 | 09_AIReports/README.md |
| 更新/先存原件 | README.md |
| 更新/先存原件 | WorkHandoff.md |
| 更新/先存原件 | 00_ProjectManagement/DevelopmentRoadmap.md |
| 更新/先存原件 | 00_ProjectManagement/VersionHistory.md |
| 新建审核ZIP | 09_AIReports/P07_CurrentReview.zip |

修改前9管理文件及P06最终包副本归档`09_AIReports/Archives/BeforeP07Batch1_20261216_153037`；P06活动最终包及10_TechnicalFeasibility全部原字节保持。

## 6. 实际完成工作

| 项 | 数量/边界 |
| --- | --- |
| 归属分析原ID | 193/193，每项唯一；159 Confirmed/16 Proposed/12 Pending/6 Deferred保持 |
| IM主分类 | IM-01=47；IM-02=5；IM-03=5；IM-04=17；IM-05=1；IM-06=84；IM-07=34 |
| 88普通Alpha | 88/88派生边界映射，范围/分类/数据功能依赖闭包不变 |
| TPC/CP | 15个能力候选、8类兼容语义，不等于Mod数量/安装依赖 |
| 未决 | ALQ9与旧21RQ/14TD、6项待定AD保留，未定不强判最终归属 |
| P06冻结基线 | 187研究/阻塞+6FX、193×23/127×24，F/E/121来源/31TR/31PV不改 |
| 运行验证 | 31PV/270TC/48NFR全未执行；无任何候选满足性/新API/性能结果 |

原需求每项唯一主记录，复杂责任在同一行分列，不新增重复子范围权威文件；Alpha/TPC Markdown从CSV派生，兼容CP以CompatibilityRequirements为语义主记录。整合包提供完整魔法RPG冒险体验。原创Mod重点负责独立RPG成长/十阶突破/六属性/元素亲和反应/魔力/法术构筑执行/研究永久知识/职业技能/仪式/可选特殊力量/原创伤害战斗联动/原创世界魔力/永久数据与业务权威。允许用原版、NeoForge或获准通用技术能力支撑，不能因为IM-01就推定一项功能一个Java模块，也不能为了减少Java而丢原创规则。

通用主动格挡/闪避/招架/精准防御/翻滚、攻击动作动画、武器连招和通用动作状态机优先第三方。原创魔法防御/魔法位移/魔法反击、魔法近战及职业技能/元素/脱战业务与通用动作分开；这些是既有规则语义的职责边界，不因此补造具体法术/技能名单或强制Alpha新技能。原自研通用动作只历史/备用；若找不到可靠能力须提出方案等负责人重新确认，不能自动恢复自研。

原创Mod的基础开发/独立测试环境应尽可能仅用原版/NeoForge与批准小内容/受控语义样本，不硬依赖第三方动作。该环境验证原创业务/联动条件，不代表完整整合包通用动作/全部88项交付已验收；整包可以依赖未来正式选定组件提供完整通用动作，当前未确定任何具体组件或接口。


## 7. 功能及归属数量

| 主要类别 | 含义 | 193主项数 | 88普通Alpha主项数 |
| --- | --- | --- | --- |
| IM-01 | 原创Java实现 | 47 | 32 |
| IM-02 | 原版及NeoForge能力复用 | 5 | 5 |
| IM-03 | 第三方Mod复用 | 5 | 5 |
| IM-04 | 配置及数据驱动实现 | 17 | 17 |
| IM-05 | 第三方兼容及集成 | 1 | 1 |
| IM-06 | 混合实现 | 84 | 28 |
| IM-07 | 延期或待确定 | 34 | 0 |



## 8. 领域统计

| 领域 | 功能总数 | IM-01 | IM-02 | IM-03 | IM-04 | IM-05 | IM-06 | IM-07 |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| CORE | 7 | 0 | 1 | 0 | 6 | 0 | 0 | 0 |
| PLAYER | 5 | 2 | 0 | 0 | 0 | 0 | 2 | 1 |
| ATTR | 8 | 3 | 1 | 0 | 0 | 0 | 1 | 3 |
| LEVEL | 7 | 5 | 1 | 0 | 0 | 0 | 0 | 1 |
| RITUAL | 12 | 0 | 0 | 0 | 2 | 0 | 10 | 0 |
| ELEMENT | 12 | 6 | 0 | 0 | 1 | 0 | 3 | 2 |
| CLASS | 8 | 3 | 0 | 0 | 0 | 0 | 3 | 2 |
| SKILL | 6 | 4 | 0 | 0 | 0 | 0 | 0 | 2 |
| MAGIC | 7 | 1 | 0 | 0 | 1 | 0 | 3 | 2 |
| SPELL | 18 | 6 | 0 | 0 | 1 | 0 | 8 | 3 |
| RESEARCH | 15 | 4 | 0 | 0 | 1 | 0 | 9 | 1 |
| CURSE | 13 | 0 | 0 | 0 | 0 | 0 | 11 | 2 |
| CONTRACT | 15 | 0 | 0 | 0 | 0 | 0 | 14 | 1 |
| COMBAT | 10 | 4 | 1 | 3 | 0 | 0 | 2 | 0 |
| EQUIP | 9 | 0 | 1 | 0 | 0 | 0 | 6 | 2 |
| WORLD | 20 | 1 | 0 | 1 | 4 | 0 | 5 | 9 |
| BOSS | 10 | 3 | 0 | 1 | 1 | 1 | 3 | 1 |
| MULTI | 11 | 5 | 0 | 0 | 0 | 0 | 4 | 2 |



## 9. 设计状态统计

159 Confirmed/16 Proposed/12 Pending/6 Deferred不变；未确认内容/候选/延期共34项保留IM-07，未改变其原状态。

## 10. 优先级统计

原功能：P0=37；P1=98；P2=18；P3=34；P4=6；原B/A/F/E不改，IM不是重要性/开发顺序或最终批准。31PV的11/12/8优先级原文保持。

## 11. 依赖检查

375分类关系保持、D88/F107联合图无环，无自引或无效ID；普通Alpha88原D/F闭包仍88，不新增强制特殊力量/完整多人/隐藏职业/NPC势力/节点或主线。TPC/CP是职责关联非新增功能依赖；基于原版受控样本可独立开发原创业务，但不声称整包通用动作/Boss或88功能已交付。

## 12. 编号一致性

193主ID唯一、15TPC/8CP/9ALQ管理ID唯一，原TC270/NFR48/TS121/TR31/PV31/技术主表和127子记录编号保持。所有新旧交叉引用有效；没有具体第三方API或候选名称。

## 13. 文档矩阵一致性

IM主统计和领域交叉表按主记录去重；辅助类别/能力关联不重复计193。88节边界与原正式范围/主归属相符，能力主CSV与15节Markdown逐字段相符，CP引用有效。LatestReport完整同步时间戳汇总；P07包144文件，143非自引用实际哈希和CRC/磁盘字节生成后重开核验，P06最终包/所有设计需求技术源保护。

## 14. 冲突及证据缺口

RQ-008固定/有限重构、RQ-020槽关系、RQ-021界面等原冲突保留，不解决设计。CLASS-007等缺历史内容维持IM-07/F4/E0源状态；第三方能力未核实，不能据NeoForge基元推定某候选已满足。没有新玩法冲突；需防止把整包需求全算原创Java或把所有TPC当安装前置。

## 15. 待确认事项

| 归属问题ID | 主题 | 关联原功能 | 未决/候选 | 原追溯 |
| --- | --- | --- | --- | --- |
| ALQ-001 | 通用动作能力可获得性与兼容信号 | COMBAT-002 COMBAT-003 COMBAT-004 COMBAT-005 COMBAT-010 | 方向已定，候选/版本/行为语义未选；不能满足时提出取舍待负责人重确认，禁止自动恢复自研 | RQ-013/019；TR-014/017/025；PV-011/023 |
| ALQ-002 | 原创施法与通用动作/魔法能力边界 | SPELL-001 SPELL-003 SPELL-004 SPELL-014 SPELL-015 COMBAT-005 COMBAT-006 | 明确当期输入/取消/冷却/资源/状态联动语义；不定Java接口或默认退款 | AD-06/07；RQ-006/019；TR-010/014/021/025 |
| ALQ-003 | 装备内容与原创收益/固定词条归属 | EQUIP-001 EQUIP-002 EQUIP-003 EQUIP-004 EQUIP-005 EQUIP-006 EQUIP-009 | 原版/第三方内容比例和适配待确认；固定/有限重构冲突保留，不加基础职业使用锁 | AD-10；RQ-008；TR-012/013/015；PV-024 |
| ALQ-004 | Boss/任务内容承载与个人奖励接入 | BOSS-002 BOSS-003 BOSS-005 BOSS-007 BOSS-008 LEVEL-003 LEVEL-006 | 具体内容/凭证/终态与可靠个人完成信号待确认；通用任务框架及第三方Boss不强制，规则不能外包丢失 | RQ-002/009/011；TR-010/026/028；PV-007/026/027 |
| ALQ-005 | 界面辅助与基础操作入口 | PLAYER-001 SPELL-010 RITUAL-006 WORLD-006 | 可操作入口必保留，第三方辅助或基础自有显示待定；快捷栏/轮盘/书关系不自动定案 | RQ-006/021；TR-006/009/029；PV-018/028 |
| ALQ-006 | 世界内容来源与前两阶子范围 | WORLD-004 WORLD-007 WORLD-008 WORLD-012 WORLD-015 WORLD-016 | 原版/第三方结构、地形、维度映射待后续；不强制节点、完整主线或新增维度数量 | RQ-010/012/014；TR-022/024/027；PV-019/025 |
| ALQ-007 | 底层复用与原创权威数据责任 | PLAYER-002 PLAYER-003 LEVEL-001 LEVEL-006 RESEARCH-008 RITUAL-010 | 原创业务真值与平台存储/显示/物品责任需后续细化，P07本批不定格式/协议/架构 | TD-001～006；TR-002/003/004/010/012；PV-002/007/008/009 |
| ALQ-008 | 规格缺失/候选与可选长期实现 | CLASS-007 SKILL-006 SPELL-008 CURSE-013 CONTRACT-012 | 保留IM-07或带规格阻塞候选；不补历史职业/技能/施法名单，不把特殊执行器变普通Alpha依赖 | AD-02/06/08；RQ-004/006/007/016；PV-024/030/031 |
| ALQ-009 | 工程能力是否复用及实际验证环境 | CORE-007 SPELL-013 MAGIC-004 MULTI-005 | 诊断/优化能力只是候选，待实际规模/指标和研究环境后评估，不定最低配置/人数 | AD-11；RQ-013；TR-001/016/029；PV-013/029 |

原21RQ/14TD和AD-02/03/06/07/10/11剩余子规格保留；第三方优先方向已定，具体提供者/接口/适配和最终归属未定。

## 16. 未完成事项

P07第一批候选待审核，05～08/P08未执行；未形成最终Java职责清单/模块/接口/网络协议/具体Mod列表。31TR未关闭、31PV/270TC/48NFR未执行；无新技术或候选满足性/性能/实际游戏证据。

## 17. 执行问题及处理

03_ModManagement无等价台账，按要求新建11目录，保留03用于后续具体管理，不重复建立需求/技术主源。主表按责任分列避免重复权威；34非Confirmed/延期不强定；通用动作主要候选第三方，不选候选不填API。CSV复用既有artifact-tool内存单元格往返后写UTF-8 BOM/CRLF，无安装依赖或游戏代码。

## 18. 后续建议与停止点

用户主动上传P07_CurrentReview.zip等待ChatGPT审核；通过后由用户授权安排第二批，优先确认ALQ及子范围分工/既有规格。当前不进入05～08/P08，不筛选任何具体Mod，不恢复自研通用动作。

## 本轮17项归属完成报告要点

| 要求 | 实际结果 |
| --- | --- |
| 1 实际分析 | 193项逐项记录，含6延期仅追溯，不把延期深入实现 |
| 2 完整性 | 193原ID/名称/状态/领域及既有A/P/B/F/E镜像逐一对应，源文件原字节保护 |
| 3 IM主类别 | IM-01=47；IM-02=5；IM-03=5；IM-04=17；IM-05=1；IM-06=84；IM-07=34；全部候选而非最终批准 |
| 4 领域统计 | 18领域按7个IM主类别交叉统计见本报告 |
| 5 原创Java候选 | IM-01原创业务重点；IM-06也可能含原创逻辑，不能把数量直接算工时或一个功能一个Mod |
| 6 原版/NeoForge | 原版基础攻击/生命/装备替换/正常XP及平台注册/数据/属性/事件/网络等子范围，P06限制保留 |
| 7 第三方范围 | 通用动作优先；装备/Boss/世界/框架/UI/工程候选不全强制Alpha，未选任何Mod |
| 8 配置数据 | 获批内容/参数/条件/映射和静态约束；候选公式/职业/配方不转正式 |
| 9 兼容 | 8CP分别定义输入/语义/输出/权威/重复/版本/无接口取舍/未来验收，不定API |
| 10 Alpha | 88逐项映射，只前两阶+20突破III交接，四模式/AD-04/05不变 |
| 11 能力数量 | 15TPC唯一编号，要求不是已有某Mod可满足的结论 |
| 12 未决归属 | ALQ-001～009，具体候选/接口/内容/UI/数据分工待后续；6FX/28非Confirmed保留IM-07 |
| 13 原型 | 直接风险/计划引用从P06聚合，全部未执行；静态约束本身用文档审查但相关运行系统仍验证 |
| 14 战斗职责 | 通用动作优先第三方、原创魔法能力/规则另管，独立基础开发不必预装动作Mod；缺能力不得自动恢复自研 |
| 15 错误依赖检查 | 原88 D/F闭包仍88，无强制CURSE/CONTRACT/MULTI领域；TPC/CP关联不作新依赖边，不恢复NPC势力/节点主线强制 |
| 16 一致性 | 193主记录、15TPC/8CP和88派生视图引用/字段/统计一致；ZIP144与143非自引用哈希核验 |
| 17 第二批建议 | 等待审核后由用户安排P07-05～08具体工作，优先讨论ALQ及子范围分工；本轮不执行，不进入P08 |



