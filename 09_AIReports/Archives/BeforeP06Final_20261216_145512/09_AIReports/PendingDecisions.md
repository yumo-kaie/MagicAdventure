# 待确认决策及技术研究交接

P06技术研究资料V0.1｜2026-12-16 11:18:45 +08:00｜设计GDD V1.1/需求V1.4保持｜仅P06-01～04，未原型/游戏验证

当前管理状态：用户本轮P06附件§2明确：ChatGPT已完成P05最终静态审核，正式批准P05功能需求分析阶段结束。该验收只限静态需求资料，不代表游戏运行测试；270 TC及48 NFR仍未执行。本轮P06没有新增玩法决策或关闭既有RQ/六项AD。以下TD仅工程候选问题，不是已批准架构，也不新增功能或RQ。

| 技术讨论ID | 主题 | 风险追溯 | 候选/缺口及确认时机 |
| --- | --- | --- | --- |
| TD-001 | 具体21.1.x研究/交付构建及API差集 | TR-001 | 附件sync最低引入版本尚未核验，先定研究构建再做PV-001；不擅自锁版本 |
| TD-002 | 权威存储/继承/版本迁移候选 | TR-002；TR-003；TR-004；TR-005；TR-012 | S1～S4尚未选择，字段/结构/身份范围/迁移及异常保护需后续技术设计与验证 |
| TD-003 | 经验数值精度/大数表示 | TR-007；TR-011 | AD-03/RQ-001/002先确认当期精度，技术选择不得设置人工池上限；原版曲线体还需核验 |
| TD-004 | 转换/突破提交与恢复语义 | TR-008；TR-009；TR-010 | 预览重确认、事件改量、跨保存防重及异常恢复候选未选，不能把主线程视作事务 |
| TD-005 | 属性与伤害来源/阶段责任 | TR-013；TR-014；TR-015；TR-017 | A1/A2/D1/D2未选，AD-03/07需先确认当期公式/脱战/当前资源边界 |
| TD-006 | 同步可见范围/规模观测/未来多人 | TR-006；TR-016 | 服务端权威和未来兼容方向保持；网络结构及性能阈值待研究，M7不作首个单人门槛 |

## 保留P05问题记录

下方为V1.4当时问题/候选追溯，旧“P05最终验收待审核”只作历史记录；当前审批状态以上述本轮明确批准为准。其余AD/RQ待定内容仍有效。

# 待确认决策及已批准原则

资料版本V1.4｜2026-12-16 10:31:16 +08:00｜当前设计：GDD V1.1（保留V1.0历史基线）｜P05-10静态审查，未运行游戏测试

AD-01/04/05/08/09已获负责人明确批准，但P05最终验收仍需ChatGPT审核；其余六项AD待定。原候选保留为历史追溯，不能覆盖本次正式决定。

| AD | 状态 | 当前决定或待定主题 |
| --- | --- | --- |
| AD-01 | 已确认 | 方案B：保留原81并纳入免费属性重配及全部/保留原版等级/目标RPG等级转换；保留主线非强制约束，不要求主线剧情实装。 |
| AD-02 | 待确认 | 职业及技能内容 |
| AD-03 | 待确认 | 经验曲线及基础属性数值 |
| AD-04 | 已确认 | 组合B/B/A：普通转换仅到当前阶段上限，超额原版经验不转不扣；任务RPG经验溢出进入无人工上限、死亡保留、持久化且不可重复领取的待领取池；突破后自动结算至新上限，余量保留，不跳突破。 |
| AD-05 | 已确认 | 组合B/B/A/A：封顶+个人有效资格+关键物品或等价凭证+主动突破仪式；挑战可提前且资格永久；Boss随机掉落概率递增最终保底，参数待定；仅成功突破耗物且保留资格/突破记录，条件不足不耗物，正常条件满足必成功。 |
| AD-06 | 待确认 | 研究、符文与法术模块 |
| AD-07 | 待确认 | 战斗及脱战配置 |
| AD-08 | 已确认 | 方案B：Alpha优先普通路线，特殊力量保留完整设计和未来扩展，不要求完整实装，不作普通成长或突破前置。 |
| AD-09 | 已确认 | 方案A：首个单人内部可玩版本不以M7为强制门槛；基础阶段考虑未来多人权威校验及同步，正式宣称支持多人前必须完成多人验证。 |
| AD-10 | 待确认 | 装备及死亡规则 |
| AD-11 | 待确认 | 性能及工程质量指标 |


