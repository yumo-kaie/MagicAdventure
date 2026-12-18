# P06-04 自定义属性及伤害结算

P06技术研究资料V0.1｜2026-12-16 11:18:45 +08:00｜设计GDD V1.1/需求V1.4保持｜仅P06-01～04，未原型/游戏验证

本轮仅核基础扩展能力和候选组合，未选战斗/装备/属性Mod，未确定属性或伤害公式。STR/VIT/AGI/INT/SPI/WIL、脱战免费重配等设计保持；原公式仍候选，不抄成默认值。

## 属性、资源及来源

| 能力 | 候选入口 | 版本依据 | 限制 |
| --- | --- | --- | --- |
| 六基础属性/已分配点 | 自有永久记录＋注册六Attribute或仅将派生结果投影到原版属性，两种均可比较 | TS-104；TS-203；TS-205 | 永久分配不能只从临时装备有效值反推；未批准最终属性公式 |
| 基础值/派生值 | AttributeInstance.getBaseValue/getValue与自主派生计算 | TS-203；TS-214 | 区分等级/分配/装备/临时来源，不把有效值反馈写成下一次基础值造成膨胀 |
| 装备/临时增减益 | ItemAttributeModifierEvent、LivingEquipmentChangeEvent与临时修饰器候选 | TS-114；TS-124；TS-203 | 属性查询事件可能反复触发；不得每次查询再写入累计加成，卸装移除仅自身来源 |
| 属性修饰器身份 | 1.21.1 ResourceLocation ID＋ADD_VALUE/ADD_MULTIPLIED_BASE/ADD_MULTIPLIED_TOTAL | TS-204；TS-214 | 不是旧UUID构造方式；稳定来源ID、更新/移除规则仍需项目约定，勿清掉其他Mod全部项 |
| 永久/临时修饰器与保存 | AttributeInstance永久/临时API及项目权威记录可组合 | TS-203；TS-101 | 避免既保存永久修饰器又从同一角色奖励重放再次添加；缓存与永久真值分开 |
| 最大生命 | 复用Attributes.MAX_HEALTH与当前生命接口 | TS-213；TS-203；TS-110 | 容量下降时当前HP如何处理及软上限待AD-03/07，不能由API范围替代玩法 |
| 魔力容量 | 自定义Attribute或持久数据派生MP容量/当前MP | TS-104；TS-101；TS-205 | 没有核得项目通用MP现成原版资源；不把HP换名当MP，容量/当前值/同步分开 |
| 重配与软上限 | 服务端重配意图校验、总点约束、自主软上限函数候选 | TS-119；TS-203；TS-212 | 脱战免费已定，战斗状态/窗口/公式/资源变化策略未定；RangedAttribute硬裁剪不等于软上限 |
| 同步与保存 | syncable属性＋附件/自有视图 | TS-205；TS-101；TS-120 | 仅声明同步标志不代表所有显示/保存正确；服务端真值不能反向取自客户端 |

## 伤害管线

| 环节 | 已核入口 | 版本依据 | 限制 |
| --- | --- | --- | --- |
| 分类与数据 | DamageType动态注册表/标签＋DamageSource上下文 | TS-010 | 可表示不同伤害来源；项目物理/魔法/十二元素分类、抗性/穿透仍需自有语义，不凭标签名字定公式 |
| 进入伤害前 | LivingIncomingDamageEvent.getContainer/setAmount/addReductionModifier，可取消 | TS-105；TS-110 | 在减伤前安排对应逻辑，不把普通重配/突破随机失败硬塞此事件；避免事件内递归hurt |
| Pre | LivingDamageEvent.Pre.getContainer/setNewDamage | TS-106；TS-110 | 所核1.21.1提交中护甲/药水后、吸收前；修改晚期伤害可能不回滚已耗耐久等前序副作用 |
| Post | LivingDamageEvent.Post不可取消的最终快照 | TS-106；TS-110 | 用于观察/后效候选，不再重复扣血、减伤或尝试撤销已应用结果 |
| 暴击/韧性/控制 | CriticalHitEvent及自主状态/修饰器组合候选 | TS-115；TS-203 | 该暴击钩子不等于所有法术/投射物；项目韧性不直接等同ARMOR_TOUGHNESS；控制递减无现成项目公式 |
| 多Mod兼容 | 公开事件优先级/属性来源/伤害序列追踪 | TS-003；TS-107；TS-114 | 优先级不是跨Mod语义协定；同阶段多次倍率、取消后补伤、非标准旁路均需回归 |


Pre/吸收顺序与方法名以[TS-105 NeoForge LivingIncomingDamageEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingIncomingDamageEvent.java)；[TS-106 NeoForge LivingDamageEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingDamageEvent.java)；[TS-110 NeoForge LivingEntity patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/entity/LivingEntity.java.patch)为准，不用1.21.4/1.21.8文章替代。原生三类修饰操作可查[TS-203 Minecraft 1.21.1映射 AttributeInstance](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/AttributeInstance.html)；[TS-204 Minecraft 1.21.1映射 AttributeModifier](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/AttributeModifier.html)；[TS-214 Minecraft 1.21.1 AttributeModifier operations](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/AttributeModifier$Operation.html)，但操作类型不决定本项目软上限、乘区或暴击/韧性规则。

