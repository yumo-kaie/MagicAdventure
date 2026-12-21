# 当前40项跨系统流程

2026-12-18T16:11:16+08:00｜CoreGameplayFlowMatrix.csv为结构主记录；下文逐字段同步；未执行。原36保号，新037～040仅实际网络/预算/异步用例。

## CBF-001 原版经验仪式转换

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-001 |
| Name | 原版经验仪式转换 |
| Initiator | 玩家在指定法阵发出四模式意图 |
| AuthorityModule | AM-004 |
| CollaboratingModules | AM-014;AM-017;AM-020;AM-018 |
| Preconditions | 身份/法阵/阶段上限/获批倍率与舍入/原版前态可核；复用CBF-028设施验证，不重复经验计算 |
| DataReads | 原版观察、曲线、RPG修订及阶段上下文 |
| DataChanges | 受控扣实际可转换XP、增加RPG；普通溢出留原版不入池 |
| TransactionBoundary | 双账及原生/玩家保存有窗口；ADR007计划/幂等/恢复 |
| FailureHandling | 预览过期重新确认；事件取消/改量或后态不明保全隔离 |
| Synchronization | 成长/原版读数与拒绝原因只读投影 |
| RelatedRequirements | RITUAL-001;RITUAL-002;RITUAL-003;RITUAL-004;RITUAL-005;RITUAL-006;RITUAL-007;LEVEL-006 |
| PrototypeRequirements | PV-003;PV-004;PV-005;PV-007 |
| Interfaces | BIF-001;BIF-002;BIF-003;BIF-004;BIF-005 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-002 RPG提升与属性点来源

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-002 |
| Name | RPG提升与属性点来源 |
| Initiator | 获准成长计划提交 |
| AuthorityModule | AM-004 |
| CollaboratingModules | AM-005;AM-017;AM-018 |
| Preconditions | 已验证增长和当前开放阶段，属性增长政策已确认 |
| DataReads | 旧等级/经验、来源账、分配修订 |
| DataChanges | AM004记成长收据，AM005记明确点数来源/派生失效 |
| TransactionBoundary | 跨域计划与奖励来源防重，不按登录重复补点 |
| FailureHandling | 参数缺失阻塞，不猜点数/重复加；部分落盘恢复 |
| Synchronization | 等级/可分配来源/派生变化 |
| RelatedRequirements | LEVEL-001;ATTR-002 |
| PrototypeRequirements | PV-004;PV-007;PV-010 |
| Interfaces | BIF-004;BIF-009;BIF-010 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-003 属性重新分配

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-003 |
| Name | 属性重新分配 |
| Initiator | 玩家重配意图 |
| AuthorityModule | AM-005 |
| CollaboratingModules | AM-012;AM-006;AM-017;AM-018 |
| Preconditions | 合法分配预算、脱战证明与资源后果策略明确 |
| DataReads | 当前分配/来源/战斗态/派生版本 |
| DataChanges | 完整替换分配，刷新派生及必要资源协调 |
| TransactionBoundary | 单域替换与跨域资源收据分开，不声称磁盘原子 |
| FailureHandling | Unknown战斗态/陈旧修订拒绝，重复请求不复制点数 |
| Synchronization | 分配/派生/资源后果只读 |
| RelatedRequirements | ATTR-002;ATTR-003;MAGIC-006 |
| PrototypeRequirements | PV-010;PV-012;PV-024 |
| Interfaces | BIF-007;BIF-008;BIF-009;BIF-014 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-004 最大魔力变化

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-004 |
| Name | 最大魔力变化 |
| Initiator | AM005派生来源变更结果 |
| AuthorityModule | AM-006 |
| CollaboratingModules | AM-005;AM-017;AM-018 |
| Preconditions | 最大MP新旧快照及获批当前MP处理政策 |
| DataReads | 当前MP/预留/旧新最大与来源版本 |
| DataChanges | AM006受控调整或标需协调，最大值仍只读派生 |
| TransactionBoundary | 不把改上限当免费回满；资源变更计划独立 |
| FailureHandling | 政策未定阻塞相关变更，不静默削减/补发 |
| Synchronization | 最大MP和当前资源/原因 |
| RelatedRequirements | MAGIC-006;ATTR-004 |
| PrototypeRequirements | PV-012;PV-024 |
| Interfaces | BIF-010;BIF-014 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-005 主副元素专精切换

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-005 |
| Name | 主副元素专精切换 |
| Initiator | 玩家选择有序元素组合 |
| AuthorityModule | AM-007 |
| CollaboratingModules | AM-009;AM-012;AM-005;AM-017;AM-018 |
| Preconditions | 永久解锁/脱战/合法主副与待定成本政策明确 |
| DataReads | 亲和/知识、当前配置和版本 |
| DataChanges | 只改当前专精，永久成长不清；使派生/成本条件失效 |
| TransactionBoundary | 一次配置替换及来源收据，相关缓存/资源后果受控 |
| FailureHandling | 缺条件/修订过期拒绝，不新增切换费用或损失 |
| Synchronization | 主副/可用条件/相关快照 |
| RelatedRequirements | ELEMENT-004;ELEMENT-005 |
| PrototypeRequirements | PV-012;PV-015;PV-020 |
| Interfaces | BIF-008;BIF-015;BIF-016 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-006 研究完成与符文解锁

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-006 |
| Name | 研究完成与符文解锁 |
| Initiator | 个人关键验证满足 |
| AuthorityModule | AM-009 |
| CollaboratingModules | AM-017;AM-008;AM-007;AM-010;AM-018 |
| Preconditions | 可信证据/条件及个人实践，奖励权益明确 |
| DataReads | 研究进度/知识/来源键/定义版本 |
| DataChanges | 永久知识/符文事实、奖励计划与受控来源账 |
| TransactionBoundary | 知识事实与奖励分别有持久化窗口，幂等键不随每次重载换新 |
| FailureHandling | 技术异常保全进度，不随机失败或重复奖励 |
| Synchronization | 知识/符文可用性和奖励收据 |
| RelatedRequirements | RESEARCH-005;RESEARCH-007;RESEARCH-008;RESEARCH-012 |
| PrototypeRequirements | PV-005;PV-020;PV-021 |
| Interfaces | BIF-025;BIF-026;BIF-028 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-007 玩家构筑与保存法术

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-007 |
| Name | 玩家构筑与保存法术 |
| Initiator | 预设/改造/自由编辑意图 |
| AuthorityModule | AM-008 |
| CollaboratingModules | AM-009;AM-017;AM-018;AM-019 |
| Preconditions | 合法身份/结构格式/可用知识与版本 |
| DataReads | 原法术/符文/知识/媒介条件 |
| DataChanges | 服务端认可ID/修订与原文保存，可执行状态另记录 |
| TransactionBoundary | 保存与有效性分离；幂等另存/复制/修订来源 |
| FailureHandling | 无效草案或缺定义保留并标状态，不静默删除 |
| Synchronization | 结构诊断/版本/保存结果 |
| RelatedRequirements | SPELL-001;SPELL-002;SPELL-003;SPELL-004 |
| PrototypeRequirements | PV-008;PV-017;PV-020 |
| Interfaces | BIF-016;BIF-019;BIF-030 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-008 验证与生成内部计划

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-008 |
| Name | 验证与生成内部计划 |
| Initiator | 法术使用或结构版本变化 |
| AuthorityModule | AM-008 |
| CollaboratingModules | AM-002;AM-009;AM-017 |
| Preconditions | 规则/符文可用、类型/有限Loop/预算合法 |
| DataReads | 结构及相关规则/知识/成本版本 |
| DataChanges | 只生成可重建计划/缓存，不发游戏奖励 |
| TransactionBoundary | 不是永久业务提交；缓存不等授权 |
| FailureHandling | 诊断定位，不展开无界结构；旧原文不删除 |
| Synchronization | 可执行状态与可见条件 |
| RelatedRequirements | SPELL-004;SPELL-006;SPELL-017 |
| PrototypeRequirements | PV-015;PV-017;PV-018 |
| Interfaces | BIF-016;BIF-019;BIF-020 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-009 正常法术施放

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-009 |
| Name | 正常法术施放 |
| Initiator | 玩家或获批驱动意图 |
| AuthorityModule | AM-008 |
| CollaboratingModules | AM-006;AM-007;AM-012;AM-017;AM-020;AM-018;AM-019 |
| Preconditions | 计划/知识/媒介/目标/资源与安全预算有效 |
| DataReads | 属性/元素/规则快照、实时目标和MP修订 |
| DataChanges | 资源收据→实例推进→效果请求由战斗/宿主结算 |
| TransactionBoundary | 效果/资源/实例进度需P10一致性，不按客户端命中发事实 |
| FailureHandling | 条件拒绝/中断/异常分型，不随机施法失败 |
| Synchronization | 实例阶段/资源/语义表现 |
| RelatedRequirements | SPELL-001;SPELL-005;SPELL-007;MAGIC-002 |
| PrototypeRequirements | PV-009;PV-011;PV-017;PV-018 |
| Interfaces | BIF-011;BIF-012;BIF-021;BIF-022;BIF-023;BIF-029 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-010 持续施法推进

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-010 |
| Name | 持续施法推进 |
| Initiator | 在线活跃实例调度 |
| AuthorityModule | AM-008 |
| CollaboratingModules | AM-006;AM-017;AM-020;AM-018;AM-019 |
| Preconditions | 驱动/消耗/取消政策已确认；实例有效 |
| DataReads | 游标/剩余预算/阶段收据/实时目标 |
| DataChanges | 每合法区间一次MP与效果推进，维护实例状态 |
| TransactionBoundary | 预留/实际消费/效果收据分开，重复调度不重扣 |
| FailureHandling | 退出/失效/资源不足按政策结束，保存不明隔离 |
| Synchronization | 必要实例/资源/持续表现变更 |
| RelatedRequirements | SPELL-006;SPELL-015;SPELL-016;MAGIC-002 |
| PrototypeRequirements | PV-005;PV-018;PV-029 |
| Interfaces | BIF-011;BIF-012;BIF-021;BIF-024;BIF-029 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-011 多元素反应

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-011 |
| Name | 多元素反应 |
| Initiator | 权威附着/命中事实 |
| AuthorityModule | AM-007 |
| CollaboratingModules | AM-008;AM-012;AM-017;AM-020;AM-019 |
| Preconditions | 有序匹配/合法条件/附着与链预算 |
| DataReads | 目标附着/来源链/规则/已解析暴击事实 |
| DataChanges | 反应计划、对应附着消耗与效果交战斗执行；魔法伤害只012最终结算，反应来源/预算继承不重复暴击 |
| TransactionBoundary | 去重来源与目标修订；不能一个回调多次扣/伤害 |
| FailureHandling | 无匹配/重复/预算/目标失效明确停止，不无限递归 |
| Synchronization | 受控效果和必要表现 |
| RelatedRequirements | ELEMENT-006;ELEMENT-007;ELEMENT-008 |
| PrototypeRequirements | PV-011;PV-016;PV-018 |
| Interfaces | BIF-018;BIF-022;BIF-023 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-012 主动取消或外部中断

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-012 |
| Name | 主动取消或外部中断 |
| Initiator | 玩家意图或权威中断事实 |
| AuthorityModule | AM-008 |
| CollaboratingModules | AM-006;AM-012;AM-017;AM-018;AM-019 |
| Preconditions | 实例/来源/取消政策可核 |
| DataReads | 已付/未用预留、状态/游标/效果收据 |
| DataChanges | 幂等终态、释放未用预留，已付按政策不擅退 |
| TransactionBoundary | 取消不是全账回滚，部分落盘仍需恢复 |
| FailureHandling | 技术异常不包装随机失败/新增惩罚 |
| Synchronization | 终态/资源处理原因/停止表现 |
| RelatedRequirements | SPELL-005;SPELL-015;MAGIC-002 |
| PrototypeRequirements | PV-005;PV-008;PV-018 |
| Interfaces | BIF-012;BIF-024;BIF-029 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-013 法术定义重新加载

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-013 |
| Name | 法术定义重新加载 |
| Initiator | 服务端完整规则快照发布 |
| AuthorityModule | AM-002 |
| CollaboratingModules | AM-008;AM-009;AM-017;AM-018 |
| Preconditions | 新定义全部验证；在途版本政策明确 |
| DataReads | 旧新规则/符文/计划依赖版本 |
| DataChanges | 只原子发布快照/缓存失效；不清玩家原文/知识 |
| TransactionBoundary | 定义发布与玩家迁移分开；在途不半新半旧；整体新清单校验成功才发布，旧在途绑定旧版本或拒绝，不半新半旧 |
| FailureHandling | 失败保留旧完整快照，缺定义标状态 |
| Synchronization | 可执行状态和定义版本 |
| RelatedRequirements | SPELL-017;RESEARCH-001 |
| PrototypeRequirements | PV-015;PV-017;PV-018 |
| Interfaces | BIF-019;BIF-020;BIF-032 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-014 重新登录恢复法术/研究

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-014 |
| Name | 重新登录恢复法术/研究 |
| Initiator | 玩家载入并准备同步 |
| AuthorityModule | AM-003 |
| CollaboratingModules | AM-008;AM-009;AM-017;AM-018;AM-020 |
| Preconditions | 载体/Schema/恢复门闩Ready，非坏档默认 |
| DataReads | 原始法术/知识/配置/奖励账/域版本 |
| DataChanges | 按拥有者恢复受控记录，重建缓存/投影；不重发全部奖 |
| TransactionBoundary | 载入不是领奖事件，恢复结果不明不开放写入 |
| FailureHandling | 原文保全隔离，客户端缓存不能覆盖服务器 |
| Synchronization | 授权完整基线/诊断状态；新会话/实体代次发授权完整基线，旧增量无效；复用新网络合同 |
| RelatedRequirements | PLAYER-002;SPELL-009;RESEARCH-008;MULTI-009 |
| PrototypeRequirements | PV-002;PV-008;PV-009;PV-028 |
| Interfaces | BIF-030;BIF-033;BIF-029 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-015 死亡与重生永久成长保留

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-015 |
| Name | 死亡与重生永久成长保留 |
| Initiator | Minecraft生命周期 |
| AuthorityModule | AM-003 |
| CollaboratingModules | AM-004;AM-007;AM-008;AM-009;AM-014;AM-017;AM-020;AM-018 |
| Preconditions | ADR005单一复制路径研究方案，识别末地非死亡返回 |
| DataReads | 永久经验/池/资格/知识/法术记录与临时/资源状态 |
| DataChanges | 一次复制/重绑定永久域，临时实例按政策清理 |
| TransactionBoundary | 不重复复制/发奖；当前MP/原版损失不由架构擅定 |
| FailureHandling | 引用或数据恢复异常隔离，保全旧原件；Corpse/Curios/背包只管物品，原创永久成长仍单复制路径，不从尸体再复制 |
| Synchronization | 重生后新会话基线 |
| RelatedRequirements | PLAYER-003;LEVEL-006;RESEARCH-008;CURSE-002 |
| PrototypeRequirements | PV-002;PV-008;PV-014 |
| Interfaces | BIF-033;BIF-029 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-016 规则更新后数据迁移

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-016 |
| Name | 规则更新后数据迁移 |
| Initiator | 服务端版本/域Schema迁移入口 |
| AuthorityModule | AM-003 |
| CollaboratingModules | AM-002;AM-004;AM-005;AM-006;AM-007;AM-008;AM-009;AM-017;AM-020 |
| Preconditions | 明确迁移映射/政策；原始封套/旧定义版本可保全 |
| DataReads | 玩家各域/法术谱系/知识/曲线/奖励来源版本 |
| DataChanges | 副本迁移、验证/恢复后按域发布；永久成果不自动倒退 |
| TransactionBoundary | 不能一个域先写新版本后其他域丢失，ADR007/008仍需P10 |
| FailureHandling | 未知新版本/失败隔离，不给默认空档/清知识/删法术 |
| Synchronization | 迁移状态/可执行状态/授权基线 |
| RelatedRequirements | PLAYER-002;LEVEL-005;SPELL-009;RESEARCH-008 |
| PrototypeRequirements | PV-006;PV-008;PV-015 |
| Interfaces | BIF-030;BIF-032;BIF-033 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-017 职业解锁

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-017 |
| Name | 职业解锁 |
| Initiator | 玩家请求已批准职业 |
| AuthorityModule | AM-010 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 已完成可信个人条件/经验知识亲和试炼 |
| DataReads | AM-010学习/成长与AM-009知识及013事实只读 |
| DataChanges | 只提交已验证职业永久学习/来源，属性贡献另计划 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | CLASS-001;CLASS-003;CLASS-004 |
| PrototypeRequirements | PV-005;PV-008;PV-020 |
| Interfaces | BIF-034;BIF-049 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-018 职业专精切换

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-018 |
| Name | 职业专精切换 |
| Initiator | 玩家选择核心/隐藏配置 |
| AuthorityModule | AM-010 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 已学/脱战/单核心单隐藏合法/修订有效 |
| DataReads | 职业配置/战斗快照/技能预算/来源属性 |
| DataChanges | 替换配置并对账自有贡献，永久学习不删 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | CLASS-002;CLASS-005 |
| PrototypeRequirements | PV-010;PV-012 |
| Interfaces | BIF-035;BIF-045;BIF-038 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-019 永久技能学习

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-019 |
| Name | 永久技能学习 |
| Initiator | 玩家请求已确认技能 |
| AuthorityModule | AM-010 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 可信学习条件/未领过同来源奖励 |
| DataReads | 已学集合/知识/试炼/定义 |
| DataChanges | 追加永久学习及权益来源；不占用激活项代替学习条件 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | SKILL-001;SKILL-004 |
| PrototypeRequirements | PV-005;PV-020 |
| Interfaces | BIF-036 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-020 技能激活预算调整

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-020 |
| Name | 技能激活预算调整 |
| Initiator | 玩家提交完整激活配置 |
| AuthorityModule | AM-010 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 脱战/已学/条件/获批预算 |
| DataReads | 原配置/成本规则/战斗状态/版本 |
| DataChanges | 整体验证后替换激活及来源差分，保永久记录 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | SKILL-002;SKILL-003;SKILL-005 |
| PrototypeRequirements | PV-010;PV-012;PV-015 |
| Interfaces | BIF-037;BIF-045 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-021 装备穿戴及属性刷新

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-021 |
| Name | 装备穿戴及属性刷新 |
| Initiator | 原生/Curios可靠槽变化或受控核对 |
| AuthorityModule | AM-011 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 功能槽真实有效/非外观槽/来源ID可比 |
| DataReads | 物品组件/装备规则/原生已汇总贡献 |
| DataChanges | 只核对自有贡献，通知005派生及006资源上限处理 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | EQUIP-001;EQUIP-006;ATTR-003 |
| PrototypeRequirements | PV-010;PV-012;PV-024 |
| Interfaces | BIF-039;BIF-010;BIF-014 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-022 第三方近战攻击

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-022 |
| Name | 第三方近战攻击 |
| Initiator | 可靠服务器攻击及伤害来源 |
| AuthorityModule | AM-012 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 身份/目标/PVP权限/动作及命中子项可信 |
| DataReads | 平台来源/职业装备元素快照/伤害阶段 |
| DataChanges | 一次伤害结算及实际结果事实，动画不授奖励 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | COMBAT-001;COMBAT-006;COMBAT-010 |
| PrototypeRequirements | PV-011;PV-023 |
| Interfaces | BIF-041;BIF-053;BIF-038;BIF-039 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-023 魔武攻击及法术联动

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-023 |
| Name | 魔武攻击及法术联动 |
| Initiator | 可靠魔武攻击能力意图 |
| AuthorityModule | AM-012 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 媒介/知识/资源/触发链预算合法 |
| DataReads | 008法术计划/006MP收据/012实际事实 |
| DataChanges | 受控伤害和连携，由017路由008，非012→008直接依赖 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | COMBAT-010;SPELL-015 |
| PrototypeRequirements | PV-011;PV-017;PV-018;PV-023 |
| Interfaces | BIF-041;BIF-011;BIF-024 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-024 成功格挡或闪避兼容联动

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-024 |
| Name | 成功格挡或闪避兼容联动 |
| Initiator | 适配器可靠防御结果 |
| AuthorityModule | AM-012 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 有实际成功证据及目标能力支持 |
| DataReads | 防御动作状态/原生结算/来源链 |
| DataChanges | 更新012战斗/技能意图/013实效贡献；缺可靠事实不发奖励 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | COMBAT-002;COMBAT-003;COMBAT-004;COMBAT-005 |
| PrototypeRequirements | PV-011;PV-023;PV-027 |
| Interfaces | BIF-042;BIF-045 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-025 治疗及护盾

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-025 |
| Name | 治疗及护盾 |
| Initiator | 服务器批准合作效果请求 |
| AuthorityModule | AM-012 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 目标权限/实际资源/叠加政策已定 |
| DataReads | 生命/盾来源及012规则/属性快照 |
| DataChanges | 只记实际补血/吸收；一次盾容量变更和实效贡献 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | COMBAT-006;MULTI-006 |
| PrototypeRequirements | PV-011;PV-027 |
| Interfaces | BIF-044;BIF-053 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-026 韧性耗尽及破防

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-026 |
| Name | 韧性耗尽及破防 |
| Initiator | 有实际生效的控制/损耗事实 |
| AuthorityModule | AM-012 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 目标能力支持/免疫递减规则明确 |
| DataReads | 原创韧性/控制窗口/Boss阶段 |
| DataChanges | 受控进入破防或拒绝；不强接管第三方AI |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | COMBAT-007;COMBAT-008;BOSS-007 |
| PrototypeRequirements | PV-011;PV-016;PV-026 |
| Interfaces | BIF-043 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-027 指定装备进阶

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-027 |
| Name | 指定装备进阶 |
| Initiator | 玩家确认目标进阶预览 |
| AuthorityModule | AM-011 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 源装备身份/材料或资格/继承策略合法 |
| DataReads | 源组件/槽修订/批准目标定义 |
| DataChanges | 020受控耗输入换物，011解释组件继承，017来源恢复 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | EQUIP-004 |
| PrototypeRequirements | PV-007;PV-008;PV-024 |
| Interfaces | BIF-040;BIF-052;BIF-057 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-028 法阵及仪式条件检查

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-028 |
| Name | 法阵及仪式条件检查 |
| Initiator | 玩家启动或设施局部失效 |
| AuthorityModule | AM-014 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 所需区块已加载/合法结构/位置权限 |
| DataReads | 局部法阵/物理符文/能力/版本 |
| DataChanges | 只发布短时有效观察/拒绝理由，核对不消耗资源 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | RITUAL-001;RITUAL-006;RITUAL-010 |
| PrototypeRequirements | PV-019;PV-022 |
| Interfaces | BIF-046 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-029 第三方Boss成功完成

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-029 |
| Name | 第三方Boss成功完成 |
| Initiator | 适配器提供目标真实终态 |
| AuthorityModule | AM-013 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 定义/实例谱系/有效完成语义可信 |
| DataReads | 第三方阶段/实体归因/参与与贡献 |
| DataChanges | 记录统一完成事实；不直接开阶/发未经核资格 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | BOSS-002;BOSS-008 |
| PrototypeRequirements | PV-026;PV-027 |
| Interfaces | BIF-049 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-030 个人挑战资格发放

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-030 |
| Name | 个人挑战资格发放 |
| Initiator | 已核挑战事实请求个人评价 |
| AuthorityModule | AM-013 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 合法参战贡献/个人条件满足 |
| DataReads | 完成实例/个人证据/已授来源 |
| DataChanges | 永久资格收据只一次，提前可授；不代替物品或阶段 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | BOSS-002;BOSS-004;MULTI-005 |
| PrototypeRequirements | PV-005;PV-026;PV-027 |
| Interfaces | BIF-049 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-031 Boss固定及随机奖励结算

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-031 |
| Name | Boss固定及随机奖励结算 |
| Initiator | 挑战权益计算 |
| AuthorityModule | AM-013 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 个人/团队奖励资格分别明确 |
| DataReads | 固定表/随机策略/保底前态/实例权益 |
| DataChanges | 持久随机决定/权益与保底差分，017协调020发物 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | BOSS-005;MULTI-007;MULTI-010 |
| PrototypeRequirements | PV-005;PV-007;PV-026 |
| Interfaces | BIF-050;BIF-051;BIF-052 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-032 保底兑换

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-032 |
| Name | 保底兑换 |
| Initiator | 个人申请批准兑换 |
| AuthorityModule | AM-013 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 兑换规则/来源权益/计数修订合法 |
| DataReads | 个人保底记录/物品或凭证前态 |
| DataChanges | 一次兑换权益/扣发收据，不用重抽随机补偿 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | BOSS-005 |
| PrototypeRequirements | PV-005;PV-007;PV-026 |
| Interfaces | BIF-051;BIF-052 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-033 阶段突破及可选输入消耗

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-033 |
| Name | 阶段突破及可选输入消耗 |
| Initiator | 玩家主动指定突破仪式 |
| AuthorityModule | AM-014 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 等级封顶/合法阶段/一条完整批准路线/设施；只查实际配置条件；100级最终试炼完成不等最终突破，最终条件满足后仍需主动指定最终仪式 |
| DataReads | 004等级/013可选个人资格/020可选物品/任务/014定义 |
| DataChanges | 成功才提交阶段/最终标记并消耗该路线指定输入；Boss死亡不触发；最终试炼/Boss终态事件不得直接写最终突破永久标记 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | BOSS-001;BOSS-003;BOSS-004;BOSS-006;RITUAL-010;LEVEL-002 |
| PrototypeRequirements | PV-004;PV-007;PV-008;PV-026 |
| Interfaces | BIF-047;BIF-048;BIF-052;BIF-046 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-034 突破后待结算RPG经验自动处理

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-034 |
| Name | 突破后待结算RPG经验自动处理 |
| Initiator | 可信突破成功收据 |
| AuthorityModule | AM-004 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 确有新开放阶段/池及奖励来源已验证 |
| DataReads | 014成功结果/004池与曲线/已结来源 |
| DataChanges | 结至新上限，余池保留，不跳下一突破；100后政策仍待定 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | LEVEL-002;LEVEL-003;LEVEL-006 |
| PrototypeRequirements | PV-004;PV-007;PV-008 |
| Interfaces | BIF-006;BIF-004;BIF-048 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-035 FTB团队任务及个人奖励结算

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-035 |
| Name | FTB团队任务及个人奖励结算 |
| Initiator | 可信服务端任务/个人领取意图 |
| AuthorityModule | AM-017 |
| CollaboratingModules | AM-004;AM-013;AM-020;AM-021;AM-018 |
| Preconditions | 团队事实与个人资格区分/来源唯一 |
| DataReads | FTB记录/个人权益/004或013前态 |
| DataChanges | 按个人实际批准条件发一次，RPG直奖进004/池；团队完成不全员授能力 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | LEVEL-003;BOSS-002;MULTI-010 |
| PrototypeRequirements | PV-005;PV-007;PV-026 |
| Interfaces | BIF-056;BIF-050;BIF-052 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-036 第三方Mod缺失及兼容降级

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-036 |
| Name | 第三方Mod缺失及兼容降级 |
| Initiator | 宿主装配/版本核对或调用异常 |
| AuthorityModule | AM-021 |
| CollaboratingModules | AM-017;AM-020;AM-018 |
| Preconditions | 已识别能力必需/可选/端范围 |
| DataReads | 依赖存在/版本/能力证据/业务在途记录 |
| DataChanges | 隔离可选子能力保数据；必需能力明确阻塞提审，不改选型 |
| TransactionBoundary | 域所有者作校验/受控提交；017只持来源/操作账；跨原生物品/玩家/世界保存未证明原子，故障窗口走ADR007 |
| FailureHandling | 业务拒绝不扣/不授；部分执行或落盘不明保全收据/原件并隔离恢复，不重抽/重奖/清成长 |
| Synchronization | 按玩家权限发送结果/拒绝原因/域修订，只读投影；不推全私有记录 |
| RelatedRequirements | CORE-007;MULTI-008 |
| PrototypeRequirements | PV-001;PV-014;PV-023;PV-024 |
| Interfaces | BIF-055;BIF-028 |
| RelationMeaning | 运行时用例/事实/数据流不等全部模块两两静态依赖；幂等以合法来源/操作及命中子项区分 |
| Status | 本批架构候选，未执行 |