## RQ-001 待确认/待平衡

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P01 |
| 相关设计依据 | 01_GameDesign/08_PlayerGrowth/PlayerGrowth.md；08_Requirements/OpenIssues.md（RQ-001） |
| 当前边界 | RPG经验曲线、十阶仪式倍率；总体高等级消耗提高，不自行选择具体曲线。 |
| 影响范围 | LEVEL-001；LEVEL-005；RITUAL-001；RITUAL-005；RITUAL-006；RITUAL-009 |
| 原文已有候选（历史保留） | 无完整候选曲线或倍率表；只保留高等级原版经验消耗总体提高的既有方向。 |
| 当前决策状态 | 待确认/待平衡 |
| 最小确认及时间 | 只确认1–20曲线、I/II仪式比例、点数换算及取整边界；不定100级全集 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-002 部分解决；参数/终局/技术待定

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P02 |
| 相关设计依据 | 01_GameDesign/08_PlayerGrowth/PlayerGrowth.md；08_Requirements/OpenIssues.md（RQ-002） |
| 当前边界 | AD-04阶段截断、超额不扣、待领取无人工上限/死亡保存/持久化/不重复、突破自动结算及余量保留已确认；剩余取整/精度/倍率、任务物品交付细节、100级最终池处理与数据类型/容量/异常保护待定。 |
| 影响范围 | LEVEL-003；LEVEL-006；RITUAL-003；RITUAL-005 |
| 原文已有候选（历史保留） | 原文已有“暂存”或“待领取”候选；转换边界仍待确认，未选定任何一项。 |
| 当前决策状态 | 部分解决；参数/终局/技术待定 |
| 最小确认及时间 | 开发前确认当前计算子集；技术数据类型/容量/异常保护后续研究，100级终局前确认池处理 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-003 待平衡

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P03 |
| 相关设计依据 | 01_GameDesign/08_PlayerGrowth/PlayerGrowth.md；01_GameDesign/09_CombatEquipment/CombatEquipment.md；08_Requirements/OpenIssues.md（RQ-003） |
| 当前边界 | 六属性效果、HP/MP、承载、技能预算、抗性与控制公式未确认；现有公式仅候选。 |
| 影响范围 | ATTR-001；ATTR-002；ATTR-004；ATTR-005；ATTR-006；ATTR-007；ATTR-008；COMBAT-002；COMBAT-003；COMBAT-004；COMBAT-005；COMBAT-006；COMBAT-007；COMBAT-008；COMBAT-009；MAGIC-001；MAGIC-006；RESEARCH-013；SKILL-002；SKILL-005；SPELL-018 |
| 原文已有候选（历史保留） | 仅有属性点139、技能预算36点及HP/MP/承载公式等原文草案；均未经平衡和确认。 |
| 当前决策状态 | 待平衡 |
| 最小确认及时间 | 当前六属性、HP/MP、基础伤害与技能预算子集；不采用139/36等满级草案 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-004 资料缺失/待确认

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P04 |
| 相关设计依据 | 01_GameDesign/03_ClassSystem/ClassSystem.md；08_Requirements/OpenIssues.md（RQ-004） |
| 当前边界 | 职业全集、技能节点及职业六阶条件缺历史完整表；不新增职业补齐。 |
| 影响范围 | CLASS-001；CLASS-003；CLASS-004；CLASS-006；CLASS-007；CLASS-008；COMBAT-010；EQUIP-001；PLAYER-001；SKILL-001；SKILL-002；SKILL-004；SKILL-006 |
| 原文已有候选（历史保留） | 已有职业方向/案例及学徒至至高的六阶候选；完整正式职业/技能表缺失，不补造。 |
| 当前决策状态 | 资料缺失/待确认 |
| 最小确认及时间 | 确认已有初始方向、II核心基础能力和技能子集；不要求全集或新增职业 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-005 待确认/待平衡

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P05 |
| 相关设计依据 | 01_GameDesign/02_ElementSystem/ElementSystem.md；08_Requirements/OpenIssues.md（RQ-005） |
| 当前边界 | 复合配方、顺序差异、倍率持续与亲和阈值未定；24项候选不能作为正式配方。 |
| 影响范围 | ELEMENT-001；ELEMENT-003；ELEMENT-004；ELEMENT-005；ELEMENT-006；ELEMENT-007；ELEMENT-008；ELEMENT-009；ELEMENT-010；ELEMENT-011 |
| 原文已有候选（历史保留） | 原文24项复合候选；示例火焰+冰霜→霜焰、火焰+大地→熔岩、雷霆+水流→雷潮。 |
| 当前决策状态 | 待确认/待平衡 |
| 最小确认及时间 | 只确认当期基础元素/附着/反应和亲和记录；不要求十二最高亲和、复杂复合 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-006 资料缺失/待确认

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P06 |
| 相关设计依据 | 01_GameDesign/07_SpellSystem/SpellSystem.md；08_Requirements/OpenIssues.md（RQ-006） |
| 当前边界 | 八类施法完整枚举缺失；法术结构语义、成本、复杂度、符文、媒介和表现边界未定。 |
| 影响范围 | MAGIC-002；RESEARCH-012；RITUAL-011；RITUAL-012；SPELL-001；SPELL-002；SPELL-003；SPELL-004；SPELL-006；SPELL-007；SPELL-008；SPELL-009；SPELL-012；SPELL-013；SPELL-014；SPELL-015；SPELL-017；SPELL-018 |
| 原文已有候选（历史保留） | 无完整八类施法枚举候选；仅保留已有媒介及结构概念，需补原资料。 |
| 当前决策状态 | 资料缺失/待确认 |
| 最小确认及时间 | 既有模板、媒介、符文、串联修饰、成本和上限子集；自由仪式不纳普通必需 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-007 待确认/待平衡

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P07 |
| 相关设计依据 | 01_GameDesign/04_CurseSystem/CurseSystem.md；01_GameDesign/05_ContractSystem/ContractSystem.md；08_Requirements/OpenIssues.md（RQ-007） |
| 当前边界 | 七诅咒案例效果、安全处理、多重稳定；契约语法、债务、违约及禁忌代偿未定。 |
| 影响范围 | ATTR-005；CLASS-006；CONTRACT-001；CONTRACT-002；CONTRACT-003；CONTRACT-004；CONTRACT-005；CONTRACT-006；CONTRACT-007；CONTRACT-008；CONTRACT-009；CONTRACT-010；CONTRACT-011；CONTRACT-012；CONTRACT-013；CONTRACT-014；CONTRACT-015；CURSE-001；CURSE-003；CURSE-004；CURSE-005；CURSE-006；CURSE-007；CURSE-008；CURSE-009；CURSE-010；CURSE-011；CURSE-012；CURSE-013；MAGIC-003；RESEARCH-011 |
| 原文已有候选（历史保留） | 已有六类诅咒、互动类型及七案例的细化候选；完整效果、债务及违约方案未给出。 |
| 当前决策状态 | 待确认/待平衡 |
| 最小确认及时间 | 特殊力量开发/启用前确认；不删开局自选完整设计 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-008 未决关系

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P08 |
| 相关设计依据 | 01_GameDesign/09_CombatEquipment/CombatEquipment.md；08_Requirements/OpenIssues.md（RQ-008） |
| 当前边界 | 固定词条与有限重构如何兼容未明确；品质七档为候选，不加入随机洗词条或传统强化。 |
| 影响范围 | EQUIP-002；EQUIP-004；EQUIP-005；EQUIP-006；EQUIP-007；EQUIP-008；EQUIP-009 |
| 原文已有候选（历史保留） | 已有“有限词条重构”提议和七品质候选；与固定词条的兼容方案未形成，不加入随机洗词条。 |
| 当前决策状态 | 未决关系 |
| 最小确认及时间 | 确认基础固定装备与收益；七品质和有限重构不一律前置 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-009 部分解决；内容及参数待定

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P09 |
| 相关设计依据 | 01_GameDesign/09_CombatEquipment/CombatEquipment.md；02_ProgressionDesign/ProgressionDesign.md；08_Requirements/OpenIssues.md（RQ-009） |
| 当前边界 | AD-05四条件、Boss/等价任务、提前及永久资格、随机递增最终保底、成功耗物/保留资格、主动且正常必成功已确认；剩余具体挑战/凭证/法阵内容、有效奖励条件、概率/次数/归属/重置待定。 |
| 影响范围 | BOSS-001；BOSS-002；BOSS-003；BOSS-004；BOSS-005；BOSS-006；BOSS-007；BOSS-008；BOSS-009；BOSS-010；CORE-002；CORE-003；RITUAL-010；WORLD-008 |
| 原文已有候选（历史保留） | 各阶Boss和地点为原文候选；指定Boss或同难度任务为已定方向，具体替代与保底方案未定。 |
| 当前决策状态 | 部分解决；内容及参数待定 |
| 最小确认及时间 | 在对应Boss奖励设计前定五类参数；物品/任务在本阶突破前可得，不能以持物替代个人资格 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-010 部分解决；内容/平衡待确认

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P10 |
| 相关设计依据 | 02_ProgressionDesign/ProgressionDesign.md；00_ProjectManagement/DevelopmentRoadmap.md；08_Requirements/OpenIssues.md（RQ-010） |
| 当前边界 | AD-01普通88项子范围及四模式/重配已批准，主线仅非强制约束；具体阶段内容数量、节奏与实际运行未验证，P05最终验收待ChatGPT。 |
| 影响范围 | BOSS-010；CORE-001；CORE-004；CORE-006；SPELL-001；WORLD-007；WORLD-008；WORLD-016 |
| 原文已有候选（历史保留） | 原文阶段数量/时长估计及Alpha 0.1范围为候选，不设为刷取指标或正式交付承诺。 |
| 当前决策状态 | 部分解决；内容/平衡待确认 |
| 最小确认及时间 | 只定当期已有内容；不重新批准已确定AD-01范围 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-011 部分解决；多人细则待确认

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P11 |
| 相关设计依据 | 02_ProgressionDesign/Multiplayer.md；01_GameDesign/09_CombatEquipment/CombatEquipment.md；08_Requirements/OpenIssues.md（RQ-011） |
| 当前边界 | AD-09已明确M7不作首个单人内部门槛，宣称多人前需验证；有效贡献、缩放、掉线恢复/重复领取/普通战利品及权限细则仍待定。 |
| 影响范围 | MULTI-005；MULTI-006；MULTI-007；MULTI-008；MULTI-009；MULTI-010；MULTI-011 |
| 原文已有候选（历史保留） | 治疗、防御、辅助纳入有效贡献的细化为候选；未形成人数、贡献、普通战利品或权限算法。 |
| 当前决策状态 | 部分解决；多人细则待确认 |
| 最小确认及时间 | 正式宣称多人前确认并验证隔离/贡献/奖励/重连，不前置单人 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-012 待确认/待平衡

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P12 |
| 相关设计依据 | 01_GameDesign/10_WorldExploration/WorldExploration.md；01_GameDesign/01_Worldview/Worldview.md；08_Requirements/OpenIssues.md（RQ-012） |
| 当前边界 | 区域数据模型、共鸣上限、位面映射、节点特殊用途、规则重构清单未定，不强制找节点。 |
| 影响范围 | MAGIC-004；MAGIC-005；WORLD-001；WORLD-002；WORLD-003；WORLD-004；WORLD-005；WORLD-006；WORLD-008；WORLD-011；WORLD-012；WORLD-013；WORLD-014；WORLD-015 |
| 原文已有候选（历史保留） | 区域十二元素0–4、典型环境、地脉I–V与七类位面均为原文候选；具体映射未定。 |
| 当前决策状态 | 待确认/待平衡 |
| 最小确认及时间 | 确认普通基地可用、基础区域信息与II取证；不要求完整位面、0–4模型或地脉拓扑 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-013 未验证/本轮范围外

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P13 |
| 相关设计依据 | 00_ProjectManagement/ProjectOverview.md；00_ProjectManagement/DevelopmentRoadmap.md；08_Requirements/OpenIssues.md（RQ-013） |
| 当前边界 | 具体版本兼容、架构、实现方式和性能尚未验证；本轮不选Mod、不定技术方案。 |
| 影响范围 | BOSS-008；CORE-007；SPELL-013 |
| 原文已有候选（历史保留） | 未形成具体技术候选；技术分析须后续授权，当前不筛选Mod或搭工程。 |
| 当前决策状态 | 未验证/本轮范围外 |
| 最小确认及时间 | 只列真实环境/适配/可观察性缺口；不选择Mod、架构或最低硬件 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-014 口径已澄清；保留追溯

