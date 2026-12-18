# 任务框架及内容集成候选

P08调查资料V0.2｜2026-12-16 17:52:58 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜P08-04～06

用户本轮已授权P08-04～06与Git管理，P08-01～03通过资料及静态结构审核；不是运行通过。本批未批准任何最终候选、组合、Boss名单或装备数值。193功能/88正式Alpha及设计、技术、归属基线不改；31TR未关闭，31PV/270TC/48NFR与全部MV均未执行。

普通单人成长不依赖诅咒、契约、禁忌、隐藏职业、势力/NPC、远距节点、强制主线或多人。第一阶快速过渡，2～4小时仍为候选预算；第二阶展开基础研究与法术改造。第三方提供内容/界面，原创六大属性、职业收益、元素法术、研究成果、经验封顶/待领取、个人资格/保底/突破仪式保持原创权威。通用动作优先复用，不恢复通用动作自研，无独立体力规则不改。

本页为候选视图，项目/发行/依赖/兼容主源为四个CSV；阶段建议不变成等级硬锁或正式Boss名单。

| 候选 | 名称 | 状态 | 目标发行 |
| --- | --- | --- | --- |
| MOD-036 | 合成修改器（CraftTweaker） | Candidate | MR-032 21.0.38 |
| MOD-037 | 战利品脚本扩展（LootJS: KubeJS Addon） | Candidate | MR-033 1.21.1-3.7.0+neoforge |
| MOD-055 | FTB任务（FTB Quests (NeoForge)） | Conditional | MR-051 2101.1.41 |
| MOD-056 | 奥德赛任务（Odyssey Quests） | Conditional | MR-052 2.0.3 |

