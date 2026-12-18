> 当前V0.7：P08-01～18静态资料已获本轮用户确认；19/20本轮资料交付待ChatGPT最终审核。156项目/151发行/149依赖/83兼容；60确认根+22支持=82主声明集合；64MRK/31TR未关闭，71MV/31PV/270TC/48NFR均未执行。以下旧时态/旧数量为历史，当前以本节及FinalDependencyClosureReport为准。

## P08-19当前闭包与缺口

P08选型资料V0.7｜2026-12-18T09:13:48+08:00｜P08-19/20静态资料；GDD V1.1/需求V1.4保持；未下载JAR、安装、锁版或运行

权威MD149条ID保持；详FinalDependencyClosureReport和151VC。60确认根→82项目/22支持/23库；仅登记声明闭合，实际JAR/端/范围/许可/启动仍未执行。历史“P08-19待做”已由本批资料工作接续，不把历史结论当现状。
| 缺口 | 状态及影响 | 后续动作／时机 |
| --- | --- | --- |
| 端范围：SimplySwords→SimplyTooltips | 平台required关系与Tooltip client-only并存；未证明独立服需要/能加载，主逻辑图闭合不等两端闭合；MRK-062 | MV-070检查实际双方manifest/side约束，再独立服最小加载；不强装client-only或删除声明 |
| KubeJS→BetterAdvancedTooltips | GDXCpKlp实际发行平台required；该工具平台双端，不是已证client-only；原US开发用途保留，正式组有诱导依赖 | 目标JAR核强弱依赖；未核前按声明追踪，不将直接可选用途抹掉必需边 |
| 平台完整交集 | 可算部分范围，仍有项目缺min/max/Java字节码/Jar-in-Jar；MRK-064 | VC逐发行缺口；MV-070授权后查JAR/许可/实际加载，不锁最终NeoForge |
| RS裸版本单值 | JEI/Curios原文2.0.0-beta.1不等[2.0.0-beta.1]；Maven推荐值语义不能证明目标API兼容 | MV-059/070核目标FML解析/JAR/API，不能宣告必须beta或全兼容 |
| ExtraDisks | 构建pin2.0.0，不代表运行范围；非主82 | EXTRA-DISKS/EXTRA-BOTH条件组前核manifest；ExtraStorage/Edivad独立 |
| 内嵌与排除 | 主声明图未到MOD-031/032/065/068；尚未扫描真实JAR，未知嵌入不能写无 | 156AA仅静态审计；MD-143 Corpse corelib是内嵌Java库，非独立Mod；MV-070 |
| 许可证/再分发 | Catalog许可/DistributionConditions是项目/声明层；源码分支和实际文件许可仍有缺口 | 取得文件后逐项核许可与包平台导出机制；未确认不重打包/改移植分支 |
| E1与无线 | COMMON不自动同步；共享上下文存在免能激活和无条件drainEnergy两种逻辑，不等所有计量归零；MRK-063 | MV-069/071核核心/自动合成/无线/Quartz/卡/附属，停服分发并重启为建议验证方法，非已证必须重启 |
| Alex | AG-R/T/C互斥；Citadel范围/源码标签差异/Codx端/权限/六维度原型缺证 | 按SI-001路线后续专项，非Alpha原创核心阻塞；不混Citadel，不自动额外装TACT |

---

## 历史正文（保留原始时态）

# P08-12 全候选依赖综合复查

P08调查资料V0.4｜2026-12-17 10:22:18 +08:00｜仅P08-10～12；资料/静态检查，未安装/运行；GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

本文件是四矩阵的派生分析视图，不形成第二权威版本/候选列表。所有记录仅调查；无JAR下载/安装/原型/游戏或性能测试；Approved/Installed/Validated=0。当前组合均未批准。原193项功能、88项普通Alpha、270TC/48NFR与31TR/31PV保持；原型与用例仍未执行。

| 检查 | 实际静态结果/限制 |
| --- | --- |
| 候选/发行/依赖 | 107独立项目/105文件/89依赖关系；102项目有目标发行，5Deferred保持 |
| 身份键 | MOD项目唯一；(Platform,ProjectID)唯一；MR每文件唯一；同Sodium第二样本不新增MOD |
| 依赖类型 | {"required": 49, "optional": 19, "DescriptionRequired": 2, "SourceBranchRequired": 2, "SourceEmbedded": 3, "SourceTagRequired": 6, "SourceTagOptionalIntegration": 2, "embedded": 2, "DescriptionNonTargetRequired": 1, "SourceNonTargetRequired": 1, "incompatible": 2} |
| 登记图 | 只对已登记required/embedded相关候选建图：无环/无自引；optional/incompatible不强制加入 |
| 外部/未独立登记 | 13条（含optional/incompatible/SourceEmbedded）；不是全部必需缺口 |
| 闭包状态 | 未完成：ModID/精确范围/内嵌内容/CF或源码平台遗漏和实际解析未核；图无环不代表已可安装 |
| 运行端/Java | 逐项目/文件保留声明，项目Java21不等于全文件实际字节码/服务器加载已验 |
| 版本图边界 | 记录是可选分支的关系合集，不是全107项目或替代渲染器同时安装清单 |


