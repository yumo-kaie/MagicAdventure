# Boss及敌对生物候选

P08调查资料V0.2｜2026-12-16 17:52:58 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜P08-04～06

用户本轮已授权P08-04～06与Git管理，P08-01～03通过资料及静态结构审核；不是运行通过。本批未批准任何最终候选、组合、Boss名单或装备数值。193功能/88正式Alpha及设计、技术、归属基线不改；31TR未关闭，31PV/270TC/48NFR与全部MV均未执行。

普通单人成长不依赖诅咒、契约、禁忌、隐藏职业、势力/NPC、远距节点、强制主线或多人。第一阶快速过渡，2～4小时仍为候选预算；第二阶展开基础研究与法术改造。第三方提供内容/界面，原创六大属性、职业收益、元素法术、研究成果、经验封顶/待领取、个人资格/保底/突破仪式保持原创权威。通用动作优先复用，不恢复通用动作自研，无独立体力规则不改。

本页为候选视图，项目/发行/依赖/兼容主源为四个CSV；阶段建议不变成等级硬锁或正式Boss名单。

| 候选 | 名称 | 状态 | 目标发行 |
| --- | --- | --- | --- |
| MOD-033 | Mowzie的生物（Mowzie's Mobs） | Conditional | MR-029 1.8.2 |
| MOD-034 | 永恒之门（Gateways to Eternity） | Conditional | MR-030 1.21.1-5.1.0 |
| MOD-035 | 灾厄侵扰（Illager Invasion） | Conditional | MR-031 v21.1.6-1.21.1-NeoForge |
| MOD-049 | 灾变（L_Ender's Cataclysm） | Conditional | MR-045 3.33 |
| MOD-054 | 暮色森林（The Twilight Forest） | Conditional | MR-050 4.8.3345 |

