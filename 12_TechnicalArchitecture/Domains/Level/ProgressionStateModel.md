> 本轮最终突破收敛：试炼完成只形成条件，最终flag必须主动仪式成功结算后写；详Validation/BreakthroughRuleReconciliation.md。

> 当前正式澄清：P09-11-DC-01（00_ProjectManagement/BreakthroughClarification_P09-11.md）优先；非Boss阶段不隐含Boss资格/掉落物，无统一材料要求；Boss死亡不直接开阶。以下既有状态模型按此解释，100级/十阶/任务池保持。

# 等级、阶段与待结算状态模型

架构研究V0.2｜2026-12-18T13:56:14+08:00｜P09第二批；ADR-001～012按本轮确认执行，新方案待审；未工程/代码/原型/游戏验证

本批只细化P09-05～08。193FR/88正式Alpha及GDD V1.1不改，曲线/公式/MP/成本/职业等未定参数保留待确认。文中模型和策略是架构方案，不是已通过P10或批准的游戏数值。

等级与阶段、资格、关键物持有是不同维度；提前资格可与未封顶等级同时存在，物品丢失不清资格。AM004拥有等级/XP/任务池；AM014拥有阶段/成功突破及最终突破标记；AM013拥有个人资格/挑战事实，物品由Minecraft持有。不得以level/10自动认定已突破或已经取得资格。

```mermaid
stateDiagram-v2
  [*] --> Growing
  Growing --> AtStageCap: 当前阶封顶
  AtStageCap --> Eligible: 所选完整路线的实际条件满足
  Eligible --> AtStageCap: 条件不足或物品失效，不耗物
  Eligible --> RitualRequested: 玩家主动执行
  RitualRequested --> NextStageOpen: 成功提交阶段与该路线可选输入计划
  RitualRequested --> RecoveryRequired: 技术异常，保全待恢复
  NextStageOpen --> SettlePending: 自动结算任务池至新上限
  SettlePending --> Growing: 仍在新上限内
  SettlePending --> AtStageCap: 新阶封顶但未越过下一突破
  AtStageCap --> FinalTrialEligible: 第十阶100级及对应最终条件
  FinalTrialEligible --> FinalConditionsVerified: 最终试炼事实及该路线条件满足
  FinalConditionsVerified --> FinalRitualRequested: 玩家主动最终仪式
  FinalRitualRequested --> FinalBreakthroughRecorded: 服务端验证并成功结算，等级仍100
  FinalRitualRequested --> RecoveryRequired: 技术异常保全，不盲写最终标记
```

图仅表示生命周期方向，“资格取得”“关键物获得/失去”为独立条件状态，不必等AtStageCap才记录；正常条件满足的普通突破无随机失败。完整仪式设施/Boss和最终试炼内容留P09-11及既有规格确认，图不新增额外任务或成功率。

## 待结算任务经验

记录建议含池余额、可信奖励来源引用、原始发放/已接受收据及处理修订；AM017幂等账只保存操作状态，不能成为另一份可单独修改的余额。任务直接RPG奖励不吃仪式倍率，当前阶容纳部分进入成长，溢出入池；普通转换超额原版XP留原处，不入池。

突破成功后按新开放阶段自动结算池至新上限，剩余保留；达到下一阶封顶也不自动取得新资格/跳过下一主动突破。重复登录/死亡复制/恢复或网络重放不得再次接受同一任务奖励或重复搬池。池无人工上限、持久且死亡保留；大数编码的技术保护不得截断余额。100级最终突破后剩余池政策仍RQ-002未决，不增加101级、额外奖励或自动清池。

退出发生在阶段写入/池扣除/等级增加之间，必须进入恢复语义；单凭阶段或账本一处已保存不能推断全部落盘。流程与AR003/ADR007的跨对象风险关联，不将普通状态图当技术事务证明。


## 追踪与验证

模型：CDM-002/003/004/005；接口：BIF-004/005/006/028。需求：LEVEL-002;LEVEL-003;LEVEL-006;BOSS-004;BOSS-006;RITUAL-010；既有原型：PV-002;PV-004;PV-006;PV-007;PV-008，全部未执行。权威字段见CoreDomainModelMatrix，写入边界见CoreBusinessInterfaceMatrix，不维护第二份字段主记录。
