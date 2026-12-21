# 22模块当前职责与依赖

V0.3｜2026-12-18T14:55:53+08:00｜P09第三批架构分析，未运行验证，待本批审核。

原102活动边和1退役边端点/编号保持。本轮登记活动边Accepted是架构方向，不是实现验证；P09-09～12未新建模块/边。AM-010/011/012/013/014/015细化，017窄用例协调不吞域规则，020平台及021可选兼容。

## AM-001 公共值类型与端口契约

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-001 |
| ModuleName | 公共值类型与端口契约 |
| CoreResponsibility | 身份/稳定ID/拒绝原因/只读值/时钟端口，保持小而稳定 |
| NotResponsibility | 不放全局服务定位器、成长公式或玩家大对象 |
| OwnedData | 公共值协议；无业务权威余额 |
| PublicInterfaces | typed query/result/actor context |
| Dependencies |  |
| Dependents | AM-002;AM-003;AM-004;AM-005;AM-006;AM-007;AM-008;AM-009;AM-010;AM-011;AM-012;AM-013;AM-014;AM-015;AM-016;AM-017;AM-018;AM-019;AM-020;AM-021;AM-022 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements |  |
| CollaboratingRequirements |  |
| AlphaDelivery | 协作/跨领域基础或后续边界；不新增Alpha功能 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks |  |
| Prototypes |  |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-002 定义与规则快照

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-002 |
| ModuleName | 定义与规则快照 |
| CoreResponsibility | 发布经校验的曲线/元素/符文/知识定义不可变快照；域语义由各所有者验证 |
| NotResponsibility | 不凭默认值批准曲线，不管理玩家永久成长 |
| OwnedData | 定义版本及已验证只读快照 |
| PublicInterfaces | definition query / validate candidate snapshot；本批接口详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001 |
| Dependents | AM-003;AM-004;AM-005;AM-006;AM-007;AM-008;AM-009;AM-010;AM-011;AM-012;AM-013;AM-014;AM-015;AM-016;AM-017;AM-019;AM-020;AM-022 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements |  |
| CollaboratingRequirements |  |
| AlphaDelivery | 协作/跨领域基础或后续边界；不新增Alpha功能 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks |  |
| Prototypes |  |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-003 玩家档案与持久化端口

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-003 |
| ModuleName | 玩家档案与持久化端口 |
| CoreResponsibility | 保障数据载体/版本/恢复门闩；不替代AM004～009的业务所有权 |
| NotResponsibility | 不拥有各域业务余额，不提供任意字段写入 |
| OwnedData | 档案元数据/加载门闩；业务域值由各域所有者拥有 |
| PublicInterfaces | profile query / scoped repository ports / migration gate；本批接口详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002 |
| Dependents | AM-004;AM-005;AM-006;AM-007;AM-008;AM-009;AM-010;AM-011;AM-013;AM-014;AM-015;AM-016;AM-017;AM-018;AM-020;AM-022 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | PLAYER-001;PLAYER-002;PLAYER-003;PLAYER-005;MULTI-002;MULTI-009 |
| CollaboratingRequirements | CORE-001;CORE-002;CORE-003;CORE-004;CORE-005;CORE-006;CORE-007;PLAYER-004;ATTR-001;ATTR-002;ATTR-003;ATTR-004;ATTR-005;ATTR-006;ATTR-007;ATTR-008;LEVEL-001;LEVEL-002;LEVEL-003;LEVEL-004;LEVEL-005;LEVEL-006;LEVEL-007;RITUAL-001;RITUAL-002;RITUAL-003;RITUAL-004;RITUAL-005;RITUAL-006;RITUAL-007;RITUAL-008;RITUAL-009;RITUAL-010;RITUAL-011;RITUAL-012;ELEMENT-001;ELEMENT-002;ELEMENT-003;ELEMENT-004;ELEMENT-005;ELEMENT-006;ELEMENT-007;ELEMENT-008;ELEMENT-009;ELEMENT-010;ELEMENT-011;ELEMENT-012;CLASS-001;CLASS-002;CLASS-003;CLASS-004;CLASS-005;CLASS-006;CLASS-007;CLASS-008;SKILL-001;SKILL-002;SKILL-003;SKILL-004;SKILL-005;SKILL-006;MAGIC-001;MAGIC-002;MAGIC-003;MAGIC-004;MAGIC-005;MAGIC-006;MAGIC-007;SPELL-001;SPELL-002;SPELL-003;SPELL-004;SPELL-005;SPELL-006;SPELL-007;SPELL-008;SPELL-009;SPELL-010;SPELL-011;SPELL-012;SPELL-013;SPELL-014;SPELL-015;SPELL-016;SPELL-017;SPELL-018;RESEARCH-001;RESEARCH-002;RESEARCH-003;RESEARCH-004;RESEARCH-005;RESEARCH-006;RESEARCH-007;RESEARCH-008;RESEARCH-009;RESEARCH-010;RESEARCH-011;RESEARCH-012;RESEARCH-013;RESEARCH-014;RESEARCH-015;CURSE-001;CURSE-002;CURSE-003;CURSE-004;CURSE-005;CURSE-006;CURSE-007;CURSE-008;CURSE-009;CURSE-010;CURSE-011;CURSE-012;CURSE-013;CONTRACT-001;CONTRACT-002;CONTRACT-003;CONTRACT-004;CONTRACT-005;CONTRACT-006;CONTRACT-007;CONTRACT-008;CONTRACT-009;CONTRACT-010;CONTRACT-011;CONTRACT-012;CONTRACT-013;CONTRACT-014;CONTRACT-015;COMBAT-001;COMBAT-002;COMBAT-003;COMBAT-004;COMBAT-005;COMBAT-006;COMBAT-007;COMBAT-008;COMBAT-009;COMBAT-010;EQUIP-001;EQUIP-002;EQUIP-003;EQUIP-004;EQUIP-005;EQUIP-006;EQUIP-007;EQUIP-008;EQUIP-009;WORLD-001;WORLD-002;WORLD-003;WORLD-004;WORLD-005;WORLD-006;WORLD-007;WORLD-008;WORLD-009;WORLD-010;WORLD-011;WORLD-012;WORLD-013;WORLD-014;WORLD-015;WORLD-016;WORLD-017;WORLD-018;WORLD-019;WORLD-020;BOSS-001;BOSS-002;BOSS-003;BOSS-004;BOSS-005;BOSS-006;BOSS-007;BOSS-008;BOSS-009;BOSS-010;MULTI-001;MULTI-003;MULTI-004;MULTI-005;MULTI-006;MULTI-007;MULTI-008;MULTI-010;MULTI-011 |
| AlphaDelivery | PLAYER-001;PLAYER-002;PLAYER-003;PLAYER-005 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-001;TR-003;TR-006;TR-010;TR-012;TR-018;TR-022;TR-026;TR-002;TR-004;TR-005;TR-021;TR-029;TR-011;TR-016;TR-020;TR-023;TR-024;TR-030;TR-031;TR-017;TR-007;TR-013;TR-015;TR-014;TR-025;TR-009;TR-008;TR-019;TR-028;TR-027 |
| Prototypes | PV-001;PV-007;PV-008;PV-014;PV-020;PV-026;PV-002;PV-009;PV-028;PV-013;PV-019;PV-022;PV-029;PV-030;PV-031;PV-012;PV-003;PV-010;PV-011;PV-023;PV-024;PV-018;PV-004;PV-006;PV-005;PV-017;PV-015;PV-016;PV-025;PV-027;PV-021 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-004 等级成长

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-004 |
| ModuleName | 等级成长 |
| CoreResponsibility | 等级、RPG经验、任务待结算池和曲线业务语义；不拥有阶段/资格或原版XP |
| NotResponsibility | 不管理原版XP死亡损失，不自定曲线或实现仪式实体 |
| OwnedData | RPG成长与待结算经验 |
| PublicInterfaces | growth query / preview conversion / apply validated growth；本批接口详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-003 |
| Dependents | AM-005;AM-014;AM-017 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | CORE-004;CORE-005;LEVEL-001;LEVEL-002;LEVEL-003;LEVEL-004;LEVEL-005;LEVEL-006;LEVEL-007 |
| CollaboratingRequirements |  |
| AlphaDelivery | CORE-004;CORE-005;LEVEL-001;LEVEL-002;LEVEL-003;LEVEL-004;LEVEL-006 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-001;TR-006;TR-010;TR-012;TR-018;TR-022;TR-026;TR-007;TR-011;TR-003;TR-009;TR-008;TR-002;TR-004;TR-005;TR-016;TR-020;TR-021;TR-023;TR-024;TR-029;TR-030;TR-031 |
| Prototypes | PV-001;PV-007;PV-008;PV-014;PV-026;PV-003;PV-004;PV-006;PV-005;PV-002;PV-009;PV-013;PV-019;PV-022;PV-028;PV-029;PV-030;PV-031 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-005 属性计算与分配

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-005 |
| ModuleName | 属性计算与分配 |
| CoreResponsibility | 六属性来源/分配/派生及稳定修饰器贡献；逐属性声明原版桥接方向 |
| NotResponsibility | 不拥有装备/职业数据，不持久化第二份最终攻击力 |
| OwnedData | 属性分配权威；派生缓存非权威 |
| PublicInterfaces | attribute query / reallocate command / contribution inputs；本批接口详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-003;AM-004 |
| Dependents | AM-006;AM-007;AM-010;AM-011;AM-012;AM-017 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | ATTR-001;ATTR-002;ATTR-003;ATTR-004;ATTR-005;ATTR-006;ATTR-007;ATTR-008 |
| CollaboratingRequirements |  |
| AlphaDelivery | ATTR-001;ATTR-002;ATTR-003;ATTR-004 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-013;TR-015;TR-017;TR-010;TR-014;TR-025;TR-016;TR-001;TR-011;TR-012;TR-020;TR-021;TR-023;TR-024;TR-030;TR-031 |
| Prototypes | PV-010;PV-012;PV-011;PV-023;PV-024;PV-018;PV-013;PV-019;PV-022;PV-029;PV-030;PV-031 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-006 魔力资源

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-006 |
| ModuleName | 魔力资源 |
| CoreResponsibility | 当前MP唯一写入者；可用量/预留/实际扣除/恢复/最大MP协调 |
| NotResponsibility | 不增加独立体力或MP-FE，不选死亡恢复数值 |
| OwnedData | 当前MP及资源版本 |
| PublicInterfaces | resource query / reserve-validate-apply intent；本批接口详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-003;AM-005;AM-015 |
| Dependents | AM-008;AM-012;AM-014;AM-016;AM-017 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | MAGIC-001;MAGIC-002;MAGIC-003;MAGIC-006;MAGIC-007 |
| CollaboratingRequirements |  |
| AlphaDelivery | MAGIC-001;MAGIC-002 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-002;TR-004;TR-005;TR-006;TR-010;TR-013;TR-015;TR-016;TR-017;TR-021;TR-029;TR-014;TR-019;TR-020;TR-023;TR-001;TR-011;TR-012;TR-024;TR-030;TR-031 |
| Prototypes | PV-002;PV-007;PV-008;PV-009;PV-010;PV-012;PV-018;PV-023;PV-024;PV-028;PV-016;PV-017;PV-013;PV-019;PV-022;PV-029;PV-030;PV-031 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-007 元素与反应

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-007 |
| ModuleName | 元素与反应 |
| CoreResponsibility | 十二元素/亲和/主副专精、受限反应及附着语义；只读环境/知识 |
| NotResponsibility | 不编造配方/公式，不直接扣技能或原版经验 |
| OwnedData | 永久亲和/专精；反应实例临时 |
| PublicInterfaces | affinity query / reaction evaluation；本批接口详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-003;AM-005;AM-009;AM-015 |
| Dependents | AM-008;AM-012;AM-016;AM-017 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | ELEMENT-001;ELEMENT-002;ELEMENT-003;ELEMENT-004;ELEMENT-005;ELEMENT-006;ELEMENT-007;ELEMENT-008;ELEMENT-009;ELEMENT-010;ELEMENT-011;ELEMENT-012 |
| CollaboratingRequirements |  |
| AlphaDelivery | ELEMENT-001;ELEMENT-002;ELEMENT-004;ELEMENT-005;ELEMENT-006;ELEMENT-007 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-012;TR-023;TR-002;TR-006;TR-017;TR-004;TR-022;TR-003;TR-016;TR-010;TR-013;TR-015;TR-014;TR-019;TR-020 |
| Prototypes | PV-015;PV-002;PV-009;PV-008;PV-017;PV-020;PV-012;PV-023;PV-024;PV-011;PV-016;PV-018 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-008 法术定义与执行

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-008 |
| ModuleName | 法术定义与执行 |
| CoreResponsibility | 统一法术/符文节点定义、结构化有界计划、施法实例/快捷栏/熟练度关联 |
| NotResponsibility | 不新增施法类型，不把表现缓存当真实伤害 |
| OwnedData | 个人法术和配置；执行实例临时 |
| PublicInterfaces | validate spell / request cast / execution plan；本批接口详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-003;AM-006;AM-007;AM-009 |
| Dependents | AM-016;AM-017 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | SPELL-001;SPELL-002;SPELL-003;SPELL-004;SPELL-005;SPELL-006;SPELL-007;SPELL-008;SPELL-009;SPELL-010;SPELL-011;SPELL-012;SPELL-013;SPELL-014;SPELL-015;SPELL-016;SPELL-017;SPELL-018 |
| CollaboratingRequirements |  |
| AlphaDelivery | SPELL-001;SPELL-002;SPELL-003;SPELL-004;SPELL-005;SPELL-006;SPELL-007;SPELL-016 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-003;TR-006;TR-012;TR-016;TR-020;TR-023;TR-002;TR-004;TR-005;TR-010;TR-021;TR-022;TR-029;TR-001;TR-011;TR-024;TR-030;TR-031;TR-017;TR-013;TR-014;TR-015;TR-019;TR-025 |
| Prototypes | PV-002;PV-008;PV-009;PV-017;PV-018;PV-007;PV-020;PV-028;PV-013;PV-019;PV-022;PV-029;PV-030;PV-031;PV-011;PV-012;PV-016;PV-023;PV-024 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-009 研究与知识

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-009 |
| ModuleName | 研究与知识 |
| CoreResponsibility | 开放知识网络、证据/实验/个人验证/永久解锁；不直接执行法术 |
| NotResponsibility | 不随机失败，不把团队资料当个人能力解锁 |
| OwnedData | 永久知识及研究进度 |
| PublicInterfaces | knowledge query / validate evidence / unlock intent；本批接口详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-003;AM-015 |
| Dependents | AM-007;AM-008;AM-010;AM-017 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | RESEARCH-001;RESEARCH-002;RESEARCH-003;RESEARCH-004;RESEARCH-005;RESEARCH-006;RESEARCH-007;RESEARCH-008;RESEARCH-009;RESEARCH-010;RESEARCH-011;RESEARCH-012;RESEARCH-013;RESEARCH-014;RESEARCH-015;MULTI-003;MULTI-004 |
| CollaboratingRequirements |  |
| AlphaDelivery | RESEARCH-001;RESEARCH-002;RESEARCH-004;RESEARCH-005;RESEARCH-007;RESEARCH-008;RESEARCH-009;RESEARCH-012 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-001;TR-010;TR-011;TR-012;TR-016;TR-020;TR-021;TR-022;TR-023;TR-024;TR-030;TR-031;TR-006;TR-026;TR-002;TR-003;TR-004;TR-005;TR-029;TR-028 |
| Prototypes | PV-013;PV-019;PV-020;PV-022;PV-029;PV-030;PV-031;PV-007;PV-008;PV-026;PV-002;PV-009;PV-028;PV-017;PV-014;PV-021;PV-027 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-010 职业与技能

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-010 |
| ModuleName | 职业与技能 |
| CoreResponsibility | 职业/技能定义、永久学习与当前激活/预算、试炼事实；查询与受控配置计划 |
| NotResponsibility | 不新增职业/预算，不直接改属性来源表 |
| OwnedData | PDD-008/009永久学习与激活配置；不拥有他域资源 |
| PublicInterfaces | loadout query / learn / reconfigure intent；第三批详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-003;AM-005;AM-009 |
| Dependents | AM-012;AM-017 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | CLASS-001;CLASS-002;CLASS-003;CLASS-004;CLASS-005;CLASS-006;CLASS-007;CLASS-008;SKILL-001;SKILL-002;SKILL-003;SKILL-004;SKILL-005;SKILL-006 |
| CollaboratingRequirements |  |
| AlphaDelivery | CLASS-001;CLASS-002;SKILL-001;SKILL-002;SKILL-003;SKILL-004 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-002;TR-003;TR-004;TR-006;TR-012;TR-013;TR-015;TR-016;TR-017;TR-010;TR-014;TR-019;TR-020;TR-022;TR-001;TR-011;TR-021;TR-023;TR-024;TR-030;TR-031;TR-025 |
| Prototypes | PV-002;PV-008;PV-009;PV-012;PV-020;PV-024;PV-016;PV-018;PV-017;PV-013;PV-019;PV-022;PV-029;PV-030;PV-031;PV-011;PV-023 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-011 装备与物品语义

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-011 |
| ModuleName | 装备与物品语义 |
| CoreResponsibility | 物品语义/固定词条/套装/装备进阶计划、稳定贡献来源 |
| NotResponsibility | 不自研通用动画，不拥有原版ItemStack序列化 |
| OwnedData | 原创物品定义语义/组件值；原生持有由平台，不重复拥有玩家属性 |
| PublicInterfaces | equipment query / contribution snapshot；第三批详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-003;AM-005 |
| Dependents | AM-012;AM-017 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | EQUIP-001;EQUIP-002;EQUIP-003;EQUIP-004;EQUIP-005;EQUIP-006;EQUIP-007;EQUIP-008;EQUIP-009 |
| CollaboratingRequirements |  |
| AlphaDelivery | EQUIP-001;EQUIP-002;EQUIP-003 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-002;TR-004;TR-005;TR-006;TR-010;TR-012;TR-013;TR-014;TR-015;TR-017;TR-021;TR-025;TR-029 |
| Prototypes | PV-002;PV-007;PV-008;PV-009;PV-010;PV-011;PV-023;PV-024;PV-028 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-012 战斗与伤害

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-012 |
| ModuleName | 战斗与伤害 |
| CoreResponsibility | 统一原创伤害/治疗/护盾/韧性/控制与战斗状态；接纳可靠事实 |
| NotResponsibility | 不实现通用格挡闪避状态机，不按按键或动画奖励 |
| OwnedData | 战斗/控制及护盾运行态；领域伤害事实，不接管通用动作框架 |
| PublicInterfaces | resolve combat intent / combat query；本批接口详CoreBusinessInterfaceMatrix；第三批详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-005;AM-006;AM-007;AM-010;AM-011 |
| Dependents | AM-017;AM-021 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | COMBAT-001;COMBAT-002;COMBAT-003;COMBAT-004;COMBAT-005;COMBAT-006;COMBAT-007;COMBAT-008;COMBAT-009;COMBAT-010;MULTI-007 |
| CollaboratingRequirements |  |
| AlphaDelivery | COMBAT-001;COMBAT-002;COMBAT-003;COMBAT-004;COMBAT-005;COMBAT-006;COMBAT-009 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-013;TR-014;TR-015;TR-016;TR-017;TR-025;TR-028;TR-006;TR-005;TR-010;TR-029 |
| Prototypes | PV-010;PV-011;PV-013;PV-023;PV-024;PV-012;PV-009;PV-014;PV-027;PV-028 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-013 挑战资格与奖励事实

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-013 |
| ModuleName | 挑战资格与奖励事实 |
| CoreResponsibility | 统一挑战/参与事实、个人资格/奖励权益与保底来源 |
| NotResponsibility | 不以第三方任务团队状态授予所有个人资格 |
| OwnedData | PDD-003/013个人资格与挑战/保底事实；不拥有阶段或物品余额 |
| PublicInterfaces | qualifications query / record validated challenge；第三批详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-003 |
| Dependents | AM-014;AM-017;AM-021 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | BOSS-002;BOSS-003;BOSS-004;BOSS-005;BOSS-007;BOSS-008;BOSS-009;BOSS-010;MULTI-005;MULTI-006 |
| CollaboratingRequirements |  |
| AlphaDelivery | BOSS-002;BOSS-003;BOSS-004;BOSS-005;BOSS-007;BOSS-008;BOSS-010 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-002;TR-004;TR-005;TR-006;TR-009;TR-010;TR-012;TR-021;TR-024;TR-026;TR-028;TR-029;TR-016;TR-022 |
| Prototypes | PV-002;PV-007;PV-008;PV-009;PV-022;PV-026;PV-027;PV-028;PV-014 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-014 仪式与阶段突破

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-014 |
| ModuleName | 仪式与阶段突破 |
| CoreResponsibility | 仪式设施/条件/计划与路线化突破；仅成功仪式提交阶段 |
| NotResponsibility | 不自定倍率，不用单线程冒充磁盘原子事务 |
| OwnedData | PDD-021突破/阶段状态；条件定义；不以Boss死亡直接开阶 |
| PublicInterfaces | preview ritual / propose breakthrough plan；第三批详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-003;AM-004;AM-006;AM-013 |
| Dependents | AM-017 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | RITUAL-001;RITUAL-002;RITUAL-003;RITUAL-004;RITUAL-005;RITUAL-006;RITUAL-007;RITUAL-008;RITUAL-009;RITUAL-010;RITUAL-011;RITUAL-012;BOSS-001;BOSS-006 |
| CollaboratingRequirements |  |
| AlphaDelivery | RITUAL-001;RITUAL-002;RITUAL-003;RITUAL-004;RITUAL-005;RITUAL-006;RITUAL-007;RITUAL-008;RITUAL-009;RITUAL-010;RITUAL-012;BOSS-001 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-001;TR-002;TR-004;TR-005;TR-006;TR-007;TR-008;TR-009;TR-010;TR-011;TR-012;TR-016;TR-020;TR-021;TR-023;TR-024;TR-029;TR-030;TR-031;TR-022;TR-026;TR-028 |
| Prototypes | PV-002;PV-003;PV-004;PV-005;PV-007;PV-008;PV-009;PV-013;PV-019;PV-022;PV-028;PV-029;PV-030;PV-031;PV-001;PV-026;PV-017;PV-020;PV-027 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-015 世界与环境

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-015 |
| ModuleName | 世界与环境 |
| CoreResponsibility | 世界环境/已发现区域/可信探索及共享索引 |
| NotResponsibility | 不强制寻节点，不实现Alex六维度或新NPC体系 |
| OwnedData | PDD-018共享规则引用；个人探索来源按批准归属，不吞个人知识 |
| PublicInterfaces | environment query / permission checked world intent；本批接口详CoreBusinessInterfaceMatrix；第三批详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-003 |
| Dependents | AM-006;AM-007;AM-009;AM-017 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | MAGIC-004;MAGIC-005;WORLD-001;WORLD-002;WORLD-003;WORLD-004;WORLD-005;WORLD-006;WORLD-007;WORLD-008;WORLD-009;WORLD-010;WORLD-011;WORLD-012;WORLD-013;WORLD-014;WORLD-015;WORLD-016;WORLD-017;WORLD-018;WORLD-019;WORLD-020;MULTI-011 |
| CollaboratingRequirements |  |
| AlphaDelivery | MAGIC-004;MAGIC-005;WORLD-001;WORLD-002;WORLD-004;WORLD-007;WORLD-008;WORLD-009;WORLD-010 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-001;TR-010;TR-011;TR-012;TR-016;TR-020;TR-021;TR-023;TR-024;TR-030;TR-031;TR-027;TR-006;TR-022;TR-005;TR-028;TR-029 |
| Prototypes | PV-013;PV-019;PV-022;PV-029;PV-030;PV-031;PV-020;PV-025;PV-015;PV-028;PV-009;PV-014;PV-027 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-016 诅咒契约禁忌扩展

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-016 |
| ModuleName | 诅咒契约禁忌扩展 |
| CoreResponsibility | 隔离可选特殊力量数据和入口 |
| NotResponsibility | 不成为普通成长必需，不提前展开完整系统 |
| OwnedData | 可选诅咒/契约/代偿状态，后续启用 |
| PublicInterfaces | optional special-power ports |
| Dependencies | AM-001;AM-002;AM-003;AM-006;AM-007;AM-008 |
| Dependents | AM-017 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | CURSE-001;CURSE-002;CURSE-003;CURSE-004;CURSE-005;CURSE-006;CURSE-007;CURSE-008;CURSE-009;CURSE-010;CURSE-011;CURSE-012;CURSE-013;CONTRACT-001;CONTRACT-002;CONTRACT-003;CONTRACT-004;CONTRACT-005;CONTRACT-006;CONTRACT-007;CONTRACT-008;CONTRACT-009;CONTRACT-010;CONTRACT-011;CONTRACT-012;CONTRACT-013;CONTRACT-014;CONTRACT-015 |
| CollaboratingRequirements |  |
| AlphaDelivery | 协作/跨领域基础或后续边界；不新增Alpha功能 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-002;TR-012;TR-013;TR-017;TR-030;TR-005;TR-006;TR-010;TR-031;TR-020;TR-021 |
| Prototypes | PV-008;PV-024;PV-030;PV-031;PV-018 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-017 业务用例与一致性协调

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-017 |
| ModuleName | 业务用例与一致性协调 |
| CoreResponsibility | 显式窄用例协调、操作来源与恢复；域规则留各自所有者 |
| NotResponsibility | 不吞并域规则、不任意写所有字段、不建立通用分布式事务平台 |
| OwnedData | PDD-014幂等/恢复账；不拥有等级/资格/物品第二副本 |
| PublicInterfaces | execute controlled use case / recover operation；本批接口详CoreBusinessInterfaceMatrix；第三批详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-003;AM-004;AM-005;AM-006;AM-007;AM-008;AM-009;AM-010;AM-011;AM-012;AM-013;AM-014;AM-015;AM-016 |
| Dependents | AM-018;AM-020;AM-021;AM-022 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | MULTI-010 |
| CollaboratingRequirements | CORE-001;CORE-002;CORE-003;CORE-004;CORE-005;CORE-006;CORE-007;PLAYER-001;PLAYER-002;PLAYER-003;PLAYER-004;PLAYER-005;ATTR-001;ATTR-002;ATTR-003;ATTR-004;ATTR-005;ATTR-006;ATTR-007;ATTR-008;LEVEL-001;LEVEL-002;LEVEL-003;LEVEL-004;LEVEL-005;LEVEL-006;LEVEL-007;RITUAL-001;RITUAL-002;RITUAL-003;RITUAL-004;RITUAL-005;RITUAL-006;RITUAL-007;RITUAL-008;RITUAL-009;RITUAL-010;RITUAL-011;RITUAL-012;ELEMENT-001;ELEMENT-002;ELEMENT-003;ELEMENT-004;ELEMENT-005;ELEMENT-006;ELEMENT-007;ELEMENT-008;ELEMENT-009;ELEMENT-010;ELEMENT-011;ELEMENT-012;CLASS-001;CLASS-002;CLASS-003;CLASS-004;CLASS-005;CLASS-006;CLASS-007;CLASS-008;SKILL-001;SKILL-002;SKILL-003;SKILL-004;SKILL-005;SKILL-006;MAGIC-001;MAGIC-002;MAGIC-003;MAGIC-004;MAGIC-005;MAGIC-006;MAGIC-007;SPELL-001;SPELL-002;SPELL-003;SPELL-004;SPELL-005;SPELL-006;SPELL-007;SPELL-008;SPELL-009;SPELL-010;SPELL-011;SPELL-012;SPELL-013;SPELL-014;SPELL-015;SPELL-016;SPELL-017;SPELL-018;RESEARCH-001;RESEARCH-002;RESEARCH-003;RESEARCH-004;RESEARCH-005;RESEARCH-006;RESEARCH-007;RESEARCH-008;RESEARCH-009;RESEARCH-010;RESEARCH-011;RESEARCH-012;RESEARCH-013;RESEARCH-014;RESEARCH-015;CURSE-001;CURSE-002;CURSE-003;CURSE-004;CURSE-005;CURSE-006;CURSE-007;CURSE-008;CURSE-009;CURSE-010;CURSE-011;CURSE-012;CURSE-013;CONTRACT-001;CONTRACT-002;CONTRACT-003;CONTRACT-004;CONTRACT-005;CONTRACT-006;CONTRACT-007;CONTRACT-008;CONTRACT-009;CONTRACT-010;CONTRACT-011;CONTRACT-012;CONTRACT-013;CONTRACT-014;CONTRACT-015;COMBAT-001;COMBAT-002;COMBAT-003;COMBAT-004;COMBAT-005;COMBAT-006;COMBAT-007;COMBAT-008;COMBAT-009;COMBAT-010;EQUIP-001;EQUIP-002;EQUIP-003;EQUIP-004;EQUIP-005;EQUIP-006;EQUIP-007;EQUIP-008;EQUIP-009;WORLD-001;WORLD-002;WORLD-003;WORLD-004;WORLD-005;WORLD-006;WORLD-007;WORLD-008;WORLD-009;WORLD-010;WORLD-011;WORLD-012;WORLD-013;WORLD-014;WORLD-015;WORLD-016;WORLD-017;WORLD-018;WORLD-019;WORLD-020;BOSS-001;BOSS-002;BOSS-003;BOSS-004;BOSS-005;BOSS-006;BOSS-007;BOSS-008;BOSS-009;BOSS-010;MULTI-001;MULTI-002;MULTI-003;MULTI-004;MULTI-005;MULTI-006;MULTI-007;MULTI-008;MULTI-009;MULTI-011 |
| AlphaDelivery | 协作/跨领域基础或后续边界；不新增Alpha功能 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-001;TR-003;TR-006;TR-010;TR-012;TR-018;TR-022;TR-026;TR-002;TR-004;TR-005;TR-021;TR-029;TR-011;TR-016;TR-020;TR-023;TR-024;TR-030;TR-031;TR-017;TR-007;TR-013;TR-015;TR-014;TR-025;TR-009;TR-008;TR-019;TR-028;TR-027 |
| Prototypes | PV-001;PV-007;PV-008;PV-014;PV-020;PV-026;PV-002;PV-009;PV-028;PV-013;PV-019;PV-022;PV-029;PV-030;PV-031;PV-012;PV-003;PV-010;PV-011;PV-023;PV-024;PV-018;PV-004;PV-006;PV-005;PV-017;PV-015;PV-016;PV-025;PV-027;PV-021 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-018 网络入口与只读投影

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-018 |
| ModuleName | 网络入口与只读投影 |
| CoreResponsibility | 四系统版本化只读投影/意图检验，不接收客户端伤害/成本/经验结果 |
| NotResponsibility | 不接收最终等级、余额或突破结果，不决定公式 |
| OwnedData | 会话/投影修订号，非成长第二权威 |
| PublicInterfaces | intent validation / filtered snapshot；本批接口详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-003;AM-017 |
| Dependents | AM-020 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | MULTI-001 |
| CollaboratingRequirements | CORE-004;CORE-005;PLAYER-001;PLAYER-002;PLAYER-003;PLAYER-005;ATTR-001;ATTR-002;ATTR-003;ATTR-004;ATTR-005;ATTR-006;ATTR-007;ATTR-008;LEVEL-001;LEVEL-002;LEVEL-003;LEVEL-004;LEVEL-005;LEVEL-006;LEVEL-007;RITUAL-001;RITUAL-002;RITUAL-003;RITUAL-004;RITUAL-005;RITUAL-006;RITUAL-007;RITUAL-008;RITUAL-009;RITUAL-010;RITUAL-011;RITUAL-012;ELEMENT-001;ELEMENT-002;ELEMENT-003;ELEMENT-004;ELEMENT-005;ELEMENT-006;ELEMENT-007;ELEMENT-008;ELEMENT-009;ELEMENT-010;ELEMENT-011;ELEMENT-012;CLASS-001;CLASS-002;CLASS-003;CLASS-004;CLASS-005;CLASS-006;CLASS-007;CLASS-008;SKILL-001;SKILL-002;SKILL-003;SKILL-004;SKILL-005;SKILL-006;MAGIC-001;MAGIC-002;MAGIC-003;MAGIC-004;MAGIC-005;MAGIC-006;MAGIC-007;SPELL-001;SPELL-002;SPELL-003;SPELL-004;SPELL-005;SPELL-006;SPELL-007;SPELL-008;SPELL-009;SPELL-010;SPELL-011;SPELL-012;SPELL-013;SPELL-014;SPELL-015;SPELL-016;SPELL-017;SPELL-018;RESEARCH-001;RESEARCH-002;RESEARCH-003;RESEARCH-004;RESEARCH-005;RESEARCH-006;RESEARCH-007;RESEARCH-008;RESEARCH-009;RESEARCH-010;RESEARCH-011;RESEARCH-012;RESEARCH-013;RESEARCH-014;RESEARCH-015;CURSE-001;CURSE-002;CURSE-003;CURSE-004;CURSE-005;CURSE-006;CURSE-007;CURSE-008;CURSE-009;CURSE-010;CURSE-011;CURSE-012;CURSE-013;CONTRACT-001;CONTRACT-002;CONTRACT-003;CONTRACT-004;CONTRACT-005;CONTRACT-006;CONTRACT-007;CONTRACT-008;CONTRACT-009;CONTRACT-010;CONTRACT-011;CONTRACT-012;CONTRACT-013;CONTRACT-014;CONTRACT-015;COMBAT-001;COMBAT-002;COMBAT-003;COMBAT-004;COMBAT-005;COMBAT-006;COMBAT-007;COMBAT-008;COMBAT-009;COMBAT-010;EQUIP-001;EQUIP-002;EQUIP-003;EQUIP-004;EQUIP-005;EQUIP-006;EQUIP-007;EQUIP-008;EQUIP-009;WORLD-001;WORLD-002;WORLD-003;WORLD-004;WORLD-005;WORLD-006;WORLD-007;WORLD-008;WORLD-009;WORLD-010;WORLD-011;WORLD-012;WORLD-013;WORLD-014;WORLD-015;WORLD-016;WORLD-017;WORLD-018;WORLD-019;WORLD-020;BOSS-001;BOSS-002;BOSS-003;BOSS-004;BOSS-005;BOSS-006;BOSS-007;BOSS-008;BOSS-009;BOSS-010;MULTI-002;MULTI-003;MULTI-004;MULTI-005;MULTI-006;MULTI-007;MULTI-008;MULTI-009;MULTI-010;MULTI-011 |
| AlphaDelivery | 协作/跨领域基础或后续边界；不新增Alpha功能 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-001;TR-006;TR-010;TR-012;TR-018;TR-022;TR-026;TR-002;TR-004;TR-005;TR-021;TR-029;TR-003;TR-011;TR-016;TR-017;TR-020;TR-023;TR-024;TR-030;TR-031;TR-013;TR-015;TR-014;TR-025;TR-007;TR-009;TR-008;TR-019;TR-028;TR-027 |
| Prototypes | PV-001;PV-007;PV-008;PV-014;PV-026;PV-002;PV-009;PV-028;PV-012;PV-013;PV-019;PV-020;PV-022;PV-029;PV-030;PV-031;PV-010;PV-011;PV-023;PV-024;PV-018;PV-003;PV-004;PV-006;PV-005;PV-017;PV-015;PV-016;PV-025;PV-027;PV-021 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-019 客户端界面与表现

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-019 |
| ModuleName | 客户端界面与表现 |
| CoreResponsibility | 独立魔法快捷入口/参数化表现和拒绝原因显示，粒子不裁定命中 |
| NotResponsibility | 不计算权威伤害、不存永久成长、不泄漏客户端类到公共端 |
| OwnedData | 客户端展示副本/偏好；非权威 |
| PublicInterfaces | UI intent / presentation snapshot；本批接口详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002 |
| Dependents | AM-020 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements |  |
| CollaboratingRequirements | ATTR-001;ATTR-002;ATTR-003;ATTR-004;ATTR-005;ATTR-006;ATTR-007;ATTR-008;MAGIC-001;MAGIC-002;MAGIC-003;MAGIC-004;MAGIC-005;MAGIC-006;MAGIC-007;SPELL-001;SPELL-002;SPELL-003;SPELL-004;SPELL-005;SPELL-006;SPELL-007;SPELL-008;SPELL-009;SPELL-010;SPELL-011;SPELL-012;SPELL-013;SPELL-014;SPELL-015;SPELL-016;SPELL-017;SPELL-018;COMBAT-001;COMBAT-002;COMBAT-003;COMBAT-004;COMBAT-005;COMBAT-006;COMBAT-007;COMBAT-008;COMBAT-009;COMBAT-010 |
| AlphaDelivery | 协作/跨领域基础或后续边界；不新增Alpha功能 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-013;TR-015;TR-017;TR-010;TR-014;TR-025;TR-016;TR-001;TR-011;TR-012;TR-020;TR-021;TR-023;TR-024;TR-030;TR-031;TR-002;TR-004;TR-005;TR-006;TR-029;TR-019;TR-003;TR-022;TR-028 |
| Prototypes | PV-010;PV-012;PV-011;PV-023;PV-024;PV-018;PV-013;PV-019;PV-022;PV-029;PV-030;PV-031;PV-002;PV-007;PV-008;PV-009;PV-028;PV-016;PV-017;PV-020 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-020 NeoForge平台与装配

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-020 |
| ModuleName | NeoForge平台与装配 |
| CoreResponsibility | 原版XP及属性等原生端口；实际读取/扣除/修饰器语义待P10核验 |
| NotResponsibility | 不重复域规则、不无条件加载客户端或外部Mod类 |
| OwnedData | 平台句柄/适配状态；原版XP仍由Minecraft权威 |
| PublicInterfaces | lifecycle adapters / registration / vanilla resource ports；本批接口详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-002;AM-003;AM-017;AM-018;AM-019;AM-021;AM-022 |
| Dependents |  |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | CORE-001;CORE-002;CORE-003;CORE-006;CORE-007;PLAYER-004 |
| CollaboratingRequirements | CORE-004;CORE-005;PLAYER-001;PLAYER-002;PLAYER-003;PLAYER-005;ATTR-001;ATTR-002;ATTR-003;ATTR-004;ATTR-005;ATTR-006;ATTR-007;ATTR-008;LEVEL-001;LEVEL-002;LEVEL-003;LEVEL-004;LEVEL-005;LEVEL-006;LEVEL-007;RITUAL-001;RITUAL-002;RITUAL-003;RITUAL-004;RITUAL-005;RITUAL-006;RITUAL-007;RITUAL-008;RITUAL-009;RITUAL-010;RITUAL-011;RITUAL-012;ELEMENT-001;ELEMENT-002;ELEMENT-003;ELEMENT-004;ELEMENT-005;ELEMENT-006;ELEMENT-007;ELEMENT-008;ELEMENT-009;ELEMENT-010;ELEMENT-011;ELEMENT-012;CLASS-001;CLASS-002;CLASS-003;CLASS-004;CLASS-005;CLASS-006;CLASS-007;CLASS-008;SKILL-001;SKILL-002;SKILL-003;SKILL-004;SKILL-005;SKILL-006;MAGIC-001;MAGIC-002;MAGIC-003;MAGIC-004;MAGIC-005;MAGIC-006;MAGIC-007;SPELL-001;SPELL-002;SPELL-003;SPELL-004;SPELL-005;SPELL-006;SPELL-007;SPELL-008;SPELL-009;SPELL-010;SPELL-011;SPELL-012;SPELL-013;SPELL-014;SPELL-015;SPELL-016;SPELL-017;SPELL-018;RESEARCH-001;RESEARCH-002;RESEARCH-003;RESEARCH-004;RESEARCH-005;RESEARCH-006;RESEARCH-007;RESEARCH-008;RESEARCH-009;RESEARCH-010;RESEARCH-011;RESEARCH-012;RESEARCH-013;RESEARCH-014;RESEARCH-015;CURSE-001;CURSE-002;CURSE-003;CURSE-004;CURSE-005;CURSE-006;CURSE-007;CURSE-008;CURSE-009;CURSE-010;CURSE-011;CURSE-012;CURSE-013;CONTRACT-001;CONTRACT-002;CONTRACT-003;CONTRACT-004;CONTRACT-005;CONTRACT-006;CONTRACT-007;CONTRACT-008;CONTRACT-009;CONTRACT-010;CONTRACT-011;CONTRACT-012;CONTRACT-013;CONTRACT-014;CONTRACT-015;COMBAT-001;COMBAT-002;COMBAT-003;COMBAT-004;COMBAT-005;COMBAT-006;COMBAT-007;COMBAT-008;COMBAT-009;COMBAT-010;EQUIP-001;EQUIP-002;EQUIP-003;EQUIP-004;EQUIP-005;EQUIP-006;EQUIP-007;EQUIP-008;EQUIP-009;WORLD-001;WORLD-002;WORLD-003;WORLD-004;WORLD-005;WORLD-006;WORLD-007;WORLD-008;WORLD-009;WORLD-010;WORLD-011;WORLD-012;WORLD-013;WORLD-014;WORLD-015;WORLD-016;WORLD-017;WORLD-018;WORLD-019;WORLD-020;BOSS-001;BOSS-002;BOSS-003;BOSS-004;BOSS-005;BOSS-006;BOSS-007;BOSS-008;BOSS-009;BOSS-010;MULTI-001;MULTI-002;MULTI-003;MULTI-004;MULTI-005;MULTI-006;MULTI-007;MULTI-008;MULTI-009;MULTI-010;MULTI-011 |
| AlphaDelivery | CORE-001;CORE-002;CORE-003;CORE-006;CORE-007 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-001;TR-003;TR-006;TR-010;TR-012;TR-018;TR-022;TR-026;TR-002;TR-004;TR-005;TR-021;TR-029;TR-011;TR-016;TR-020;TR-023;TR-024;TR-030;TR-031;TR-017;TR-007;TR-013;TR-015;TR-014;TR-025;TR-009;TR-008;TR-019;TR-028;TR-027 |
| Prototypes | PV-001;PV-007;PV-008;PV-014;PV-020;PV-026;PV-002;PV-009;PV-028;PV-013;PV-019;PV-022;PV-029;PV-030;PV-031;PV-012;PV-003;PV-010;PV-011;PV-023;PV-024;PV-018;PV-004;PV-006;PV-005;PV-017;PV-015;PV-016;PV-025;PV-027;PV-021 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-021 第三方可选兼容

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-021 |
| ModuleName | 第三方可选兼容 |
| CoreResponsibility | 中立能力声明、已选Mod可选适配及端隔离 |
| NotResponsibility | 不为每个Mod造专用模块、不让第三方类型进入核心 |
| OwnedData | 兼容能力/健康状态，无永久成长权威 |
| PublicInterfaces | optional adapter / normalized behavior fact；第三批详CoreBusinessInterfaceMatrix |
| Dependencies | AM-001;AM-012;AM-013;AM-017 |
| Dependents | AM-020 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements | MULTI-008 |
| CollaboratingRequirements | CORE-007;PLAYER-001;PLAYER-002;ATTR-003;LEVEL-003;LEVEL-006;RITUAL-001;RITUAL-006;RITUAL-010;ELEMENT-005;CLASS-002;CLASS-004;CLASS-006;SKILL-003;MAGIC-004;SPELL-001;SPELL-002;SPELL-003;SPELL-004;SPELL-007;SPELL-010;SPELL-011;SPELL-012;SPELL-013;SPELL-014;RESEARCH-001;RESEARCH-002;RESEARCH-003;RESEARCH-004;RESEARCH-008;COMBAT-001;COMBAT-002;COMBAT-003;COMBAT-004;COMBAT-005;COMBAT-006;COMBAT-010;EQUIP-001;EQUIP-002;EQUIP-003;EQUIP-004;EQUIP-005;EQUIP-006;EQUIP-007;WORLD-002;WORLD-003;WORLD-004;WORLD-006;WORLD-007;WORLD-008;WORLD-009;WORLD-011;WORLD-012;WORLD-013;WORLD-015;WORLD-016;BOSS-001;BOSS-002;BOSS-003;BOSS-004;BOSS-005;BOSS-006;BOSS-007;BOSS-008;BOSS-009;BOSS-010;MULTI-001;MULTI-002;MULTI-005;MULTI-006;MULTI-007;MULTI-009;MULTI-010 |
| AlphaDelivery | 协作/跨领域基础或后续边界；不新增Alpha功能 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks | TR-001;TR-002;TR-004;TR-005;TR-006;TR-010;TR-011;TR-012;TR-016;TR-020;TR-021;TR-023;TR-024;TR-029;TR-030;TR-031;TR-003;TR-017;TR-022;TR-026;TR-013;TR-014;TR-015;TR-025;TR-009;TR-007;TR-008;TR-019;TR-028;TR-027 |
| Prototypes | PV-001;PV-002;PV-007;PV-008;PV-009;PV-013;PV-014;PV-019;PV-022;PV-028;PV-029;PV-030;PV-031;PV-012;PV-020;PV-026;PV-010;PV-011;PV-023;PV-024;PV-004;PV-006;PV-003;PV-005;PV-015;PV-016;PV-018;PV-017;PV-025;PV-027 |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |

