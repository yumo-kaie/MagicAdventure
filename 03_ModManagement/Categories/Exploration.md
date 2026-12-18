# 遗迹、地下城与结构候选

P08调查资料V0.3｜2026-12-17 09:31:16 +08:00｜仅P08-07～09｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

本轮用户已明确P08-04～06通过资料/静态审核，现仅执行07～09。所有方案/Shortlisted仍是候选；不批准最终世界生成/维度/Boss名单。193原功能/88正式普通Alpha及十阶/设计/技术/归属基线保持；所有JAR下载、安装、Prism修改、工程/原型/游戏/性能测试均未执行。

开放世界/自由成长/主线非强制；第一阶快速过渡、第二阶基础研究与法术创造。魔力普遍存在，特殊节点/第三方维度/独立进度/NPC/特殊力量不作未经批准的普通路线门槛。区域差异不决定强制居住，研究不失败、证据有替代路径；文明/势力/NPC、赎罪及动态元素事件继续延期。第三方只提供内容/环境，原创魔力/研究成果/个人挑战/成长奖励与高阶法则权威保留。

需求关联仅表示内容/接口可能相关，不等对应需求已由候选完整实现；TPC分类不是Java模块。推荐阶仅候选，不是硬等级锁。原版维度标识只说明原版职责；其他未核资源键不按中文名/slug拼接。

| MOD | 名称 | 职责 | MR/状态 |
| --- | --- | --- | --- |
| MOD-057 | 地下城与酒馆（Dungeons and Taverns） | 地表建筑/遗迹与地下城；偏原版风格 | MR-053 / Conditional |
| MOD-058 | 地牢浮现之时（When Dungeons Arise） | 独立大型地牢/空中战斗结构 | MR-054 / Conditional |
| MOD-071 | YUNG的地牢优化（YUNG's Better Dungeons） | 原版地牢重做及新地下地牢 | MR-066 / Shortlisted |
| MOD-072 | 结构变体（Repurposed Structures - Neoforge/Forge） | 原版风格多群系结构变体 | MR-067 / Shortlisted |
| MOD-073 | YUNG的要塞优化（YUNG's Better Strongholds） | 原版要塞重做/末地通路结构 | MR-068 / Conditional |

既有MOD-033/035/049/054提供场所或遗迹，本轮只补TPC-008/010与子范围，不增MOD。Terralith、Ecologics和维度项目的附带建筑按其主领域引用，不重复计项目。