| 字段 | 内容 |
| --- | --- |
| 原始来源 | P04会话检查；阶段表与历史冲突表 |
| 相关设计依据 | 02_ProgressionDesign/ProgressionDesign.md；00_ProjectManagement/OpenQuestions.md；08_Requirements/OpenIssues.md（RQ-014） |
| 当前边界 | 第一阶快速过渡已定，2～4小时仅候选体验预算，不作强制刷取或验收阈值。 |
| 影响范围 | CORE-005；WORLD-016 |
| 原文已有候选（历史保留） | 2–4小时为阶段表候选；“快速过渡”已确定，数值是否验收指标无明确结论。 |
| 当前决策状态 | 口径已澄清；保留追溯 |
| 最小确认及时间 | 快速过渡确定，2–4小时仅候选；无需新玩法决定 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-015 历史补录已保存；保留追溯

| 字段 | 内容 |
| --- | --- |
| 原始来源 | 本地目录扫描 |
| 相关设计依据 | 08_Requirements/OpenIssues.md；08_Requirements/OpenIssues.md（RQ-015） |
| 当前边界 | 现有P04补录报告已保存；原始精确日志未知，不伪造原执行时间或独立签核。 |
| 影响范围 | 报告来源及需求管理口径；无新增功能编号 |
| 原文已有候选（历史保留） | 本轮提供P04补录报告并保留来源说明；无法替代不存在的原始独立报告或恢复精确日志。 |
| 当前决策状态 | 历史补录已保存；保留追溯 |
| 最小确认及时间 | 保留补录来源，不伪造原始精确日志 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-016 历史资料缺失

