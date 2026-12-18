# 战斗动作候选调查

P08调查资料V0.1｜2026-12-16 17:18:46 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜仅P08-01～03

P07已由本轮任务附件§2正式批准结束，归属V0.2（含WORLD-008/BOSS-007混合职责）通过静态审核。本轮只执行P08-01～03具体候选资料调查；未批准最终Mod/组合、未安装/下载Mod JAR、未修改Prism实例、未创建工程/安装依赖/编写功能或原型代码、未运行游戏/原型/性能测试。原193需求、88正式Alpha及设计/技术/归属基线不改。31TR未关闭，31PV、270TC、48NFR仍未执行。公开项目/发行/API证据不是本项目运行兼容通过。

通用格挡/闪避/翻滚/招架/近战动作/动画/状态机优先复用；原创RPG、魔法元素伤害、职业技能、战斗状态、魔法防御/位移/反击及永久数据权威保留。无独立体力规则不改，不把第三方默认数值/附魔/技能/架势当项目设计；缺口按既有GAP处理，不自动恢复通用动作自研。

## 范围

本分类为ModCatalog派生阅读视图，状态/名称/证据以主表为准。前置库按真实组件依赖启用，辅助工具不成为普通成长强制系统；不安装、不批准最终组合。

## MOD-001 史诗战斗（Epic Fight）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | vu3NZ5Ma |
| CandidateStatus | Conditional |
| SelectedReleaseID | MR-001 |
| SelectedVersion | 21.17.3.1-mc1.21.1-neoforge |
| ModID | epicfight |
| ModIDVerification | 官方1.21.1分支gradle.properties明示；分支版本21.17.3与选定21.17.3.1不完全一致，仍需发行包复核 |
| Features | 综合动作/武器连招/格挡闪避/技能，官方定位大幅替换战斗；不能因此认为项目职业和魔法已实现 |
| Configuration | 官方说明可配置；本轮未找到在选定21.17.3.1上完整移除体力且保留所需动作的充分证据 |
| DataDriven | 有武器/动画等扩展研究线索，必须按目标发行复核，不把最新分支新机制回填旧文件 |
| PublicAPI | 官方1.21.1分支能核mod_id=epicfight；尝试读取历史事件路径失败，未确认稳定的本版本成功防御/成功闪避回调 |
| StaminaAssessment | 独立体力与技能获取存在显著冲突风险；不能把增加上限、隐藏HUD、零部分消耗等同完全关闭，更不能改成MP |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=required / server=required |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动；官方1.21.1源码分支列Java21、NeoForge21.1.219，但不是为本项目选定构建/精确发行约束 |
| License | GPL-3.0-or-later |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可；平台GPL-3.0-or-later与当前源码Code GPL-3.0/Assets ARR分层，不混为全部资产GPL |
| KnownCompatibilityAndRuleRisks | 战斗模式/技能书/外部成长/伤害韧性可能与项目重叠；旧1.20.1官方问题回复不建议与Better Combat共用，非本项目目标组合实测 |
| PendingConditions | 先核无体力与必要动作可用性、原技能门槛能否隔离、版本精确API及伤害一次性，再谈A路线适配 |
| EvidenceIDs | MS-005；MS-028；MS-089；MS-090；MS-095；MS-097；MS-101；MS-114 |



## MOD-002 更好的战斗（Better Combat）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | 5sy6g3kz |
| CandidateStatus | Shortlisted |
| SelectedReleaseID | MR-002 |
| SelectedVersion | 2.4.0+1.21.1-neoforge |
| ModID | bettercombat |
| ModIDVerification | 官方1.21.1源码mod元数据及同版号gradle.properties可核；未读发行JAR字节 |
| Features | 近战攻击动画与武器组合、双持/范围等通用近战能力；自身不补齐闪避或精准防御 |
| Configuration | 目标2.4.0发行说明明确CombatFlags及bettercombat_disabled按玩家停用机制；实际施法切换效果未测 |
| DataDriven | 官方JSON武器属性/适配路径，可为第三方武器定义动作；不自动覆盖原创魔法法术组合 |
| PublicAPI | 核验WeaponAttributes公开类型与2.4.0发行CombatFlags/TrailAppearanceOverride说明；未核验可供原创奖励使用的服务端成功命中/防御事件 |
| StaminaAssessment | 已读配置/发行资料未见要求独立体力的证据；这是资料结论，组合耗体力/饥饿/取消行为仍需验证 |
| RequiredDependencies | Modrinth:9s6osm5g / MOD-013（平台未约束精确版本）；Modrinth:gedNE4y2 / MOD-014（平台未约束精确版本） |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=required / server=required |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | LicenseRef-All-Rights-Reserved |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 射程/横扫/双持/击退等可能改变原伤害流程；不能与Epic Fight默认共装，第三方Boss适配仍需逐类验收 |
| PendingConditions | 核对2.4.0文件与JSON/源码一致、原版→单候选→组合命中去重、施法中断/停用恢复及装备切换 |
| EvidenceIDs | MS-007；MS-021；MS-083；MS-087；MS-091；MS-093；MS-098；MS-114；MS-106 |