## CBF-037 网络可信意图验证与域提交

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-037 |
| Name | 网络可信意图验证与域提交 |
| Initiator | 连接发送意图 |
| AuthorityModule | AM-018 |
| CollaboratingModules | AM-017;AM-019;AM-020;AM-002;AM-003 |
| Preconditions | 已Ready/协议阶段/权限/长度/会话/修订合法 |
| DataReads | 连接身份/域修订/条件/资源前态 |
| DataChanges | 018鉴权→017路由→域计划重验/提交，生成独立操作/权益收据 |
| TransactionBoundary | 域所有者单写；线程串行不等跨文件原子，017操作来源与恢复；投影/缓存非提交证据 |
| FailureHandling | 拒绝/缺口/异步异常可诊断；保全原档和已接受操作，不双结算或默认清零 |
| Synchronization | 私有/公开过滤，版本化结果；表现不裁定业务 |
| RelatedRequirements | CORE-004;MULTI-001;MULTI-010 |
| PrototypeRequirements | PV-005;PV-007;PV-009 |
| Interfaces | BIF-058;BIF-059;BIF-061 |
| RelationMeaning | 运行时流程/数据流不新增静态反向依赖；取消/退出释放活跃与缓存引用 |
| Status | 本轮候选；未执行 |

## CBF-038 增量缺口与重同步

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-038 |
| Name | 增量缺口与重同步 |
| Initiator | 域变更或客户端失效重取 |
| AuthorityModule | AM-018 |
| CollaboratingModules | AM-017;AM-019;AM-020;AM-002;AM-003 |
| Preconditions | 授权视图/请求预算合法 |
| DataReads | session/entityGeneration/base/newRevision/ruleVersion |
| DataChanges | 过期/缺口清相关视图并限频请求服务端快照；不回传客户端余额 |
| TransactionBoundary | 域所有者单写；线程串行不等跨文件原子，017操作来源与恢复；投影/缓存非提交证据 |
| FailureHandling | 拒绝/缺口/异步异常可诊断；保全原档和已接受操作，不双结算或默认清零 |
| Synchronization | 私有/公开过滤，版本化结果；表现不裁定业务 |
| RelatedRequirements | PLAYER-002;MULTI-001 |
| PrototypeRequirements | PV-009;PV-028 |
| Interfaces | BIF-060;BIF-062;BIF-063 |
| RelationMeaning | 运行时流程/数据流不新增静态反向依赖；取消/退出释放活跃与缓存引用 |
| Status | 本轮候选；未执行 |

