# MagicAdventure 功能需求概览

版本：V1.0｜建立日期：2026-12-15｜阶段：P05-01～P05-03｜设计来源：V1.0（2026-12-11）

## 本轮进度与边界

P05-01功能分类、P05-02功能拆解、P05-03唯一编号已形成文档初稿。未执行技术选型、Mod筛选、Java开发、数值定案或运行测试。18领域仅用于需求管理，不能推导为代码模块或独立Mod数量。P01–P04完成状态由用户提供，本轮重读设计资料；本地没有单独保存的P04报告。

文件名按Windows有效路径采用 RequirementsOverview.md；用户写法 RequirementsOverview\.md 解释为该Markdown文件名，不创建名为RequirementsOverview的额外目录。

## 领域分类、职责与数量

| 领域 | 中文名称 | 数量 | 职责边界 |
| --- | --- | --- | --- |
| [CORE](Domains/CORE.md) | 核心基础 | 7 | 范围、单人可达性、推荐节奏及目标环境；不承载具体系统算法。 |
| [PLAYER](Domains/PLAYER.md) | 玩家管理 | 5 | 创建、个人记录及死亡保留；多人隔离策略由MULTI定义。 |
| [ATTR](Domains/ATTR.md) | 属性系统 | 8 | 六属性、生命及共享承载力；MP归MAGIC，技能预算归SKILL。 |
| [LEVEL](Domains/LEVEL.md) | 等级系统 | 7 | RPG经验、等级、十阶上限与终局成长；转化归RITUAL，突破归BOSS。 |
| [RITUAL](Domains/RITUAL.md) | 仪式系统 | 12 | 经验转化、预览、操作模式、仪式执行与实体符文。 |
| [ELEMENT](Domains/ELEMENT.md) | 元素系统 | 12 | 十二元素、亲和、附着、反应及复合。 |
| [CLASS](Domains/CLASS.md) | 职业系统 | 8 | 学派、隐藏职业及职业成长；技能学习激活归SKILL。 |
| [SKILL](Domains/SKILL.md) | 技能系统 | 6 | 永久技能、激活预算及重配。 |
| [MAGIC](Domains/MAGIC.md) | 魔力系统 | 7 | MP、法术消耗、世界魔力背景与专用资源；不新增独立体力。 |
| [SPELL](Domains/SPELL.md) | 法术系统 | 18 | 法术使用、改造、创造、结构、连招及表现。 |
| [RESEARCH](Domains/RESEARCH.md) | 研究系统 | 15 | 证据、流程、永久知识、验证、设施和研究分支。 |
| [CURSE](Domains/CURSE.md) | 诅咒系统 | 13 | 获得、持续、叠加及既有演化方向；不加入赎罪需求。 |
| [CONTRACT](Domains/CONTRACT.md) | 契约与禁忌魔法 | 15 | 契约条款、债务、演化与禁忌魔法。 |
| [COMBAT](Domains/COMBAT.md) | 战斗系统 | 10 | 攻击、防御、闪避、伤害及控制；Boss资格归BOSS。 |
| [EQUIP](Domains/EQUIP.md) | 装备系统 | 9 | 装备使用、固定词条、进阶、套装与横向特化。 |
| [WORLD](Domains/WORLD.md) | 世界与探索 | 20 | 环境、探索、叙事、公理、有限重构和延期世界扩展。 |
| [BOSS](Domains/BOSS.md) | Boss与阶段突破 | 10 | 挑战资格、突破、保底及阶段衔接；多人缩放归MULTI。 |
| [MULTI](Domains/MULTI.md) | 多人系统 | 11 | 个人隔离、合作共享、人数缩放、领奖、重连和权限。 |

## 设计状态统计

| 状态 | 含义 | 数量 |
| --- | --- | --- |
| Confirmed | 已确定方向 | 157 |
| Proposed | 候选方案 | 17 |
| Pending | 等待确认 | 13 |
| Deferred | 延期 | 6 |
| Rejected | 已否决 | 0 |