## MOD-033 Mowzie的生物（Mowzie's Mobs）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | Modrinth:BFbX9xcm / 官方项目team=q235wkw7；具体作者署名见项目链接 |
| 原名/ModID | Mowzie's Mobs / 待核验；平台项目ID/发行已核；本轮未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称依据 | Provisional；Codex依据功能暂译，非官方译名；https://modrinth.com/mod/mowzies-mobs |
| 目标发行 | MR-029 / 1.8.2 / xgAXTl17 / mowziesmobs-1.21.1-1.8.2.jar；2026-03-15T06:52:50.101583Z；release |
| 目标环境/端 | 1.21.1 / neoforge；平台声明 client=required / server=required；未实际独立服验证；目标Java21/MC1.21.1/NeoForge21.1.x/Windows11；组件最低Java与精确NeoForge构建待核，未启动 |
| 能力 | 独特AI与动画生物/Boss；官方列Ferrous Wroughtnaut、Frostmaw、Foliaath、Naga等。 |
| 配置 | 目标1.8.2有NeoForge文件、Geckolib required；各Boss强度、生成、掉落可调精确项未核。 |
| 数据驱动 | 结构/生成/战利品映射需逐项验证；不借用旧版本LLibrary要求。 |
| 公开接口及缺口 | 未取得目标版稳定挑战完成或个人参与API；实体ID、死亡和普通掉落均不足以证明个人挑战成功。 |
| 依赖 | Modrinth:8BmcQJ2H；可选：平台未列optional；不证明无兼容扩展 |
| 规则冲突 | 弱点窗口、冰息、飞行与自带魔法装备可能限制某些构筑；不自动用掉落能力替代原创法术。 |
| Alpha/阶段候选 | 第一阶不列默认必需；第二阶仅单个受控低复杂挑战候选，是否适用待测；主要留中后期。 |
| 最小条件 | 锁Boss实体/场景/完成语义；验证远近程与各原创构筑可完成，重召与个人归因待核。 |
| 许可/分发 | LicenseRef-Mowzies-Mobs-License；平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | BOSS-001；BOSS-002；BOSS-003；BOSS-004；BOSS-005；BOSS-006；BOSS-007；BOSS-008；BOSS-009；BOSS-010；MULTI-005；MULTI-006；MULTI-007；MULTI-010；TPC-007；CP-004；CP-008 |
| 来源 | MS-120；MS-146；[官方项目](https://modrinth.com/mod/mowzies-mobs)；[官方文件证据](https://api.modrinth.com/v2/project/mowzies-mobs/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D)；[源码](https://github.com/BobMowzie/MowziesMobs) |
| 当前状态 | Conditional；未批准、未安装、未执行运行验证 |

## MOD-034 永恒之门（Gateways to Eternity）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | Modrinth:8OIeAukW / 官方项目team=S741epn5；具体作者署名见项目链接 |
| 原名/ModID | Gateways to Eternity / 待核验；平台项目ID/发行已核；本轮未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称依据 | Community；MC百科社区名称，仅作译名依据；https://www.mcmod.cn/class/7522.html |
| 目标发行 | MR-030 / 1.21.1-5.1.0 / FNtkt80G / GatewaysToEternity-1.21.1-5.1.0.jar；2026-06-19T01:29:00.407132Z；release |
| 目标环境/端 | 1.21.1 / neoforge；平台声明 client=required / server=required；未实际独立服验证；目标Java21/MC1.21.1/NeoForge21.1.x/Windows11；组件最低Java与精确NeoForge构建待核，未启动 |
| 能力 | 用Gate Pearl开启波次挑战，逐波奖励与整场奖励分离；支持有限和无尽挑战。 |
| 配置 | 官方说明区分超时/生成失败/越界/移除与成功，召唤者用于部分奖励上下文；不能将其等同贡献判定。 |
| 数据驱动 | 官方明确关卡JSON数据包可定怪物、修饰、奖励；具体目标5.1.0格式和终态接口未核。 |
| 公开接口及缺口 | 未核可供原创逻辑可靠订阅的目标版公开成功接口；需识别整场成功、失败、异常消失及重复实例。 |
| 依赖 | Modrinth:tCkE8p2N；Modrinth:DGaH8Rh0；可选：平台未列optional；不证明无兼容扩展 |
| 规则冲突 | 无尽关卡没有自然最终完成；波次刷怪/经验/随机掉落可能绕过保底和RPG经验权威；Apothic Attributes必需有副作用。 |
| Alpha/阶段候选 | 第二阶等价挑战载体候选，不自动替代Boss或要求第一阶复杂波次。 |
| 最小条件 | 仅比较有限波次与等价挑战承载；具体任务内容/难度不在本轮决定。 |
| 许可/分发 | LicenseRef-All-Rights-Reserved；平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | BOSS-001；BOSS-002；BOSS-003；BOSS-004；BOSS-005；BOSS-006；BOSS-007；BOSS-008；BOSS-009；BOSS-010；MULTI-005；MULTI-006；MULTI-007；MULTI-010；CLASS-004；CLASS-006；LEVEL-003；LEVEL-006；RESEARCH-001；RESEARCH-002；RESEARCH-004；RESEARCH-008；WORLD-009；TPC-007 TPC-011；CP-004；CP-008；CP-005 |
| 来源 | MS-122；MS-140；MS-224；[官方项目](https://modrinth.com/mod/gateways-to-eternity)；[官方文件证据](https://api.modrinth.com/v2/project/gateways-to-eternity/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D)；[源码](https://github.com/Shadows-of-Fire/GatewaysToEternity) |
| 当前状态 | Conditional；未批准、未安装、未执行运行验证 |

## MOD-035 灾厄侵扰（Illager Invasion）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | Modrinth:jSV9w0J5 / 官方项目team=ve2dVKWJ；具体作者署名见项目链接 |
| 原名/ModID | Illager Invasion / 待核验；平台项目ID/发行已核；本轮未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称依据 | Provisional；Codex依据功能暂译，非官方译名；https://modrinth.com/mod/illager-invasion |
| 目标发行 | MR-031 / v21.1.6-1.21.1-NeoForge / 9bEpNrvK / IllagerInvasion-v21.1.6-1.21.1-NeoForge.jar；2025-05-03T20:29:51.632887Z；release |
| 目标环境/端 | 1.21.1 / neoforge；平台声明 client=required / server=required；未实际独立服验证；目标Java21/MC1.21.1/NeoForge21.1.x/Windows11；组件最低Java与精确NeoForge构建待核，未启动 |
| 能力 | 灾厄村民、结构和袭击扩展；官方列Invoker、Inquisitor、Basher等，含自有强化附魔内容。 |
| 配置 | 官方指出Puzzles Lib依赖及双端需求；各袭击、结构、装备行为关闭/调节项需目标版核。 |
| 数据驱动 | 结构/标签/掉落整合方向可研究，未证明可按原十阶精确分布。 |
| 公开接口及缺口 | Invoker击败与袭击全场结束是不同粒度；个人贡献、重入和异常移除公开接口未核。 |
| 依赖 | Modrinth:QAGBst4M；可选：Modrinth:5WeWGLoJ |
| 规则冲突 | 附魔升级桌/宝石不是获批装备规则；袭击参与多人归因不能只依赖最终击杀或共享进度。 |
| Alpha/阶段候选 | II及中期探索候选；I不强制复杂袭击、稀有结构或研究额外附魔。 |
| 最小条件 | 区分普通敌人与Invoker/袭击挑战，不把所有新增敌人都称Boss。 |
| 许可/分发 | MIT；平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | BOSS-001；BOSS-002；BOSS-003；BOSS-004；BOSS-005；BOSS-006；BOSS-007；BOSS-008；BOSS-009；BOSS-010；MULTI-005；MULTI-006；MULTI-007；MULTI-010；TPC-007；CP-004；CP-008 |
| 来源 | MS-125；MS-141；[官方项目](https://modrinth.com/mod/illager-invasion)；[官方文件证据](https://api.modrinth.com/v2/project/illager-invasion/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D)；[源码](https://github.com/Fuzss/illagerinvasion) |
| 当前状态 | Conditional；未批准、未安装、未执行运行验证 |

## MOD-049 灾变（L_Ender's Cataclysm）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | Modrinth:46KJle7n / 官方项目team=PcWIWwFS；具体作者署名见项目链接 |
| 原名/ModID | L_Ender's Cataclysm / 待核验；平台项目ID/发行已核；本轮未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称依据 | Community；MC百科社区名称，仅作译名依据；https://www.mcmod.cn/class/diff/0-157303.html |
| 目标发行 | MR-045 / 3.33 / PsPYpoCC / L_Ender's Cataclysm 1.21.1-3.33.jar；2026-09-20T13:46:34.684045Z；release |
| 目标环境/端 | 1.21.1 / neoforge；平台声明 client=required / server=required；未实际独立服验证；目标Java21/MC1.21.1/NeoForge21.1.x/Windows11；组件最低Java与精确NeoForge构建待核，未启动 |
| 能力 | 大型遗迹与高强度Boss/装备；官方展示Ender Guardian、Netherite Monstrosity、Ignis、The Harbinger及Scylla。 |
| 配置 | 官方描述部分弱点/狂暴/祭坛行为，属于项目通用说明，不保证3.33每个细节与旧说明一致；精确配置待核。 |
| 数据驱动 | 结构/召唤材料/掉落与原版维度通路均须单项追踪；不采纳页面战斗数值。 |
| 公开接口及缺口 | Modrinth required为Lionfish-API及Curios；源码链接指向new1.20.1，不能用该分支认定1.21.1公开接口。 |
| 依赖 | Modrinth:FoVacERa；Modrinth:vvuO3ImH；可选：平台未列optional；不证明无兼容扩展 |
| 规则冲突 | 复杂Boss阶段/远程限制/伤害上限/装备效果等需实际目标源码及测试核验；源README许可为CC BY-NC-ND且资产另有明确限制。 |
| Alpha/阶段候选 | 不列I/II默认必需；中后期至终局内容候选，不能替换40/60级原版Boss候选。 |
| 最小条件 | 核目标版终态、复战、结构/维度依赖、许可与有效贡献；不能持有可交易掉落即获得个人资格。 |
| 许可/分发 | CC-BY-NC-ND-4.0；平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | BOSS-001；BOSS-002；BOSS-003；BOSS-004；BOSS-005；BOSS-006；BOSS-007；BOSS-008；BOSS-009；BOSS-010；MULTI-005；MULTI-006；MULTI-007；MULTI-010；COMBAT-006；EQUIP-001；EQUIP-002；EQUIP-003；EQUIP-004；EQUIP-005；EQUIP-006；EQUIP-007；TPC-007 TPC-005 TPC-006；CP-004；CP-008；CP-003 |
| 来源 | MS-171；MS-173；MS-225；[官方项目](https://modrinth.com/mod/l_enders-cataclysm)；[官方文件证据](https://api.modrinth.com/v2/project/46KJle7n/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D)；[源码](https://github.com/lender544/new1.20.1/tree/master) |
| 当前状态 | Conditional；未批准、未安装、未执行运行验证 |

## MOD-054 暮色森林（The Twilight Forest）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | CurseForge:227639 / Benimatic / TeamTwilight |
| 原名/ModID | The Twilight Forest / twilightforest；官方1.21.1分支声明，仍需目标发行包内部复核 |
| 名称依据 | Community；MC百科社区名称；https://www.mcmod.cn/class/61.html |
| 目标发行 | MR-050 / 4.8.3345 / 7797302 / twilightforest-1.21.1-4.8.3345-universal.jar；2026-03-22（官方仅核日期）；release |
| 目标环境/端 | 1.21.1 / NeoForge；官方项目Client & Server；所选文件独立服未验证；目标Java21/Windows11/NeoForge21.1.x；组件最低版本待发行内部复核 |
| 能力 | 独立探索维度、地下城与Boss；官方1.21.1源码注册Naga、Lich、Minoshroom、Hydra、KnightPhantom等，源码分支非选定发行字节；维度不等原创十阶。 |
| 配置 | 目标4.8.3345文件已核；1.21.1当前源码最低NeoForge21.1.209，仍须选定发行内部清单复核。 |
| 数据驱动 | 独立维度、进度限制、结构和掉落需逐项确认；官网Wiki本轮访问失败，不据社区写死目标版召唤/复战规则。 |
| 公开接口及缺口 | 源码能确认twilightforest标识；Boss多实体/多阶段终态及个人进度到资格适配未核。 |
| 依赖 | 目标发行required清单未取得；不以空网页关系表判定无依赖；可选：具体可选依赖/内嵌库待核 |
| 规则冲突 | 强制整条维度进度将膨胀Alpha；代码/图像/声音/结构许可不相同，不能笼统认作同一可再分发许可。 |
| Alpha/阶段候选 | 不列I/II默认必需；II可选探索/III后内容候选，保留40/60原版候选。 |
| 最小条件 | 先补目标Boss机制与复战证据，再确定是否值得当期引入整维度成本。 |
| 许可/分发 | CF Custom License；源码LGPL-2.1/资产分开，详见README；分发前核代码/资产及平台清单引用条件；公开可下载不等允许任意重打包、移植或修改 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | BOSS-001；BOSS-002；BOSS-003；BOSS-004；BOSS-005；BOSS-006；BOSS-007；BOSS-008；BOSS-009；BOSS-010；MULTI-005；MULTI-006；MULTI-007；MULTI-010；RESEARCH-002；RESEARCH-003；WORLD-004；WORLD-008；WORLD-016；TPC-007 TPC-008；CP-004；CP-008；CP-006 |
| 来源 | MS-217；MS-213；MS-223；MS-201；MS-208；MS-226；[官方项目](https://www.curseforge.com/minecraft/mc-mods/the-twilight-forest)；[官方文件证据](https://www.curseforge.com/minecraft/mc-mods/the-twilight-forest/files/7797302)；[源码](https://github.com/TeamTwilight/twilightforest) |
| 当前状态 | Conditional；未批准、未安装、未执行运行验证 |

## P08第三批跨领域关联

P08调查资料V0.3｜2026-12-17 09:31:16 +08:00｜仅P08-07～09｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

MOD-033/035/049补TPC-008，MOD-054保留TPC-008并补TPC-010；Category/选定发行/候选状态不变，不重复编号。具体维度/结构/进度与个人挑战资格边界见Exploration/Dimensions及DimensionCandidateComparison。暮色自身进度可有持物等条件，不能当原创个人资格。