## 上批10条记录逐条处置

| 原MD | 目标身份 | 本轮结论/缺口 | 证据 |
| --- | --- | --- | --- |
| MD-008 | bendy-lib（aRnIEV0F） | 项目身份已补证：bendy-lib；optional未选/未安装；optional不强制安装；ExternalUnresolved保留原平台ID且不冒造候选/版本；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 | MS-041；MS-042；MS-093；MS-372 |
| MD-027 | Max Health Fix（mH8wdmqr） | 项目身份已补证：Max Health Fix；optional未选/未安装；所有所选“最新”是调查样本，不构成同时兼容的锁版组合。；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 | MS-124；MS-145；MS-222；MS-373 |
| MD-031 | Enchantment Descriptions（UVtY3ZAC） | 项目身份已补证：Enchantment Descriptions；optional未选/未安装；所有所选“最新”是调查样本，不构成同时兼容的锁版组合。；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 | MS-124；MS-145；MS-222；MS-370 |
| MD-038 | Forge Config Screens（5WeWGLoJ） | 项目身份已补证：Forge Config Screens；optional未选/未安装；所有所选“最新”是调查样本，不构成同时兼容的锁版组合。；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 | MS-125；MS-141；MS-374 |
| MD-051 | hermes（Odyssey源码include） | 已核构建include；发行包内字节未核；不因使用此库就在候选清单加入外置必装；Java forgeRuntimeLibrary另待发行清单核。 | MS-211 |
| MD-052 | olympus（Odyssey源码include） | 已核构建include；发行包内字节未核；不因使用此库就在候选清单加入外置必装；Java forgeRuntimeLibrary另待发行清单核。 | MS-211 |
| MD-053 | FTB Library → MOD-105 | 目标版本标签补证；非仅26.1.x当前源码；1.21.1路径/版本标签访问失败；待获目标源码/发行内部清单后再登记真实项目和目标文件。；V0.4修正原非目标证据：对应tag Gradle展开；实际JAR一致性/加载解析未验，optional仅相应用途 | MS-204；MS-198；MS-389；MS-390；MS-392 |
| MD-054 | FTB Teams → MOD-106 | 目标版本标签补证；非仅26.1.x当前源码；1.21.1路径/版本标签访问失败；待获目标源码/发行内部清单后再登记真实项目和目标文件。；V0.4修正原非目标证据：对应tag Gradle展开；实际JAR一致性/加载解析未验，optional仅相应用途 | MS-204；MS-198；MS-389；MS-390；MS-392 |
| MD-055 | FTB XMod Compat → MOD-107 | 目标版本标签补证；非仅26.1.x当前源码；不是普通任务功能一律必装；Item Filters不列required。；V0.4修正原非目标证据：对应tag Gradle展开；实际JAR一致性/加载解析未验，optional仅相应用途 | MS-218；MS-389；MS-390；MS-392 |
| MD-064 | Better Advancements（Q2OqKxDG） | 项目身份已补证：Better Advancements；optional未选/未安装；嵌入绑定MR见发行矩阵，非一律选项目最新；不把图无环当闭包完整。；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 | MS-239；MS-257；MS-313；MS-290；MS-302；MS-369 |

5个optional身份由官方Modrinth项目API补证，只解析名称/源码链接，不自动登记为必装候选；其原ExternalUnresolved引用保留并明确身份现已解析。hermes/olympus仍来源内嵌线索，实际目标JAR内容未验。FTB三项由目标tag补证并有具体CF前置项目/发行；旧“仅非目标main”的历史文字保留并追加原因，不能误读为当前仍只有26.1.x资料。

## 版本交集及内嵌/外置

