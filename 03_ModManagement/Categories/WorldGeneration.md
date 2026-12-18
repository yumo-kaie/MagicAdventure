# 地形、生物群系及生态候选

P08调查资料V0.3｜2026-12-17 09:31:16 +08:00｜仅P08-07～09｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

本轮用户已明确P08-04～06通过资料/静态审核，现仅执行07～09。所有方案/Shortlisted仍是候选；不批准最终世界生成/维度/Boss名单。193原功能/88正式普通Alpha及十阶/设计/技术/归属基线保持；所有JAR下载、安装、Prism修改、工程/原型/游戏/性能测试均未执行。

开放世界/自由成长/主线非强制；第一阶快速过渡、第二阶基础研究与法术创造。魔力普遍存在，特殊节点/第三方维度/独立进度/NPC/特殊力量不作未经批准的普通路线门槛。区域差异不决定强制居住，研究不失败、证据有替代路径；文明/势力/NPC、赎罪及动态元素事件继续延期。第三方只提供内容/环境，原创魔力/研究成果/个人挑战/成长奖励与高阶法则权威保留。

需求关联仅表示内容/接口可能相关，不等对应需求已由候选完整实现；TPC分类不是Java模块。推荐阶仅候选，不是硬等级锁。原版维度标识只说明原版职责；其他未核资源键不按中文名/slug拼接。

| MOD | 名称 | 职责 | MR/状态 |
| --- | --- | --- | --- |
| MOD-059 | Terralith（主世界生物群系/地形与洞穴扩展） | 主世界生物群系/地形与洞穴扩展 | MR-055 / Conditional |
| MOD-060 | Tectonic（主世界全局地形塑形/高度与大陆海洋） | 主世界全局地形塑形/高度与大陆海洋 | MR-056 / Conditional |
| MOD-061 | 超多生物群系（Biomes O' Plenty） | 多维度群系/植被/方块内容扩展 | MR-057 / Conditional |
| MOD-062 | 未至之地（Regions Unexplored） | 主世界/下界群系、洞穴及新方块 | MR-058 / Conditional |
| MOD-063 | 生态扩展（Ecologics） | 局部生态/植物/生物内容，非全局噪声地形 | MR-059 / Candidate |
| MOD-064 | 自然之灵（Nature's Spirit） | 群系/植被扩展，非仅客户端视觉 | MR-060 / Conditional |