总数：193。未为旧误列元素、旧经验倍率、旧强制节点等历史否定口径重复创建需求；它们列于OpenIssues历史冲突表，因此Rejected为0。赎罪整体排除，只在边界说明中保留，不建玩法需求。

## 读取的设计依据及快照

完整读取22份原有Markdown。以下SHA-256用于核查本轮未改动原设计文件；不代表文件内容已技术验证。功能原文定位以相对项目根目录的路径、行号、章节和定位摘录组成；行号对应此快照。

| 文件 | SHA-256 |
| --- | --- |
| [00_ProjectManagement/DevelopmentRoadmap.md](../00_ProjectManagement/DevelopmentRoadmap.md) | df664e683df40a1470a8ef962343662ddb007cfa3c84de0754ba9160c7ed8b41 |
| [00_ProjectManagement/FutureExpansion.md](../00_ProjectManagement/FutureExpansion.md) | a49fd6b20d74aa523a3d94494b622456ab2c6088f7c793b2275812caaebd13a6 |
| [00_ProjectManagement/OpenQuestions.md](../00_ProjectManagement/OpenQuestions.md) | c5607a52a8dee7be85b242fa815cfd69b4213d0d40db2e952fd8c3c098d2549d |
| [00_ProjectManagement/ProjectOverview.md](../00_ProjectManagement/ProjectOverview.md) | 3946b6dac0976e3bb2d344be41933c129c39e0c9a27ee74daf1214de8c897422 |
| [00_ProjectManagement/SystemDependencies.md](../00_ProjectManagement/SystemDependencies.md) | a5d46592da6c9990baa1aaa815f4dbca2cbd8f56579bde5c8342b1256881d2d3 |
| [00_ProjectManagement/VersionHistory.md](../00_ProjectManagement/VersionHistory.md) | ac606833b23b3d64538121844b4d2891cb352518685e0e3208d39ee55fc7f84a |
| [01_GameDesign/01_Worldview/Worldview.md](../01_GameDesign/01_Worldview/Worldview.md) | dcd5a2868f37c649cd637f6369f0abaf48aa795c3540a0b5a8e22de14b26dbc8 |
| [01_GameDesign/02_ElementSystem/ElementSystem.md](../01_GameDesign/02_ElementSystem/ElementSystem.md) | ac6cef675db8cae7650418f849900e1ec021d17fc76a94c10e45a3ff6a936a96 |
| [01_GameDesign/03_ClassSystem/ClassSystem.md](../01_GameDesign/03_ClassSystem/ClassSystem.md) | c47e58cca79b891e3b5fc72412b06dc8f47953462c6295aa44df4241205fe8bc |
| [01_GameDesign/04_CurseSystem/CurseSystem.md](../01_GameDesign/04_CurseSystem/CurseSystem.md) | adae0911d6fdaecc24be181473c5c75620c9254b57d8cb1e141845544a47b5e6 |
| [01_GameDesign/05_ContractSystem/ContractSystem.md](../01_GameDesign/05_ContractSystem/ContractSystem.md) | 7ce21f99d0fb6ca35814671e7f622886ce4dcc41f457851739e12aa0a89fee28 |
| [01_GameDesign/06_MagicResearch/MagicResearch.md](../01_GameDesign/06_MagicResearch/MagicResearch.md) | 6b7b3bd671ea2b747a11c89f91edd8bbad29bb1569b53987163579416f91502c |
| [01_GameDesign/07_SpellSystem/SpellSystem.md](../01_GameDesign/07_SpellSystem/SpellSystem.md) | d4acd06e2204ba1f487c0a12461b35e096524dcb10ca0db35a479f48f19098e1 |
| [01_GameDesign/08_PlayerGrowth/PlayerGrowth.md](../01_GameDesign/08_PlayerGrowth/PlayerGrowth.md) | 524e977b4c8d8a1361bdbc2854e06bad8a162b1302f81cccb26a0adfd2d1534f |
| [01_GameDesign/09_CombatEquipment/CombatEquipment.md](../01_GameDesign/09_CombatEquipment/CombatEquipment.md) | 4880635c790ddbfe2269608d0098317f08f5db63330da8da8f517322167f1081 |
| [01_GameDesign/10_WorldExploration/WorldExploration.md](../01_GameDesign/10_WorldExploration/WorldExploration.md) | 48e13aac844d5336786b1afbde07574b6d717d9f1c1fd5cd2c2c01896700ceab |
| [02_ProgressionDesign/Multiplayer.md](../02_ProgressionDesign/Multiplayer.md) | cb7388ab1751cd01dc506f6a0e43f1f6b76cdb8960622b745e435b8d3f0e2d50 |
| [02_ProgressionDesign/ProgressionDesign.md](../02_ProgressionDesign/ProgressionDesign.md) | ed620160c215b567488aa38ded7650b70a0c5853557ae5890f4649f765b6f17e |
| [AGENTS.md](../AGENTS.md) | 131447e20b4be93f246797d4fdc4d8ab58bb12ea53e01bf8d7e81c37fc4984b6 |
| [MagicAdventure_GDD_V1.0.md](../MagicAdventure_GDD_V1.0.md) | 2b64c1f3b799e9bf07fbf026980ed63f306072c3eafb01e4c1f81f3d993a8fdf |
| [README.md](../README.md) | 0bd9f0d0529791dccccbb492f7d2c5efeabb290e86e8276b420471c667a551ad |
| [WorkHandoff.md](../WorkHandoff.md) | ec3507eddd54e5cb8fc800fbbbded2ebf89599b7fd061cf9b045bd1b86ef7649 |