## 候选路径比较

| 候选 | 途径 | 可能优势 | 代价及结论 |
| --- | --- | --- | --- |
| A1 | 六属性使用注册Attribute，永久分配另有权威记录 | 便于装备/效果接入和客户端可见值 | 要管理同步/硬范围/持久修饰器及多Mod来源，避免双保存重放；F2/F3，候选未选 |
| A2 | 永久基础值放自有玩家数据，原版属性只承载派生结果 | 永久真值与显示/装备副本可分离 | 需要定义投影/失效重算/初始加载顺序及互操作；F2/F4，候选未选 |
| D1 | 伤害类型/标签＋公开Incoming/Pre/Post钩子组合 | 可沿原版减伤、仇恨/统计/耐久等流程接入 | 不自动提供十二元素或最终公式；需确认每个规则的唯一处理阶段；F3，候选未选 |
| D2 | 自主统一项目计算器，公开钩子作接入/观察 | 有机会统一项目公式与来源记录 | 仍必须保留原版/其他Mod流程及旁路语义；不能默认取消后再次hurt；F4，候选未选 |

## 兼容性与顺序风险

同一奖励若既作为永久修饰器保存，又由角色存档重放，可叠加两次；临时装备项如果使用持久修饰器或卸装漏清理会残留。按当前已确认来源幂等更新、区分永久/临时、移除旧项再重建是候选，不规定最终ID/字段。不要为了校准自身数据清除其他Mod的全部修饰器。

伤害前后有不同可见值与副作用；在Incoming、Pre、Post重复套同一抗性会双算，取消后重新hurt可能递归并触发另一轮暴击/耐久。事件优先级无法保证其他Mod接受同一乘区，绕过标准hurt的实现也不一定被当前钩子覆盖。需记录来源、阶段、前后伤害和实际生命/吸收/耐久变化后再评估兼容。

## 重配及性能待确认

服务端检查脱战状态、合法总点数、已批准分配和当前配置，免费重配不自行增加费用。资源上限下降时当前HP/MP如何处理、是否存在可利用的重复重配恢复，以及战斗进入/退出窗口均待AD-03/07；技术方案不能默认满血/按比例/固定秒数。NaN/Infinity、非法点数、过期请求和不同端数值需测试。按变更重算/缓存可作性能候选，但不得承诺300+组合FPS/TPS或固定内存。PV-010～013全部未执行。


## 本轮功能子范围追踪

共有16项。原功能完整需求保持，不把本表的底层技术研究当整项实装；全部候选未获最终技术验收。