| 字段 | 内容 |
| --- | --- |
| 原始来源 | VersionHistory及OpenQuestions来源限制 |
| 相关设计依据 | 00_ProjectManagement/VersionHistory.md；00_ProjectManagement/OpenQuestions.md；08_Requirements/OpenIssues.md（RQ-016） |
| 当前边界 | V0.1–V0.6完整逐版记录、早期逐字决策、职业全集及八类施法枚举不在当前22份资料中。 |
| 影响范围 | CLASS-007；SKILL-006；SPELL-008 |
| 原文已有候选（历史保留） | 未形成需选定的玩法候选；应补齐原始历史资料，不能由Codex新造缺失名单。 |
| 当前决策状态 | 历史资料缺失 |
| 最小确认及时间 | 补齐与RQ-004/006当期子集有关的历史依据，不发明名单 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-017 命名区分

| 字段 | 内容 |
| --- | --- |
| 原始来源 | 本轮用户指令与旧问题ID |
| 相关设计依据 | 08_Requirements/README.md；08_Requirements/OpenIssues.md（RQ-017） |
| 当前边界 | 本次P05表示功能需求分析阶段，旧OpenQuestions中的P05表示复合元素问题；本目录用RQ-005映射GDD-P05。 |
| 影响范围 | 报告来源及需求管理口径；无新增功能编号 |
| 原文已有候选（历史保留） | 沿用既有RQ-005↔GDD-P05映射；阶段P05与问题P05分属编号空间。 |
| 当前决策状态 | 命名区分 |
| 最小确认及时间 | 保持功能、AS、AV、TC、NFR、RQ编号空间独立 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-018 规则细节缺失

