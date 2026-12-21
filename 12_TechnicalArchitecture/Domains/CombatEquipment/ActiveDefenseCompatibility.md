# 主动防御证据与能力缺口

架构资料V0.3｜2026-12-18T14:55:53+08:00｜P09-09～12；既有方向已确认，本批新增架构待审；原型/游戏验证未执行。

中立事实区分AttackStarted、AttackApplied、BlockAttempt/Accepted、VerifiedPerfectBlock、DodgeAction、VerifiedAvoidance、Failed/Interrupted。名称为原创中立合同，不声称是Mod公开事件。只有服务器可追溯实际结果才触发相应职业被动/魔法反制/贡献。

更好的战斗（Better Combat）有目标2.4.0+1.21.1武器属性声明证据，但未核可靠公开成功命中事件；灵活闪避（Flexible Dodge）的DodgeEvent/PerfectDodgeEvent仍文档级，不能编造限定名/负载。盾牌扩展（Shield Expansion）的目标分支有配置/装配，未证明稳定完美格挡回调；其stamina命名还需核对是否局部盾牌机制及禁独立体力规则，不能只隐藏tooltip视为关闭资源。

NeoForge LivingShieldBlockEvent即使未举盾也会发，取消等同不具备格挡资格，getBlocked/getBlockedDamage仍是当阶段状态；不能只监听事件发出就发格挡奖励。可靠成功缺口时禁用该联动并报告ALQ/AR阻塞，普通基础攻击保留；不得伪造成功或自动自研动作补齐。

## 所有权、契约与验证

AM-012战斗状态与结算；AM-011装备语义；AM-005属性聚合；AM-020原生操作各司其职；完整字段以CoreDomainModelMatrix为主记录，方法契约以CoreBusinessInterfaceMatrix为主记录。这里的流程和模型不自动转为最终Java包/API。

模型：CDM-047/045。接口：BIF-042/055。关联原功能：COMBAT-002;COMBAT-003;COMBAT-004;COMBAT-005。复用原型：PV-007;PV-008;PV-010;PV-011;PV-012;PV-016;PV-023;PV-024;PV-027；全部未执行，必须先有后续授权、精确目标环境、当期最小规格、隔离存档与恢复样本。

参数/内容不足只记录阻塞，不代入候选数值；失败保全原文和来源收据。客户端只传意图/显示授权投影，不拥有永久真值。当前88项Alpha范围不扩大，完整后期/隐藏/多人内容依原范围后置。
