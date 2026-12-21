# 施法状态、取消、中断与异常

架构研究V0.2｜2026-12-18T13:56:14+08:00｜P09第二批；ADR-001～012按本轮确认执行，新方案待审；未工程/代码/原型/游戏验证

本批只细化P09-05～08。193FR/88正式Alpha及GDD V1.1不改，曲线/公式/MP/成本/职业等未定参数保留待确认。文中模型和策略是架构方案，不是已通过P10或批准的游戏数值。

```mermaid
stateDiagram-v2
  [*] --> Requested
  Requested --> Validating
  Validating --> Rejected: 条件或结构不满足
  Validating --> Preparing
  Preparing --> ResourceCheck
  ResourceCheck --> Rejected: 成本或资源计划不允许
  ResourceCheck --> Executing: 接受计划与有效收据
  Executing --> Sustaining: 有限持续/分阶段推进
  Sustaining --> Executing: 下一合法阶段
  Executing --> Completed
  Sustaining --> Completed
  Preparing --> Cancelled: 主动取消
  Executing --> Cancelled: 主动取消
  Sustaining --> Cancelled: 主动取消
  Executing --> Interrupted: 权威外部中断或对象条件失效
  Sustaining --> Interrupted: 权威外部中断
  Preparing --> Aborted: 技术异常
  Executing --> Aborted: 技术异常或安全守卫
  Sustaining --> Aborted: 技术异常或安全守卫
```

Requested/Validating/Preparing/ResourceCheck/Executing/Sustaining是候选运行阶段，Rejected/Cancelled/Interrupted/Aborted/Completed是不同终态。不是随机成功/失败两种结果。客户端可以表达取消意图，是否可取消/何时生效由获批驱动政策处理，不能直接提交“已退还全部魔力”。

终态处理幂等：同instanceId/阶段不可重复结算，记录实际已消耗/已产效果/未用预留及来源链，通知投影后清理。主动取消与外部中断可能发生在效果已执行后，退款/阶段计费需明确政策；技术异常保全诊断和恢复上下文，不能触发凭空补偿、惩罚或删除玩家法术。

安全守卫若需要拒绝/终止应优先在构筑或施法前反馈合法性限制；运行期仍须确定性保护异常目标量/失效上下文。停止原因与随机失控无关；普通法术不随机失败，禁忌临时负面只在未来可选特殊规则允许时表达。图中Sustaining返回Executing是受限阶段推进，不是无限图循环许可。


## 追踪与验证

模型：CDM-011/024/025/026；接口：BIF-021/024。需求：SPELL-005;SPELL-006;SPELL-015;SPELL-016；既有原型：PV-005;PV-008;PV-017;PV-018，全部未执行。权威字段见CoreDomainModelMatrix，写入边界见CoreBusinessInterfaceMatrix，不维护第二份字段主记录。
