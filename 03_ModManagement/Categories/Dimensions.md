# 维度与后续探索候选

P08调查资料V0.3｜2026-12-17 09:31:16 +08:00｜仅P08-07～09｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

本轮用户已明确P08-04～06通过资料/静态审核，现仅执行07～09。所有方案/Shortlisted仍是候选；不批准最终世界生成/维度/Boss名单。193原功能/88正式普通Alpha及十阶/设计/技术/归属基线保持；所有JAR下载、安装、Prism修改、工程/原型/游戏/性能测试均未执行。

开放世界/自由成长/主线非强制；第一阶快速过渡、第二阶基础研究与法术创造。魔力普遍存在，特殊节点/第三方维度/独立进度/NPC/特殊力量不作未经批准的普通路线门槛。区域差异不决定强制居住，研究不失败、证据有替代路径；文明/势力/NPC、赎罪及动态元素事件继续延期。第三方只提供内容/环境，原创魔力/研究成果/个人挑战/成长奖励与高阶法则权威保留。

需求关联仅表示内容/接口可能相关，不等对应需求已由候选完整实现；TPC分类不是Java模块。推荐阶仅候选，不是硬等级锁。原版维度标识只说明原版职责；其他未核资源键不按中文名/slug拼接。

| MOD | 名称 | 职责 | MR/状态 |
| --- | --- | --- | --- |
| MOD-065 | 天境（The Aether） | 独立天空维度/自身生存进程/地牢与装备 | MR-061 / Conditional |
| MOD-066 | 更深更暗（Deeper and Darker） | 深暗之域扩展/独立Otherside维度 | MR-062 / Conditional |
| MOD-067 | 蜜蜂领域/黄蜂领域（The Bumblezone - NeoForge/Forge） | 独立蜂巢维度/结构资源与可选挑战 | MR-063 / Conditional |
| MOD-068 | 蔚蓝天空（Blue Skies） | 历史独立维度/完整挑战进度参考 | 无目标发行记录 / Deferred |
| MOD-069 | 炽焰地狱旧版（Incendium Legacy） | 原版下界增强/结构及数据型挑战 | MR-064 / Conditional |
| MOD-070 | Nullscape（原版末地地形增强，非独立装备流程） | 原版末地地形增强，非独立装备流程 | MR-065 / Conditional |