## MOD-059 Terralith（主世界生物群系/地形与洞穴扩展）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:8oi3bsk5；Terralith；Untranslated |
| ModID | 待核验；未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称来源 | 保留官方原名；中文功能说明独立存Features； |
| 能力分类 | 主世界生物群系/地形与洞穴扩展 |
| 中文功能说明 | 使用原版方块扩展群系、洞穴与地貌，并带部分建筑内容。 |
| 目标文件 | MR-055；2.6.2；Terralith_1.21.1_v2.6.2_Neoforge.jar / IY93YaEe / 2026-06-09T17:51:45.710718Z / release |
| 维护/端/环境 | 项目更新时间 2026-09-27T20:51:14.636501Z；不保证目标分支未来维护；平台声明 client=optional / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 主世界全局分布/洞穴及附带结构；不是额外独立维度，也不负责原创区域魔力。 |
| 配置/生成率/间距 | 官方2.6.0起Mod版有terralith.json配置且required Lithostitched；Mod和数据包内容不同，不宜互换。 |
| 数据包/战利品/标签 | 存在群系/结构数据及官方No Structures等附加入口；自建覆盖/发布前必须核具体许可和所选2.6.2数据布局。 |
| 接口与原创联动 | 生物群系命名空间、标签和维度资源键可作为映射候选；具体键表未完整核，不能按名称直接分配元素。 |
| 依赖 | Modrinth:XaDC71GB；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | 作者明确不应从现有世界移除，不建议已有世界中途加入；与其他生物群系数据包通常不兼容。 |
| Alpha及阶段候选 | A/B方案比较输入；前两阶不要求全部群系或罕见景观，不把特殊群系变为魔力入口。 |
| 最小前置/未决 | 优先新隔离世界研究；Tectonic兼容是作者说明，当前2.6.2×3.0.28未实际验证。 |
| 许可/分发 | LicenseRef-Stardust-Labs-License；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-008 TPC-009；BOSS-010；RESEARCH-002；RESEARCH-003；WORLD-004；WORLD-008；WORLD-016；WORLD-002；WORLD-003；WORLD-007；WORLD-012；WORLD-013；CP-006 |
| 证据 | MS-232；MS-264；[官方项目](https://modrinth.com/mod/terralith)；[目标过滤](https://api.modrinth.com/v2/project/8oi3bsk5/version?loaders=%5B%22neoforge%22%5D&game_versions=%5B%221.21.1%22%5D) |
| 当前状态 | Conditional；未采用、未下载、未安装、未运行验证 |

## MOD-060 Tectonic（主世界全局地形塑形/高度与大陆海洋）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:lWDHr9jE；Tectonic；Untranslated |
| ModID | 待核验；未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称来源 | 保留官方原名；中文功能说明独立存Features； |
| 能力分类 | 主世界全局地形塑形/高度与大陆海洋 |
| 中文功能说明 | 大尺度山脉、大陆岛屿、海洋和地下河等地形改造；不是单纯添加若干群系。 |
| 目标文件 | MR-056；3.0.28-neoforge-21.1；tectonic-3.0.28-neoforge-21.1.jar / n4iyW7aB / 2026-09-11T03:42:57.590112Z / release |
| 维护/端/环境 | 项目更新时间 2026-12-09T02:31:07.190863Z；不保证目标分支未来维护；平台声明 client=optional / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 主世界地形职责；作者BOP/RU/NS兼容说明未必覆盖这些项目后来更换生成依赖的具体版本。 |
| 配置/生成率/间距 | Mod版有配置/v3界面；作者仍支持1.21.1。大陆山脉尺度可能增加旅行成本，未设项目认可参数。 |
| 数据包/战利品/标签 | Mod版内置与Terralith的专用适配；数据包版需另一路径，不能混用安装说明。 |
| 接口与原创联动 | 位置/高度/群系等环境输入可参与按需查询，不能据地形API判断原创魔力模拟已实现。 |
| 依赖 | Modrinth:XaDC71GB；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | 地形覆盖、海底结构高度、新旧区块边界及资源/地牢入口可达性待测；不默认多套噪声/高度改造共装。 |
| Alpha及阶段候选 | 方案B地形承载候选；第一阶快速过渡要求对旅行成本单独验证。 |
| 最小前置/未决 | 锁Mod版Terralith兼容范围及Lithostitched共同版本；不能据项目概述宣告全组合通过。 |
| 许可/分发 | MIT；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-009；WORLD-002；WORLD-003；WORLD-004；WORLD-007；WORLD-008；WORLD-012；WORLD-013；CP-006 |
| 证据 | MS-231；MS-260；[官方项目](https://modrinth.com/mod/tectonic)；[目标过滤](https://api.modrinth.com/v2/project/lWDHr9jE/version?loaders=%5B%22neoforge%22%5D&game_versions=%5B%221.21.1%22%5D) |
| 当前状态 | Conditional；未采用、未下载、未安装、未运行验证 |

## MOD-061 超多生物群系（Biomes O' Plenty）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:HXF82T3G；Biomes O' Plenty；Community |
| ModID | 待核验；未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称来源 | MC百科社区名称；不称官方译名；https://www.mcmod.cn/class/108.html |
| 能力分类 | 多维度群系/植被/方块内容扩展 |
| 中文功能说明 | 扩展主世界与其他维度的群系、树木、植物与建筑材料；具体21.1.0.14维度清单需核。 |
| 目标文件 | MR-057；21.1.0.14；BiomesOPlenty-neoforge-1.21.1-21.1.0.14.jar / BtZKRp69 / 2026-06-20T17:57:17.589490Z / beta |
| 维护/端/环境 | 项目更新时间 2026-12-13T02:19:08.106176Z；不保证目标分支未来维护；平台声明 client=required / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 群系分布与生态内容；目标版主世界/下界/末地影响范围不得只据当前项目文案判断。 |
| 配置/生成率/间距 | required GlitchCore与TerraBlender；1.18+官方称服务端不需旧版level-type设置，不套BIOMESOP旧教程。 |
| 数据包/战利品/标签 | 群系标签/方块/特征可作内容输入；目标文件为beta，数据/权重配置字段须对应版核。 |
| 接口与原创联动 | TerraBlender接入群系不等原创区域魔力接口；独立服需其方块/资源端一致。 |
| 依赖 | Modrinth:s3dmwKy5；Modrinth:kkmrDlKT；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | 与其他群系包重复木材/群系、稀释原版关键地点；许可只明确平台整包的限定方式，不能重托管。 |
| Alpha及阶段候选 | B方案群系扩展候选，不要求全部群系或新增材料体系；不默认同时采用多套大型群系内容。 |
| 最小前置/未决 | 核beta接受性、共同依赖、生成权重与关键原版资源；保留替代证据途径。 |
| 许可/分发 | LicenseRef-All-Rights-Reserved；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-009；WORLD-002；WORLD-003；WORLD-004；WORLD-007；WORLD-008；WORLD-012；WORLD-013；CP-006 |
| 证据 | MS-233；MS-246；MS-311；[官方项目](https://modrinth.com/mod/biomes-o-plenty)；[目标过滤](https://api.modrinth.com/v2/project/biomes-o-plenty/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D) |
| 当前状态 | Conditional；未采用、未下载、未安装、未运行验证 |

## MOD-062 未至之地（Regions Unexplored）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:Tkikq67H；Regions Unexplored；Community |
| ModID | 待核验；未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称来源 | MC百科社区名称；不称官方译名；https://www.mcmod.cn/class/9118.html |
| 能力分类 | 主世界/下界群系、洞穴及新方块 |
| 中文功能说明 | 扩展群系与材料；作者声明缺少完整最新Wiki/群系表，本轮不生成一套虚构全表。 |
| 目标文件 | MR-058；0.6.3-neoforge-21.1；regions-unexplored-0.6.3-neoforge-21.1.jar / M9SMxdTX / 2026-10-19T05:16:34.274865Z / release |
| 维护/端/环境 | 项目更新时间 2026-10-19T05:16:34.274865Z；不保证目标分支未来维护；平台声明 client=required / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 主世界和下界影响据作者当前说明；目标版具体范围与旧区块转换待核。 |
| 配置/生成率/间距 | 0.6+改为Lithostitched至少1.7.9；0.5.9及以下TerraBlender依赖不能套给0.6.3。 |
| 数据包/战利品/标签 | 群系/特征定义是可研究数据输入；0.6改动后的标签、分布与覆盖机制待核。 |
| 接口与原创联动 | 稳定命名空间/标签需实际目标资源清单核验；不确定具体元素或浓度。 |
| 依赖 | Modrinth:XaDC71GB；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | Tectonic通用说明仍以TerraBlender等为背景，不能证明当前RU0.6.3组合；改动注册/群系分布影响升级存档。 |
| Alpha及阶段候选 | B方案的另一群系候选；与BOP先比较，不默认二者全装。 |
| 最小前置/未决 | 依赖至少1.7.9仅来自官方描述，平台项目级required没给范围；实际发行清单仍待复核。 |
| 许可/分发 | MIT；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-009；WORLD-002；WORLD-003；WORLD-004；WORLD-007；WORLD-008；WORLD-012；WORLD-013；CP-006 |
| 证据 | MS-236；MS-245；MS-312；[官方项目](https://modrinth.com/mod/regions-unexplored)；[目标过滤](https://api.modrinth.com/v2/project/regions-unexplored/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D) |
| 当前状态 | Conditional；未采用、未下载、未安装、未运行验证 |

## MOD-063 生态扩展（Ecologics）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:NCKpPR0Z；Ecologics；Provisional |
| ModID | 待核验；未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称来源 | Codex按功能暂译，非官方名称；https://modrinth.com/mod/ecologics |
| 能力分类 | 局部生态/植物/生物内容，非全局噪声地形 |
| 中文功能说明 | 原版风格生态补充；项目介绍含海岸椰树、雪地生物、沙漠遗迹及1.21.1起枫树相关内容。 |
| 目标文件 | MR-059；2.3.12-NeoForge；Ecologics-NeoForge-1.21.1-2.3.12.jar / 2aCTaWD7 / 2026-11-25T22:48:39.540733Z / release |
| 维护/端/环境 | 项目更新时间 2026-12-14T02:23:12.723818Z；不保证目标分支未来维护；平台声明 client=required / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 局部生态与少量结构；已有区块不默认回填植被/遗迹，生物刷新具体另测。 |
| 配置/生成率/间距 | 2.3.12-NeoForge目标发行有据；平台未列required，不证明包内/描述依赖均无。 |
| 数据包/战利品/标签 | 生物生成、特征和战利品输入需逐项核；当前项目跨版本介绍不能保证全部旧条目仍在目标版。 |
| 接口与原创联动 | 可提供样本/生态场景的内容来源；原创研究成果与永久能力不能由第三方生物掉落直接解锁。 |
| 依赖 | 平台所选发行未列required；不证明描述/嵌入/实际清单均无；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | 新增实体及行为带来负载；状态清除食物不能擅自清除原创永久诅咒，临时药水也不等原创规则。 |
| Alpha及阶段候选 | 方案A局部生态可选；II作为多途径样本内容候选，不独立构成强制研究线。 |
| 最小前置/未决 | 确认当期是否确需生态扩展；保护无强制节点、研究不失败及可替代来源。 |
| 许可/分发 | LicenseRef-Multiple；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-008 TPC-009；BOSS-010；RESEARCH-002；RESEARCH-003；WORLD-004；WORLD-008；WORLD-016；WORLD-002；WORLD-003；WORLD-007；WORLD-012；WORLD-013；CP-006 |
| 证据 | MS-230；MS-244；[官方项目](https://modrinth.com/mod/ecologics)；[目标过滤](https://api.modrinth.com/v2/project/ecologics/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D) |
| 当前状态 | Candidate；未采用、未下载、未安装、未运行验证 |

## MOD-064 自然之灵（Nature's Spirit）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:WBvnqHfV；Nature's Spirit；Provisional |
| ModID | natures_spirit；官方1.21.1分支2.3.3声明，和所选2.4.2不同；仅身份线索 |
| 名称来源 | Codex按功能暂译，非官方名称；https://modrinth.com/mod/natures-spirit |
| 能力分类 | 群系/植被扩展，非仅客户端视觉 |
| 中文功能说明 | 花漠、椰林海滩等环境主题；2.4.2是多加载器重构alpha，有分布与注册改动。 |
| 目标文件 | MR-060；2.4.2；natures_spirit-neoforge-1.21-2.4.2.jar / XZJTOmL2 / 2026-12-15T20:28:01.926962Z / alpha |
| 维护/端/环境 | 项目更新时间 2026-12-16T07:51:19.525828Z；不保证目标分支未来维护；平台声明 client=required / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 主世界群系和植被为主要职责；底层生成适配需目标版核。 |
| 配置/生成率/间距 | 所选平台发行未列依赖；项目旧文案称TerraBlender/Fabric，当前26.1.2源码README称Lithostitched，两者均不能替代目标alpha清单。 |
| 数据包/战利品/标签 | 同名1.21.1分支gradle为2.3.3，和所选2.4.2不同；仅可核natures_spirit身份线索。 |
| 接口与原创联动 | 群系标签/生态条件待锁定2.4.2资源；不能从较新26.1.2分支猜该版API。 |
| 依赖 | 平台所选发行未列required；不证明描述/嵌入/实际清单均无；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | 依赖文案与发行元数据有缺口，alpha重构影响分布/注册/存档；不根据没有required判无前置。 |
| Alpha及阶段候选 | B方案条件比较；不要求与BOP/RU/Terralith全叠加。 |
| 最小前置/未决 | 先补2.4.2真实依赖、重构迁移与目标源码，未补前不作为默认Alpha组件。 |
| 许可/分发 | LicenseRef-Natures-Spirit-License-；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-009；WORLD-002；WORLD-003；WORLD-004；WORLD-007；WORLD-008；WORLD-012；WORLD-013；CP-006 |
| 证据 | MS-234；MS-247；MS-298；MS-321；[官方项目](https://modrinth.com/mod/natures-spirit)；[目标过滤](https://api.modrinth.com/v2/project/natures-spirit/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D) |
| 当前状态 | Conditional；未采用、未下载、未安装、未运行验证 |