## MOD-003 战斗翻滚（Combat Roll）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | wGKYL7st |
| CandidateStatus | Shortlisted |
| SelectedReleaseID | MR-003 |
| SelectedVersion | 2.0.6+1.21.1-neoforge |
| ModID | combat_roll |
| ModIDVerification | 官方1.21.1源码mod元数据及同版号gradle.properties可核；未读发行JAR字节 |
| Features | 翻滚、冷却/HUD、相关属性和附魔；不是完整近战/招架系统 |
| Configuration | 目标1.21.1源码mod_version=2.0.6；ServerConfig有无敌帧、时长、冷却、饥饿耗损/门槛等字段，默认无敌帧为0 |
| DataDriven | 翻滚附魔/属性可影响距离和冷却；项目是否允许/取值需AD-07确认，不采纳默认值为项目参数 |
| PublicAPI | ServerSideRollEvents.PLAYER_START_ROLLING在同版号分支可读；只证明开始翻滚回调，不证明成功躲过攻击；RollInvulnerable类型亦不构成成功事件 |
| StaminaAssessment | 没有已见独立体力条要求；源码有exhaust_on_roll、food_level_required，不能把无体力误写成无成本或自动接受饥饿门槛 |
| RequiredDependencies | Modrinth:9s6osm5g / MOD-013（平台未约束精确版本）；Modrinth:gedNE4y2 / MOD-014（平台未约束精确版本） |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=required / server=required |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | GPL-3.0-only |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 翻滚会限制使用物品/攻击/跳跃等；与施法移动和动作时序需核，重复闪避组件只能择一提供核心位移 |
| PendingConditions | PV-023/028核动作开始/拒绝/中断/实际躲避分离；当期AD-07成本/窗口确认后再测，不为通过自行开无敌帧 |
| EvidenceIDs | MS-008；MS-020；MS-081；MS-082；MS-084；MS-085；MS-086；MS-102 |



## MOD-004 灵活闪避（Flexible Dodge）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | HBbTRMVS |
| CandidateStatus | Shortlisted |
| SelectedReleaseID | MR-004 |
| SelectedVersion | 1.2.0 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | 八方向短距闪避、短暂无敌与完美闪避、投射物穿过；作者称服务端权威加客户端预测 |
| Configuration | 作者公开说明服务端可调空中闪避/速度等，客户端HUD可调；默认窗口和冷却只作候选原组件行为 |
| DataDriven | 本轮没有足够通用数据驱动接口证据，不据文件名推断 |
| PublicAPI | 官方页面明确声明DodgeEvent、PerfectDodgeEvent在NeoForge事件总线上；未获得源码/完整限定名/负载/时序和取消契约，属于文档级声明 |
| StaminaAssessment | 所读页面描述递增冷却，未见独立体力要求；未实际验证饥饿/其他内在成本 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=required / server=required |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动；作者说明NeoForge21.1.1或更高 |
| License | MIT |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 投射物穿过与环境伤害排除、范围药水等有作者列明限制；完美信号不能直接授项目收益，需验证谁发出及每命中去重 |
| PendingConditions | 优先补文档事件签名/授权来源/ModID，复核物理位移和真正取消伤害、第三方弹体/Boss特殊伤害及重放 |
| EvidenceIDs | MS-001；MS-017；MS-108 |