## CBF-039 分域活跃推进与层级预算

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-039 |
| Name | 分域活跃推进与层级预算 |
| Initiator | 合法施法实例进入活跃队列 |
| AuthorityModule | AM-008 |
| CollaboratingModules | AM-017;AM-018;AM-019;AM-020;AM-002;AM-003 |
| Preconditions | 当期批准预算/已加载对象/会话与实例有效 |
| DataReads | 实例/玩家/全局租约/规则/资源收据 |
| DataChanges | 有限公平推进；到界明确拒绝/可确定终止，清理未用预留按政策；不再生成预算新根绕过 |
| TransactionBoundary | 域所有者单写；线程串行不等跨文件原子，017操作来源与恢复；投影/缓存非提交证据 |
| FailureHandling | 拒绝/缺口/异步异常可诊断；保全原档和已接受操作，不双结算或默认清零 |
| Synchronization | 私有/公开过滤，版本化结果；表现不裁定业务 |
| RelatedRequirements | SPELL-006;SPELL-014;ELEMENT-007 |
| PrototypeRequirements | PV-013;PV-017;PV-018;PV-029 |
| Interfaces | BIF-065;BIF-011;BIF-012 |
| RelationMeaning | 运行时流程/数据流不新增静态反向依赖；取消/退出释放活跃与缓存引用 |
| Status | 本轮候选；未执行 |