| 字段 | 内容 |
| --- | --- |
| 原始来源 | PlayerGrowth：RPG经验 |
| 相关设计依据 | 01_GameDesign/08_PlayerGrowth/PlayerGrowth.md；08_Requirements/OpenIssues.md（RQ-018） |
| 当前边界 | 原版死亡经验损失、遗留物内容及回收条件仅有方向描述，不擅自选择保留比例。 |
| 影响范围 | PLAYER-004 |
| 原文已有候选（历史保留） | 无完整损失/回收方案；不能默认零损失、全损失或固定回收比例。 |
| 当前决策状态 | 规则细节缺失 |
| 最小确认及时间 | 确认当期原版经验/遗留物行为；不影响已定RPG永久成长死亡保留 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-019 判定细节缺失

| 字段 | 内容 |
| --- | --- |
| 原始来源 | ClassSystem、PlayerGrowth、ElementSystem |
| 相关设计依据 | 01_GameDesign/08_PlayerGrowth/PlayerGrowth.md；01_GameDesign/03_ClassSystem/ClassSystem.md；01_GameDesign/02_ElementSystem/ElementSystem.md；08_Requirements/OpenIssues.md（RQ-019） |
| 当前边界 | 脱战允许属性/技能重配和主副元素切换，但进入脱离战斗条件、持续时间和多人边界未给出。 |
| 影响范围 | ATTR-003；ELEMENT-005；SKILL-003 |
| 原文已有候选（历史保留） | 无战斗状态判定候选；脱战重配/切换方向已定，具体窗口待讨论。 |
| 当前决策状态 | 判定细节缺失 |
| 最小确认及时间 | 确认当期战斗状态和脱战边界；不自定秒数、技能费用或隐藏槽 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-020 关系歧义

