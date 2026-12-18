# P08-15/16读取与变更索引

P08补充调查V0.6｜2026-12-17T17:09:33+08:00｜仅P08-15/16；用户设计选型已登记，未下载/安装/锁版/运行

## 正式交付

14新建/29更新（含包外SHA），另重建审核ZIP。修改前29原件+旧233文件包及归档清单在`09_AIReports/Archives/BeforeP08Supplement_20261217_170933`。

| 路径 | 本轮变化 |
| --- | --- |
| 00_ProjectManagement/OpenQuestions.md | 更新（旧件归档） |
| 03_ModManagement/AlexCavesDimensionMigrationFeasibility.md | 新建 |
| 03_ModManagement/AlexSeriesInvestigation.md | 新建 |
| 03_ModManagement/AlexSeriesPrototypeValidationPlan.md | 新建 |
| 03_ModManagement/Alpha01/AlphaCandidateSelection.md | 更新（旧件归档） |
| 03_ModManagement/Alpha01/CandidateMods.md | 更新（旧件归档） |
| 03_ModManagement/Alpha01/CandidateVersionConstraints.md | 更新（旧件归档） |
| 03_ModManagement/Alpha01/DevelopmentEnvironmentCandidates.md | 更新（旧件归档） |
| 03_ModManagement/Alpha01/ModEnvironmentMatrix.csv | 更新（旧件归档） |
| 03_ModManagement/CandidateRiskRegister.md | 更新（旧件归档） |
| 03_ModManagement/LegendaryMonstersInvestigation.md | 新建 |
| 03_ModManagement/ModCatalog.csv | 更新（旧件归档） |
| 03_ModManagement/ModCatalogFields.md | 更新（旧件归档） |
| 03_ModManagement/ModCompatibilityMatrix.csv | 更新（旧件归档） |
| 03_ModManagement/ModDependencyMatrix.csv | 更新（旧件归档） |
| 03_ModManagement/ModReleaseMatrix.csv | 更新（旧件归档） |
| 03_ModManagement/ModSelectionCriteria.md | 更新（旧件归档） |
| 03_ModManagement/ModSelectionDecisionSummary.md | 更新（旧件归档） |
| 03_ModManagement/ModSelectionPrinciples.md | 更新（旧件归档） |
| 03_ModManagement/ModSourceRegister.md | 更新（旧件归档） |
| 03_ModManagement/P08SelectionConclusion.md | 更新（旧件归档） |
| 03_ModManagement/P08SupplementaryRoadmap.md | 新建 |
| 03_ModManagement/P09InputPackage.md | 更新（旧件归档） |
| 03_ModManagement/README.md | 更新（旧件归档） |
| 03_ModManagement/SelectionDecisionHistory.md | 新建 |
| 03_ModManagement/SourceEvidence.json | 更新（旧件归档） |
| 03_ModManagement/SpecialIntegrationRequirements.md | 新建 |
| 03_ModManagement/UserModSelectionBaseline.md | 新建 |
| 03_ModManagement/UserModSelectionMatrix.csv | 新建 |
| 03_ModManagement/Validation/ModValidationExecutionRoadmap.md | 更新（旧件归档） |
| 03_ModManagement/Validation/ModValidationPlan.md | 更新（旧件归档） |
| 09_AIReports/CurrentStatus.md | 更新（旧件归档） |
| 09_AIReports/LatestReport.md | 更新（旧件归档） |
| 09_AIReports/P08/P08-15_UserSelections_20261217_170933.md | 新建 |
| 09_AIReports/P08/P08-16_AlexInvestigation_20261217_170933.md | 新建 |
| 09_AIReports/P08/P08Supplement_Execution_20261217_170933.md | 新建 |
| 09_AIReports/P08/P08Supplement_ReadAndChangeIndex_20261217_170933.md | 新建 |
| 09_AIReports/P08/P08Supplement_StaticVerification_20261217_170933.md | 新建 |
| 09_AIReports/P08_CurrentReview.zip.sha256 | 更新（旧件归档） |
| 09_AIReports/PackageManifest.md | 更新（旧件归档） |
| 09_AIReports/PendingDecisions.md | 更新（旧件归档） |
| README.md | 更新（旧件归档） |
| WorkHandoff.md | 更新（旧件归档） |

## 实际读取的旧包与项目资料

初始233文件已逐项解码读取并对磁盘核SHA；重点语义分析为AGENTS/README/WorkHandoff、GDD V1.1、需求/Alpha/验收/技术/归属与Mod管理。下表是实际只读读取索引，读取/结构检查不等于全部设计被重新验收。

