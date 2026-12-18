# P06-09 战斗装备及职业技能兼容技术研究

P06技术研究资料V0.3｜2026-12-16 14:25:41 +08:00｜GDD V1.1/需求V1.4保持｜仅P06-09～12资料研究，未原型/游戏/性能验证

本轮只研究候选路径、业务边界与版本证据。F1为明确公开路径，F2组合/自主逻辑，F3较高兼容/性能风险，F4关键问题需原型，F5无可靠路径，FX原延期。E0为线索/不足，E1对应版本官方文档，E2仅API/源码基元核验，映射只有声明；E3/E4均0。F/E不是开发顺序/审批或功能完成度。全部270TC、48NFR及原型计划未执行。具体NeoForge21.1.x发行构建、网络协议、Java结构和最终架构尚未确定。

保留前两批主行及补充行所有字段，通过新任务子范围关联追加证据。原193功能、GDD V1.1、需求V1.4、375关系及88普通Alpha范围不变。不新增职业/元素/玩法，无体力/PvP；特殊力量不成为普通成长、突破或普通Alpha的强制技术依赖；6FX及赎罪/文明势力NPC继续延期。

## 设计输入与Alpha边界

依据CombatEquipment、ClassSystem、PlayerGrowth、ElementSystem、SpellSystem及AD-01/02/03/07/10。普通攻击、格挡、闪避、反制和魔法近战衔接原版移动/伤害；无独立体力、无PvP，不默认接管全部伤害。Alpha只前两阶基础装备、学派/技能及当期操作；高级连招、隐藏职业、全技能表/终局装备不提前交付。用户本轮提到“完美闪避”的窗口/奖励未给出，应在COMBAT-003动作边界研究，不新增独立功能或擅定无敌帧。

## 原版动作与自主状态的候选比较

| 候选 | 适用 | 优势 | 限制/后续核验 |
| --- | --- | --- | --- |
| CB-A 原版攻击/盾流程+公开事件 | 普通近战/盾格挡及部分伤害拦截 | 沿用原版命中/耐久/吸收等副作用，适配责任可追溯 | AttackEntityEvent只是入口；取消格挡不等于取消伤害，非所有法术/第三方动作都走此路径 |
| CB-B 自主动作状态+原版运动能力 | 闪避、完美窗口/反制及当前战斗状态 | 可将意图/服务器认可动作/结果分开 | 速度、受控位移、碰撞与传送确认需比较；只核到移动声明/补丁片段，没有无冲突证明 |
| CB-C 公开动作/第三方能力适配 | 未来选定战斗内容的动作或状态入口 | 可能沿用其动作生命周期而减少重复控制 | 本轮不选具体Mod；接口版本、动作优先级和旁路必须逐项验证，不能假设一种适配通吃 |