## MOD-057 地下城与酒馆（Dungeons and Taverns）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:tpehi7ww；Dungeons and Taverns；Community |
| ModID | 待核验；未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称来源 | MC百科社区名称；不称官方译名；https://www.mcmod.cn/class/10835.html |
| 能力分类 | 地表建筑/遗迹与地下城；偏原版风格 |
| 中文功能说明 | 官方概述含瞭望塔、酒馆、恶地前哨及灾厄藏身处等结构主题。 |
| 目标文件 | MR-053；v4.4.4+mod；dungeons-and-taverns-v4.4.4.jar / BYUUUeZA / 2024-09-29T19:53:08.688601Z / release |
| 维护/端/环境 | 项目更新时间 2026-11-18T18:10:39.952639Z；不保证目标分支未来维护；平台声明 client=optional / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 主世界结构候选，逐结构维度和群系范围待核；新生成区块才是默认调查范围，已生成区块不承诺回填。 |
| 配置/生成率/间距 | 项目说明给出structure_set层面生成裁剪方向；所选v4.4.4+mod的逐结构频率/间距/生物群系约束和战利品路径待核。 |
| 数据包/战利品/标签 | 数据包型内容的Mod封装；项目例示nova_structures命名空间，非已核ModID。不能据当前介绍5.0+附魔列表认定4.4.4全有。 |
| 接口与原创联动 | 配置/数据定义与原创研究验证分离；未核稳定自定义研究/Boss完成API。 |
| 依赖 | 平台所选发行未列required；不证明描述/嵌入/实际清单均无；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | 地图线索可关联原版村民交易，但不能让普通研究或成长强制依赖特定NPC；独特附魔与钥匙机制需按4.4.4核。 |
| Alpha及阶段候选 | I仅可选近处小型探索；II少量遗迹/文献来源候选，不要求遍历稀有结构或NPC换图。 |
| 最小前置/未决 | 先核4.4.4结构清单/频率及最小研究替代来源；官方项目警示同名伪官网，仅用已核平台来源。 |
| 许可/分发 | LicenseRef-All-Rights-Reserved；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-008；BOSS-010；RESEARCH-002；RESEARCH-003；WORLD-004；WORLD-008；WORLD-016；CP-006 |
| 证据 | MS-227；MS-261；MS-308；[官方项目](https://modrinth.com/mod/dungeons-and-taverns)；[目标过滤](https://api.modrinth.com/v2/project/tpehi7ww/version?loaders=%5B%22neoforge%22%5D&game_versions=%5B%221.21.1%22%5D) |
| 当前状态 | Conditional；未采用、未下载、未安装、未运行验证 |

## MOD-058 地牢浮现之时（When Dungeons Arise）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:8DfbfASn；When Dungeons Arise；Community |
| ModID | 待核验；未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称来源 | MC百科社区名称；不称官方译名；https://www.mcmod.cn/class/3607.html |
| 能力分类 | 独立大型地牢/空中战斗结构 |
| 中文功能说明 | 大型宫殿、空中船舰等敌对探索场所；作者称30余种结构，不能直接作为Alpha交付数量。 |
| 目标文件 | MR-054；2.1.68；DungeonsArise-1.21.1-2.1.68-release.jar / XIRJSFQ0 / 2025-10-26T05:50:30.931292Z / release |
| 维护/端/环境 | 项目更新时间 2025-10-26T05:50:57.247948Z；不保证目标分支未来维护；平台声明 client=unsupported / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 新结构生成；具体维度/群系与间距须目标版配置核，不能依据图片认定全部原版结构被替换。 |
| 配置/生成率/间距 | 项目概述的Cloth/Fabric API要求明确仅Fabric；NeoForge2.1.68平台未列required，真实内部/描述配置仍需核。 |
| 数据包/战利品/标签 | 生成集、结构模板与战利品的目标数据路径及关闭/频率参数未核；不假定所有结构自由裁剪。 |
| 接口与原创联动 | 大型结构场所不自动成为有效Boss挑战或研究节点；事件/扩展接口待查。 |
| 依赖 | 平台所选发行未列required；不证明描述/嵌入/实际清单均无；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | 体量、敌人数和空中到达成本可能膨胀低阶探索，结构落点与其他地牢重叠及区块成本未测。 |
| Alpha及阶段候选 | I不列必需；II可选受控小子集候选，主要留III～VI和后续高难探索。 |
| 最小前置/未决 | 先查2.1.68生成控制与实际结构类型，再确定少量低阶候选；不默认并装多个大型地牢包。 |
| 许可/分发 | LicenseRef-All-Rights-Reserved；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-008；BOSS-010；RESEARCH-002；RESEARCH-003；WORLD-004；WORLD-008；WORLD-016；CP-006 |
| 证据 | MS-229；MS-259；MS-307；[官方项目](https://modrinth.com/mod/when-dungeons-arise)；[目标过滤](https://api.modrinth.com/v2/project/8DfbfASn/version?loaders=%5B%22neoforge%22%5D&game_versions=%5B%221.21.1%22%5D) |
| 当前状态 | Conditional；未采用、未下载、未安装、未运行验证 |

## MOD-071 YUNG的地牢优化（YUNG's Better Dungeons）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:o1C1Dkj5；YUNG's Better Dungeons；Community |
| ModID | 待核验；未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称来源 | MC百科社区名称；不称官方译名；https://www.mcmod.cn/class/4429.html |
| 能力分类 | 原版地牢重做及新地下地牢 |
| 中文功能说明 | 官方列Catacombs、Fortresses of the Undead、Spider Caves，并重做原版地牢。 |
| 目标文件 | MR-066；1.21.1-NeoForge-5.1.4；YungsBetterDungeons-1.21.1-NeoForge-5.1.4.jar / D6aZn0Em / 2024-12-01T22:09:34.329782Z / release |
| 维护/端/环境 | 项目更新时间 2026-09-10T13:28:16.584070Z；不保证目标分支未来维护；平台声明 client=unsupported / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 原版地下地牢覆盖/扩展，新增部分的群系/高度/间距与旧区块边界须核。 |
| 配置/生成率/间距 | 下界小地牢为作者描述的可选配置功能；历史引入版本1.19.2，不推定目标所有默认值。目标5.1.4精确生成范围/参数仍待核。 |
| 数据包/战利品/标签 | 作者明确与RS等共存方向；RS风格适配数据包另算可选，不默认必装。 |
| 接口与原创联动 | YUNG API为所选文件required；API存在不等研究成果或个人挑战业务完成。 |
| 依赖 | Modrinth:Ua7DFN59；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | 作者“兼容世界生成”的概述不保证当前全部组合；地下生成、刷怪笼/战利品与其他地牢重复。 |
| Alpha及阶段候选 | II基础地下探索的优先比较对象；I保持可选，不把其固定掉落作为唯一研究证据。 |
| 最小前置/未决 | 结合RS/其他地下城只取最小集合；验证频率、入口/资源可达与目标YUNG API范围。 |
| 许可/分发 | LGPL-3.0-only；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-008；BOSS-010；RESEARCH-002；RESEARCH-003；WORLD-004；WORLD-008；WORLD-016；CP-006 |
| 证据 | MS-263；MS-265；MS-306；[官方项目](https://modrinth.com/mod/yungs-better-dungeons)；[目标过滤](https://api.modrinth.com/v2/project/o1C1Dkj5/version?loaders=%5B%22neoforge%22%5D&game_versions=%5B%221.21.1%22%5D) |
| 当前状态 | Shortlisted；未采用、未下载、未安装、未运行验证 |

## MOD-072 结构变体（Repurposed Structures - Neoforge/Forge）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:QDNS5oAT；Repurposed Structures - Neoforge/Forge；Community |
| ModID | 待核验；未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称来源 | MC百科社区名称；不称官方译名；https://www.mcmod.cn/class/4518.html |
| 能力分类 | 原版风格多群系结构变体 |
| 中文功能说明 | 以原版特征为基础增加群系结构变体；官方说明不新增方块或生物，可仅服务端运行。 |
| 目标文件 | MR-067；7.5.22+1.21.1-neoforge；repurposed_structures-7.5.22+1.21.1-neoforge.jar / 8duZuWci / 2026-08-20T01:30:28.438921Z / release |
| 维护/端/环境 | 项目更新时间 2026-12-15T13:04:50.848301Z；不保证目标分支未来维护；平台声明 client=unsupported / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 新结构变体而非完整地形替换；所选文件目标维度/生物群系与间距由数据核。 |
| 配置/生成率/间距 | 官方称1.18.2+大部分结构开关/生成率转为数据包；不能套旧版配置文件。普通配置还有战利品导入选项。 |
| 数据包/战利品/标签 | 结构/生成率/高度/村庄体量及拼图池扩展有作者文档方向；具体7.5.22路径、范围和接口仍待核。 |
| 接口与原创联动 | 可以提供结构资源键/标签/战利品表作为内容映射输入，未核原创研究/Boss结果接口。 |
| 依赖 | 平台所选发行未列required；不证明描述/嵌入/实际清单均无；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | 与YUNG的结构可共存但可能重复内容；默认导入其他Mod战利品可能重复奖励或越过阶段。 |
| Alpha及阶段候选 | II少量多来源遗迹候选；不因丰富群系变体而要求玩家长途寻特定唯一结构。 |
| 最小前置/未决 | 比较YUNG重做与RS变体的职责；若导入战利品需原创奖励审核与去重。 |
| 许可/分发 | LGPL-3.0-only；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-008；BOSS-010；RESEARCH-002；RESEARCH-003；WORLD-004；WORLD-008；WORLD-016；CP-006 |
| 证据 | MS-269；MS-276；MS-309；[官方项目](https://modrinth.com/mod/repurposed-structures-forge)；[目标过滤](https://api.modrinth.com/v2/project/QDNS5oAT/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D) |
| 当前状态 | Shortlisted；未采用、未下载、未安装、未运行验证 |

## MOD-073 YUNG的要塞优化（YUNG's Better Strongholds）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:kidLKymU；YUNG's Better Strongholds；Provisional |
| ModID | 待核验；未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称来源 | Codex按功能暂译，非官方名称；https://modrinth.com/mod/yungs-better-strongholds |
| 能力分类 | 原版要塞重做/末地通路结构 |
| 中文功能说明 | 重做要塞房间、走廊、陷阱与隐藏区域；提供结构变化，不直接提供原创成长。 |
| 目标文件 | MR-068；1.21.1-NeoForge-5.1.3；YungsBetterStrongholds-1.21.1-NeoForge-5.1.3.jar / 8U0dIfSM / 2025-03-06T20:03:51.120457Z / release |
| 维护/端/环境 | 项目更新时间 2026-09-10T13:48:37.791444Z；不保证目标分支未来维护；平台声明 client=unsupported / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 替换原版要塞结构能力，与RS要塞多来源并存的具体落点和原版定位须测。 |
| 配置/生成率/间距 | 作者说明与RS共存；RS要塞启用时末影之眼寻找较近者，调查应覆盖到达哪一类要塞。 |
| 数据包/战利品/标签 | RS可选风格适配包不默认安装；所选5.1.3结构覆盖/间距/门户资源需要目标数据核。 |
| 接口与原创联动 | required YUNG API；未核保证原版末地通路/原创突破关键资源可达的专用接口。 |
| 依赖 | Modrinth:Ua7DFN59；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | 要塞重做可能影响后续末地门/原版Boss候选路径，不能提前强加到第一阶。 |
| Alpha及阶段候选 | III～VI/原版末地通路后续比较；I/II不必完成要塞，普通Alpha不以进入末地为条件。 |
| 最小前置/未决 | 先确认是否需要要塞重做；不得因比较而替换40/60级原版Boss候选。 |
| 许可/分发 | LGPL-3.0-only；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-008；BOSS-010；RESEARCH-002；RESEARCH-003；WORLD-004；WORLD-008；WORLD-016；CP-006 |
| 证据 | MS-268；MS-277；[官方项目](https://modrinth.com/mod/yungs-better-strongholds)；[目标过滤](https://api.modrinth.com/v2/project/kidLKymU/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D) |
| 当前状态 | Conditional；未采用、未下载、未安装、未运行验证 |