| 项目相对路径 | 读取字符数 | 读取SHA-256 |
| --- | --- | --- |
| .gitignore | 2312 | 924626688b9fcb3273834790114545f1399b5a016187ea2b33c739b8a3eae8d2 |
| 00_ProjectManagement/DesignDecisions_P05-10.md | 4184 | 51f4afc245fc5ee6e5e94d36be62e69fa96a4550ed5f075e68c4a8f5b4da5000 |
| 00_ProjectManagement/DevelopmentRoadmap.md | 4693 | 4d3354c6b596849e6fbb786ac3e9cebb81ed38cbac437fd41dfa90e7d29a2be6 |
| 00_ProjectManagement/FutureExpansion.md | 296 | a49fd6b20d74aa523a3d94494b622456ab2c6088f7c793b2275812caaebd13a6 |
| 00_ProjectManagement/OpenQuestions.md | 1211 | feea9ee2099585d0effe88069a98b66206e30f1e08cdf7798e9d4ca4009c002b |
| 00_ProjectManagement/ProjectOverview.md | 1067 | ce3350ec72f7d3c09bb46084c70a71872a91b8585f21f4b2d4bb086082226eb3 |
| 00_ProjectManagement/SystemDependencies.md | 523 | a5d46592da6c9990baa1aaa815f4dbca2cbd8f56579bde5c8342b1256881d2d3 |
| 00_ProjectManagement/VersionHistory.md | 4401 | 3934091992a2e68cade5763cf6986d63f54bf97285f42c935d16fb459db92e22 |
| 01_GameDesign/01_Worldview/Worldview.md | 622 | dcd5a2868f37c649cd637f6369f0abaf48aa795c3540a0b5a8e22de14b26dbc8 |
| 01_GameDesign/02_ElementSystem/ElementSystem.md | 611 | ac6cef675db8cae7650418f849900e1ec021d17fc76a94c10e45a3ff6a936a96 |
| 01_GameDesign/03_ClassSystem/ClassSystem.md | 549 | c47e58cca79b891e3b5fc72412b06dc8f47953462c6295aa44df4241205fe8bc |
| 01_GameDesign/04_CurseSystem/CurseSystem.md | 614 | 36a8da37c4c964f07a480436f1865baa0fd7ddc74adfe9ed0b931235eef43601 |
| 01_GameDesign/05_ContractSystem/ContractSystem.md | 591 | 42a5a4406a490f1c171d20cbebfe4579ccf2a82668a5c26b944f229e31936f85 |
| 01_GameDesign/06_MagicResearch/MagicResearch.md | 449 | 6b7b3bd671ea2b747a11c89f91edd8bbad29bb1569b53987163579416f91502c |
| 01_GameDesign/07_SpellSystem/SpellSystem.md | 793 | d66b7c49ec5fb56db4c5e50cb2de114ff10e0f69798477e9ea480d5032f5245b |
| 01_GameDesign/08_PlayerGrowth/PlayerGrowth.md | 1424 | e16957ee8a3369b957a730298024d60d7f8c37a7217c942b5bf4363664657a12 |
| 01_GameDesign/09_CombatEquipment/CombatEquipment.md | 1124 | 32121c989bc66d230ef4968cbf5cf352a3a1ec5d4969c8c633098e4a048a18cd |
| 01_GameDesign/10_WorldExploration/WorldExploration.md | 786 | 48e13aac844d5336786b1afbde07574b6d717d9f1c1fd5cd2c2c01896700ceab |
| 02_ProgressionDesign/Multiplayer.md | 507 | 4720de2f3def4626d8ae5250862a1ea1eba3697aa4dade6b677c162837292919 |
| 02_ProgressionDesign/ProgressionDesign.md | 3396 | 3e9211a29f3734e26418939f440bee42bfc0e01fbbc8507b16be9e926b84447f |
| 03_ModManagement/Alpha01/AlphaCandidateSelection.md | 36278 | 3eb2ee95702a712411d0011908e68fdfa8643fac5f7457552a0177e1c6e3ea4f |
| 03_ModManagement/Alpha01/CandidateMods.md | 10429 | a2eba0d5aa770797dc13a4f49f540cbced6cccdebc1b9a599fe5cc5a06a07fa4 |
| 03_ModManagement/Alpha01/CandidateVersionConstraints.md | 9547 | 82113ac54d9360c6c97eb2cdcefec32966212481250cea227829cb06f2582341 |
| 03_ModManagement/Alpha01/DevelopmentEnvironmentCandidates.md | 8508 | 819fd901fc2c3815459f518589c98787806f5a58c3a829a2a26f899086db3a5f |
| 03_ModManagement/Alpha01/ModEnvironmentMatrix.csv | 166930 | 1ed3f463df1f14e42d3ce08d2a98e91365f3c18dd06426bbafb96de1717ea3a0 |
| 03_ModManagement/AnimationVisualCandidateComparison.md | 3351 | bc97655c50a3ff2817d8ef0ad4df8b45ed23307cf6a880c3cfb0a906dc77bb8b |
| 03_ModManagement/BossCandidateComparison.md | 2746 | 1ea6511893027ac58e17a447b097934b17ca16e86c31f6c899a4aaeed11a233d |
| 03_ModManagement/CandidateRiskRegister.md | 16121 | e0b2eba4552c47b57e524ae3ac20c11cb0f9cc14e082f6cd73db7f46d26d8bec |
| 03_ModManagement/Categories/Bosses.md | 9597 | ca3dab472cf3817870a23283631f24813d93b08156b28b6fc0fbcd9643103c37 |
| 03_ModManagement/Categories/Combat.md | 13269 | b54814ce38a213168305c5e8dc84a90672bee759442c1e75d3849240ae0c49f6 |
| 03_ModManagement/Categories/DevelopmentTools.md | 10150 | 5a28bcd1dbcef991d2a43a9d75e69bc222cb2a7906e149d9b7054c7a29dfc8e6 |
| 03_ModManagement/Categories/Dimensions.md | 11750 | c6f2ba4018ded93d11d844dc34b8374af7cb99adc6ca5e4b3b001a94a4f700cb |
| 03_ModManagement/Categories/Equipment.md | 10259 | ebe6d8e5d234b686462c17efdb226e429712e77e66a64b35b8e2de3c3761080d |
| 03_ModManagement/Categories/Exploration.md | 9072 | 42c2e2d521c4a2e105e3a0aff4bd9a0d6e70e565baf65dba4d02a1b4fcaf9c97 |
| 03_ModManagement/Categories/Interface.md | 2463 | c660973ab35678a966b615c9bdfb62749521893ae16c55e847a72f7d5d709c5f |
| 03_ModManagement/Categories/Libraries.md | 7329 | b04feeee87f5038bcc5862c7b4e56133f170b1593a12ec289806fb3ff2817caa |
| 03_ModManagement/Categories/Performance.md | 1964 | 82d85b194cf297c73cff4a06bdaf5d3f27227c0037ec1e99094f3bd26cc81512 |
| 03_ModManagement/Categories/Quests.md | 7338 | 79e82ce9275ff67c7230b83678fd988f95268f7e89f42de400fbd498a515d2d0 |
| 03_ModManagement/Categories/VisualEffects.md | 1560 | 143837bfa51ce80cd513542af57c1c4aed950cd9a80a30b73042b947f46acefc |
| 03_ModManagement/Categories/WorldGeneration.md | 10462 | 11f1697e7ec91a5fa77e390e221125b23e4ea20fba9bca13dc63df4ae383c336 |
| 03_ModManagement/CombatCandidateComparison.md | 12833 | a1a646a16dd19428293d0220c70536669936a57aa7264f7427795eb0d3b5ddd5 |
| 03_ModManagement/CombatIntegrationOptions.md | 3012 | 237259ddeb5095184ca9a2e2049b04b4f2f5723c678062d7ca9b6270d5ab4c1a |
| 03_ModManagement/DimensionCandidateComparison.md | 3349 | f14ff4cfd1fd05e1299ae5eaec9f12b6141bc8fec590934620ef76d7f9c1e42c |
| 03_ModManagement/EquipmentCandidateComparison.md | 2111 | caa8952f824c3ba40ac692c2545596fa6320a0a8503a086eaa9131d6769c9917 |
| 03_ModManagement/ExplorationCandidateComparison.md | 2259 | da03ab6487ebdf017043b5188b7af4380c8e70306efca49c65ccd3273647d02b |
| 03_ModManagement/InterfaceCandidateComparison.md | 4592 | 2f2af9c1af2bb62c4aee5a23d1b24bccbe143bed9946ae7bcb9dbfafa499bb50 |
| 03_ModManagement/ModCatalog.csv | 141160 | c81feb008bb5e2b61cfb1972989407615dbb3125a21872157723eef1e981629d |
| 03_ModManagement/ModCatalogFields.md | 6567 | 17b3d25ba331853f18bb5e2ba3fe75921858c6eb6051a9bd70311ecddc96ac14 |
| 03_ModManagement/ModCompatibilityMatrix.csv | 21997 | a86f5dc562b80b4b03c8d5f408ecc39dac9cdd08784631f2899419c002c91a82 |
| 03_ModManagement/ModCompatibilityReview.md | 31847 | 1e76356ae18d221911bf17b91af645a696f18ad065ac9ba15ace8e9380cd5bac |
| 03_ModManagement/ModDependencyMatrix.csv | 22093 | e57239f9cdcaf80c15fe5bf4b81ef8987ffada758494db7614e346f45e26d305 |
| 03_ModManagement/ModDependencyReview.md | 8454 | ea5d005796e9888a553f5837c1d959add552a5a6a5979ab3cf28ba1215d57ee2 |
| 03_ModManagement/ModReleaseMatrix.csv | 74370 | 97f35f6e772e53fe50edd5713ab5e717874dab91060a2613f44a007a09692463 |
| 03_ModManagement/ModSelectionCriteria.md | 2747 | ce3947c815518c886c3660bdf29b0204260bb303839f680b775b211b10e10e31 |
| 03_ModManagement/ModSelectionDecisionSummary.md | 3174 | 7e29717bba7450293dcaf9530197d061fe4de5344a1a8e35e791b4bc6525a50c |
| 03_ModManagement/ModSelectionPrinciples.md | 2664 | f657a2dcbd59d7de30a64fa9c025c6b2400ab15e2d779d86717d43c01a799f41 |
| 03_ModManagement/ModSourceRegister.md | 109318 | b49eb0e653a687cc1bebf0a28be6db41b0d76cdc372c56cf12c2e51597f73220 |
| 03_ModManagement/P08SelectionConclusion.md | 1569 | efb230b888dcc0ea21a7d8784503cf9a84902f055a6748ece79e05101b65ab76 |
| 03_ModManagement/P09InputPackage.md | 1857 | f7ee7154f0fd6ad7f2f09d59793216eb9baf169773905d9bc647bdf6c2dda0c7 |
| 03_ModManagement/PerformanceCandidateComparison.md | 6018 | 469edee2436b573ee5f025b26dbe892a098afd43b923e45e415187e7a3928681 |
| 03_ModManagement/PerformanceValidationPlan.md | 4440 | 450d53ed03024c45b7b6732c1dd360e5333bb11f90114d7556004c968a91a646 |
| 03_ModManagement/QuestCandidateComparison.md | 2199 | 68e6a26799624c022c7a61acc78a6d0421fe2f877437140b0baf4c4d91db4c49 |
| 03_ModManagement/README.md | 1312 | 2b4bfc1237fb54c718165b947d2239ea50d1e831278c2acd6418e0338626855b |
| 03_ModManagement/SourceEvidence.json | 421156 | 4c73a83a18def9de8399f85ae01037cc44bd8906501c6f5335645ca6eb0d16fb |
| 03_ModManagement/ThirdPartyCapabilityCoverage.md | 6914 | b8b1413444e08738ddee2a6952ae009e44f71a5092dc040ffb7ff234d0033185 |
| 03_ModManagement/Validation/ModValidationExecutionRoadmap.md | 10692 | 95e23d7c01df7e5ae1d6e6f6d6477124fdc99af2ac56ae2bb3d7c80a5c127792 |
| 03_ModManagement/Validation/ModValidationPlan.md | 23994 | 820ebece3a94cef6961fefc2c6ea36b0f79d7e82472353b32a7e0d46427b8f1d |
| 03_ModManagement/WorldGenerationCandidateComparison.md | 2491 | fde64389689b33ddec42e19392f194e25ab470333fab5c50b360cb0fb8073b96 |
| 03_ModManagement/WorldIntegrationOptions.md | 2091 | ab27ea302538a20759e0f6ef244a895944fc5f815a577e8bad2ed18bee786272 |
| 08_Requirements/AcceptanceCriteria.md | 245543 | 9871582226c61b03d383560afb4f033ecb09a9dd42b7d9e64de58ccbfc279d7f |
| 08_Requirements/Alpha01AcceptanceBaseline.md | 95677 | ffebb0e3c798ac7cc08b45f6cd4d43cc707ab7711070c5f4531bd4f547995ac2 |
| 08_Requirements/Alpha01AcceptanceDraft.md | 319 | d6a4a395dbd4ffb237d066e9c29ba9f2ddf26b15156ef4b96682816debf3b3f5 |
| 08_Requirements/Alpha01Blockers.md | 5624 | e990b8eed004fefd68829585bb1416f7543012d6c5ed42d4e55ec68b2a7ba908 |
| 08_Requirements/Alpha01DeliveryPlan.md | 3274 | 3cf9d1368b5ec9776ea5b48be7ff5b2ffdc5f47efcaf24c4c2efd3863547ab86 |
| 08_Requirements/Alpha01Scope.md | 226593 | 1f342e2786ab98e77e16386b8d3ed0691c8fcfa4c400e500028f4a192c698659 |
| 08_Requirements/Alpha01ScopeMatrix.csv | 149598 | b6dc5b9c62cb8e426249160995b0d398b1cc5cc52d7eabc4b7584fa60d8e8fee |
| 08_Requirements/DevelopmentOrder.md | 13831 | 14b4d0de0d648047c574265b8cfd746d6cb70954af61a9f48d0fb3fd2322cb6a |
| 08_Requirements/Domains/ATTR.md | 10168 | dd685775de39b2db83361796221f25de06307378f1612f0e93801f0b2614528c |
| 08_Requirements/Domains/BOSS.md | 14589 | 7094b458301008ac54e094aa02a4936586b073461bcc65a043e1667e2f6e4eeb |
| 08_Requirements/Domains/CLASS.md | 10284 | ef721704e654fd3b93ef32afeb10d2c42f6d39f38f3d9a78a18ad6cedf4df5e8 |
| 08_Requirements/Domains/COMBAT.md | 12314 | 84efebe49b28b579e09cf72dc96666e5ac8be3bff73777681ffbceefb5843021 |
| 08_Requirements/Domains/CONTRACT.md | 19225 | 259fb82b8ed148a2316038f02af80e61200406191169772c791264d709d1fa24 |
| 08_Requirements/Domains/CORE.md | 9219 | 2e23a48ac0aa65ebf2436774fe086578645bae408b7df10796d3375b76b0f36c |
| 08_Requirements/Domains/CURSE.md | 16360 | daa5db7c9cde61caa7f81675d580cf2bf19ba43e49ad11d49f428cc2d67f1716 |
| 08_Requirements/Domains/ELEMENT.md | 15548 | 00fad27e04dbdf1c00104942edb386da4f014d023a52e463d90edb1c270cd689 |
| 08_Requirements/Domains/EQUIP.md | 11264 | 3467b3a042559ab7a948d0111369540b13ca42cdd7a2485504118810deb5547f |
| 08_Requirements/Domains/LEVEL.md | 10345 | 3b5df00d48f113d1abc11d67fa4eb2565bfdf517be8ab28f485d0c4fb36d0eae |
| 08_Requirements/Domains/MAGIC.md | 8866 | 6977b376f2f3fde086f38c728d0d8496db817f79688ee127e0edb6eb69e35ecc |
| 08_Requirements/Domains/MULTI.md | 13870 | b0d3ad6178f3b0251ed37e37fcb779a62aec74915651f6f38316da0eb8ae0e75 |
| 08_Requirements/Domains/PLAYER.md | 7005 | 1d3d2e44535c6c303d1f20f672fd3b3576be6f2b4ed447454b434f5e5a4db972 |
| 08_Requirements/Domains/RESEARCH.md | 19250 | d8aa2f2c471552d99a0b6b61016d783e79c887df6c026c95310a040010906740 |
| 08_Requirements/Domains/RITUAL.md | 17478 | b447da8543b185e76a4565ac344fd0d6cf36046bbb616277f0465dd717c4f638 |
| 08_Requirements/Domains/SKILL.md | 7637 | 8b2672bc7d64b01dcd834cab1958fa9d2df4adb77a4e3966410f3b0f9038f0d7 |
| 08_Requirements/Domains/SPELL.md | 22643 | 39831d02391198b3e5d1bc8ec8c721575969081b250d50b2918b0069af4254eb |
| 08_Requirements/Domains/WORLD.md | 25392 | 52e8a05fb361dd844273d77543370f21bfed7a105ac66357ca80311a94d81897 |
| 08_Requirements/FunctionalRequirements.md | 247399 | 3002ab737c13ccf5aa5aeb54b158bca36ee46a9b30943bbf807fe8eb6b251ed1 |
| 08_Requirements/NonFunctionalRequirements.md | 37900 | a0048ca973cccb2aa7356d512079c7fce1fa40c763473386bb2bb9cb52b205e9 |
| 08_Requirements/NonFunctionalRequirementsMatrix.csv | 27582 | 20e91c885be960ffef61745cb7a66c3b48c5cb04d6cd378fb740c9d83278753f |
| 08_Requirements/OpenIssues.md | 3565 | e648a96801cc3d105d536bc2ea5f5d8b04eb22a7bce359a929b978a314483ad4 |
| 08_Requirements/P06InputPackage.md | 2356 | 893149d1d2d9243dceed72a95a97d4952e86d38760e6dbf0c5fdb22117c58fb9 |
| 08_Requirements/README.md | 1258 | d9b6f0842f0aa0622fe057037650ae342f42c4fad8bc784718a1ecdec50d8f48 |
| 08_Requirements/RequirementBlockers.md | 5615 | f7761d01eb1d66f16b18f171b09fc313a085b383b7249a984ea8510450c7213f |
| 08_Requirements/RequirementDependencies.md | 57044 | 1231238f01c687358bf27c2f227d8e6babe5bda0621047de65abff6137553a2f |
| 08_Requirements/RequirementPriorities.md | 26929 | 8ec402bbdb7a4fe4930d08281112b3505ab26fc465122939a8f771bdf5b9411c |
| 08_Requirements/RequirementsMatrix.csv | 177477 | ec098c9af67f11eb2d7dc27d21c61bb05717e7cbb52a3297e32a7bf6ead5a2d9 |
| 08_Requirements/RequirementsOverview.md | 1258 | 357c6f8905ecf989363203ca4d15ef647e411ecf2be1b619485cc79fd993f878 |
| 08_Requirements/StageRequirementMapping.md | 28442 | 82bfe9f1e67df98a2a3abbd673c4ffeb3674a800999f17b2888139e164622032 |
| 08_Requirements/TestCaseMatrix.csv | 151236 | 9ddabc3cb157930bdc8a3043ffb2f110e3009872ccd89b02d01a12806cdac145 |
| 09_AIReports/Archives/AGENTS_BeforeAIReports_20261215_143537.md | 346 | 131447e20b4be93f246797d4fdc4d8ab58bb12ea53e01bf8d7e81c37fc4984b6 |
| 09_AIReports/Archives/AIHandoffSetup_20261215_143537.md | 5590 | 612ab269a161f54dc57334444e9e109871e875d3c71eac73d48f2b7b13d24368 |
| 09_AIReports/Archives/P05Batch2_Execution_20261215_145956.md | 5318 | e28905d34a4f4f29c316300ddeb207f3910d937fd9578bf60bee84c36446ecda |
| 09_AIReports/Archives/P05Batch3_Execution_20261215_154245.md | 7443 | 096e095a48003906c405ac4ae1a1ca13260750291245ff5e8ee8e168fea93f19 |
| 09_AIReports/CurrentStatus.md | 1281 | 3bf3989ea725b16ac647d33aa3980f816f0bde8def71a771546fd20f0142d077 |
| 09_AIReports/LatestReport.md | 9600 | 6539edb889fa26c60c3293ecd5647ad091afc15ba6ea7115660a528804f0038b |
| 09_AIReports/P04/P04_InitializationReview_20261215_143537.md | 4469 | 16d400eb8907802e0d310cbb2e94bc314a99052d56fe48b44e6b0a60d6347568 |
| 09_AIReports/P05/P05-01_DomainClassification_20261215_143537.md | 4349 | d01a0ae04adc9879e28d47b967528cbcf07b109a4dbf41ffeda3507c0960d6d9 |
| 09_AIReports/P05/P05-02_FunctionalDecomposition_20261215_143537.md | 4376 | 79c4d6b235d4cb32ae460c602322bb0420d85e8db9ea2d4194630870d7dce907 |
| 09_AIReports/P05/P05-03_UniqueIdentifiers_20261215_143537.md | 4303 | 17de08e35fe0e4c64141ce839263833f779521cbab9af1c7bbd430523bb9d3b2 |
| 09_AIReports/P05/P05-04_PriorityAnalysis_20261215_145956.md | 5309 | 670bea0552a3034cc6b63c7dc7dfe976faf3cebdd4481e18dca6d65188ab075a |
| 09_AIReports/P05/P05-04_PriorityAnalysis_Status_20261215_143537.md | 4366 | 4b3e9207d6ac3630a87d8e1a6171878cf6c6b8fdcc8bf82da404b5ad2507fa34 |
| 09_AIReports/P05/P05-05_DependencyAnalysis_20261215_145956.md | 5325 | f37fe82fb33ca1dd1167e0b2671ce72ebe5ec1f9d8b0713135f3ee593e21cda7 |
| 09_AIReports/P05/P05-05_DependencyAnalysis_Status_20261215_143537.md | 4389 | f700d66347ab28a751613aba12e78c513cabe12e0606368fbe97b89510c9faeb |
| 09_AIReports/P05/P05-06_TierDistribution_20261215_145956.md | 5304 | fc3fb13715894fef84189a3fd81bd3f9ab2f5bd3467b30100b05eef125208fd9 |
| 09_AIReports/P05/P05-06_TierDistribution_Status_20261215_143537.md | 4363 | b9d780c66eef7c14bec2bbeee60204d7b6d87180e7351e1df2ba3c9690a5d68d |
| 09_AIReports/P05/P05-07_AcceptanceCriteria_20261215_154245.md | 7485 | 2f70fc3a27dfc189a1eed4a721d933903370e59a1547a7162509ce7279684531 |
| 09_AIReports/P05/P05-08_AlphaScope_20261216_091952.md | 11429 | c27579a9772879c9e48ded646631b0aaf0a2325fd6a643534791c7eb81fbc440 |
| 09_AIReports/P05/P05-08_AlphaScope_20261216_092216.md | 12006 | daec8482b973ae5f71ab50a482130a8a2b2455632ed3de8d4ebb4971fab268b0 |
| 09_AIReports/P05/P05-09_NonFunctionalRequirements_20261215_154245.md | 7440 | 406a55bd2b03a5ba87d32d30b8e468e0febdf907c879d7104bc7116f278678ac |
| 09_AIReports/P05/P05-10_RequirementsReview_20261216_103116.md | 13270 | ad4a72949771c431751417fe2b8e434742805e27892068609ee5a927303d81b0 |
| 09_AIReports/P05CompletionReport.md | 10730 | 99f04f1bbcff66f23f6c04b3004f7bdb7261f4205c96f23ceaec8702c9b02b98 |
| 09_AIReports/P06/P06-01_PlatformCapabilities_20261216_111845.md | 8945 | 30377b93c68bb330114d79c46dad6e11a7b51c1565c8d6ada8ec58187146bd2f |
| 09_AIReports/P06/P06-02_PlayerData_20261216_111845.md | 8957 | 19ff5397ce03827e084ced906ee6b3d1986383ca88ff975aa115d1676c8a62b5 |
| 09_AIReports/P06/P06-03_LevelExperience_20261216_111845.md | 8963 | 020566825233d0bd3bfecbaa63665c27549be83461b0f463cace03729d932e2a |
| 09_AIReports/P06/P06-04_AttributesDamage_20261216_111845.md | 8950 | 7af993e8e9893cc4479975bfc3b79a8e992ce9cd918ba3943afac57c2897733a |
| 09_AIReports/P06/P06-05_ElementsMana_20261216_114708.md | 15773 | d51f0852ff90abcb63a2b44a6e74690a2072cf33f7e1b2ad8bfebd0a1a8ded3d |
| 09_AIReports/P06/P06-06_SpellArchitecture_20261216_114708.md | 15782 | 35ba27f227477f616c44fff174ad45475f56b4e9547f326aaa2e14ad3f2fbafd |
| 09_AIReports/P06/P06-07_ResearchKnowledge_20261216_114708.md | 15779 | 1bc0898b62e2f8313a1ec763cc9b35b0be87a14dc492bc27c7006ff28d392186 |
| 09_AIReports/P06/P06-08_RitualBreakthrough_20261216_114708.md | 15779 | c27783f092567f5e00683dd162922d9916a7bcb4bfab43b4f997b9dbfa199f0d |
| 09_AIReports/P06/P06-09_CombatEquipmentClassSkill_20261216_142541.md | 16555 | 71caa1562d50c05058b8073067ba6ef9be8e633e39d6dce2438b0b62e23e90e4 |
| 09_AIReports/P06/P06-10_WorldQuestBoss_20261216_142541.md | 16561 | 88e5030a9f0d5072fb35bc541f8ccdba41a8763e89096ce591e86e7b6a50c277 |
| 09_AIReports/P06/P06-11_MultiplayerAuthority_20261216_142541.md | 16552 | 6013cd3d3f527af54da7fb18ea3aa9fcc51d470653eb39b669d03433312fd499 |
| 09_AIReports/P06/P06-12_PerformanceExtensibility_20261216_142541.md | 16558 | fd43a8aa2e8aee07a2a97d98ceccc342a869b22fa8dad57022b0b34f03ab1b4f |
| 09_AIReports/P06/P06-13_RiskAndPrototypeReview_20261216_145512.md | 19692 | 394f7abb7d208a891137bde2349ad56e8662bcd71180615e517f0c3c5de51beb |
| 09_AIReports/P06/P06-14_FeasibilityConclusion_20261216_145512.md | 19690 | c18b8b80db3c46d8b575d1a1f343799f933f66ed03cd2680108396e56d616dac |
| 09_AIReports/P06/P06Batch1_Execution_20261216_111845.md | 8968 | b99c9a4c52b9e05027a1d80a78f035ad22e23640936da954a3aa471ad06098d0 |
| 09_AIReports/P06/P06Batch2_Execution_20261216_114708.md | 15783 | ee5ae38b17573831c76d7149b35ca923e36d25cd9e820495bfe294171e72af5a |
| 09_AIReports/P06/P06Batch3_Execution_20261216_142541.md | 16564 | 46c8bb60f95784793a70d0f10b0168673f47915e013c9911b44806c94986aa50 |
| 09_AIReports/P06/P06Final_Execution_20261216_145512.md | 19692 | e1fedf5f8d23553872ee6bc865e3c26d792a370dfcb21ef50baece16186a7bd1 |
| 09_AIReports/P06CompletionReport.md | 19714 | 427a45f44156e54276c1779e3f459ae63b004af86d4319d2a04089c3f1c5a923 |
| 09_AIReports/P07/P07-01_ImplementationPrinciples_20261216_153037.md | 18829 | e7be8d4a760003fa05790d3927f3adf58140e4f6d386bcd86ad901ed181f9c5b |
| 09_AIReports/P07/P07-02_FunctionAllocation_20261216_153037.md | 18831 | 1b5b39785e1491b82bfb2f60f38936d2fcbaaf9ca2193d1cda123048078eeae4 |
| 09_AIReports/P07/P07-03_AlphaImplementationBoundary_20261216_153037.md | 18829 | 8f642dacbe206276304facf41f81ed772139ea1e45ad5833f17b80c8ba2ebd02 |
| 09_AIReports/P07/P07-04_CapabilityCompatibility_20261216_153037.md | 18831 | 42df73766f82c12a1ba3b627713bc4080fb68cef7cb611941204e872cfd31e52 |
| 09_AIReports/P07/P07-05_OriginalScopeWorkload_20261216_155940.md | 22218 | f960b35f2b6add12736940711aef7f1067925a0290f5f274d1aab6870476365e |
| 09_AIReports/P07/P07-06_ThirdPartyRequirements_20261216_155940.md | 22216 | feb18d47f7d290c2063dd1b85b3aea35dbc9e8eac87dee2b6408d77e1abc8675 |
| 09_AIReports/P07/P07-07_GapsFallback_20261216_155940.md | 22216 | c943c464ef80b0dcd9ae65998d6d30e428578e7f1838cf9137a82264d6f56580 |
| 09_AIReports/P07/P07-08_AllocationConclusion_20261216_155940.md | 22222 | 9e55c665d4b137c590e17d6df22aca1ec41ee03060315bff6f68daf989fe2f21 |
| 09_AIReports/P07/P07Batch1_Execution_20261216_153037.md | 18825 | f5103fecb66170964ae88f386f08e57d65da6395d75e298a2789c69d06da14b3 |
| 09_AIReports/P07/P07Batch2_Execution_20261216_155940.md | 22210 | b0c8c4983ef4268744b4f4e71f3671f388b364c165391cb2dbc1927158e04f19 |
| 09_AIReports/P07CompletionReport.md | 22234 | 54381557c3491ee54143b12550fdadce04451ff48487d67e8ed7e80dc916e276 |
| 09_AIReports/P08/GitWorkspaceReview_20261216_175700.md | 31951 | 14a343afb142e5973681a25c096b90e4a9cbd940e04b79862ae1daf0a14922b0 |
| 09_AIReports/P08/GitWorkspaceReview_20261217_093533.md | 33199 | be6b734aceb80e97598bdbbd2191e22aed174e2751e02992a21db25693c931c8 |
| 09_AIReports/P08/P08-01_CatalogManagement_20261216_171846.md | 18440 | f39aba0e5807796cf0043c00d91edadb71943a6e5c1ed6e5d1d28e3343101306 |
| 09_AIReports/P08/P08-02_LibrariesDevelopmentTools_20261216_171846.md | 18444 | f1a6625ce5cefdfedbe5ff238944ef1d43a908f5c7698bd291853471b12e5d1b |
| 09_AIReports/P08/P08-03_CombatCandidateScreening_20261216_171846.md | 18434 | b3443d7c91abdb3edd0daeaf72eae8e3f2c6f97d8287afb5a6fdadffb30a89cc |
| 09_AIReports/P08/P08-04_Execution_20261216_175258.md | 3030 | 33c3d81022771eb2232c4e77b3b55f54177d4df0aa58ca1db8521216999354f7 |
| 09_AIReports/P08/P08-05_Execution_20261216_175258.md | 2933 | 66304f260b62da3a9b231167a3025a683453d2ad2cd3f23ff259834f1f02523f |
| 09_AIReports/P08/P08-06_Execution_20261216_175258.md | 2884 | 85db6bce04a076b3acc65a9e43570c85c36802d5801b95bc0efadd2a87277315 |
| 09_AIReports/P08/P08-07_Execution_20261217_093116.md | 3052 | e41e2b38de2e114aaac7bbc768b9074927e3f4183bbbf9e19ddb41eee6f6cfb2 |
| 09_AIReports/P08/P08-08_Execution_20261217_093116.md | 3064 | d2ccafd3d5c86b1a610275c1bf6fe4b28f6272a72b9edcc09be77e24dc297ecf |
| 09_AIReports/P08/P08-09_Execution_20261217_093116.md | 3055 | 2c7daa258d338d3c85f4de3e390072dd521bd544f366af5f81a623437cf4969e |
| 09_AIReports/P08/P08-10_Execution_20261217_102437.md | 3360 | 28ded859fbfbeec9948717753184c7fc0cacdcf84260187106ab8b08784b5f18 |
| 09_AIReports/P08/P08-11_Execution_20261217_102437.md | 3332 | e6fb780a6eb88d2ae7adefd2b44faafd6bcf15e097c6fefa058c217e2d9e9ea8 |
| 09_AIReports/P08/P08-12_Execution_20261217_102437.md | 3350 | 3444bacc4f41919276f587fc0667d08ab4663bb7cad4700d412422748723fec7 |
| 09_AIReports/P08/P08-13_Execution_20261217_145237.md | 3834 | 85bdea0b876253584b110514f0c48ae3ee1569e01ec1454142611527dfde8e71 |
| 09_AIReports/P08/P08-14_Execution_20261217_145237.md | 3844 | fee650aaa6f29affba147589b4474185d73ae78153e1329943f9fce3097e3969 |
| 09_AIReports/P08/P08Batch1_Execution_20261216_171846.md | 18436 | 3910e58bb997f74d38b839269e52367791939e665d96ffdf013531b827654ac6 |
| 09_AIReports/P08/P08Batch2_Execution_20261216_175700.md | 30256 | 325182f4bbe1cd35a70fc352db52f55e4fd937ddd6275fe771e96c30827f7202 |
| 09_AIReports/P08/P08Batch2_StaticVerification_20261216_175700.md | 4296 | de6dd394bf8b897b261e3e17589c01b2025d11149efa0eb94963622850d839f7 |
| 09_AIReports/P08/P08Batch3_Execution_20261217_093533.md | 31705 | fcd6e3b5f44465f863c1ab16282e1703d83b4f35d20a3710e5f7434fdcecda72 |
| 09_AIReports/P08/P08Batch3_StaticVerification_20261217_093533.md | 4394 | bf59e3e9c2ff8fe27b92869da3b2f0447271b9a82cc24e1bb5352ed90c569442 |
| 09_AIReports/P08/P08Batch4_Execution_20261217_102437.md | 8461 | 594f93f0d6fc00e75a2cc084fd4adc094e4064a639b773f4828ea088a3951df7 |
| 09_AIReports/P08/P08Batch4_StaticVerification_20261217_102437.md | 36396 | 09d45fe696166a9557feac46c5633efa6f373b7bf2924e35be65e2f17d5afa02 |
| 09_AIReports/P08/P08Final_Execution_20261217_145237.md | 9600 | 6539edb889fa26c60c3293ecd5647ad091afc15ba6ea7115660a528804f0038b |
| 09_AIReports/P08/P08Final_StaticVerification_20261217_145237.md | 38395 | 1f5430a332121289edceaaf9471a6645c023301b71d93ffba8b5af963a0ff176 |
| 09_AIReports/P08CompletionReport.md | 9600 | 6539edb889fa26c60c3293ecd5647ad091afc15ba6ea7115660a528804f0038b |
| 09_AIReports/PackageManifest.md | 30260 | a54f63a739d92ef9db59568190dfd0ffc0c6141754383854ed0725af9daaf068 |
| 09_AIReports/PendingDecisions.md | 28891 | a6553ea0559937d64e28b89811c482d98433027885746011164d8603b6a6ea16 |
| 09_AIReports/README.md | 8666 | 8f9aa20d0dcbf759da50ec9bf5e05d41afc19c971c4c8468caa6402811cc8314 |
| 10_TechnicalFeasibility/P06-01_PlatformCapabilities.md | 4447 | 146e1006adbbd00ee7d902f4fd502120cb1dc8275862541b573a5e33409393e8 |
| 10_TechnicalFeasibility/P06-02_PlayerData.md | 7204 | 2ea8ca36844488d0a0933253a2b95d9ed413b68e1f7bc5c6420e3d46d3cc0dc1 |
| 10_TechnicalFeasibility/P06-03_LevelExperience.md | 7105 | 6bbad4b1bc1b0c867fcd72cc204e5abd63e300f84ada842628d31a5141c65dc1 |
| 10_TechnicalFeasibility/P06-04_AttributesDamage.md | 7483 | 88ab2c752ae2c20d1e5f7a338176b0abb86070c65d0804330ce705c86cb29877 |
| 10_TechnicalFeasibility/P06-05_ElementsMana.md | 14291 | 2983265122b218df67d148869294554f971d3f1e1944bc6f9b6e13ebba1f55e6 |
| 10_TechnicalFeasibility/P06-06_SpellArchitecture.md | 14303 | 89694248ee1784dcf7340e0a6662b8238a28d9b6fda463a9d6bf1867fb2a1b50 |
| 10_TechnicalFeasibility/P06-07_ResearchKnowledge.md | 10585 | 4dadb2dd9359345c6a1bc92f8497c4709939f50445292c15489b335b30560c76 |
| 10_TechnicalFeasibility/P06-08_RitualBreakthrough.md | 12808 | 62bbe6294b9d05c626e12082a19ad5d4f2d69328111801bd29fa7daef7ea8d3a |
| 10_TechnicalFeasibility/P06-09_CombatEquipmentClassSkill.md | 19844 | c5ae871872c13813347d27714ca640f5c83be5c1a1bab0fbdc38c8e61127374e |
| 10_TechnicalFeasibility/P06-10_WorldQuestBoss.md | 16604 | 6f7e9fe0ac7712e42365601d1e1385e94bd31b21cac45c0b1649941c7e790e1d |
| 10_TechnicalFeasibility/P06-11_MultiplayerAuthority.md | 15288 | eb09f7e6893382479f004c702af938637e7a0e06696060c74470ab38ab781a9d |
| 10_TechnicalFeasibility/P06-12_PerformanceExtensibility.md | 16487 | 983373e4c98fdef13466b0a3872f1a2de3cdf2c535dec95b4c914394a5c2b95b |
| 10_TechnicalFeasibility/P06-12_SpecialPowerExtension.md | 12246 | c8d5b37f372e749f1fddc8dc94da71f85f09850df88432805673e0906e53ccc5 |
| 10_TechnicalFeasibility/P06-13_RiskAndPrototypeReview.md | 7358 | a7a9e8ee48c0de55826af6627b193459a2823b129f58a755d2d7f15973d6fb11 |
| 10_TechnicalFeasibility/P06-14_FeasibilityConclusion.md | 12658 | 22edb1c65aed13d013d76362acb135ce0ed8e87b49781dccdbfc0df817ee7339 |
| 10_TechnicalFeasibility/P07InputPackage.md | 4149 | af5383eeb40e20a8ed5af657a521c89aecd1e8f54c70c48396892d41b13013b1 |
| 10_TechnicalFeasibility/PrototypeExecutionRoadmap.md | 5445 | 9a1de7ba4d616d8c3a95dd686db96440563fc4d6453aec8aeab1bc9e95e579f9 |
| 10_TechnicalFeasibility/PrototypeValidationPlan.md | 63456 | 4a7a8e81bb1f9425314e3548ee7a548d9d1852c1ec623648c627411639f2886e |
| 10_TechnicalFeasibility/README.md | 1923 | f2a715ed5d3e2f1c52c5d5849db6386bf8e6e27f711ef7896192f4f9c2e24081 |
| 10_TechnicalFeasibility/SourceEvidence.json | 81364 | 50e04e38c2433a86742d57ddc2a0c88a0e1ff107a466a977b72cc8d1e3adbe58 |
| 10_TechnicalFeasibility/TechnicalFeasibilityMatrix.csv | 157154 | 3772f3dfe26b62b5ce9cde1752c7e5b95ce0f53347747589ebae0c09fa60d704 |
| 10_TechnicalFeasibility/TechnicalFeasibilityOverview.md | 20726 | 68f4f9d6f9c5e083003de744e680b789ace93d6137f3d0b0542fc7a36da7c508 |
| 10_TechnicalFeasibility/TechnicalRiskRegister.md | 38749 | 1f1e1b89a1bbffaa04455d8709d1ec5bf6a9fad20922c9e52339bcb2ba545d2c |
| 10_TechnicalFeasibility/TechnicalSources.md | 55018 | a9bb9e1adeee5f7c18ac5a66cccc64033d44f12fe9169b5f5898924f762f5505 |
| 10_TechnicalFeasibility/TechnicalSubrangeTracking.csv | 118027 | 72f31f0e4e7faea008a341be1b9148c9899f8a2313cc5e140bd91c538fd1ab85 |
| 11_ImplementationAllocation/Alpha01ImplementationBoundary.md | 108081 | 1655912859e1563f53d05c26f28675cee28a9f576c105e050773958af502bf41 |
| 11_ImplementationAllocation/CapabilityGapAndFallback.md | 11147 | d329780ee4faf9f5051dc5bbe3380adeab68b98240fdf3ef32539e38dfb2d501 |
| 11_ImplementationAllocation/CompatibilityRequirements.md | 8197 | a6c95b2057df3073fde94f144b5b0a99c9c3ffb46ab082281936abc681c4223a |
| 11_ImplementationAllocation/DevelopmentWorkPackageMatrix.csv | 18915 | 8bb632e6afe0af5eab4bb9d90424e054cfb1829021fc0c792f29ff2700bb0533 |
| 11_ImplementationAllocation/DevelopmentWorkPackages.md | 24307 | c8860289825c7013c5c72a2688a283a8f1c72164f67b3cd3ace53481496e2c80 |
| 11_ImplementationAllocation/ImplementationAllocationMatrix.csv | 411406 | 60d88e9596c8aa4031c1fa656e3d965882dfd983fafe78ddaac55841575f86eb |
| 11_ImplementationAllocation/ImplementationPrinciples.md | 3006 | 9aa359f1aacd97595e6a5ac67bc29113dfe67119eca6d24c81d3f41dfec8276d |
| 11_ImplementationAllocation/OriginalDevelopmentScope.md | 25905 | 561b94e7f45ee20eb1ca96e649b4331ded369ccdddc21764ee27cd1ff836e57d |
| 11_ImplementationAllocation/P07AllocationConclusion.md | 2549 | 7a4f457cb213137e22b935aefc96647d01d4848a14c3b8a3214ad89d78063509 |
| 11_ImplementationAllocation/P08InputPackage.md | 4140 | a79f4f9e91e58c1fbd54708ee2b95d981fd0d4eeb16bdfcd8aac32b4846fabd1 |
| 11_ImplementationAllocation/README.md | 3188 | a09adf49d4e5d70039ed2be95ae5ffd636366fbff1d67545b13064463a9d0eb4 |
| 11_ImplementationAllocation/ThirdPartyCapabilityMatrix.csv | 15005 | bde1a2ef76863786070864454711e2dac7f0d68ed4ffbdd4b092f34fa2deae39 |
| 11_ImplementationAllocation/ThirdPartyCapabilityRequirements.md | 21029 | f87f5049391fbb9a9cc1f6d4e264a193e3b557323e2ef3f7588b3250bcae0c6c |
| 11_ImplementationAllocation/ThirdPartySelectionCriteria.md | 4414 | 0a1d2fd4af7a60db79a9fa6860d624145a3031f3064ab03114e6e23899e55a25 |
| AGENTS.md | 2843 | 093597059416625ee700adc2b26073372857253ec97790f648b4299a9f3faf11 |
| MagicAdventure_GDD_V1.0.md | 11354 | 2b64c1f3b799e9bf07fbf026980ed63f306072c3eafb01e4c1f81f3d993a8fdf |
| MagicAdventure_GDD_V1.1.md | 13047 | 3a88b0128f28481305943d657ec591aaf3b192666ea404ff0440276f4328ca56 |
| README.md | 6549 | 2aedf9bf133dd6bc882e90191a43badbdea356cad7ed8d993f4d1a7c1e063e8e |
| WorkHandoff.md | 4395 | 48c774759ea6f30345a1ef3aa2740b9acf4c0b76f3408757866d3f420320ee4a |

外部来源读取见SourceEvidence新增MS-453～677，含所有失败请求；只保存请求摘要/HTTP哈希/时间，不复制源码/项目说明全文，不下载JAR。用户附件授权SHA见UserModSelectionMatrix。读改索引不收集凭据或远程URL。