## MOD-036 合成修改器（CraftTweaker）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | Modrinth:Xg35A4rS / 官方项目team=eVtU9S5P；具体作者署名见项目链接 |
| 原名/ModID | CraftTweaker / 待核验；平台项目ID/发行已核；本轮未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称依据 | Provisional；Codex依据功能暂译，非官方译名；https://modrinth.com/mod/crafttweaker |
| 目标发行 | MR-032 / 21.0.38 / BVOSHJwc / CraftTweaker-neoforge-1.21.1-21.0.38.jar；2026-03-17T18:29:57.242033Z；release |
| 目标环境/端 | 1.21.1 / neoforge；平台声明 client=required / server=required；未实际独立服验证；目标Java21/MC1.21.1/NeoForge21.1.x/Windows11；组件最低Java与精确NeoForge构建待核，未启动 |
| 能力 | 配方及内容集成脚本工具；ZenScript路线，与KubeJS为工具选型比较。 |
| 配置 | 官方1.21文档入口可读取；API必须按21.0.38所支持版本锁定。 |
| 数据驱动 | 配方/标签/战利品具体修改能力需所选API确认，不能推定所有第三方数据可修改。 |
| 公开接口及缺口 | 扩展与脚本桥接潜力，不迁移原创等级、知识网络、法术与突破事务到脚本权威。 |
| 依赖 | 平台未列required；不证明实际/描述/嵌入均无；可选：平台未列optional；不证明无兼容扩展 |
| 规则冲突 | 与KubeJS/LootJS同时改同一配方/战利品可能重复注入；脚本重载不是个人奖励原子提交。 |
| Alpha/阶段候选 | 仅基础配方/标签等工具候选；不要求Alpha同时引入所有脚本工具。 |
| 最小条件 | 明确一种集成方案的最小需要后再取舍，不本轮选最终脚本体系。 |
| 许可/分发 | MIT；平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | BOSS-002；BOSS-003；BOSS-004；BOSS-005；CLASS-004；CLASS-006；LEVEL-003；LEVEL-006；RESEARCH-001；RESEARCH-002；RESEARCH-004；RESEARCH-008；WORLD-009；ATTR-003；CLASS-002；ELEMENT-005；PLAYER-001；RITUAL-006；SKILL-003；SPELL-010；WORLD-006；TPC-011 TPC-012；CP-005；CP-008；CP-007 |
| 来源 | MS-129；MS-142；[官方项目](https://modrinth.com/mod/crafttweaker)；[官方文件证据](https://api.modrinth.com/v2/project/crafttweaker/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D)；[源码](https://github.com/CraftTweaker/CraftTweaker) |
| 当前状态 | Candidate；未批准、未安装、未执行运行验证 |

## MOD-037 战利品脚本扩展（LootJS: KubeJS Addon）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | Modrinth:fJFETWDN / 官方项目team=PMRuK7v3；具体作者署名见项目链接 |
| 原名/ModID | LootJS: KubeJS Addon / 待核验；平台项目ID/发行已核；本轮未取得目标文件内ModID；不以slug/文件名猜定 |
| 名称依据 | Provisional；Codex依据功能暂译，非官方译名；https://modrinth.com/mod/lootjs |
| 目标发行 | MR-033 / 1.21.1-3.7.0+neoforge / 5AZDyUSn / lootjs-neoforge-1.21.1-3.7.0.jar；2026-04-29T10:52:57.565816Z；release |
| 目标环境/端 | 1.21.1 / neoforge；平台声明 client=unsupported / server=required；未实际独立服验证；目标Java21/MC1.21.1/NeoForge21.1.x/Windows11；组件最低Java与精确NeoForge构建待核，未启动 |
| 能力 | KubeJS战利品处理扩展，围绕掉落/战利品进行内容集成。 |
| 配置 | 所选3.7.0+neoforge由平台声明required KubeJS；既有MOD-018沿用，不重复登记。 |
| 数据驱动 | 官方文档提供战利品修改方向，目标版语法/运行时机待锁定，不本轮写脚本。 |
| 公开接口及缺口 | 不能把战利品修改当作个人保底、不可伪造资格或RPG直奖结算API。 |
| 依赖 | Modrinth:umyGl7zF；可选：平台未列optional；不证明无兼容扩展 |
| 规则冲突 | 多来源修改重复掉落、重载重复注册及任务奖励重复结算需联测；LootJS不是通用任务框架。 |
| Alpha/阶段候选 | 可选内容工具，不是普通成长闭环独立必装条件。 |
| 最小条件 | 仅采用KubeJS且确需战利品集成时加入；最低KubeJS范围待实际包核。 |
| 许可/分发 | LGPL-3.0-only；平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | BOSS-002；BOSS-003；BOSS-004；BOSS-005；CLASS-004；CLASS-006；LEVEL-003；LEVEL-006；RESEARCH-001；RESEARCH-002；RESEARCH-004；RESEARCH-008；WORLD-009；ATTR-003；CLASS-002；ELEMENT-005；PLAYER-001；RITUAL-006；SKILL-003；SPELL-010；WORLD-006；TPC-011 TPC-012；CP-005；CP-008；CP-007 |
| 来源 | MS-130；MS-143；[官方项目](https://modrinth.com/mod/lootjs)；[官方文件证据](https://api.modrinth.com/v2/project/lootjs/version?game_versions=%5B%221.21.1%22%5D&loaders=%5B%22neoforge%22%5D)；[源码](https://github.com/AlmostReliable/lootjs) |
| 当前状态 | Candidate；未批准、未安装、未执行运行验证 |

## MOD-055 FTB任务（FTB Quests (NeoForge)）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | CurseForge:289412 / FTB Team |
| 原名/ModID | FTB Quests (NeoForge) / 待核验；目标发行已核；ModID待目标包元数据，FTB main非目标版不套用 |
| 名称依据 | Provisional；Codex依据功能暂译，非官方译名；https://www.curseforge.com/minecraft/mc-mods/ftb-quests-forge |
| 目标发行 | MR-051 / 2101.1.41 / 10134835 / ftb-quests-neoforge-2101.1.41.jar；2026-12-08（官方仅核日期）；release |
| 目标环境/端 | 1.21.1 / NeoForge；官方项目Client & Server；所选文件独立服未验证；目标Java21/Windows11/NeoForge21.1.x；组件最低版本待发行内部复核 |
| 能力 | 章节/任务编辑与奖励的通用框架；官方明确team-based，可组织开放式引导。 |
| 配置 | 官方说明KubeJS/JEI等集成需独立FTB XMod Compat；Item Filters新版本不再必需，不列默认前置。 |
| 数据驱动 | 可配置任务组织；不能直接让命令奖励绕过个人经验封顶、待领取池或研究永久成果。 |
| 公开接口及缺口 | 当前main源码是26.1.2，不能用其具体方法/依赖版本替代2101.1.41；目标自定义任务/奖励API和文件依赖清单仍待补。 |
| 依赖 | 目标发行required清单未取得；不以空网页关系表判定无依赖；可选：FTB XMod Compat为官方描述的跨Mod集成前置；具体采用时再调查，不推定常规任务required |
| 规则冲突 | 共享任务完成≠个人有效贡献/永久资格；团队拆分、转队、重连和多次领奖可能重复发放。 |
| Alpha/阶段候选 | 前两阶可选引导和已批准等价挑战的界面承载候选，不强制主线。 |
| 最小条件 | 补目标标签源码、required库/范围及分发权限；设计个人验证桥接再评估。 |
| 许可/分发 | All Rights Reserved；分发前核代码/资产及平台清单引用条件；公开可下载不等允许任意重打包、移植或修改 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | BOSS-002；BOSS-003；BOSS-004；BOSS-005；CLASS-004；CLASS-006；LEVEL-003；LEVEL-006；RESEARCH-001；RESEARCH-002；RESEARCH-004；RESEARCH-008；WORLD-009；TPC-011；CP-005；CP-008 |
| 来源 | MS-218；MS-214；MS-198；MS-204；[官方项目](https://www.curseforge.com/minecraft/mc-mods/ftb-quests-forge)；[官方文件证据](https://www.curseforge.com/minecraft/mc-mods/ftb-quests-forge/files/10134835)；[源码](https://github.com/FTBTeam/FTB-Quests) |
| 当前状态 | Conditional；未批准、未安装、未执行运行验证 |

## MOD-056 奥德赛任务（Odyssey Quests）

| 项目 | 本轮记录 |
| --- | --- |
| 身份 | CurseForge:845831 / terrariumearth / ThatGravyBoat |
| 原名/ModID | Odyssey Quests / heracles；官方1.21.1分支声明，仍需目标发行包内部复核 |
| 名称依据 | Provisional；Codex依据功能暂译，非官方译名；https://www.curseforge.com/minecraft/mc-mods/odyssey-quests |
| 目标发行 | MR-052 / 2.0.3 / 9250436 / heracles-neoforge-1.21.1-2.0.3.jar；2026-10-18（官方仅核日期）；beta |
| 目标环境/端 | 1.21.1 / NeoForge；官方项目Client & Server；所选文件独立服未验证；目标Java21/Windows11/NeoForge21.1.x；组件最低版本待发行内部复核 |
| 能力 | 树状任务配置与界面；同一CF845831项目从Heracles改名Odyssey Quests。 |
| 配置 | 2.0.3为Beta，文件仍heracles-neoforge-1.21.1-2.0.3.jar；源码ModID仍heracles，不改成odyssey。 |
| 数据驱动 | 任务通过config分发；个人状态、团队状态和断线保存的2.0.3具体语义待核。 |
| 公开接口及缺口 | 1.21.1源码TOML声明resourcefullib required [2.1.17,)，构建属性3.0.11；Hermes/Olympus由include嵌入，不擅自列外置必装。 |
| 依赖 | 1.21.1源码resourcefullib [2.1.17,)；构建3.0.11，发行包待复核；可选：Heracles源码include Hermes/Olympus不列外置必装；REI/EMI/JEI仅编译/开发声明，实际可选关系待核 |
| 规则冲突 | 树式界面不应迫使普通路线线性主线；Beta及任务API/自定义奖励持久化未验证。 |
| Alpha/阶段候选 | 与FTB任务作替代比较；保留Heracles别名，不重复计两个项目。 |
| 最小条件 | 目标发行内部清单和Resourceful Lib相容范围、Beta取舍与可靠个人完成桥接待核。 |
| 许可/分发 | MIT；分发前核代码/资产及平台清单引用条件；公开可下载不等允许任意重打包、移植或修改 |
| 战斗路线 | OPT-B调查优先；OPT-A条件保留；OPT-C基线。除MX所列有界说明外，目标版本组合未验证。 |
| 关联需求/能力 | BOSS-002；BOSS-003；BOSS-004；BOSS-005；CLASS-004；CLASS-006；LEVEL-003；LEVEL-006；RESEARCH-001；RESEARCH-002；RESEARCH-004；RESEARCH-008；WORLD-009；TPC-011；CP-005；CP-008 |
| 来源 | MS-219；MS-215；MS-182；MS-185；MS-210；MS-211；[官方项目](https://www.curseforge.com/minecraft/mc-mods/odyssey-quests)；[官方文件证据](https://www.curseforge.com/minecraft/mc-mods/odyssey-quests/files/9250436)；[源码](https://github.com/terrarium-earth/Heracles) |
| 当前状态 | Conditional；未批准、未安装、未执行运行验证 |