## 来源覆盖检查

| 来源 | 覆盖说明 |
| --- | --- |
| ProjectOverview.md | CORE、PLAYER；运行环境与300+目标属于约束，未开展环境验证。 |
| Worldview.md | WORLD、MAGIC、RESEARCH；历史时代和未知真相作为内容背景，不虚构新功能。 |
| ElementSystem.md | ELEMENT；24项复合候选保留原文整体引用，不分裂为24个已定配方。 |
| ClassSystem.md | CLASS、SKILL；方向示例及12个案例非正式职业全集，不新增职业。 |
| CurseSystem.md | CURSE；七个既有案例待确认，不加入赎罪体系。 |
| ContractSystem.md | CONTRACT；预设、自定义、代偿及结局均保留待定细节。 |
| MagicResearch.md | RESEARCH；共享知识引用MULTI，基地研究引用WORLD。 |
| SpellSystem.md | SPELL、RITUAL、MAGIC；缺失八类枚举保留Pending。 |
| PlayerGrowth.md | PLAYER、ATTR、LEVEL、RITUAL、MAGIC、SKILL、BOSS；公式均为Proposed。 |
| CombatEquipment.md | COMBAT、EQUIP、BOSS、MULTI；七品质与辅助贡献细化保留候选。 |
| WorldExploration.md | WORLD、MAGIC；区域0–4与地脉分类候选，深度开发延期。 |
| Multiplayer.md | MULTI；不擅自决定普通战利品分配。 |
| ProgressionDesign.md | 各需求推荐阶段及BOSS衔接、WORLD预算；保持十阶职责，不重设计成长表。 |
| FutureExpansion.md | WORLD、MAGIC、RESEARCH延期条目；赎罪仅排除说明。 |
| SystemDependencies.md | 已知前置依赖引用；仅记录功能关系，未验证技术模块。 |
| DevelopmentRoadmap.md | CORE的Alpha候选范围及后续工作顺序。 |
| OpenQuestions.md、VersionHistory.md | 问题追溯、历史冲突和来源限制。 |
| AGENTS.md、README.md、WorkHandoff.md、GDD | 协作边界、入口、阶段状态与总设计对照。 |

## 重复来源归并与跨领域关系

总设计是专题合订版，同一段设计只拆一次；专题作为主定位，GDD为复核依据。相似职责按下表区分主定义和引用，没有为同一功能分配两个编号。