证据：[TS-109 NeoForge Player patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/entity/player/Player.java.patch)；[TS-110 NeoForge LivingEntity patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/entity/LivingEntity.java.patch)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-135 NeoForge AttackEntityEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/player/AttackEntityEvent.java)；[TS-136 NeoForge LivingShieldBlockEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingShieldBlockEvent.java)；[TS-140 NeoForge LivingKnockBackEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingKnockBackEvent.java)；[TS-141 NeoForge LivingEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingEvent.java)；[TS-149 NeoForge ServerGamePacketListenerImpl patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/server/network/ServerGamePacketListenerImpl.java.patch)；[TS-235 Minecraft ServerGamePacketListenerImpl](https://mappings.dev/1.21.1/net/minecraft/server/network/ServerGamePacketListenerImpl.html)。LivingJumpEvent只是跳跃通知，该提交没有通用LivingTickEvent，不能搬用旧版LivingUpdate教程。逻辑服务端安排校验，客户端按键只提交意图；不能接收客户端自报“成功闪避/造成伤害”。

## 格挡、反制和伤害阶段责任

| 阶段/信号 | 已核到的能力 | 项目边界 |
| --- | --- | --- |
| AttackEntityEvent | Player.attack入口及目标，可取消 | 不等于已命中，不能据此奖励连招/确认实际伤害；魔法近战是否经过此入口待适配 |
| LivingIncomingDamageEvent | 减伤前修改/取消，方法getContainer | 与盾事件的getDamageContainer不同；不复制其他版本方法名 |
| LivingShieldBlockEvent | getOriginalBlock/getBlocked/setBlocked/setBlockedDamage、盾耐久设置 | 即使未举盾也可触发；取消表示盾不合格，不是免伤。方向/来源/绕盾和主动窗口仍需语义 |
| 减伤/Pre/吸收/HP/Post | 延续P06-04所核顺序：Pre在护甲/效果后、吸收前，Post观察既成结果 | 格挡/抗性/技能/装备各自负责单一阶段，不在多个钩子再乘一次、不默认cancel后递归hurt |
| 反制/韧性/控制 | 命中事实、击退入口与自有状态可组合 | 触发窗口、免疫/递减、反制效果未定，不把ARMOR_TOUGHNESS当项目韧性 |

证据：[TS-105 NeoForge LivingIncomingDamageEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingIncomingDamageEvent.java)；[TS-106 NeoForge LivingDamageEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingDamageEvent.java)；[TS-107 NeoForge DamageContainer](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/common/damagesource/DamageContainer.java)；[TS-110 NeoForge LivingEntity patch](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/patches/net/minecraft/world/entity/LivingEntity.java.patch)；[TS-136 NeoForge LivingShieldBlockEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingShieldBlockEvent.java)；[TS-140 NeoForge LivingKnockBackEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingKnockBackEvent.java)。getBlockedDamage返回当前容器相关值，其统计语义存在issue3739线索（TS-402，报告自述21.1.265，未本地复现）；不能直接拿它算防御贡献。应在未来样本记录盾前后伤害、HP/吸收/耐久及取消/改量流水，再判断归因。该线索不确定修复版，也不改变前批伤害证据。

## 战斗状态、脱战与配置请求

比较按已确认战斗事实维护个人状态（攻击意图、实际命中、受伤、持续效果、目标仇恨各是否计入需AD-07确认），或由未来选定动作系统提供权威状态适配。不能把“某tick未攻击”直接当脱战，也不能把原版某计时器未经语义核验当项目脱战定义。服务端重配意图候选流程：识别连接玩家→核当前战斗/内容版本→核永久学习/资格/激活预算→原子意义上的单次逻辑更新→重建自身来源→同步必要视图。单线程只提供顺序，不保证跨文件事务。技能/核心/元素切换不能丢失已学内容；HP/MP容量下降后的当前值、冷却是否延续和中断退款均未定，不设自动回满/默认秒数。[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-103 NeoForge PlayerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/player/PlayerEvent.java)；[TS-113 NeoForge PayloadRegistrar](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/registration/PayloadRegistrar.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-120 NeoForge AttachmentSyncHandler](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentSyncHandler.java)；[TS-203 Minecraft 1.21.1映射 AttributeInstance](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/AttributeInstance.html)。保留ATTR-003免费重配已定原则；RQ-019脱战判定继续阻塞精确验收，RQ-020核心/隐藏激活槽不自行合并或并列实现。

## 装备定义、实例和来源生命周期

| 候选层 | 记录或接口 | 风险/不擅定内容 |
| --- | --- | --- |
| 定义/固定词条 | 稳定装备/效果ID、组件默认定义、合法专属收益条件 | 固定词条方向不意味着可随机重铸；RQ-008有限重构关系仍待定 |
| 物品实例 | Data Components保存实例/进阶来源/版本等候选 | 不把可交易物品写成玩家永久学习；编辑/复制/保存/堆叠语义需核验 |
| 属性投影 | ItemAttributeModifierEvent、LivingEquipmentChangeEvent或自主派生适配 | 查询可重复触发，不能每次查询再累加；稳定ResourceLocation来源，不用旧UUID构造 |
| 穿戴/卸下/加载 | 事件失效+按当前装备重建，登录/复活/维度/定义更新复核 | 仅移除自身来源，不能清掉其他Mod全部修饰器；永久修饰器保存与重放不可双算 |
| 替换/指定进阶/套装 | 验证来源/目标定义、材料及条件的受控转换/集合判定候选 | 配方/数值/是否保留哪些实例字段未定，不新增传统强化或随机洗词条 |
| 专属收益 | 允许使用装备与满足职业/元素/知识专属收益条件分别判断 | 不能擅自把收益条件改成基础穿戴禁令，第三方装备没有组件时要适配缺省而非崩溃 |

证据：[TS-009 NeoForge Data Components](https://docs.neoforged.net/docs/1.21.1/items/datacomponents/)；[TS-021 NeoForge Capabilities resolved](https://docs.neoforged.net/docs/1.21.1/inventories/capabilities/)；[TS-114 NeoForge ItemAttributeModifierEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/ItemAttributeModifierEvent.java)；[TS-124 NeoForge LivingEquipmentChangeEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/entity/living/LivingEquipmentChangeEvent.java)；[TS-203 Minecraft 1.21.1映射 AttributeInstance](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/AttributeInstance.html)；[TS-204 Minecraft 1.21.1映射 AttributeModifier](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/AttributeModifier.html)；[TS-214 Minecraft 1.21.1 AttributeModifier operations](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/AttributeModifier$Operation.html)；[TS-227 Minecraft ItemStack](https://mappings.dev/1.21.1/net/minecraft/world/item/ItemStack.html)。后续功能特化/终局法则只保留定义/效果扩展候选，七品质仍Proposed。兼容策略比较原生属性修饰器、自主派生与公开能力桥接，不选具体装备Mod或最终接口。TR-013/015复用，PV-024只是未来计划。

## 职业技能的数据与条件网络

| 概念 | 候选职责 | 不可混淆 |
| --- | --- | --- |
| 初始方向/预设 | 引用已批准方向/初始知识和基础配置 | 初始预设不永久锁职业，不借技术分析补完整名单 |
| 永久学派/隐藏职业/技能 | 稳定ID与个人学习/资格记录，可多项并存 | 已学总量不是当前预算，隐藏职业横向而非必然上位 |
| 核心/专精/激活配置 | 服务端根据当前个人条件投影到有效能力 | 核心一个/隐藏一个的槽关系仍RQ-020；职业六阶不等RPG十阶 |
| 条件组合 | 经验/知识/亲和/试炼引用与技能节点/激活成本 | 达到等级不自动升职业；不额外加新强锁，满级36只候选 |
| 派生效果 | 按配置版本重建来源，脱战切换保留永久记录 | 隐藏/诅咒关联自愿，普通路线不能被缺特殊执行器阻塞 |

证据：[TS-006 NeoForge Codecs](https://docs.neoforged.net/docs/1.21.1/datastorage/codecs/)；[TS-101 NeoForge AttachmentType](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/attachment/AttachmentType.java)；[TS-119 NeoForge IPayloadContext](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/network/handling/IPayloadContext.java)；[TS-125 NeoForge AddReloadListenerEvent](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/src/main/java/net/neoforged/neoforge/event/AddReloadListenerEvent.java)；[TS-203 Minecraft 1.21.1映射 AttributeInstance](https://mappings.dev/1.21.1/net/minecraft/world/entity/ai/attributes/AttributeInstance.html)；[TS-215 Minecraft ResourceLocation](https://mappings.dev/1.21.1/net/minecraft/resources/ResourceLocation.html)。CLASS-007为F4/E0：缺历史职业全集，只有模式/输入校验思路，无法用Codec恢复缺失内容，不认定业务技术路径已核验。SKILL-006也缺节点/成本，虽有结构/条件/预算接口候选及E2基元，仍F4且无法精确验收。AD-02/07、RQ-003/004/016/019/020继续保留，开发当期子集前确认，无需一次完成100级全表。

## 逐功能技术追踪（派生视图）

| 功能ID | 记录位置/子范围ID | 本批候选与边界 | F/E | 来源 | 待确认 |
| --- | --- | --- | --- | --- | --- |
| COMBAT-001 | SUB-COMBAT-001-P06-09-01 | 复用Incoming→盾判定→减伤/Pre→吸收/HP→Post的所核流水；记录输入与实际副作用、来源去重；不默认取消后递归hurt；原版攻击/主动及完美格挡/反制/魔法伤害/控制接口；不覆盖所有第三方路径 | F3/E2 | TS-105；TS-106；TS-107；TS-110；TS-115；TS-135；TS-136；TS-140 | AD-03/07及RQ-003；窗口/反制/控制/伤害公式未定，getBlockedDamage不可未经核验当贡献 |
| COMBAT-002 | SUB-COMBAT-002-P06-09-01 | 复用Incoming→盾判定→减伤/Pre→吸收/HP→Post的所核流水；记录输入与实际副作用、来源去重；不默认取消后递归hurt；原版攻击/主动及完美格挡/反制/魔法伤害/控制接口；不覆盖所有第三方路径 | F3/E2 | TS-105；TS-106；TS-107；TS-110；TS-115；TS-135；TS-136；TS-140 | AD-03/07及RQ-003；窗口/反制/控制/伤害公式未定，getBlockedDamage不可未经核验当贡献 |
| COMBAT-004 | SUB-COMBAT-004-P06-09-01 | 复用Incoming→盾判定→减伤/Pre→吸收/HP→Post的所核流水；记录输入与实际副作用、来源去重；不默认取消后递归hurt；原版攻击/主动及完美格挡/反制/魔法伤害/控制接口；不覆盖所有第三方路径 | F3/E2 | TS-105；TS-106；TS-107；TS-110；TS-115；TS-135；TS-136；TS-140 | AD-03/07及RQ-003；窗口/反制/控制/伤害公式未定，getBlockedDamage不可未经核验当贡献 |
| COMBAT-005 | 主矩阵 | 复用Incoming→盾判定→减伤/Pre→吸收/HP→Post的所核流水；记录输入与实际副作用、来源去重；不默认取消后递归hurt；原版攻击/主动及完美格挡/反制/魔法伤害/控制接口；不覆盖所有第三方路径 | F3/E2 | TS-105；TS-106；TS-107；TS-110；TS-115；TS-135；TS-136；TS-140 | AD-03/07及RQ-003；窗口/反制/控制/伤害公式未定，getBlockedDamage不可未经核验当贡献 |
| COMBAT-006 | SUB-COMBAT-006-P06-09-01 | 复用Incoming→盾判定→减伤/Pre→吸收/HP→Post的所核流水；记录输入与实际副作用、来源去重；不默认取消后递归hurt；原版攻击/主动及完美格挡/反制/魔法伤害/控制接口；不覆盖所有第三方路径 | F3/E2 | TS-105；TS-106；TS-107；TS-110；TS-115；TS-135；TS-136；TS-140 | AD-03/07及RQ-003；窗口/反制/控制/伤害公式未定，getBlockedDamage不可未经核验当贡献 |
| COMBAT-007 | SUB-COMBAT-007-P06-09-01 | 复用Incoming→盾判定→减伤/Pre→吸收/HP→Post的所核流水；记录输入与实际副作用、来源去重；不默认取消后递归hurt；原版攻击/主动及完美格挡/反制/魔法伤害/控制接口；不覆盖所有第三方路径 | F3/E2 | TS-105；TS-106；TS-107；TS-110；TS-115；TS-135；TS-136；TS-140 | AD-03/07及RQ-003；窗口/反制/控制/伤害公式未定，getBlockedDamage不可未经核验当贡献 |
| COMBAT-008 | SUB-COMBAT-008-P06-09-01 | 复用Incoming→盾判定→减伤/Pre→吸收/HP→Post的所核流水；记录输入与实际副作用、来源去重；不默认取消后递归hurt；原版攻击/主动及完美格挡/反制/魔法伤害/控制接口；不覆盖所有第三方路径 | F3/E2 | TS-105；TS-106；TS-107；TS-110；TS-115；TS-135；TS-136；TS-140 | AD-03/07及RQ-003；窗口/反制/控制/伤害公式未定，getBlockedDamage不可未经核验当贡献 |
| COMBAT-009 | SUB-COMBAT-009-P06-09-01 | 复用Incoming→盾判定→减伤/Pre→吸收/HP→Post的所核流水；记录输入与实际副作用、来源去重；不默认取消后递归hurt；原版攻击/主动及完美格挡/反制/魔法伤害/控制接口；不覆盖所有第三方路径 | F3/E2 | TS-105；TS-106；TS-107；TS-110；TS-115；TS-135；TS-136；TS-140 | AD-03/07及RQ-003；窗口/反制/控制/伤害公式未定，getBlockedDamage不可未经核验当贡献 |
| COMBAT-003 | 主矩阵 | 速度/短时移动能力、服务端有界位移与技能动作适配比较；客户端发意图，服务端核状态/碰撞/移动确认，连招引用已有技能；闪避/完美闪避术语边界及职业连招；移动/碰撞/时序仅候选 | F4/E2 | TS-119；TS-140；TS-141；TS-149；TS-211；TS-235 | AD-02/07，RQ-003/004/019；无最终按键、距离、无敌窗、冷却或技能名单；完整移动函数体未核 |
| COMBAT-010 | 主矩阵 | 速度/短时移动能力、服务端有界位移与技能动作适配比较；客户端发意图，服务端核状态/碰撞/移动确认，连招引用已有技能；闪避/完美闪避术语边界及职业连招；移动/碰撞/时序仅候选 | F4/E2 | TS-119；TS-140；TS-141；TS-149；TS-211；TS-235 | AD-02/07，RQ-003/004/019；无最终按键、距离、无敌窗、冷却或技能名单；完整移动函数体未核 |
| EQUIP-001 | 主矩阵 | 物品组件定义/实例+稳定来源属性修饰器或自主派生比较，穿脱/加载重建并只移除自身来源；进阶来源/目标与版本校验；自由装备与专属收益分离；固定词条/替换/指定进阶/套装/法则扩展仅当期子范围 | F4/E2 | TS-009；TS-114；TS-124；TS-203；TS-204；TS-214；TS-227 | RQ-008/AD-10；固定词条和有限重构冲突保留，七品质候选、不随机洗词条/传统强化、不新增基础使用职业锁 |
| EQUIP-002 | 主矩阵 | 物品组件定义/实例+稳定来源属性修饰器或自主派生比较，穿脱/加载重建并只移除自身来源；进阶来源/目标与版本校验；自由装备与专属收益分离；固定词条/替换/指定进阶/套装/法则扩展仅当期子范围 | F4/E2 | TS-009；TS-114；TS-124；TS-203；TS-204；TS-214；TS-227 | RQ-008/AD-10；固定词条和有限重构冲突保留，七品质候选、不随机洗词条/传统强化、不新增基础使用职业锁 |
| EQUIP-003 | 主矩阵 | 物品组件定义/实例+稳定来源属性修饰器或自主派生比较，穿脱/加载重建并只移除自身来源；进阶来源/目标与版本校验；自由装备与专属收益分离；固定词条/替换/指定进阶/套装/法则扩展仅当期子范围 | F4/E2 | TS-009；TS-114；TS-124；TS-203；TS-204；TS-214；TS-227 | RQ-008/AD-10；固定词条和有限重构冲突保留，七品质候选、不随机洗词条/传统强化、不新增基础使用职业锁 |
| EQUIP-004 | 主矩阵 | 物品组件定义/实例+稳定来源属性修饰器或自主派生比较，穿脱/加载重建并只移除自身来源；进阶来源/目标与版本校验；自由装备与专属收益分离；固定词条/替换/指定进阶/套装/法则扩展仅当期子范围 | F4/E2 | TS-009；TS-114；TS-124；TS-203；TS-204；TS-214；TS-227 | RQ-008/AD-10；固定词条和有限重构冲突保留，七品质候选、不随机洗词条/传统强化、不新增基础使用职业锁 |
| EQUIP-005 | 主矩阵 | 物品组件定义/实例+稳定来源属性修饰器或自主派生比较，穿脱/加载重建并只移除自身来源；进阶来源/目标与版本校验；自由装备与专属收益分离；固定词条/替换/指定进阶/套装/法则扩展仅当期子范围 | F4/E2 | TS-009；TS-114；TS-124；TS-203；TS-204；TS-214；TS-227 | RQ-008/AD-10；固定词条和有限重构冲突保留，七品质候选、不随机洗词条/传统强化、不新增基础使用职业锁 |
| EQUIP-006 | 主矩阵 | 物品组件定义/实例+稳定来源属性修饰器或自主派生比较，穿脱/加载重建并只移除自身来源；进阶来源/目标与版本校验；自由装备与专属收益分离；固定词条/替换/指定进阶/套装/法则扩展仅当期子范围 | F4/E2 | TS-009；TS-114；TS-124；TS-203；TS-204；TS-214；TS-227 | RQ-008/AD-10；固定词条和有限重构冲突保留，七品质候选、不随机洗词条/传统强化、不新增基础使用职业锁 |
| EQUIP-007 | 主矩阵 | 物品组件定义/实例+稳定来源属性修饰器或自主派生比较，穿脱/加载重建并只移除自身来源；进阶来源/目标与版本校验；自由装备与专属收益分离；固定词条/替换/指定进阶/套装/法则扩展仅当期子范围 | F4/E2 | TS-009；TS-114；TS-124；TS-203；TS-204；TS-214；TS-227 | RQ-008/AD-10；固定词条和有限重构冲突保留，七品质候选、不随机洗词条/传统强化、不新增基础使用职业锁 |
| EQUIP-008 | 主矩阵 | 物品组件定义/实例+稳定来源属性修饰器或自主派生比较，穿脱/加载重建并只移除自身来源；进阶来源/目标与版本校验；自由装备与专属收益分离；固定词条/替换/指定进阶/套装/法则扩展仅当期子范围 | F4/E2 | TS-009；TS-114；TS-124；TS-203；TS-204；TS-214；TS-227 | RQ-008/AD-10；固定词条和有限重构冲突保留，七品质候选、不随机洗词条/传统强化、不新增基础使用职业锁 |
| EQUIP-009 | 主矩阵 | 物品组件定义/实例+稳定来源属性修饰器或自主派生比较，穿脱/加载重建并只移除自身来源；进阶来源/目标与版本校验；自由装备与专属收益分离；固定词条/替换/指定进阶/套装/法则扩展仅当期子范围 | F4/E2 | TS-009；TS-114；TS-124；TS-203；TS-204；TS-214；TS-227 | RQ-008/AD-10；固定词条和有限重构冲突保留，七品质候选、不随机洗词条/传统强化、不新增基础使用职业锁 |
| CLASS-001 | SUB-CLASS-001-P06-09-01 | 稳定定义ID+个人永久学习/试炼+当前激活配置的条件网络候选；脱战请求整体校验后重建派生来源，职业条件只引用已有知识亲和/试炼；学派/专精/隐藏职业及永久技能与当前配置/预算；不补历史内容 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-125；TS-203；TS-215 | AD-02/07，RQ-003/004/016/019/020；职业六阶/36预算仅候选，核心与隐藏槽关系未明 |
| CLASS-002 | SUB-CLASS-002-P06-09-01 | 稳定定义ID+个人永久学习/试炼+当前激活配置的条件网络候选；脱战请求整体校验后重建派生来源，职业条件只引用已有知识亲和/试炼；学派/专精/隐藏职业及永久技能与当前配置/预算；不补历史内容 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-125；TS-203；TS-215 | AD-02/07，RQ-003/004/016/019/020；职业六阶/36预算仅候选，核心与隐藏槽关系未明 |
| CLASS-003 | SUB-CLASS-003-P06-09-01 | 稳定定义ID+个人永久学习/试炼+当前激活配置的条件网络候选；脱战请求整体校验后重建派生来源，职业条件只引用已有知识亲和/试炼；学派/专精/隐藏职业及永久技能与当前配置/预算；不补历史内容 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-125；TS-203；TS-215 | AD-02/07，RQ-003/004/016/019/020；职业六阶/36预算仅候选，核心与隐藏槽关系未明 |
| CLASS-004 | 主矩阵 | 稳定定义ID+个人永久学习/试炼+当前激活配置的条件网络候选；脱战请求整体校验后重建派生来源，职业条件只引用已有知识亲和/试炼；学派/专精/隐藏职业及永久技能与当前配置/预算；不补历史内容 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-125；TS-203；TS-215 | AD-02/07，RQ-003/004/016/019/020；职业六阶/36预算仅候选，核心与隐藏槽关系未明 |
| CLASS-005 | 主矩阵 | 稳定定义ID+个人永久学习/试炼+当前激活配置的条件网络候选；脱战请求整体校验后重建派生来源，职业条件只引用已有知识亲和/试炼；学派/专精/隐藏职业及永久技能与当前配置/预算；不补历史内容 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-125；TS-203；TS-215 | AD-02/07，RQ-003/004/016/019/020；职业六阶/36预算仅候选，核心与隐藏槽关系未明 |
| CLASS-006 | 主矩阵 | 稳定定义ID+个人永久学习/试炼+当前激活配置的条件网络候选；脱战请求整体校验后重建派生来源，职业条件只引用已有知识亲和/试炼；学派/专精/隐藏职业及永久技能与当前配置/预算；不补历史内容 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-125；TS-203；TS-215 | AD-02/07，RQ-003/004/016/019/020；职业六阶/36预算仅候选，核心与隐藏槽关系未明 |
| CLASS-008 | 主矩阵 | 稳定定义ID+个人永久学习/试炼+当前激活配置的条件网络候选；脱战请求整体校验后重建派生来源，职业条件只引用已有知识亲和/试炼；学派/专精/隐藏职业及永久技能与当前配置/预算；不补历史内容 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-125；TS-203；TS-215 | AD-02/07，RQ-003/004/016/019/020；职业六阶/36预算仅候选，核心与隐藏槽关系未明 |
| SKILL-001 | SUB-SKILL-001-P06-09-01 | 稳定定义ID+个人永久学习/试炼+当前激活配置的条件网络候选；脱战请求整体校验后重建派生来源，职业条件只引用已有知识亲和/试炼；学派/专精/隐藏职业及永久技能与当前配置/预算；不补历史内容 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-125；TS-203；TS-215 | AD-02/07，RQ-003/004/016/019/020；职业六阶/36预算仅候选，核心与隐藏槽关系未明 |
| SKILL-002 | SUB-SKILL-002-P06-09-01 | 稳定定义ID+个人永久学习/试炼+当前激活配置的条件网络候选；脱战请求整体校验后重建派生来源，职业条件只引用已有知识亲和/试炼；学派/专精/隐藏职业及永久技能与当前配置/预算；不补历史内容 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-125；TS-203；TS-215 | AD-02/07，RQ-003/004/016/019/020；职业六阶/36预算仅候选，核心与隐藏槽关系未明 |
| SKILL-003 | SUB-SKILL-003-P06-09-01 | 稳定定义ID+个人永久学习/试炼+当前激活配置的条件网络候选；脱战请求整体校验后重建派生来源，职业条件只引用已有知识亲和/试炼；学派/专精/隐藏职业及永久技能与当前配置/预算；不补历史内容 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-125；TS-203；TS-215 | AD-02/07，RQ-003/004/016/019/020；职业六阶/36预算仅候选，核心与隐藏槽关系未明 |
| SKILL-004 | SUB-SKILL-004-P06-09-01 | 稳定定义ID+个人永久学习/试炼+当前激活配置的条件网络候选；脱战请求整体校验后重建派生来源，职业条件只引用已有知识亲和/试炼；学派/专精/隐藏职业及永久技能与当前配置/预算；不补历史内容 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-125；TS-203；TS-215 | AD-02/07，RQ-003/004/016/019/020；职业六阶/36预算仅候选，核心与隐藏槽关系未明 |
| SKILL-005 | 主矩阵 | 稳定定义ID+个人永久学习/试炼+当前激活配置的条件网络候选；脱战请求整体校验后重建派生来源，职业条件只引用已有知识亲和/试炼；学派/专精/隐藏职业及永久技能与当前配置/预算；不补历史内容 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-125；TS-203；TS-215 | AD-02/07，RQ-003/004/016/019/020；职业六阶/36预算仅候选，核心与隐藏槽关系未明 |
| SKILL-006 | 主矩阵 | 稳定定义ID+个人永久学习/试炼+当前激活配置的条件网络候选；脱战请求整体校验后重建派生来源，职业条件只引用已有知识亲和/试炼；学派/专精/隐藏职业及永久技能与当前配置/预算；不补历史内容 | F4/E2 | TS-006；TS-101；TS-103；TS-119；TS-125；TS-203；TS-215 | AD-02/07，RQ-003/004/016/019/020；职业六阶/36预算仅候选，核心与隐藏槽关系未明 |
| CLASS-007 | 主矩阵 | 结构化候选登记与缺失内容阻塞记录；序列化API不能恢复历史名单，本项不以保存能力宣称已核验业务技术路径；正式职业全集缺历史；仅研究缺失ID/候选隔离/导入校验边界 | F4/E0 | TS-006；TS-215 | RQ-004/016；无正式全集，需负责人提供或确认既有资料；不补造职业 |
| ATTR-003 | SUB-ATTR-003-P06-09-01 | 复用P06-04/05派生/资源边界，候选统一检查战斗状态和配置版本；HP/MP/承载不从客户端或有效值反写永久值；脱战重配与共享承载/当前资源/元素配置/连招接口补充 | F4/E2 | TS-101；TS-119；TS-203；TS-205；TS-212 | AD-03/07，RQ-019；脱战时间和容量变化当前资源处理未定，无独立体力 |
| ATTR-004 | SUB-ATTR-004-P06-09-01 | 复用P06-04/05派生/资源边界，候选统一检查战斗状态和配置版本；HP/MP/承载不从客户端或有效值反写永久值；脱战重配与共享承载/当前资源/元素配置/连招接口补充 | F4/E2 | TS-101；TS-119；TS-203；TS-205；TS-212 | AD-03/07，RQ-019；脱战时间和容量变化当前资源处理未定，无独立体力 |
| ATTR-005 | SUB-ATTR-005-P06-09-01 | 复用P06-04/05派生/资源边界，候选统一检查战斗状态和配置版本；HP/MP/承载不从客户端或有效值反写永久值；脱战重配与共享承载/当前资源/元素配置/连招接口补充 | F4/E2 | TS-101；TS-119；TS-203；TS-205；TS-212 | AD-03/07，RQ-019；脱战时间和容量变化当前资源处理未定，无独立体力 |
| ELEMENT-005 | SUB-ELEMENT-005-P06-09-01 | 复用P06-04/05派生/资源边界，候选统一检查战斗状态和配置版本；HP/MP/承载不从客户端或有效值反写永久值；脱战重配与共享承载/当前资源/元素配置/连招接口补充 | F4/E2 | TS-101；TS-119；TS-203；TS-205；TS-212 | AD-03/07，RQ-019；脱战时间和容量变化当前资源处理未定，无独立体力 |
| MAGIC-001 | SUB-MAGIC-001-P06-09-01 | 复用P06-04/05派生/资源边界，候选统一检查战斗状态和配置版本；HP/MP/承载不从客户端或有效值反写永久值；脱战重配与共享承载/当前资源/元素配置/连招接口补充 | F4/E2 | TS-101；TS-119；TS-203；TS-205；TS-212 | AD-03/07，RQ-019；脱战时间和容量变化当前资源处理未定，无独立体力 |
| SPELL-014 | SUB-SPELL-014-P06-09-01 | 复用P06-04/05派生/资源边界，候选统一检查战斗状态和配置版本；HP/MP/承载不从客户端或有效值反写永久值；脱战重配与共享承载/当前资源/元素配置/连招接口补充 | F4/E2 | TS-101；TS-119；TS-203；TS-205；TS-212 | AD-03/07，RQ-019；脱战时间和容量变化当前资源处理未定，无独立体力 |
## P06最终整合的当前职责边界

P06技术研究资料V0.4｜2026-12-16 14:55:12 +08:00｜GDD V1.1/需求V1.4保持｜P06-13/14资料整合与静态核验，未原型/游戏验证

本轮用户§3/4明确的后续实现归属约束：整合包提供完整魔法RPG体验；原创Mod重点负责RPG成长、突破、原创属性、元素魔力、法术创造与执行、研究、职业技能、仪式、诅咒契约禁忌、原创战斗规则和永久数据。通用格挡/闪避/招架、通用近战动作、攻击动画、武器连招及通用动作状态机优先第三方复用，原创Mod研究兼容层接收可靠行为并触发原创效果。该方向已由本轮明确提出，不再作为“是否优先第三方”的未决问题；具体功能归属、API、适配及Java模块尚未确定，P07未执行。

原整合包193项需求与88项Alpha子范围不删改。通用防御/位移动作与原创魔法防御、魔法位移、魔法反击必须分开辨认；第三方优先不意味着删除原创能力或把它们交给同一通用状态机。原自主通用动作路径只保留历史/备用研究，不能默认进入原创开发清单，也未自动授权启动备用实现。尚无具体第三方候选，不能凭NeoForge基元或方法名推定某Mod接口/事件/许可状态。本轮未检索或筛选任何具体Mod。
原章节中的CB-B等自主通用动作路径与相关位移候选保留为历史/备用，不是当前默认原创开发方向。当前重点为原创RPG属性、魔法/元素伤害、反应、职业技能效果、战斗状态与原版/第三方动作、装备、Boss兼容。D1/D2是原创伤害责任比较，不能据此默认接管全部原版/第三方伤害。PV-011/023/026的当前分支前置见PrototypeValidationPlan与P06-13；未执行。