## MOD-005 盾牌扩展（Shield Expansion）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | sjxWxSao |
| CandidateStatus | Shortlisted |
| SelectedReleaseID | MR-005 |
| SelectedVersion | 1.4.3 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | 盾牌分级、Off-Guard Cooldown和Parrying；部分盾牌可反击/反弹投射物 |
| Configuration | 官方描述基础盾功能可配置，盾牌属性可调；具体本版本开关及原创规则所需范围待核 |
| DataDriven | 盾牌属性可通过数据包调整并声称适用其他盾；不是所有装备/Boss自动兼容 |
| PublicAPI | 公开源码入口存在，当前API读取失败；没有确认稳定的成功招架公共回调，不编造事件名称 |
| StaminaAssessment | 所读页面没有独立体力要求，但盾冷却、窗口、反击伤害及附魔须核对项目规则 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | Modrinth:9s6osm5g / MOD-013；Modrinth:Xu8V0UlK / MOD-026；Modrinth:5sy6g3kz / MOD-002 |
| ClientServerRequirements | 平台声明 client=required / server=required |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | Apache-2.0 |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 自身伤害反击与COMBAT-005原创反制可能双结算；新盾牌/附魔不自动成为批准内容；不默认与其他招架组件叠装 |
| PendingConditions | 核普通格挡/精准防御/反制三者边界、可关重叠伤害/附魔、可靠成功语义及原版/第三方盾/Boss适配 |
| EvidenceIDs | MS-002；MS-019 |



## MOD-006 盾牌与招架（Shield & Parry）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | 6rqDqhrb |
| CandidateStatus | Conditional |
| SelectedReleaseID | MR-006 |
| SelectedVersion | 1.3.A |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | 武器招架、盾冲、投射物反射，作者还声明可招架跌落伤害并添加附魔 |
| Configuration | 页面称可开关功能及攻击黑名单；具体1.3.A配置键/关闭跌落招架及额外收益仍待核 |
| DataDriven | 所见为可配置机制，没有已核验目标版本数据包/公共事件契约 |
| PublicAPI | 未给官方源码地址，未核服务端成功招架公共接口；作者声明与Combat Roll成功招架补充闪避次数的联动 |
| StaminaAssessment | 未见独立体力要求；次数补充/减速/盾冲等资源和控制机制需独立核验 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=required / server=required |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | LicenseRef-All-Rights-Reserved |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可；作者页明示允许整包和兼容附属，非任意修改再分发许可 |
| KnownCompatibilityAndRuleRisks | 跌落招架、额外伤害/附魔及招架充能可能偏离当期规则；官方声明与Tactical Shield Overhaul功能不兼容，未调查该外部对象 |
| PendingConditions | ARR但作者页明示允许整包及兼容附属；仍核具体分发方式；核关额外机制、成功事件权威与原技能/MP联动 |
| EvidenceIDs | MS-010；MS-018；MS-109 |



## MOD-007 盾牌弹反（Shield Parry）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | 293702 |
| CandidateStatus | Candidate |
| SelectedReleaseID | MR-007 |
| SelectedVersion | 3.0.0 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | Drullkus项目：盾牌定时反射投射物及Rebound附魔，不能替代全近战完美格挡需求 |
| Configuration | 官方说明可调反射窗口/附魔；项目的窗口/附魔是否采用未定 |
| DataDriven | 官方明确实体类型标签parry:projectiles_parrying_disabled；支持屏蔽指定弹体的反射 |
| PublicAPI | 官方链接到Drullkus/Shield-Parry；标签可核，但未核验成功反射稳定公共Java回调；实际ModID待文件/源码复核 |
| StaminaAssessment | 所读说明未见独立体力要求，不据此保证与整个动作组合无其他成本 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | Client &amp; Server（官方项目声明） |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | LGPL-2.1（官方页面） |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 只解决投射物反射子范围；旧版兼容盾列表示例不能当1.21.1全生态证明 |
| PendingConditions | 核目标文件、标签/盾行为、本阶近战防御缺口、投射物归属与收益只触发一次，不将其单独视为TPC-003已完整满足 |
| EvidenceIDs | MS-052；MS-099 |