- FTB Quests2101.1.41标签展开：Architectury>=13.0.11、FTB Library>=2101.1.41、Teams>=2101.1.9；Teams2101.1.12要求Library>=2101.1.37、Architectury>=13.0.8。现调查Architectury13.0.12、Library2101.1.41、Teams2101.1.12在这些明确下界有交集。Library可选XMod>=21.1.14，Quests可选>=21.1.7，XMod21.1.15满足这两个已知下界；XMod自身完整依赖及实际JAR未核，不称家庭闭包已完成。FTB Library还提示内嵌jwebp运行库，非额外Mod候选；实际嵌套/许可待验。
- Iris beta平台依赖version_id uMOpc5uV，明确Sodium0.8.13；主候选调查0.8.15另存，新增MR-105只为精确分支追溯，不改主选版本、不装双版本。平台精确version_id和源码可能更宽/不同范围分层保留，不自行忽略平台约束。
- Sodium0.8.15目标tag要求NeoForge>=21.1.262；与Embeddium互斥，Iris<1.8.13和旧Iceberg/Veil/simplebedrockmodel有范围冲突声明。后3不在本候选库时仅作为未来新增/嵌套扫描条件，不用名称猜项目或强行新增。官方发行实际约束仍需JAR确认。
- Photon2.2.13平台只列KilaGraph required，当前同版本源码另有LDLib2>=2.2.49和jarJar首选KilaGraph21.1.0.18；all包与thin包、主调查KilaGraph21.1.0.19及实际内嵌版本分别管理。CF LDLib2-all2.2.51满足已知下界，但其内嵌/外部依赖完整范围尚未验。
- The Aether/MR-061的Accessories beta.48/MR-074及Cumulus2.0.7/MR-075是精确嵌入记录；MOD-031 beta.54/MR-027、MOD-078 2.0.8/MR-073为另行调查外置样本。精确内嵌证据不授权额外放入同版本或主调查版本外置JAR；JarJar选择、范围和多来源包冲突须后续实际发行内容/启动日志核。
- 其他全部旧边原编号保留，NS alpha、CF/最低范围、内嵌源码及可选集成等缺口不因本轮登记图无环而清零；未证有共同可满足文件的边仍待核。五个延期项目没有目标文件，不能进入可安装闭包。

## 仍未独立登记的关系（逐边）

| MD | 源/发行 | 类型 | 目标/平台ID | 当前证据与边界 |
| --- | --- | --- | --- | --- |
| MD-008 | MOD-014/MR-012 | optional | ExternalUnresolved:aRnIEV0F / Modrinth:aRnIEV0F | 项目身份已补证：bendy-lib；optional未选/未安装；optional不强制安装；ExternalUnresolved保留原平台ID且不冒造候选/版本；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 |
| MD-027 | MOD-032/MR-028 | optional |  / mH8wdmqr | 项目身份已补证：Max Health Fix；optional未选/未安装；所有所选“最新”是调查样本，不构成同时兼容的锁版组合。；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 |
| MD-031 | MOD-032/MR-028 | optional |  / UVtY3ZAC | 项目身份已补证：Enchantment Descriptions；optional未选/未安装；所有所选“最新”是调查样本，不构成同时兼容的锁版组合。；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 |
| MD-038 | MOD-035/MR-031 | optional |  / 5WeWGLoJ | 项目身份已补证：Forge Config Screens；optional未选/未安装；所有所选“最新”是调查样本，不构成同时兼容的锁版组合。；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 |
| MD-051 | MOD-056/MR-052 | SourceEmbedded |  / 未独立外部项目：hermes | 已核构建include；发行包内字节未核；不因使用此库就在候选清单加入外置必装；Java forgeRuntimeLibrary另待发行清单核。 |
| MD-052 | MOD-056/MR-052 | SourceEmbedded |  / 未独立外部项目：olympus | 已核构建include；发行包内字节未核；不因使用此库就在候选清单加入外置必装；Java forgeRuntimeLibrary另待发行清单核。 |
| MD-064 | MOD-067/MR-063 | optional |  / Q2OqKxDG | 项目身份已补证：Better Advancements；optional未选/未安装；嵌入绑定MR见发行矩阵，非一律选项目最新；不把图无环当闭包完整。；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 |
| MD-071 | MOD-082/MR-079 | optional | External:gF3BGWvG / gF3BGWvG | 静态声明；未执行加载器/运行解析；项目级关系不是精确文件闭包；未运行 |
| MD-072 | MOD-083/MR-080 | optional | External:gF3BGWvG / gF3BGWvG | 静态声明；未执行加载器/运行解析；项目级关系不是精确文件闭包；未运行 |
| MD-075 | MOD-088/MR-085 | optional | External:9eGKb6K1 / 9eGKb6K1 | 静态声明；未执行加载器/运行解析；项目级关系不是精确文件闭包；未运行 |
| MD-076 | MOD-090/MR-087 | incompatible | External:4ZqxOvjD / 4ZqxOvjD | 静态声明；未执行加载器/运行解析；项目级关系不是精确文件闭包；未运行 |
| MD-077 | MOD-090/MR-087 | incompatible | External:S1tndFDa / S1tndFDa | 静态声明；未执行加载器/运行解析；项目级关系不是精确文件闭包；未运行 |
| MD-082 | MOD-101/MR-098 | optional | External:3azQ6p0W / 3azQ6p0W | 静态声明；未执行加载器/运行解析；项目级关系不是精确文件闭包；未运行 |