| 交叉主题 | 主编号 | 相关编号 | 处理方式 |
| --- | --- | --- | --- |
| RPG经验转化 | RITUAL-001 | LEVEL-001；MAGIC-002 | LEVEL记录等级经验；RITUAL定义转换；MAGIC不增加转换成本。 |
| 阶段突破 | BOSS-001 | LEVEL-002；RITUAL-010 | LEVEL定义上限；BOSS汇总资格；RITUAL执行仪式。 |
| 共享法则承载力 | ATTR-005 | CURSE-003；CONTRACT-004；RESEARCH-013 | MP、结构复杂度与承载预算分别定义。 |
| 符文知识与实体 | RESEARCH-012 | RITUAL-012 | 永久知识只在RESEARCH定义，实体符文在RITUAL引用。 |
| 元素附着与法术状态联动 | ELEMENT-006 | SPELL-015；COMBAT-006 | 附着和反应归ELEMENT；SPELL不另建一套反应。 |
| 核心与隐藏职业及通用技能 | CLASS-002 | CLASS-005；SKILL-004 | 保留激活关系歧义，不自行合并两个激活预算。 |
| 禁忌失控 | CONTRACT-015 | SPELL-005；CURSE-001 | 普通法术不随机失败；禁忌失控不授永久诅咒。 |
| 共享知识与个人验证 | MULTI-003 | MULTI-004；RESEARCH-007 | 共享记录与个人能力验证分别定义。 |
| Boss人数缩放 | MULTI-005 | BOSS-002；WORLD-007 | 仅MULTI定义人数缩放，普通区域保留固定难度。 |
| 关键奖励与重复领取 | BOSS-005 | MULTI-006；MULTI-010 | BOSS定义保底方向，MULTI定义个人领取隔离。 |
| 规则重构边界与权限 | WORLD-011 | SPELL-018；MULTI-011 | WORLD定义作用域边界，MULTI定义权限和恢复约束。 |
| 普通MP与经验仪式成本 | MAGIC-001 | MAGIC-002；RITUAL-007 | MP仅定义常规施法资源；普通经验转换不追加MP或世界魔力成本。 |
| 装备与职业收益 | EQUIP-001 | CLASS-002；SKILL-004 | 自由装备在EQUIP定义，职业和技能只引用收益条件。 |
| 死亡永久记录与诅咒持续 | PLAYER-003 | CURSE-002 | 永久成长保留与诅咒死亡不清除为不同规则，不合并丢失含义。 |

已知前置依赖关系共246条，其中跨领域86条；以下逐条列出跨领域关系。这里不是完整依赖设计，双向业务交互未强行转为解锁前置。

