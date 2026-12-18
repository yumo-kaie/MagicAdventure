# 装备、护甲与饰品候选

P08调查资料V0.2｜2026-12-16 17:52:58 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜P08-04～06

用户本轮已授权P08-04～06与Git管理，P08-01～03通过资料及静态结构审核；不是运行通过。本批未批准任何最终候选、组合、Boss名单或装备数值。193功能/88正式Alpha及设计、技术、归属基线不改；31TR未关闭，31PV/270TC/48NFR与全部MV均未执行。

普通单人成长不依赖诅咒、契约、禁忌、隐藏职业、势力/NPC、远距节点、强制主线或多人。第一阶快速过渡，2～4小时仍为候选预算；第二阶展开基础研究与法术改造。第三方提供内容/界面，原创六大属性、职业收益、元素法术、研究成果、经验封顶/待领取、个人资格/保底/突破仪式保持原创权威。通用动作优先复用，不恢复通用动作自研，无独立体力规则不改。

本页为候选视图，项目/发行/依赖/兼容主源为四个CSV；阶段建议不变成等级硬锁或正式Boss名单。

| 候选 | 名称 | 状态 | 目标发行 |
| --- | --- | --- | --- |
| MOD-028 | 简易刀剑（Simply Swords） | Conditional | MR-024 1.70.2-1.21.1 |
| MOD-029 | 史诗骑士（Epic Knights: Shields Armor and Weapons） | Conditional | MR-025 10.17 |
| MOD-030 | Curios API（饰品槽接口） | Shortlisted | MR-026 9.6.1+1.21.1 |
| MOD-031 | Accessories（饰品槽接口） | Conditional | MR-027 1.1.0-beta.54+1.21.1 |
| MOD-032 | 神化（Apotheosis） | Conditional | MR-028 1.21.1-8.9.0 |
| MOD-053 | 时装盔甲重制版（Cosmetic Armor Reworked） | Candidate | MR-049 1.21.1-v1-neoforge |