## MOD-065 天境（The Aether）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:YhmgMVyu；The Aether；Community |
| ModID | aether；官方1.21.1-develop gradle 1.5.10声明；非已下载发行字节 |
| 名称来源 | MC百科社区名称；不称官方译名；https://www.mcmod.cn/class/94.html |
| 能力分类 | 独立天空维度/自身生存进程/地牢与装备 |
| 中文功能说明 | 天空岛屿、资源、装备层级及Bronze/Silver/Gold地牢；自带饰品系统和维度进度。 |
| 目标文件 | MR-061；1.21.1-1.5.10-neoforge；aether-1.21.1-1.5.10-neoforge.jar / K5X5qMwG / 2025-09-28T19:55:02.428101Z / release |
| 维护/端/环境 | 项目更新时间 2025-10-03T19:01:03.636204Z；不保证目标分支未来维护；平台声明 client=required / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 独立天空维度，精确维度资源键待目标数据核；入口材料不转为普通成长必需。 |
| 配置/生成率/间距 | 官方概述为萤石框架加水开启；掉出可返回主世界。目标1.5.10特殊返回/传送失败与新旧场景须测。 |
| 数据包/战利品/标签 | 可提供环境/材料/地牢输入，但四材料层与Sun Altar等独立进度不自动并入十阶。 |
| 接口与原创联动 | 目标1.21.1-develop属性为aether/1.5.10；最低NeoForge范围[21.1.72,)仅源码声明，构建与发行内部仍须核。 |
| 依赖 | Modrinth:ccKDOlHs；其他：embedded:jtmvUHXj / version:Avp7HDTx；embedded:sq1f0DCq / version:30nL1EiU |
| 兼容/冲突/成本 | 发行required owo，embedded Accessories beta.48与Cumulus2.0.7；不能以现有外置Accessories beta.54替代或默认共装。独立神明叙事不改世界观未知结论。 |
| Alpha及阶段候选 | I不要求；II仅非强制入口/探索候选；完整三地牢与装备进程主要III～VI或后续。 |
| 最小前置/未决 | 确认是否接受独立装备/饰品/进度副作用，验证嵌入重复类与版本解析、落回/返程及个人资格。 |
| 许可/分发 | LicenseRef-Custom；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-008 TPC-009 TPC-010；BOSS-010；RESEARCH-002；RESEARCH-003；WORLD-004；WORLD-008；WORLD-016；WORLD-002；WORLD-003；WORLD-007；WORLD-012；WORLD-013；WORLD-011；WORLD-015；CP-006；CP-008 |
| 证据 | MS-237；MS-248；MS-310；MS-282；[官方项目](https://modrinth.com/mod/aether)；[目标过滤](https://api.modrinth.com/v2/project/aether/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D) |
| 当前状态 | Conditional；未采用、未下载、未安装、未运行验证 |

## MOD-066 更深更暗（Deeper and Darker）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:fnAffV0n；Deeper and Darker；Provisional |
| ModID | deeperdarker；目标v1.4.1标签gradle声明；实际发行字节未下载 |
| 名称来源 | Codex按功能暂译，非官方名称；https://modrinth.com/mod/deeperdarker |
| 能力分类 | 深暗之域扩展/独立Otherside维度 |
| 中文功能说明 | Otherside及幽匿相关内容；当前介绍混有2.0新增Boss/非击杀入口，不能归入NeoForge1.4.1。 |
| 目标文件 | MR-062；1.4.1-neoforge-1.21.1；deeperdarker-neoforge-1.21.1-1.4.1.jar / TuD0Zvi3 / 2026-06-05T17:56:22.995603Z / release |
| 维护/端/环境 | 项目更新时间 2026-12-05T17:55:48.466196Z；不保证目标分支未来维护；平台声明 client=required / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 独立Otherside环境及深暗结构；目标版本生物/结构/装备全表暂缺。 |
| 配置/生成率/间距 | 目标v1.4.1标签确认deeperdarker、MC1.21.1，源码声明NeoForge[21.1,)；编译版本21.1.233不是必需最低版本。 |
| 数据包/战利品/标签 | 目标1.4.1修复琥珀方块服务端问题与多余区块加载请求；修复记录不等本项目稳定通过。 |
| 接口与原创联动 | 官网当前AGPL字段与v1.4.1源码GPL-3.0不同，目标文件内许可待核；实际维度ID、返回及原有进入链待目标内容核。 |
| 依赖 | 平台所选发行未列required；不证明描述/嵌入/实际清单均无；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | 守卫者等高成本进入线索不适合低阶强制；四新Boss/剪取骨片等2.0内容不外推到1.4.1。 |
| Alpha及阶段候选 | 不作前两阶普通必需；III～VI/更后期非强制暗域探索候选，不能改40/60原版Boss候选。 |
| 最小前置/未决 | 先补1.4.1进入/返回、准确内容与许可；不以当前项目页的2.0介绍补规格。 |
| 许可/分发 | AGPL-3.0-only；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-008 TPC-010；BOSS-010；RESEARCH-002；RESEARCH-003；WORLD-004；WORLD-008；WORLD-016；WORLD-011；WORLD-015；CP-006；CP-008 |
| 证据 | MS-240；MS-249；MS-299；MS-318；MS-317；[官方项目](https://modrinth.com/mod/deeperdarker)；[目标过滤](https://api.modrinth.com/v2/project/deeperdarker/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D) |
| 当前状态 | Conditional；未采用、未下载、未安装、未运行验证 |

## MOD-067 蜜蜂领域/黄蜂领域（The Bumblezone - NeoForge/Forge）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:38tpSycf；The Bumblezone - NeoForge/Forge；Community |
| ModID | the_bumblezone；官方Wiki命名空间与维度ID声明；目标发行内部待核 |
| 名称来源 | MC百科社区名称；不称官方译名；https://www.mcmod.cn/class/2489.html |
| 能力分类 | 独立蜂巢维度/结构资源与可选挑战 |
| 中文功能说明 | 蜂巢地形、结构、蜂甲和Bee Queen线索；蜂群愤怒/保护是第三方效果，不等原创永久诅咒或势力体系。 |
| 目标文件 | MR-063；7.20.2+1.21.1-neoforge；the_bumblezone-7.20.2+1.21.1-neoforge.jar / AMCf0ZjG / 2026-12-01T12:49:17.239969Z / release |
| 维护/端/环境 | 项目更新时间 2026-12-01T12:54:03.638467Z；不保证目标分支未来维护；平台声明 client=required / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 独立蜂巢维度；入口/返程需未来单人和独立服分别测试，官方入口文档为滚动Wiki。 |
| 配置/生成率/间距 | 官方Wiki给出传送/返回维度配置与JSON/标签覆盖方向；实际7.20.2具体操作与默认值逐项核。 |
| 数据包/战利品/标签 | 官方Wiki声明the_bumblezone:the_bumblezone维度ID；资源标签和配置可作适配线索，未把Wiki全部最新条目视为目标版都有。 |
| 接口与原创联动 | required复用Resourceful Lib（MOD-052）；optional外部项目未强加为必装。个人挑战/研究/永久奖励仍原创权威。 |
| 依赖 | Modrinth:G1hIVOrD；其他：optional:Q2OqKxDG |
| 兼容/冲突/成本 | 返回前一维度或固定主世界配置可能导致路线差异；Bee Queen任务不恢复原创NPC体系，更不能变成普通路线前置。 |
| Alpha及阶段候选 | I不要求；II非强制生态/探索候选，III～VI及后续可选挑战，未批准完整维度进程。 |
| 最小前置/未决 | 核目标传送标签/双向规则、跨维度持久与返回安全；代码LGPLv3/资产及JAR ARR分开。 |
| 许可/分发 | LicenseRef-All-Rights-Reserved；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-008 TPC-009 TPC-010；BOSS-010；RESEARCH-002；RESEARCH-003；WORLD-004；WORLD-008；WORLD-016；WORLD-002；WORLD-003；WORLD-007；WORLD-012；WORLD-013；WORLD-011；WORLD-015；CP-006；CP-008 |
| 证据 | MS-239；MS-257；MS-313；MS-290；MS-302；[官方项目](https://modrinth.com/mod/the-bumblezone)；[目标过滤](https://api.modrinth.com/v2/project/the-bumblezone/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D) |
| 当前状态 | Conditional；未采用、未下载、未安装、未运行验证 |

## MOD-068 蔚蓝天空（Blue Skies）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:DOSy3C4M；Blue Skies；Provisional |
| ModID | 待核验；未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称来源 | Codex按功能暂译，非官方名称；https://modrinth.com/mod/blue-skies |
| 能力分类 | 历史独立维度/完整挑战进度参考 |
| 中文功能说明 | 官方通用介绍Everbright/Everdawn与四地牢，属于已有旧版内容线索；不声称MC1.21.1有此发行。 |
| 目标文件 | 无目标发行记录；未取得目标1.21.1 NeoForge发行；目标查询成功0条，不套旧文件 |
| 维护/端/环境 | 项目更新时间 2024-02-05T18:40:12.887942Z；不保证目标分支未来维护；平台声明 client=required / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 旧版两维度内容参考；不为十阶分配正式位面。 |
| 配置/生成率/间距 | 目标过滤查询成功但0条；CF最近可见为1.20.4 NeoForge，不能替代1.21.1。 |
| 数据包/战利品/标签 | Structure Gel API只作为旧版描述依赖线索，本轮不为无目标文件项目新增外置必装库。 |
| 接口与原创联动 | 目标版ModID/维度ID/进入返回及接口均不作确认。 |
| 依赖 | 目标过滤成功0条，旧版Structure Gel描述只留线索，不加必装库；其他：目标发行无从核 |
| 兼容/冲突/成本 | Gatekeeper/NPC交易与独立装备挑战链可能改变普通成长入口；与原创文明势力延期原则需隔离。 |
| Alpha及阶段候选 | 不纳入本轮Alpha候选实现；未来若目标版本出现再调查，不能据此修改已批准Alpha范围。 |
| 最小前置/未决 | 等待真实1.21.1 NeoForge文件及目标版内容证据，保持延期不等永久否决。 |
| 许可/分发 | LicenseRef-All-Rights-Reserved；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-008 TPC-010；BOSS-010；RESEARCH-002；RESEARCH-003；WORLD-004；WORLD-008；WORLD-016；WORLD-011；WORLD-015；CP-006；CP-008 |
| 证据 | MS-235；MS-250；MS-316；[官方项目](https://modrinth.com/mod/blue-skies)；[目标过滤](https://api.modrinth.com/v2/project/blue-skies/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D) |
| 当前状态 | Deferred；未采用、未下载、未安装、未运行验证 |

## MOD-069 炽焰地狱旧版（Incendium Legacy）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:ZVzW5oNS；Incendium Legacy；Provisional |
| ModID | 待核验；未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称来源 | Codex按功能暂译，非官方名称；https://modrinth.com/mod/incendium |
| 能力分类 | 原版下界增强/结构及数据型挑战 |
| 中文功能说明 | 当前官方项目名Incendium Legacy；下界地形、生物群系、结构和自定义装备/挑战，不是新增独立维度。 |
| 目标文件 | MR-064；5.4.4；Incendium_1.21.x_v5.4.4.jar / 7mVvV9Th / 2024-12-04T14:16:21.607450Z / alpha |
| 维护/端/环境 | 项目更新时间 2026-10-12T15:47:39.625143Z；不保证目标分支未来维护；平台声明 client=optional / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 影响minecraft:the_nether方向来自官方明确下界职责；具体目标高度/资源/结构集仍待核。 |
| 配置/生成率/间距 | 所选5.4.4是alpha；官方明确与Amplified Nether不兼容且不宜加入已有下界。不执行重置操作。 |
| 数据包/战利品/标签 | 数据型世界生成/战利品方向可研究；Stardust许可对公开修改和自身结构调整有限制，不能直接认所有JSON可任意发布。 |
| 接口与原创联动 | 第三方自定义数据型Boss可能不是独立实体类型，须核完成语义；原创新研究和资格不由物品地面掉落授予。 |
| 依赖 | 平台所选发行未列required；不证明描述/嵌入/实际清单均无；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | 下界难度、堡垒/资源到达和既有灾变结构生成可能冲突；项目页当前内容并非5.4.4全部已核。 |
| Alpha及阶段候选 | 前两阶不强制下界增强；III～VI/后续内容候选，保留原版Boss与资源通路。 |
| 最小前置/未决 | 核legacy维护/alpha、目标内容、灾变/原版堡垒通路与许可；不默认全装多个下界改造。 |
| 许可/分发 | LicenseRef-Stardust-Labs-License；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-008 TPC-009 TPC-010；BOSS-010；RESEARCH-002；RESEARCH-003；WORLD-004；WORLD-008；WORLD-016；WORLD-002；WORLD-003；WORLD-007；WORLD-012；WORLD-013；WORLD-011；WORLD-015；CP-006；CP-008 |
| 证据 | MS-238；MS-251；[官方项目](https://modrinth.com/mod/incendium)；[目标过滤](https://api.modrinth.com/v2/project/incendium/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D) |
| 当前状态 | Conditional；未采用、未下载、未安装、未运行验证 |

## MOD-070 Nullscape（原版末地地形增强，非独立装备流程）

| 字段 | 调查记录/边界 |
| --- | --- |
| 身份/名称 | Modrinth:LPjGiSO4；Nullscape；Untranslated |
| ModID | 待核验；未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称来源 | 保留官方原名；中文功能说明独立存Features； |
| 能力分类 | 原版末地地形增强，非独立装备流程 |
| 中文功能说明 | 末地地貌重塑，官方说明使用更高空间塑造岛屿；不把当前介绍高度参数变成项目配置。 |
| 目标文件 | MR-065；1.2.14；Nullscape_1.21.x_v1.2.14.jar / 3fv8O3xX / 2025-10-07T17:08:57.321468Z / release |
| 维护/端/环境 | 项目更新时间 2026-09-28T17:28:36.422727Z；不保证目标分支未来维护；平台声明 client=optional / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接；目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；具体最低构建/组件Java由目标清单核，未启动 |
| 世界生成/维度/新旧区块 | 原版末地改造；与结构新增职责分开，不默认与其他末地全局改造叠加。 |
| 配置/生成率/间距 | 官方称与大多数末地生成项目不兼容，仅列BetterEnd为例外；不是已验证目标组合或授权本轮筛BetterEnd。 |
| 数据包/战利品/标签 | 数据驱动地形内容；新旧末地边界、目标资源键及许可覆盖须核。 |
| 接口与原创联动 | 原版末地维度身份保留；不据独立地貌直接确定空间/混沌等元素。 |
| 依赖 | 平台所选发行未列required；不证明描述/嵌入/实际清单均无；其他：平台未列optional/embedded；不证明无兼容内容 |
| 兼容/冲突/成本 | 作者不建议中途加入已有末地；末地城/资源/原版龙与灾变场景可达性须验证。 |
| Alpha及阶段候选 | I/II不必进入末地；III～VI及后续可选末地探索候选，不能替换既有原版Boss安排。 |
| 最小前置/未决 | 若选原版末地增强，先比较唯一主地形来源；确认目标版本场景与存档路线。 |
| 许可/分发 | LicenseRef-Stardust-Labs-License；平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| 需求追溯 | TPC-009 TPC-010；WORLD-002；WORLD-003；WORLD-004；WORLD-007；WORLD-008；WORLD-012；WORLD-013；BOSS-010；WORLD-011；WORLD-015；CP-006；CP-008 |
| 证据 | MS-241；MS-252；[官方项目](https://modrinth.com/mod/nullscape)；[目标过滤](https://api.modrinth.com/v2/project/nullscape/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D) |
| 当前状态 | Conditional；未采用、未下载、未安装、未运行验证 |

## MOD-054暮色森林：独立维度子范围复用

保持MOD-054、原MR及Boss分类；本轮只补TPC-010，TPC-008已在前批。1.21.1源码TFDimension声明twilightforest:twilight_forest资源键；不是已下载4.8.3345内部核验。

官方1.21.1进度生成器给出的显示树/条件线索为：Naga→Lich；随后有迷宫/Minoshroom→Hydra、奖杯台/Knights→塔/Ur-Ghast、Yeti→Snow Queen等分支；Hydra/Ur-Ghast/Snow Queen有汇合进度，后接巨人、灯与高地区域线索。显示parent不自动等同全部硬解锁，具体previous_progression条件与区域Restrictions仍须逐项核；不能凭该树宣布4.8.3345全流程已验证或终局城堡Boss完整可用。

进度源码还可见部分Boss条件含战利品/持物或参战事件等路径，因此第三方进度不直接证明AD-05的个人有效挑战资格；可交易奖杯和装备仍须原创校验。第三方装备、法杖、材料/拆解和地图进程不自动成为六大属性、元素或研究知识。对其自身进度保留原样评估，不擅自改成项目十阶，第三方区域限制也不能扩张为普通路线必经。

维度进入/返回的所选发行配置、生成入口、具体材料和安全返回尚未取得充分目标证据；官网进度页访问失败已保留MS记录。GitHub数据Wiki只证明可研究自定义数据/限制方向，不能假定全部门槛可无成本关闭。I不要求进入；II仅可选探索来源，完整流程主要III～VI/后续条件候选。独立维度成本与原版资源/研究替代路线应先审，再决定是否采用。