| 需求 | 引用的其他领域编号 |
| --- | --- |
| CORE-002 | LEVEL-002 |
| CORE-002 | BOSS-003 |
| CORE-003 | BOSS-003 |
| CORE-005 | SPELL-001 |
| CORE-005 | COMBAT-001 |
| CORE-005 | RITUAL-001 |
| CORE-005 | BOSS-001 |
| CORE-006 | PLAYER-001 |
| CORE-006 | RESEARCH-004 |
| CORE-006 | SPELL-002 |
| CORE-006 | SPELL-003 |
| CORE-006 | BOSS-001 |
| ATTR-001 | PLAYER-002 |
| ATTR-002 | LEVEL-001 |
| LEVEL-001 | PLAYER-002 |
| LEVEL-005 | RITUAL-009 |
| LEVEL-007 | BOSS-006 |
| RITUAL-001 | LEVEL-001 |
| RITUAL-005 | LEVEL-002 |
| RITUAL-006 | LEVEL-001 |
| RITUAL-009 | LEVEL-002 |
| RITUAL-010 | BOSS-001 |
| RITUAL-011 | RESEARCH-008 |
| RITUAL-011 | SPELL-004 |
| RITUAL-012 | RESEARCH-012 |
| ELEMENT-002 | PLAYER-001 |
| ELEMENT-009 | RESEARCH-007 |
| CLASS-001 | PLAYER-002 |
| CLASS-002 | SKILL-001 |
| CLASS-006 | CURSE-003 |
| SKILL-001 | PLAYER-002 |
| SKILL-004 | CLASS-002 |
| MAGIC-001 | PLAYER-002 |
| MAGIC-002 | SPELL-004 |
| MAGIC-004 | ELEMENT-001 |
| SPELL-001 | MAGIC-001 |
| SPELL-003 | RESEARCH-008 |
| SPELL-004 | RESEARCH-008 |
| SPELL-006 | MAGIC-002 |
| SPELL-009 | RESEARCH-008 |
| SPELL-015 | ELEMENT-006 |
| SPELL-018 | RESEARCH-013 |
| SPELL-018 | ATTR-005 |
| RESEARCH-001 | PLAYER-002 |
| RESEARCH-013 | ATTR-005 |
| CURSE-001 | PLAYER-001 |
| CURSE-002 | PLAYER-002 |
| CURSE-003 | ATTR-005 |
| CURSE-007 | RESEARCH-011 |
| CONTRACT-001 | PLAYER-002 |
| CONTRACT-003 | RESEARCH-008 |
| CONTRACT-004 | ATTR-005 |
| CONTRACT-005 | MAGIC-003 |
| CONTRACT-011 | CURSE-001 |
| CONTRACT-013 | RESEARCH-008 |
| CONTRACT-014 | MAGIC-003 |
| COMBAT-001 | ATTR-004 |
| COMBAT-006 | ATTR-004 |
| COMBAT-006 | ELEMENT-001 |
| COMBAT-010 | CLASS-002 |
| COMBAT-010 | SKILL-006 |
| EQUIP-001 | PLAYER-002 |
| EQUIP-001 | CLASS-002 |
| EQUIP-007 | RESEARCH-013 |
| WORLD-001 | MAGIC-004 |
| WORLD-002 | ELEMENT-001 |
| WORLD-002 | MAGIC-004 |
| WORLD-004 | RESEARCH-002 |
| WORLD-009 | CORE-001 |
| WORLD-011 | RESEARCH-013 |
| WORLD-016 | CORE-004 |
| WORLD-020 | LEVEL-007 |
| BOSS-001 | LEVEL-002 |
| BOSS-002 | PLAYER-002 |
| BOSS-006 | LEVEL-002 |
| BOSS-007 | COMBAT-005 |
| BOSS-010 | CORE-004 |
| MULTI-002 | PLAYER-002 |
| MULTI-002 | LEVEL-001 |
| MULTI-003 | RESEARCH-008 |
| MULTI-004 | RESEARCH-007 |
| MULTI-005 | BOSS-002 |
| MULTI-005 | WORLD-007 |
| MULTI-006 | BOSS-005 |
| MULTI-009 | BOSS-004 |
| MULTI-011 | WORLD-011 |

## 一致性检查记录

| 检查 | 结果 |
| --- | --- |
| 18领域覆盖 | 全部存在，领域数量汇总等于需求总数。 |
| 唯一编号 | 领域前缀及三位序号合法；主记录无重复；不因状态不同重复编号。 |
| 字段完整 | 每项13个必需字段均非空，另附原文定位摘录。 |
| 主记录、CSV、领域视图 | 逐条逐字段比较一致；每项仅出现在所属领域的记录块中。 |
| 功能引用 | 所有依赖目标存在，无自引用；已列前置关系无循环。 |
| 原文定位 | 每项定位摘录在对应源文件行中真实存在。 |
| CSV编码 | UTF-8 BOM，CRLF行结束，标准CSV引号；未添加sep=额外记录。 |
| 原设计保护 | 22份原文件内容SHA-256不变。 |
| 运行验证 | 未执行；本轮检查仅针对需求资料。 |

## 版本与修改记录

| 版本 | 日期 | 工作 | 状态 |
| --- | --- | --- | --- |
| V1.0 | 2026-12-15 | 首次建立P05-01分类、P05-02拆解、P05-03编号及同步视图 | 本轮完成；设计疑点等待用户决策，开发未开始 |

## 后续P05建议

先逐条评审范围和状态，补齐历史职业、技能与施法资料；再核验核心闭环和前置关系，细化验收场景与数值待平衡清单。P05后续子任务编号由用户确认，不把本轮功能ID与旧OpenQuestions的P05混淆。技术映射需后续授权，本轮不进入。