| 功能ID | 技术途径/本轮子范围 | F | E | 来源 | 风险 | 未来计划 |
| --- | --- | --- | --- | --- | --- | --- |
| ATTR-001 | 自定义Attribute与永久分配/基础记录、派生计算可组合；候选公式及承载数据只论表示，不批准数值或特殊力量实装 | F2 | E2 | TS-104；TS-203；TS-204；TS-205；TS-212；TS-214 | TR-013；TR-015；TR-017 | PV-010；PV-012 |
| ATTR-002 | 自定义Attribute与永久分配/基础记录、派生计算可组合；候选公式及承载数据只论表示，不批准数值或特殊力量实装 | F2 | E2 | TS-104；TS-203；TS-204；TS-205；TS-212；TS-214 | TR-013；TR-015；TR-017 | PV-010；PV-012 |
| ATTR-003 | 服务端校验意图和脱战后免费重配，重算自身修饰来源；脱战/当前HP-MP边界待AD-07 | F4 | E2 | TS-119；TS-203；TS-104 | TR-013；TR-015；TR-017 | PV-010；PV-012 |
| ATTR-004 | 原版MAX_HEALTH和AttributeInstance可承载最大生命，项目HP公式和当前HP变化策略未确定 | F1 | E2 | TS-213；TS-203；TS-110 | TR-013；TR-015 | PV-010；PV-012 |
| ATTR-005 | 自定义Attribute与永久分配/基础记录、派生计算可组合；候选公式及承载数据只论表示，不批准数值或特殊力量实装 | F2 | E2 | TS-104；TS-203；TS-204；TS-205；TS-212；TS-214 | TR-013；TR-015；TR-017 | PV-010；PV-012 |
| ATTR-006 | 自定义Attribute与永久分配/基础记录、派生计算可组合；候选公式及承载数据只论表示，不批准数值或特殊力量实装 | F2 | E2 | TS-104；TS-203；TS-204；TS-205；TS-212；TS-214 | TR-013；TR-015；TR-017 | PV-010；PV-012 |
| ATTR-007 | 自定义Attribute与永久分配/基础记录、派生计算可组合；候选公式及承载数据只论表示，不批准数值或特殊力量实装 | F2 | E2 | TS-104；TS-203；TS-204；TS-205；TS-212；TS-214 | TR-013；TR-015；TR-017 | PV-010；PV-012 |
| ATTR-008 | 自定义Attribute与永久分配/基础记录、派生计算可组合；候选公式及承载数据只论表示，不批准数值或特殊力量实装 | F2 | E2 | TS-104；TS-203；TS-204；TS-205；TS-212；TS-214 | TR-013；TR-015；TR-017 | PV-010；PV-012 |
| MAGIC-001 | MP当前值与容量可用独立数据/派生属性同步，未定MP公式或最终存储 | F2 | E2 | TS-101；TS-104；TS-205；TS-120 | TR-006；TR-013；TR-015 | PV-010；PV-012 |
| COMBAT-001 | 原版属性/伤害类型与Incoming-Pre-Post钩子组合；多Mod重复修饰/减伤、暴击覆盖和软上限需管线核验 | F3 | E2 | TS-105；TS-106；TS-107；TS-110；TS-115；TS-214 | TR-013；TR-014；TR-015；TR-016 | PV-010；PV-011；PV-013 |
| COMBAT-002 | 只核格挡影响伤害序列的公开管线接入，不指定格挡键位/减伤参数或第三方战斗Mod | F2 | E2 | TS-105；TS-107；TS-110 | TR-014；TR-017 | PV-011；PV-012 |
| COMBAT-004 | 以自有状态/伤害管线组合研究完美格挡或控制递减的边界；无现成项目窗口/递减规则，不抄公式 | F4 | E2 | TS-105；TS-106；TS-101 | TR-014；TR-017 | PV-011；PV-012 |
| COMBAT-006 | 原版属性/伤害类型与Incoming-Pre-Post钩子组合；多Mod重复修饰/减伤、暴击覆盖和软上限需管线核验 | F3 | E2 | TS-105；TS-106；TS-107；TS-110；TS-115；TS-214 | TR-013；TR-014；TR-015；TR-016 | PV-010；PV-011；PV-013 |
| COMBAT-007 | 原版属性/伤害类型与Incoming-Pre-Post钩子组合；多Mod重复修饰/减伤、暴击覆盖和软上限需管线核验 | F3 | E2 | TS-105；TS-106；TS-107；TS-110；TS-115；TS-214 | TR-013；TR-014；TR-015；TR-016 | PV-010；PV-011；PV-013 |
| COMBAT-008 | 以自有状态/伤害管线组合研究完美格挡或控制递减的边界；无现成项目窗口/递减规则，不抄公式 | F4 | E2 | TS-105；TS-106；TS-101 | TR-014；TR-017 | PV-011；PV-012 |
| COMBAT-009 | 原版属性/伤害类型与Incoming-Pre-Post钩子组合；多Mod重复修饰/减伤、暴击覆盖和软上限需管线核验 | F3 | E2 | TS-105；TS-106；TS-107；TS-110；TS-115；TS-214 | TR-013；TR-014；TR-015；TR-016 | PV-010；PV-011；PV-013 |
## P06最终整合的当前职责边界

P06技术研究资料V0.4｜2026-12-16 14:55:12 +08:00｜GDD V1.1/需求V1.4保持｜P06-13/14资料整合与静态核验，未原型/游戏验证

本轮用户§3/4明确的后续实现归属约束：整合包提供完整魔法RPG体验；原创Mod重点负责RPG成长、突破、原创属性、元素魔力、法术创造与执行、研究、职业技能、仪式、诅咒契约禁忌、原创战斗规则和永久数据。通用格挡/闪避/招架、通用近战动作、攻击动画、武器连招及通用动作状态机优先第三方复用，原创Mod研究兼容层接收可靠行为并触发原创效果。该方向已由本轮明确提出，不再作为“是否优先第三方”的未决问题；具体功能归属、API、适配及Java模块尚未确定，P07未执行。

原整合包193项需求与88项Alpha子范围不删改。通用防御/位移动作与原创魔法防御、魔法位移、魔法反击必须分开辨认；第三方优先不意味着删除原创能力或把它们交给同一通用状态机。原自主通用动作路径只保留历史/备用研究，不能默认进入原创开发清单，也未自动授权启动备用实现。尚无具体第三方候选，不能凭NeoForge基元或方法名推定某Mod接口/事件/许可状态。本轮未检索或筛选任何具体Mod。
原章节中的CB-B等自主通用动作路径与相关位移候选保留为历史/备用，不是当前默认原创开发方向。当前重点为原创RPG属性、魔法/元素伤害、反应、职业技能效果、战斗状态与原版/第三方动作、装备、Boss兼容。D1/D2是原创伤害责任比较，不能据此默认接管全部原版/第三方伤害。PV-011/023/026的当前分支前置见PrototypeValidationPlan与P06-13；未执行。