## MOD-028 简易刀剑（Simply Swords）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | Modrinth:bK3Ubu9p / 官方项目team=G0gE0pDJ；具体作者署名见项目链接 |
| 原名/ModID | Simply Swords / 待核验；平台项目ID/发行已核；本轮未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称依据 | Community；MC百科社区名称，仅作译名依据；https://www.mcmod.cn/class/7736.html |
| 目标发行 | MR-024 / 1.70.2-1.21.1 / nS0Yahr5 / simplyswords-neoforge-1.70.2-1.21.1.jar；2026-08-27T11:58:58.391405Z；release |
| 目标环境/端 | 1.21.1 / neoforge；平台声明 client=required / server=required；未实际独立服验证；目标Java21/MC1.21.1/NeoForge21.1.x/Windows11；组件最低Java与精确NeoForge构建待核，未启动 |
| 能力 | 多种近战武器及具有独特能力的稀有武器；基础材料装备与独特战利品分开评估。 |
| 配置 | 项目说明推荐Better Combat；目标1.70.2变更记录确有Epic Fight崩溃修复；两者均不是当前组合运行通过。 |
| 数据驱动 | 战利品注入、独特物品与配方需按所选版本逐项裁剪；不预设所有功能可完全配置关闭。 |
| 公开接口及缺口 | 未核到适合原创属性、法术媒介和装备进阶的稳定公开接口；需查目标版本实际物品/属性与使用行为。 |
| 依赖 | Modrinth:6avVoBVB；Modrinth:hYykXjDp；Modrinth:lhGA9TYQ；可选：Modrinth:5sy6g3kz |
| 规则冲突 | 独特武器主动能力、额外伤害、隐式效果及保底来源可能叠加原创职业/元素收益；其随机掉落不是AD-05成长保底。 |
| Alpha/阶段候选 | I/II仅基础替换装备候选；独特武器、觉醒等不自动成为第一阶教学或突破前提。 |
| 最小条件 | 确认仅基础武器子集、来源与额外效果取舍；核Better Combat预设及1.70.2×Epic Fight实际版本。 |
| 许可/分发 | LicenseRef-Custom；平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | COMBAT-006；EQUIP-001；EQUIP-002；EQUIP-003；EQUIP-004；EQUIP-005；EQUIP-006；EQUIP-007；TPC-005 TPC-006；CP-003 |
| 来源 | MS-119；MS-147；MS-221；[官方项目](https://modrinth.com/mod/simply-swords)；[官方文件证据](https://api.modrinth.com/v2/project/simply-swords/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D)；[源码](https://github.com/Sweenus/SimplySwords) |
| 当前状态 | Conditional；未批准、未安装、未执行运行验证 |

## MOD-029 史诗骑士（Epic Knights: Shields Armor and Weapons）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | Modrinth:L6jvzao4 / 官方项目team=itzuYALb；具体作者署名见项目链接 |
| 原名/ModID | Epic Knights: Shields Armor and Weapons / 待核验；平台项目ID/发行已核；本轮未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称依据 | Provisional；Codex依据功能暂译，非官方译名；https://modrinth.com/mod/epic-knights-shields-armor-and-weapons |
| 目标发行 | MR-025 / 10.17 / Pzhaw0LB / epic-knights-1.21.1-neoforge-10.17.jar；2026-10-18T10:18:46.229329Z；release |
| 目标环境/端 | 1.21；1.21.1 / neoforge；平台声明 client=required / server=required；未实际独立服验证；目标Java21/MC1.21.1/NeoForge21.1.x/Windows11；组件最低Java与精确NeoForge构建待核，未启动 |
| 能力 | 中世纪武器、护甲、盾牌及饰纹；含射程、穿甲、双手等自带战斗行为。 |
| 配置 | 官方说明列config/epicknights及Better Combat 1.18.2+预设；Epic Fight说明明确1.20.1，不外推到1.21.1。 |
| 数据驱动 | 存在配置与纹章内容；精确材料/属性/配方/盾牌关闭能力待核。 |
| 公开接口及缺口 | 目标版穿卸装与额外攻击效果对原创收益接口未核；不将长柄攻击距离与原创法术射程混同。 |
| 依赖 | Modrinth:lhGA9TYQ；Modrinth:9s6osm5g；可选：平台未列optional；不证明无兼容扩展 |
| 规则冲突 | 通用盾牌格挡、穿甲、双手惩罚可能与OPT-A/B防御重复；不能引入职业装备硬锁。 |
| Alpha/阶段候选 | I/II基础防具与武器的替代内容候选，不要求完整骑士武器体系。 |
| 最小条件 | 核当前10.17预设、盾牌行为及目标动作组合；确认主题与基础装备最小集合。 |
| 许可/分发 | LicenseRef-All-Rights-Reserved；平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | COMBAT-006；EQUIP-001；EQUIP-002；EQUIP-003；EQUIP-004；EQUIP-005；EQUIP-006；EQUIP-007；TPC-005；CP-003 |
| 来源 | MS-128；MS-139；[官方项目](https://modrinth.com/mod/epic-knights-shields-armor-and-weapons)；[官方文件证据](https://api.modrinth.com/v2/project/epic-knights-shields-armor-and-weapons/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D)；[源码](https://github.com/Magistu/Epic-Knights) |
| 当前状态 | Conditional；未批准、未安装、未执行运行验证 |

## MOD-030 Curios API（饰品槽接口）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | Modrinth:vvuO3ImH / 官方项目team=JCm9vxVF；具体作者署名见项目链接 |
| 原名/ModID | Curios API / 待核验；平台项目ID/发行已核；本轮未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称依据 | Untranslated；未核到可靠中文名称；保留原名和中文功能说明； |
| 目标发行 | MR-026 / 9.6.1+1.21.1 / 8lywiRts / curios-neoforge-9.6.1+1.21.1.jar；2026-11-25T07:28:01.061032Z；release |
| 目标环境/端 | 1.21.1；1.21 / neoforge；平台声明 client=required / server=required；未实际独立服验证；目标Java21/MC1.21.1/NeoForge21.1.x/Windows11；组件最低Java与精确NeoForge构建待核，未启动 |
| 能力 | 饰品及额外装备槽API；没有默认可游玩槽位集合，也不自带完整饰品内容。 |
| 配置 | 官方说明：按注册/数据需求添加槽位，标识合并，JSON标签定义可装备性；不是默认若干槽直接交付。 |
| 数据驱动 | 槽位/物品标签数据驱动；最终槽位数和种类待负责人确认。 |
| 公开接口及缺口 | 官方开放饰品API方向成立；本轮ICurio路径访问失败，穿卸装/属性事件名称和9.6.1签名未确认。 |
| 依赖 | 平台未列required；不证明实际/描述/嵌入均无；可选：平台未列optional；不证明无兼容扩展 |
| 规则冲突 | 额外槽位不授予原创收益；重复修饰器、卸装残留、死亡复制与跨维度恢复仍需PV-010/024。 |
| Alpha/阶段候选 | 基础槽位承载的优先比较对象；未批准必装或最终槽位布局。 |
| 最小条件 | 先确认槽位需求、收益来源和单一权威；不得因灾变required依赖自动启用全套饰品设计。 |
| 许可/分发 | LGPL-3.0-or-later；平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | EQUIP-001；EQUIP-005；EQUIP-006；EQUIP-007；TPC-006；CP-003 |
| 来源 | MS-127；MS-144；[官方项目](https://modrinth.com/mod/curios)；[官方文件证据](https://api.modrinth.com/v2/project/curios/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D)；[源码](https://github.com/TheIllusiveC4/Curios) |
| 当前状态 | Shortlisted；未批准、未安装、未执行运行验证 |

## MOD-031 Accessories（饰品槽接口）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | Modrinth:jtmvUHXj / 官方项目team=YUc8J3aY；具体作者署名见项目链接 |
| 原名/ModID | Accessories / 待核验；平台项目ID/发行已核；本轮未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称依据 | Untranslated；未核到可靠中文名称；保留原名和中文功能说明； |
| 目标发行 | MR-027 / 1.1.0-beta.54+1.21.1 / dy9BbDEy / accessories-neoforge-1.1.0-beta.54+1.21.1.jar；2026-10-16T22:31:01.782314Z；beta |
| 目标环境/端 | 1.21；1.21.1 / neoforge；平台声明 client=required / server=required；未实际独立服验证；目标Java21/MC1.21.1/NeoForge21.1.x/Windows11；组件最低Java与精确NeoForge构建待核，未启动 |
| 能力 | 数据驱动饰品槽与扩展装备API，可作为另一承载候选。 |
| 配置 | 官方说明含可关闭的鞘翅/图腾槽；默认附加功能并非项目规则。 |
| 数据驱动 | 槽类型/物品组件/渲染扩展有官方文档入口，版本签名仍需锁定。 |
| 公开接口及缺口 | 需oωo依赖；不能假设与Curios二进制互换或安装即互通，桥接项目不在本轮默认新增。 |
| 依赖 | Modrinth:ccKDOlHs；可选：平台未列optional；不证明无兼容扩展 |
| 规则冲突 | 所选文件为beta；灾变声明依赖Curios，若改用Accessories需单独证明依赖/桥接可满足。 |
| Alpha/阶段候选 | 与Curios比较，不要求Alpha同时安装两套饰品槽。 |
| 最小条件 | 槽位、原生支持项目、桥接必要性及beta可接受性需确认；与Curios先作替代比较。 |
| 许可/分发 | MIT；平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | EQUIP-001；EQUIP-005；EQUIP-006；EQUIP-007；TPC-006；CP-003 |
| 来源 | MS-132；MS-148；[官方项目](https://modrinth.com/mod/accessories)；[官方文件证据](https://api.modrinth.com/v2/project/accessories/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D)；[源码](https://github.com/wisp-forest/accessories/) |
| 当前状态 | Conditional；未批准、未安装、未执行运行验证 |

## MOD-032 神化（Apotheosis）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | Modrinth:rqFWfVlz / 官方项目team=T305UaUq；具体作者署名见项目链接 |
| 原名/ModID | Apotheosis / 待核验；平台项目ID/发行已核；本轮未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称依据 | Community；MC百科社区名称，仅作译名依据；https://www.mcmod.cn/class/1708.html |
| 目标发行 | MR-028 / 1.21.1-8.9.0 / veL1ccTb / Apotheosis-1.21.1-8.9.0.jar；2026-09-27T20:12:06.220130Z；release |
| 目标环境/端 | 1.21.1 / neoforge；平台声明 client=required / server=required；未实际独立服验证；目标Java21/MC1.21.1/NeoForge21.1.x/Windows11；组件最低Java与精确NeoForge构建待核，未启动 |
| 能力 | 随机词条、宝石插槽、重铸、世界阶级和强化敌人；已拆分属性、附魔、刷怪笼等独立模块。 |
| 配置 | 说明中有数据/禁用内容线索，但未证明8.9.0可单独关闭全部冲突成长机制且维持依赖。 |
| 数据驱动 | 战利品及内容定义有数据驱动潜力，具体可裁剪边界待查目标版源码/配置。 |
| 公开接口及缺口 | 不能凭通用属性库存在就认定六大原创属性、固定词条与原创成长已接入。 |
| 依赖 | Modrinth:tCkE8p2N；Modrinth:nU0bVIaL；Modrinth:DGaH8Rh0；Modrinth:DfxVkOAO；Modrinth:pL8MtgqY；可选：Modrinth:mH8wdmqr；Modrinth:UVtY3ZAC；Modrinth:u6dRKJwZ；Modrinth:nvQzSEkH |
| 规则冲突 | 随机词条和重铸对EQUIP-002/009、世界阶级对十阶规则有直接冲突；required三内容模块亦非无副作用库。 |
| Alpha/阶段候选 | 条件参考；无须为装备丰富度在Alpha引入第二套成长与世界阶级。 |
| 最小条件 | 先证明冲突能力可移除或隔离，并经负责人取舍；未获证明不放入普通Alpha默认组合。 |
| 许可/分发 | LicenseRef-All-Rights-Reserved；平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | COMBAT-006；EQUIP-001；EQUIP-002；EQUIP-003；EQUIP-004；EQUIP-005；EQUIP-006；EQUIP-007；BOSS-001；BOSS-002；BOSS-003；BOSS-004；BOSS-005；BOSS-006；BOSS-007；BOSS-008；BOSS-009；BOSS-010；MULTI-005；MULTI-006；MULTI-007；MULTI-010；TPC-005 TPC-006 TPC-007；CP-003；CP-004；CP-008 |
| 来源 | MS-124；MS-145；MS-222；[官方项目](https://modrinth.com/mod/apotheosis)；[官方文件证据](https://api.modrinth.com/v2/project/apotheosis/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D)；[源码](https://github.com/Shadows-of-Fire/Apotheosis) |
| 当前状态 | Conditional；未批准、未安装、未执行运行验证 |

## MOD-053 时装盔甲重制版（Cosmetic Armor Reworked）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | CurseForge:237307 / LainMI |
| 原名/ModID | Cosmetic Armor Reworked / 待核验；目标发行已核；ModID待目标包元数据，FTB main非目标版不套用 |
| 名称依据 | Provisional；Codex依据功能暂译，非官方译名；https://www.curseforge.com/minecraft/mc-mods/cosmetic-armor-reworked |
| 目标发行 | MR-049 / 1.21.1-v1-neoforge / 5610814 / cosmeticarmorreworked-1.21.1-v1-neoforge.jar；2024-08-09（官方仅核日期）；release |
| 目标环境/端 | 1.21.1 / NeoForge；官方项目Client & Server；所选文件独立服未验证；目标Java21/Windows11/NeoForge21.1.x；组件最低版本待发行内部复核 |
| 能力 | 功能护甲和外观护甲分开显示；外观槽不产生功能收益。 |
| 配置 | 官方描述含多人双端与死亡掉落选项；不能据此改原创永久成长保留规则。 |
| 数据驱动 | 无原创装备成长功能，目标版外观屏蔽及其他盔甲渲染兼容待核。 |
| 公开接口及缺口 | 额外显示槽不能当作原创功能装备槽；具体回调未核。 |
| 依赖 | 目标发行required清单未取得；不以空网页关系表判定无依赖；可选：具体可选依赖/内嵌库待核 |
| 规则冲突 | 动作骨骼/盔甲模型渲染冲突，误将时装计算为第二份属性；Custom License分发条件待核。 |
| Alpha/阶段候选 | I/II体验可选；不增加基础闭环或突破依赖。 |
| 最小条件 | 若选择纯外观辅助，再测Epic Fight/Better Combat模型与死亡显示恢复。 |
| 许可/分发 | Custom License；分发前核代码/资产及平台清单引用条件；公开可下载不等允许任意重打包、移植或修改 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | COMBAT-006；EQUIP-001；EQUIP-002；EQUIP-003；EQUIP-004；EQUIP-005；EQUIP-006；EQUIP-007；TPC-005；CP-003 |
| 来源 | MS-216；MS-212；[官方项目](https://www.curseforge.com/minecraft/mc-mods/cosmetic-armor-reworked)；[官方文件证据](https://www.curseforge.com/minecraft/mc-mods/cosmetic-armor-reworked/files/5610814)；[源码](https://github.com/zlainsama/CosmeticArmorReworked) |
| 当前状态 | Candidate；未批准、未安装、未执行运行验证 |