## 历史记录修正审计

| MD | 本轮变更字段 | 修改前状态 | 本轮状态 | 修正理由及保留缺口 |
| --- | --- | --- | --- | --- |
| MD-008 | EvidenceIDs,Status,Limits | 声明已核；组合未执行 | 项目身份已补证：bendy-lib；optional未选/未安装 | optional不强制安装；ExternalUnresolved保留原平台ID且不冒造候选/版本；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 |
| MD-027 | EvidenceIDs,Status,Limits | 平台声明；外部可选/版本目标尚未独立调查 | 项目身份已补证：Max Health Fix；optional未选/未安装 | 所有所选“最新”是调查样本，不构成同时兼容的锁版组合。；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 |
| MD-031 | EvidenceIDs,Status,Limits | 平台声明；外部可选/版本目标尚未独立调查 | 项目身份已补证：Enchantment Descriptions；optional未选/未安装 | 所有所选“最新”是调查样本，不构成同时兼容的锁版组合。；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 |
| MD-038 | EvidenceIDs,Status,Limits | 平台声明；外部可选/版本目标尚未独立调查 | 项目身份已补证：Forge Config Screens；optional未选/未安装 | 所有所选“最新”是调查样本，不构成同时兼容的锁版组合。；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 |
| MD-053 | ToCandidateID,TargetPlatformProjectID,DependencyType,PlatformVersionConstraint,DeclaredModIDAndRange,EvidenceIDs,Status,Limits | 目标发行证据缺口 | 目标版本标签补证；非仅26.1.x当前源码 | 1.21.1路径/版本标签访问失败；待获目标源码/发行内部清单后再登记真实项目和目标文件。；V0.4修正原非目标证据：对应tag Gradle展开；实际JAR一致性/加载解析未验，optional仅相应用途 |
| MD-054 | ToCandidateID,TargetPlatformProjectID,DependencyType,PlatformVersionConstraint,DeclaredModIDAndRange,EvidenceIDs,Status,Limits | 目标发行证据缺口 | 目标版本标签补证；非仅26.1.x当前源码 | 1.21.1路径/版本标签访问失败；待获目标源码/发行内部清单后再登记真实项目和目标文件。；V0.4修正原非目标证据：对应tag Gradle展开；实际JAR一致性/加载解析未验，optional仅相应用途 |
| MD-055 | ToCandidateID,TargetPlatformProjectID,DependencyType,PlatformVersionConstraint,DeclaredModIDAndRange,EvidenceIDs,Status,Limits | 描述级条件依赖 | 目标版本标签补证；非仅26.1.x当前源码 | 不是普通任务功能一律必装；Item Filters不列required。；V0.4修正原非目标证据：对应tag Gradle展开；实际JAR一致性/加载解析未验，optional仅相应用途 |
| MD-064 | EvidenceIDs,Status,Limits | 外部可选目标待独立调查 | 项目身份已补证：Better Advancements；optional未选/未安装 | 嵌入绑定MR见发行矩阵，非一律选项目最新；不把图无环当闭包完整。；V0.4仅身份补证，目标发行/真实modId/精确范围及运行未核；不新增必装项 |

Catalog旧78行仅MOD-055修正ModID/证据/required及optional说明；旧75发行/43兼容原行均保持，未凭新资料改候选状态。旧来源324对象不改；新增失败/重试并存，未把同名Photon或只有1.20.1的LDLib2-Forge错当目标候选。


# V0.5按实际分支的依赖复核增量

P08调查资料V0.5｜2026-12-17 14:45:18 +08:00｜P08-13/14资料收敛；未安装/原型/运行，未批准最终名单或架构

上节V0.4的89条/13外部是历史快照，当前100条/19外部，原89行逐字段保持。新增MD-090～100全部来自FTB XMod Compat21.1.15自身tag：2条required、9条optional；6个外部可选modId未据此增新候选。Quests/XMod可选关系可相互引用，不作为必需依赖循环。组合闭包依精确FromReleaseID求分支，Aether用MR-074/075、Iris用MR-105，不拿主目录最新版覆盖；Photon包装仍待决。分支逐表、原13及新增6关系分流和实际文件计划见Alpha01/CandidateVersionConstraints.md；已登记required/embedded无环，但任何组都未标为实际可安装/运行闭包完成。