## CBF-040 异步纯计算回交校验

| 字段 | 语义 |
| --- | --- |
| FlowID | CBF-040 |
| Name | 异步纯计算回交校验 |
| Initiator | 受控离线值快照任务完成 |
| AuthorityModule | AM-017 |
| CollaboratingModules | AM-018;AM-019;AM-020;AM-002;AM-003 |
| Preconditions | 仅纯不可变输入/无世界引用/结果有界 |
| DataReads | 规则/域/会话/维度/对象代次 |
| DataChanges | 业务主线程复核当前版本和对象后才调用域提交；陈旧结果丢弃或重算无奖励 |
| TransactionBoundary | 域所有者单写；线程串行不等跨文件原子，017操作来源与恢复；投影/缓存非提交证据 |
| FailureHandling | 拒绝/缺口/异步异常可诊断；保全原档和已接受操作，不双结算或默认清零 |
| Synchronization | 私有/公开过滤，版本化结果；表现不裁定业务 |
| RelatedRequirements | CORE-007;PLAYER-002;SPELL-004 |
| PrototypeRequirements | PV-009;PV-015;PV-028;PV-029 |
| Interfaces | BIF-059;BIF-061;BIF-064 |
| RelationMeaning | 运行时流程/数据流不新增静态反向依赖；取消/退出释放活跃与缓存引用 |
| Status | 本轮候选；未执行 |