| 字段 | 内容 |
| --- | --- |
| 原始来源 | ClassSystem：基线 |
| 相关设计依据 | 01_GameDesign/03_ClassSystem/ClassSystem.md；08_Requirements/OpenIssues.md（RQ-020） |
| 当前边界 | 一个核心学派和一个隐藏职业分别限制激活，但是否同一激活槽或并列激活未说明；仅分开引用，等待确认。 |
| 影响范围 | CLASS-002；CLASS-005 |
| 原文已有候选（历史保留） | “共用还是并列”是现有表述的待澄清解释，不是新增或已批准的激活方案。 |
| 当前决策状态 | 关系歧义 |
| 最小确认及时间 | 普通单核心独立核对；隐藏/核心共槽或并列关系不在本Alpha决定 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |


## RQ-021 界面关系待确认

| 字段 | 内容 |
| --- | --- |
| 原始来源 | SpellSystem操作与成长；WorldExploration区域信息 |
| 相关设计依据 | 01_GameDesign/07_SpellSystem/SpellSystem.md；01_GameDesign/10_WorldExploration/WorldExploration.md；08_Requirements/OpenIssues.md（RQ-021） |
| 当前边界 | 快捷栏/轮盘/探索法术书及地图/日志/探测器的并存或替代关系、信息粒度和自动记录均未确定。 |
| 影响范围 | SPELL-010；WORLD-006 |
| 原文已有候选（历史保留） | 原文列快捷栏/轮盘/法术书及地图/日志/探测器；入口并存或替代关系未确认。 |
| 当前决策状态 | 界面关系待确认 |
| 最小确认及时间 | 只明确必要可操作入口与反馈；不选择轮盘、法术书并存关系或UI技术框架 |
| 当前正式依据 | 00_ProjectManagement/DesignDecisions_P05-10.md；MagicAdventure_GDD_V1.1.md |
| 验收状态 | 本次仅规则落实/静态审查；未执行游戏，P05最终验收待审核 |
## P06第二批补充（当前状态，以本节为准）

P06技术研究资料V0.2｜2026-12-16 11:47:08 +08:00｜GDD V1.1/需求V1.4保持｜仅P06-05～08资料研究，未原型或游戏验证