## AM-022 测试与诊断

| 字段 | 当前定义 |
| --- | --- |
| ModuleID | AM-022 |
| ModuleName | 测试与诊断 |
| CoreResponsibility | 可测试接缝/诊断观测、脱敏追踪与版本健康信息 |
| NotResponsibility | 不每Tick刷日志，不在正式包强制ProbeJS或测试框架 |
| OwnedData | 诊断样本/测试夹具，非业务事实 |
| PublicInterfaces | diagnostic query / test fixtures |
| Dependencies | AM-001;AM-002;AM-003;AM-017 |
| Dependents | AM-020 |
| Inputs | 身份/已批准定义版本/领域只读上下文或受控意图 |
| Outputs | 类型化结果/拒绝原因/可过滤投影或提交计划 |
| PrimaryRequirements |  |
| CollaboratingRequirements |  |
| AlphaDelivery | 协作/跨领域基础或后续边界；不新增Alpha功能 |
| LaterExpansion | 按已有需求后续子范围；P09-05～14另行授权，模块不等完整内容已设计 |
| TechnicalRisks |  |
| Prototypes |  |
| Testing | 纯逻辑单元测试/端口契约及对应PV；平台、独立服/组合分层，全部未执行 |
| Status | P09-01～08静态审核通过；ACR-001已批准；09～12本批细化待审核；非运行验证 |



职业/元素/属性重配由017提供012可信只读战斗快照，010不反向调用012；012→010保持。008法术/012战斗经中立效果和017路由，不建立直接环。014查013资格但不写资格，013终态不反写014阶段。020原生端口通过AM-001声明与017宿主装配，运行调用不制造核心→宿主静态依赖。