## MOD-008 跑酷！（ParCool!）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | Fsvx2bdR |
| CandidateStatus | Conditional |
| SelectedReleaseID | MR-008 |
| SelectedVersion | 1.21.1-4.0.2.0 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | 多种跑酷/移动动作，4.x另有技能树；动作多不意味着仅所需普通闪避自动可用 |
| Configuration | 官方FAQ明确enable_skill_tree可关闭；关闭技能树不代表关闭体力，体力完整移除及服务端控制证据不足 |
| DataDriven | 官方有资源/数据包和动作扩展入口，具体当期启用动作集合需范围确认 |
| PublicAPI | 官方Wiki记录com.alrex.parcool.api.*和RegisterParCoolActionEvent；当前API说明体力在本地客户端托管并同步，不能当原创RPG权威；未核实际成功闪避回调 |
| StaminaAssessment | 官方体力说明存在动作和疾跑限制；不能用仅隐藏条或客户端无限值当全服无体力合规 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=required / server=required |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | LGPL-3.0-only |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 4.x技能树须隔离；与官方Epic兼容21.0.0及ParCool4.x有公开问题报告，未在本项目复现；新增跑酷内容不自动批准 |
| PendingConditions | 若继续比较，先核去体力、关闭技能树/非范围动作、服务端校验与代际组合，不能直接将4.0.2.0与旧兼容补丁拼装 |
| EvidenceIDs | MS-006；MS-022；MS-103；MS-110；MS-111；MS-112 |



## MOD-009 官方史诗跑酷兼容（[Official] Epic ParCool）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | NfOLe8St |
| CandidateStatus | Conditional |
| SelectedReleaseID | MR-009 |
| SelectedVersion | 21.0.0-1.21.1 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | Epic Fight团队兼容ParCool的附属；不是第三种独立战斗框架 |
| Configuration | 依赖对应两基底及兼容版本，平台元数据未列依赖不能解释为无需基底 |
| DataDriven | 仅适配来源，不替代原创动作/属性/法术规则 |
| PublicAPI | 本轮源码接口查询失败；官方页面只证明兼容目的，不能据此保证全部1.21.1版本组合 |
| StaminaAssessment | 不能消除两个基底的体力/技能冲突；没有完整无体力承诺证据 |
| RequiredDependencies | MOD-001 Epic Fight；MOD-008 ParCool!（官方用途明确，精确版本/完整manifest待核；平台空依赖不能作无依赖证据） |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=required / server=required |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | GPL-3.0-only |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 问题#19提及21.0.0/ParCool4.0.0.x类路径和服务端日志问题，是来源报告并非本项目测试；不外推所有版本必崩溃 |
| PendingConditions | 先固定Epic/ParCool/附属精确三版本，核问题状态和依赖声明，再授权隔离启动/动作测试；本轮不推荐默认加入A |
| EvidenceIDs | MS-038；MS-053；MS-115；MS-113 |



## MOD-010 盾牌弹反（Shield Parry）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | L8Q2k01z |
| CandidateStatus | Conditional |
| SelectedReleaseID | MR-010 |
| SelectedVersion | 0.1.0 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | XIXITV同名NeoForge项目：盾牌完美弹反、架势、破架势僵直、真实反伤及状态效果 |
| Configuration | 公开说明未足够证明能关闭架势/真实伤害/额外状态，先留条件 |
| DataDriven | 没有已核验的数据驱动/公开接口契约 |
| PublicAPI | 官方页面有中文“盾牌弹反”，可标Official；真实ModID/Java成功事件待核；名称相同不与Drullkus项目合并 |
| StaminaAssessment | 所读页面无独立体力条说明；架势是另一个战斗业务机制，不能混作用户批准韧性规则 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=required / server=required |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | MIT |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 真实伤害/架势/攻击增益/生命削减等可能覆盖原创规则；作者说明主要直接近战，远程/爆炸/特殊伤害未必触发 |
| PendingConditions | 需证明可裁剪到已批防御能力并接可靠成功语义；若无法隔离再提交明确冲突淘汰依据，当前不因资料缺失直接Rejected |
| EvidenceIDs | MS-037；MS-048；MS-105 |



## 身份/旧版本参考

| 项目 | 原因 |
| --- | --- |
| MOD-011 盾牌招架（Shield Parry） | 同名不是同项目；不据空列表推断全球不存在目标文件；Deferred当前目标调查，保留身份/来源；新增证据后可重新调查 |
| MOD-012 史诗战斗跑酷兼容旧版（Epic Compat: ParCool） | 旧项目不能替代官方兼容目标版本证据；Deferred版本线；如作者后续发布目标版本再核 |