用户第二批附件§2批准P06第一批资料研究，第二批05～08仍待审核；不关闭既有RQ/AD/TD。TD-001～006及下方历史候选完整保留。新增仅工程候选问题，不批准游戏参数/架构。

| 技术讨论ID | 主题 | 风险追溯 | 候选/最小确认范围 |
| --- | --- | --- | --- |
| TD-007 | 定义加载/重载/缓存版本 | TR-012；TR-023 | EL-A～D、快照与Data Maps未选；ID兼容和正在施法/仪式时更新语义需后续技术设计，知识原记录不删 |
| TD-008 | 反应及法术运行安全 | TR-019；TR-020；TR-021 | 先确认AD-06当期结构/成本/取消语义，再比较图/计划/有界触发；预算需实测不定数字 |
| TD-009 | 开放知识/证据/共享职责 | TR-006；TR-010；TR-022 | 节点表/AND-OR前置与个人关键验证由AD-06确认；共享资料不继承个人能力，M7单独 |
| TD-010 | 区域与仪式空间读取 | TR-009；TR-016；TR-024 | 按需查询/有限结构/缓存失效与缺区块语义候选，原型前不宣称无强制加载或性能通过 |

RQ-001/002：前两阶曲线/精度/倍率与经验结算当期子集；100最终池可留终局。RQ-003/005：MP派生/恢复与基础反应配方、顺序/消耗；不必先定全十二最高亲和。RQ-004/006/016：当期学派/技能/符文/模块与媒介内容，八类缺历史继续阻塞枚举。RQ-009：前两阶法阵/关键物品/等价任务及有效奖励/保底归属子集；不改已批准四条件。RQ-011/019/020/021：个人验证/共享权限、脱战、激活槽及入口关系仍待定。RQ-012/013：区域候选/版本/API/性能/恢复属于技术和后续参数，节点不能强制。AD-02/03/06/07/10/11仍6项待定；只需对应开发和精确验收前确认当期子集。
## P06第三批当前补充（以本节管理状态为准）

P06技术研究资料V0.3｜2026-12-16 14:25:41 +08:00｜GDD V1.1/需求V1.4保持｜仅P06-09～12资料研究，未原型/游戏/性能验证

用户第三批附件§2批准第二批技术研究资料，本批09～12待审核。原RQ-001～021、TD-001～010及AD状态原文保留，不关闭或升级。新增以下只是工程候选问题。

| 技术讨论ID | 主题 | 风险追溯 | 最小确认范围/候选 |
| --- | --- | --- | --- |
| TD-011 | 动作与装备/配置责任 | TR-013；TR-014；TR-017；TR-025 | AD-02/07当期操作/脱战/技能内容先确认，再比较原版动作/位移/专属收益适配；不默认控制所有移动伤害 |
| TD-012 | 内容生成与挑战完成适配 | TR-010；TR-026；TR-027 | 结构/维度/任务和Boss终态来源/保底归属需确认；40/60原版Boss仅候选；第三方接口具体项目留后续 |
| TD-013 | 贡献、权限及视图版本 | TR-006；TR-028；TR-029 | 有效贡献/加入退出/共享与个人范围由RQ-011确认；协议/序号只是候选，M7单独验证 |
| TD-014 | 特殊力量条件/多资源及诊断 | TR-016；TR-030；TR-031 | 先确认当期特殊可选内容/债务语义再做未来样本；不得为扩展要求普通Alpha实现完整执行器；诊断和指标待授权 |

AD-02/03/06/07/10/11仍待定；RQ-004/016职业技能历史缺口、RQ-008固定词条/重构、RQ-020核心隐藏槽、RQ-021界面关系继续保留。RQ-007特殊力量详细内容留可选分支开发前，不阻塞普通Alpha；RQ-011完整多人细则留M7前，不作首个单人门槛。RQ-009当期挑战/凭证/有效奖励/保底归属、RQ-019脱战、RQ-013构建/工程指标需按后续最小子范围确认；100最终池仍终局待定。
