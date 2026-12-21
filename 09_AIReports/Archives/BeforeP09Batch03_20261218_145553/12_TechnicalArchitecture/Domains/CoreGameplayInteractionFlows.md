# 四系统十六条用例联动

架构研究V0.2｜2026-12-18T13:56:14+08:00｜P09第二批；ADR-001～012按本轮确认执行，新方案待审；未工程/代码/原型/游戏验证

流程主源为CoreGameplayFlowMatrix.csv，以下为同CBF编号详细视图。运行时流程/事件/数据流不等静态AMD；AM017显式路由域命令和效果，域所有者唯一。没有Java实现、原子持久化或测试通过结论。

## CBF-001 原版经验仪式转换

| 字段 | 定义 |
| --- | --- |
| FlowID | CBF-001 |
| Name | 原版经验仪式转换 |
| Initiator | 玩家在指定法阵发出四模式意图 |
| AuthorityModule | AM-004 |
| CollaboratingModules | AM-014;AM-017;AM-020;AM-018 |
| Preconditions | 身份/法阵/阶段上限/获批倍率与舍入/原版前态可核 |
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

| 字段 | 定义 |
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

| 字段 | 定义 |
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

| 字段 | 定义 |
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

| 字段 | 定义 |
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

| 字段 | 定义 |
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

| 字段 | 定义 |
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

| 字段 | 定义 |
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

| 字段 | 定义 |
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

| 字段 | 定义 |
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

| 字段 | 定义 |
| --- | --- |
| FlowID | CBF-011 |
| Name | 多元素反应 |
| Initiator | 权威附着/命中事实 |
| AuthorityModule | AM-007 |
| CollaboratingModules | AM-008;AM-012;AM-017;AM-020;AM-019 |
| Preconditions | 有序匹配/合法条件/附着与链预算 |
| DataReads | 目标附着/来源链/规则/已解析暴击事实 |
| DataChanges | 反应计划、对应附着消耗与效果交战斗执行 |
| TransactionBoundary | 去重来源与目标修订；不能一个回调多次扣/伤害 |
| FailureHandling | 无匹配/重复/预算/目标失效明确停止，不无限递归 |
| Synchronization | 受控效果和必要表现 |
| RelatedRequirements | ELEMENT-006;ELEMENT-007;ELEMENT-008 |
| PrototypeRequirements | PV-011;PV-016;PV-018 |
| Interfaces | BIF-018;BIF-022;BIF-023 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-012 主动取消或外部中断

| 字段 | 定义 |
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

| 字段 | 定义 |
| --- | --- |
| FlowID | CBF-013 |
| Name | 法术定义重新加载 |
| Initiator | 服务端完整规则快照发布 |
| AuthorityModule | AM-002 |
| CollaboratingModules | AM-008;AM-009;AM-017;AM-018 |
| Preconditions | 新定义全部验证；在途版本政策明确 |
| DataReads | 旧新规则/符文/计划依赖版本 |
| DataChanges | 只原子发布快照/缓存失效；不清玩家原文/知识 |
| TransactionBoundary | 定义发布与玩家迁移分开；在途不半新半旧 |
| FailureHandling | 失败保留旧完整快照，缺定义标状态 |
| Synchronization | 可执行状态和定义版本 |
| RelatedRequirements | SPELL-017;RESEARCH-001 |
| PrototypeRequirements | PV-015;PV-017;PV-018 |
| Interfaces | BIF-019;BIF-020;BIF-032 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-014 重新登录恢复法术/研究

| 字段 | 定义 |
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
| Synchronization | 授权完整基线/诊断状态 |
| RelatedRequirements | PLAYER-002;SPELL-009;RESEARCH-008;MULTI-009 |
| PrototypeRequirements | PV-002;PV-008;PV-009;PV-028 |
| Interfaces | BIF-030;BIF-033;BIF-029 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-015 死亡与重生永久成长保留

| 字段 | 定义 |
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
| FailureHandling | 引用或数据恢复异常隔离，保全旧原件 |
| Synchronization | 重生后新会话基线 |
| RelatedRequirements | PLAYER-003;LEVEL-006;RESEARCH-008;CURSE-002 |
| PrototypeRequirements | PV-002;PV-008;PV-014 |
| Interfaces | BIF-033;BIF-029 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |

## CBF-016 规则更新后数据迁移

| 字段 | 定义 |
| --- | --- |
| FlowID | CBF-016 |
| Name | 规则更新后数据迁移 |
| Initiator | 服务端版本/域Schema迁移入口 |
| AuthorityModule | AM-003 |
| CollaboratingModules | AM-002;AM-004;AM-005;AM-006;AM-007;AM-008;AM-009;AM-017;AM-020 |
| Preconditions | 明确迁移映射/政策；原始封套/旧定义版本可保全 |
| DataReads | 玩家各域/法术谱系/知识/曲线/奖励来源版本 |
| DataChanges | 副本迁移、验证/恢复后按域发布；永久成果不自动倒退 |
| TransactionBoundary | 不能一个域先写新版本后其他域丢失，ADR-007/008仍需P10 |
| FailureHandling | 未知新版本/失败隔离，不给默认空档/清知识/删法术 |
| Synchronization | 迁移状态/可执行状态/授权基线 |
| RelatedRequirements | PLAYER-002;LEVEL-005;SPELL-009;RESEARCH-008 |
| PrototypeRequirements | PV-006;PV-008;PV-015 |
| Interfaces | BIF-030;BIF-032;BIF-033 |
| RelationMeaning | 运行时用例/数据流；不是每对参与者都建立静态代码依赖 |
| Status | 本批设计，未执行 |
