# 第三方动作战斗接缝

架构V0.3｜2026-12-18T14:55:53+08:00｜仅P09-09～12，待本批审核；实际兼容/运行未执行。

更好的战斗（Better Combat）、灵活闪避（Flexible Dodge）、盾牌扩展（Shield Expansion）负责通用动作；Simply Swords和Epic Knights的实际名称/ID见CA表来源，武器属性/攻击能力分别核对。不改变既有选型，史诗战斗（Epic Fight）仍备用。

目标BetterCombat武器结构可核，不凭动画判命中；Flexible事件只有文档级证据；Shield目标分支存在装配，但成功招架/完美事实及局部stamina机制仍缺运行语义。中立Attack/Block/DodgeAction与VerifiedOutcome区别见ActiveDefenseCompatibility。

同一native伤害通过多个适配器上报必须保留同来源/命中序号与阶段账防重；不全取消再递归hurt；原创技能只对已经验证结果触发。缺成功信号是特定联动阻塞，不授权改默认动作框架。

关联：CDM-066/067/068；BIF-055/056及各域受控合同；CP-001～008按原来源适用。验证复用PV-001/007/008/009/011/014/023/024/025/026/027与已有MV；全部未执行。主矩阵保留六名称字段、MOD/MR/MD/MX/US与版本来源，不以中文名作依赖主键。
