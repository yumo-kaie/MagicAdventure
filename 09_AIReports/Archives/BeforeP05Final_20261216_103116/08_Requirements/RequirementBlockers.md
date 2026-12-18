# MagicAdventure 需求验收阻塞事项

资料版本：V1.2｜生成时间：2026-12-15 15:42:45 +08:00｜功能矩阵基线：V1.1（193项/28字段，保持不变）｜设计基线：GDD V1.0

保留RQ-001～RQ-021全部记录，不新增玩法需求或问题ID。阻塞分类可重叠：数值也是计算预期所需的规格，不能把“主要平衡”误读为“不影响验收”。当前所有运行用例共同缺已实现环境，本表仅区分额外设计/资料阻塞；本轮文档设计本身已完成。

## 前两阶、后续与确认时点

| 问题 | 原始主题 | I阶影响 | II阶影响 | 后续阶段 | 数值平衡归类 | 技术实现归类 | 确认时点 | 边界说明 |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| RQ-001 | GDD-P01 | 阻塞精确升级/转换结果 | 阻塞精确升级/转换结果 | 十阶数值继续阻塞 | 主要为曲线/倍率；同时影响结算 | 不只是技术选择 | 对应阶段结算功能开发/验收前确认适用子集 | 保留总体高等级原版需求提高；不要求先定完十阶才能讨论I/II。 |
| RQ-002 | GDD-P02 | 阻塞10级封顶奖励/转换边界 | 阻塞20级封顶奖励/转换边界 | 所有阶段封顶均受影响 | 非单纯平衡，是奖励处理规则 | 需要实现，但方案先由设计确认 | 封顶领取/转换实施前确认 | 暂存/待领取候选未选择，不能静默丢经验。 |
| RQ-003 | GDD-P03 | 部分阻塞属性、HP/MP/预算数值 | 部分阻塞当期构筑数值 | 承载与高级构筑继续受影响 | 主要数值公式；有效属性等机制也需明确 | 非仅技术 | 当期数值功能开发及精确断言前确认 | 139点、36点及HP/MP/承载公式保持候选；定性独立资源可先设计用例。 |
| RQ-004 | GDD-P04 | 部分阻塞已纳入的初步学派/技能 | 阻塞对应学派、技能节点内容 | 职业六阶/隐藏完整表后续再确认 | 不是仅平衡，包含缺失职业/技能资料 | 非仅技术 | 对应既有职业/技能内容开发前补原资料 | 不用全职业毕业作Alpha前置，也不得新增职业填表。 |
| RQ-005 | GDD-P05 | 部分阻塞基础附着/反应精确预期 | 部分阻塞亲和和基础反应 | III/V复合配方与阈值受影响 | 配方语义与数值两部分 | 非仅技术 | 基础与复合按对应子阶段先确认 | 特殊元素解锁与全十二最高亲和不要求在前两阶完成。 |
| RQ-006 | GDD-P06 | 部分阻塞已有预设/媒介/符文边界 | 阻塞简单改造创造的成本和合法性 | 完整八类及高级结构后续受影响 | 语义/资料/数值共同阻塞 | 非仅技术 | 当期媒介和模块开发前确认子集 | 不能因缺完整八类就发明名单；也不能不明确II模块就宣布创造可验收。 |
| RQ-007 | GDD-P07 | 仅自选诅咒内容启用时阻塞 | 仅可选抑制/预设契约启用时阻塞 | 多重、债务、自定义、禁忌后续受影响 | 机制、内容及数值均未齐 | 非仅技术 | 相应可选分支开发/开放前确认代价和安全 | 普通路线不受此问题强制阻塞；保留开局自选权，不擅自取消或补造效果。 |
| RQ-008 | GDD-P08 | 固定定义可核对；候选品质不硬要求 | 基础装备可核对；品质定案若使用则需确认 | 重构及进阶细节后续受影响 | 品质/词条机制和数值，不是仅平衡 | 非仅技术 | 相应词条/品质/重构功能开发前确认 | 固定词条方向保留，不加入随机洗词条或传统强化。 |
| RQ-009 | GDD-P09 | 阻塞本阶挑战/物品实际可达性 | 阻塞本阶挑战/物品实际可达性 | 全部十个突破节点继续阻塞 | 内容及奖励机制，不是仅平衡 | 实际适配后续技术验证 | 本阶挑战/替代/保底内容开发前确认 | 必须核对物品在突破前可取得；OR替代和关键保底原则已定，具体名单仍候选。 |
| RQ-010 | GDD-P10 | 内容必要子集未齐则阻塞；时长不硬判 | 候选范围/必要内容需P05-08另行确认 | 其他阶段任务数量与节奏受影响 | 数量时长为体验平衡，范围属决策 | 非仅技术 | 对应内容排期前确认；最终Alpha本轮不确认 | 不把137–202小时或I 2–4小时当刷取或功能通过指标。 |
| RQ-011 | GDD-P11 | 仅合作人数/贡献/领奖受阻塞 | 仅合作共享/结算范围受阻塞 | 终局权限恢复算法后续受影响 | 网络、资格、分配等机制及参数 | 包含技术部分但不是纯技术 | 合作结算/权限功能开发前确认设计语义 | 单人普通路径不反向依赖多人算法；普通掉落分配不默认选择。 |
| RQ-012 | GDD-P12 | 部分阻塞区域信息/共鸣精确值 | 部分阻塞证据替代及信息载体 | 位面/节点/规则重构细节后续受影响 | 模型、内容与数值混合 | 数据粒度和实现待P06，不选择架构 | 对应内容/区域参数功能开发前确认子集 | 普遍魔力和普通基地可用已定，不等待深度地脉或完整维度。 |
| RQ-013 | GDD-P13 | 不阻塞本轮用例设计；运行环境未就绪 | 不阻塞本轮用例设计；运行环境未就绪 | 兼容/性能实际验证均待后续 | 不是游戏数值平衡 | 技术可行性/版本兼容/环境，后续P06 | 未来实现或运行验证前准备，不在本轮执行P06 | 目标版本方向已定，具体依赖、容量和测试设备仍需后续证据。 |
| RQ-014 | P04会话检查；阶段表与历史冲突表 | 不阻塞功能；2–4小时仅候选已澄清 | 不阻塞功能；候选预算不硬判 | 体验预算以后可实测 | 候选体验预算，不是功能硬阈值 | 否 | 无需新增玩法决定；未来体验评估前定测量口径 | 用户已明确第一阶快速过渡，2–4小时保持候选，不改WORLD-016状态。 |
| RQ-015 | 本地目录扫描 | 不阻塞 | 不阻塞 | 仅历史报告追溯 | 否 | 否，属于文档管理 | 补录已完成；原始精确日志不能伪造 | P04补录及历史证据已保存，原始独立报告仍不能复原。 |
| RQ-016 | VersionHistory及OpenQuestions来源限制 | 部分阻塞缺失职业/媒介原资料 | 部分阻塞技能/施法原资料 | 其他历史完整表后续受影响 | 不是仅平衡 | 否，先补历史来源 | 依RQ-004/006在对应内容开发前补齐 | 缺完整历史不等于当前22份设计文件失效；不新增名单。 |
| RQ-017 | 本轮用户指令与旧问题ID | 不阻塞 | 不阻塞 | 仅编号管理说明 | 否 | 否 | 已区分编号空间，持续维护 | P05阶段与旧GDD-P05问题区分，功能、TC、NFR各自独立。 |
| RQ-018 | PlayerGrowth：RPG经验 | 仅原版死亡损失/遗留物待定 | 仅对应死亡回收子功能待定 | 继续影响其适用阶段 | 死亡规则及数值，不是仅平衡 | 非仅技术 | 死亡遗留物/回收功能开发前确认 | 不阻塞已确定RPG等级经验和永久学习死亡保留条件草案。 |
| RQ-019 | ClassSystem、PlayerGrowth、ElementSystem | 阻塞切换/重配边界的时序判定 | 阻塞切换/重配边界的时序判定 | 后续同类重配持续受影响 | 状态规则和窗口，不是仅平衡 | 实现细节需有已确认语义 | 战斗状态门禁和重配实施前确认 | 不设固定脱战秒数；属性免费已定，技能重配费用未给出不推定。 |
| RQ-020 | ClassSystem：基线 | 普通单核心可核对；隐藏槽不纳入 | 普通单核心可核对；隐藏槽不纳入 | 仅隐藏职业与核心激活关系受影响 | 激活关系设计，非仅平衡 | 非仅技术 | 隐藏职业激活实施前确认 | 共用或并列只是待澄清解释，不能据文档分条就批准两个槽。 |
| RQ-021 | SpellSystem操作与成长；WorldExploration区域信息 | 仅快捷入口/界面子集待定 | 仅入口与区域信息交互待定 | 其余展示细节后续受影响 | 交互与信息粒度，不是仅平衡 | 包含UI实现但不选择技术框架 | 界面流程实施/可用性执行前确认 | 不擅自选择轮盘、法术书或探测器；定性操作目标可先记录。 |

## 问题到需求和用例追踪

### RQ-001

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P01；08_Requirements/OpenIssues.md（RQ-001） |
| 原问题 | RPG经验曲线、十阶仪式倍率；总体高等级消耗提高，不自行选择具体曲线。 |
| 相关功能 | LEVEL-001；LEVEL-005；RITUAL-001；RITUAL-005；RITUAL-006；RITUAL-009 |
| 关联测试 | TC-LEVEL-001-01；TC-LEVEL-005-01；TC-RITUAL-001-01；TC-RITUAL-005-01；TC-RITUAL-006-01；TC-RITUAL-009-01；TC-LEVEL-001-02；TC-RITUAL-001-02；TC-RITUAL-001-03；TC-RITUAL-006-02；TC-RITUAL-006-03；TC-RITUAL-003-02；TC-RITUAL-005-02；TC-INTEGRATION-001-01；TC-INTEGRATION-002-01；TC-INTEGRATION-003-01；TC-INTEGRATION-004-01；TC-INTEGRATION-005-01；TC-INTEGRATION-006-01；TC-INTEGRATION-007-01；TC-INTEGRATION-008-01；TC-INTEGRATION-009-01；TC-INTEGRATION-010-01；TC-INTEGRATION-011-01；TC-INTEGRATION-013-01；TC-INTEGRATION-014-01；TC-INTEGRATION-019-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-002

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P02；08_Requirements/OpenIssues.md（RQ-002） |
| 原问题 | 封顶直接奖励经验暂存/待领取仅候选；转换、任务领取及突破边界未定，不选方案。 |
| 相关功能 | LEVEL-003；LEVEL-006；RITUAL-003；RITUAL-005 |
| 关联测试 | TC-LEVEL-002-01；TC-LEVEL-003-01；TC-LEVEL-006-01；TC-RITUAL-003-01；TC-RITUAL-005-01；TC-LEVEL-003-02；TC-RITUAL-003-02；TC-RITUAL-005-02；TC-INTEGRATION-001-01；TC-INTEGRATION-002-01；TC-INTEGRATION-003-01；TC-INTEGRATION-004-01；TC-INTEGRATION-005-01；TC-INTEGRATION-006-01；TC-INTEGRATION-007-01；TC-INTEGRATION-008-01；TC-INTEGRATION-009-01；TC-INTEGRATION-010-01；TC-INTEGRATION-019-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-003

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P03；08_Requirements/OpenIssues.md（RQ-003） |
| 原问题 | 六属性效果、HP/MP、承载、技能预算、抗性与控制公式未确认；现有公式仅候选。 |
| 相关功能 | ATTR-001；ATTR-002；ATTR-004；ATTR-005；ATTR-006；ATTR-007；ATTR-008；COMBAT-002；COMBAT-003；COMBAT-004；COMBAT-005；COMBAT-006；COMBAT-007；COMBAT-008；COMBAT-009；MAGIC-001；MAGIC-006；RESEARCH-013；SKILL-002；SKILL-005；SPELL-018 |
| 关联测试 | TC-ATTR-001-01；TC-ATTR-002-01；TC-ATTR-004-01；TC-ATTR-005-01；TC-ATTR-006-01；TC-ATTR-007-01；TC-ATTR-008-01；TC-SKILL-002-01；TC-SKILL-005-01；TC-MAGIC-001-01；TC-MAGIC-006-01；TC-SPELL-018-01；TC-RESEARCH-013-01；TC-COMBAT-002-01；TC-COMBAT-003-01；TC-COMBAT-004-01；TC-COMBAT-005-01；TC-COMBAT-006-01；TC-COMBAT-007-01；TC-COMBAT-008-01；TC-COMBAT-009-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-004

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P04；08_Requirements/OpenIssues.md（RQ-004） |
| 原问题 | 职业全集、技能节点及职业六阶条件缺历史完整表；不新增职业补齐。 |
| 相关功能 | CLASS-001；CLASS-003；CLASS-004；CLASS-006；CLASS-007；CLASS-008；COMBAT-010；EQUIP-001；PLAYER-001；SKILL-001；SKILL-002；SKILL-004；SKILL-006 |
| 关联测试 | TC-PLAYER-001-01；TC-CLASS-001-01；TC-CLASS-003-01；TC-CLASS-004-01；TC-CLASS-006-01；TC-CLASS-007-01；TC-CLASS-008-01；TC-SKILL-001-01；TC-SKILL-002-01；TC-SKILL-004-01；TC-SKILL-006-01；TC-COMBAT-010-01；TC-EQUIP-001-01；TC-EQUIP-001-02；TC-INTEGRATION-014-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-005

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P05；08_Requirements/OpenIssues.md（RQ-005） |
| 原问题 | 复合配方、顺序差异、倍率持续与亲和阈值未定；24项候选不能作为正式配方。 |
| 相关功能 | ELEMENT-001；ELEMENT-003；ELEMENT-004；ELEMENT-005；ELEMENT-006；ELEMENT-007；ELEMENT-008；ELEMENT-009；ELEMENT-010；ELEMENT-011 |
| 关联测试 | TC-ELEMENT-001-01；TC-ELEMENT-003-01；TC-ELEMENT-004-01；TC-ELEMENT-005-01；TC-ELEMENT-006-01；TC-ELEMENT-007-01；TC-ELEMENT-008-01；TC-ELEMENT-009-01；TC-ELEMENT-010-01；TC-ELEMENT-011-01；TC-ELEMENT-005-02；TC-ELEMENT-004-02；TC-INTEGRATION-018-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-006

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P06；08_Requirements/OpenIssues.md（RQ-006） |
| 原问题 | 八类施法完整枚举缺失；法术结构语义、成本、复杂度、符文、媒介和表现边界未定。 |
| 相关功能 | MAGIC-002；RESEARCH-012；RITUAL-011；RITUAL-012；SPELL-001；SPELL-002；SPELL-003；SPELL-004；SPELL-006；SPELL-007；SPELL-008；SPELL-009；SPELL-012；SPELL-013；SPELL-014；SPELL-015；SPELL-017；SPELL-018 |
| 关联测试 | TC-RITUAL-011-01；TC-RITUAL-012-01；TC-MAGIC-002-01；TC-SPELL-001-01；TC-SPELL-002-01；TC-SPELL-003-01；TC-SPELL-004-01；TC-SPELL-006-01；TC-SPELL-007-01；TC-SPELL-008-01；TC-SPELL-009-01；TC-SPELL-012-01；TC-SPELL-013-01；TC-SPELL-014-01；TC-SPELL-015-01；TC-SPELL-017-01；TC-SPELL-018-01；TC-RESEARCH-012-01；TC-SPELL-002-02；TC-INTEGRATION-011-01；TC-INTEGRATION-012-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-007

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P07；08_Requirements/OpenIssues.md（RQ-007） |
| 原问题 | 七诅咒案例效果、安全处理、多重稳定；契约语法、债务、违约及禁忌代偿未定。 |
| 相关功能 | ATTR-005；CLASS-006；CONTRACT-001；CONTRACT-002；CONTRACT-003；CONTRACT-004；CONTRACT-005；CONTRACT-006；CONTRACT-007；CONTRACT-008；CONTRACT-009；CONTRACT-010；CONTRACT-011；CONTRACT-012；CONTRACT-013；CONTRACT-014；CONTRACT-015；CURSE-001；CURSE-003；CURSE-004；CURSE-005；CURSE-006；CURSE-007；CURSE-008；CURSE-009；CURSE-010；CURSE-011；CURSE-012；CURSE-013；MAGIC-003；RESEARCH-011 |
| 关联测试 | TC-ATTR-005-01；TC-CLASS-006-01；TC-MAGIC-003-01；TC-RESEARCH-011-01；TC-CURSE-001-01；TC-CURSE-003-01；TC-CURSE-004-01；TC-CURSE-005-01；TC-CURSE-006-01；TC-CURSE-007-01；TC-CURSE-008-01；TC-CURSE-009-01；TC-CURSE-010-01；TC-CURSE-011-01；TC-CURSE-012-01；TC-CURSE-013-01；TC-CONTRACT-001-01；TC-CONTRACT-002-01；TC-CONTRACT-003-01；TC-CONTRACT-004-01；TC-CONTRACT-005-01；TC-CONTRACT-006-01；TC-CONTRACT-007-01；TC-CONTRACT-008-01；TC-CONTRACT-009-01；TC-CONTRACT-010-01；TC-CONTRACT-011-01；TC-CONTRACT-012-01；TC-CONTRACT-013-01；TC-CONTRACT-014-01；TC-CONTRACT-015-01；TC-CURSE-001-02；TC-CONTRACT-015-02；TC-INTEGRATION-016-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-008

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P08；08_Requirements/OpenIssues.md（RQ-008） |
| 原问题 | 固定词条与有限重构如何兼容未明确；品质七档为候选，不加入随机洗词条或传统强化。 |
| 相关功能 | EQUIP-002；EQUIP-004；EQUIP-005；EQUIP-006；EQUIP-007；EQUIP-008；EQUIP-009 |
| 关联测试 | TC-EQUIP-002-01；TC-EQUIP-004-01；TC-EQUIP-005-01；TC-EQUIP-006-01；TC-EQUIP-007-01；TC-EQUIP-008-01；TC-EQUIP-009-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-009

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P09；08_Requirements/OpenIssues.md（RQ-009） |
| 原问题 | 各阶Boss候选、等难度替代、资格和关键奖励保底发放机制未定。 |
| 相关功能 | BOSS-001；BOSS-002；BOSS-003；BOSS-004；BOSS-005；BOSS-006；BOSS-007；BOSS-008；BOSS-009；BOSS-010；CORE-002；CORE-003；RITUAL-010；WORLD-008 |
| 关联测试 | TC-CORE-002-01；TC-CORE-003-01；TC-RITUAL-010-01；TC-WORLD-008-01；TC-BOSS-001-01；TC-BOSS-002-01；TC-BOSS-003-01；TC-BOSS-004-01；TC-BOSS-005-01；TC-BOSS-006-01；TC-BOSS-007-01；TC-BOSS-008-01；TC-BOSS-009-01；TC-BOSS-010-01；TC-BOSS-001-02；TC-BOSS-004-02；TC-BOSS-003-02；TC-BOSS-005-02；TC-BOSS-006-02；TC-INTEGRATION-001-01；TC-INTEGRATION-002-01；TC-INTEGRATION-003-01；TC-INTEGRATION-004-01；TC-INTEGRATION-005-01；TC-INTEGRATION-006-01；TC-INTEGRATION-007-01；TC-INTEGRATION-008-01；TC-INTEGRATION-009-01；TC-INTEGRATION-010-01；TC-INTEGRATION-011-01；TC-INTEGRATION-014-01；TC-INTEGRATION-016-01；TC-INTEGRATION-017-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-010

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P10；08_Requirements/OpenIssues.md（RQ-010） |
| 原问题 | 逐阶任务、数量、时长和Alpha候选范围未实测；不能转成等级硬锁或强制刷取指标。 |
| 相关功能 | BOSS-010；CORE-001；CORE-004；CORE-006；SPELL-001；WORLD-007；WORLD-008；WORLD-016 |
| 关联测试 | TC-CORE-001-01；TC-CORE-004-01；TC-CORE-006-01；TC-SPELL-001-01；TC-WORLD-007-01；TC-WORLD-008-01；TC-WORLD-016-01；TC-BOSS-010-01；TC-INTEGRATION-011-01；TC-INTEGRATION-012-01；TC-INTEGRATION-016-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-011

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P11；08_Requirements/OpenIssues.md（RQ-011） |
| 原问题 | 有效参战、贡献、普通战利品、掉线重连、重复领取和区域重构权限算法未定。 |
| 相关功能 | MULTI-005；MULTI-006；MULTI-007；MULTI-008；MULTI-009；MULTI-010；MULTI-011 |
| 关联测试 | TC-MULTI-005-01；TC-MULTI-006-01；TC-MULTI-007-01；TC-MULTI-008-01；TC-MULTI-009-01；TC-MULTI-010-01；TC-MULTI-011-01；TC-MULTI-006-02；TC-MULTI-009-02；TC-MULTI-010-02；TC-INTEGRATION-017-01；TC-INTEGRATION-020-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-012

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P12；08_Requirements/OpenIssues.md（RQ-012） |
| 原问题 | 区域数据模型、共鸣上限、位面映射、节点特殊用途、规则重构清单未定，不强制找节点。 |
| 相关功能 | MAGIC-004；MAGIC-005；WORLD-001；WORLD-002；WORLD-003；WORLD-004；WORLD-005；WORLD-006；WORLD-008；WORLD-011；WORLD-012；WORLD-013；WORLD-014；WORLD-015 |
| 关联测试 | TC-MAGIC-004-01；TC-MAGIC-005-01；TC-WORLD-001-01；TC-WORLD-002-01；TC-WORLD-003-01；TC-WORLD-004-01；TC-WORLD-005-01；TC-WORLD-006-01；TC-WORLD-008-01；TC-WORLD-011-01；TC-WORLD-012-01；TC-WORLD-013-01；TC-WORLD-014-01；TC-WORLD-015-01；TC-WORLD-011-02；TC-INTEGRATION-011-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-013

| 字段 | 内容 |
| --- | --- |
| 原始来源 | GDD-P13；08_Requirements/OpenIssues.md（RQ-013） |
| 原问题 | 具体版本兼容、架构、实现方式和性能尚未验证；本轮不选Mod、不定技术方案。 |
| 相关功能 | BOSS-008；CORE-007；SPELL-013 |
| 关联测试 | TC-CORE-007-01；TC-SPELL-013-01；TC-BOSS-008-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-014

| 字段 | 内容 |
| --- | --- |
| 原始来源 | P04会话检查；阶段表与历史冲突表；08_Requirements/OpenIssues.md（RQ-014） |
| 原问题 | 第一阶阶段表将2–4小时标为候选，OpenQuestions历史记录使用“采用”措辞；仅快速过渡确定，精确时长不定案。 |
| 相关功能 | CORE-005；WORLD-016 |
| 关联测试 | TC-CORE-005-01；TC-WORLD-016-01；TC-INTEGRATION-011-01 |
| 本轮决定 | RQ-014仅按用户已明确意见保留候选预算；其余未擅自决定。 |

### RQ-015

| 字段 | 内容 |
| --- | --- |
| 原始来源 | 本地目录扫描；08_Requirements/OpenIssues.md（RQ-015） |
| 原问题 | 未发现单独P04检查报告；可参考本会话前一轮报告，但不虚构本地文件、路径或独立签核。 |
| 相关功能 | 仅管理追溯，无新增功能编号 |
| 关联测试 | 无直接运行用例；管理或来源追溯 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-016

| 字段 | 内容 |
| --- | --- |
| 原始来源 | VersionHistory及OpenQuestions来源限制；08_Requirements/OpenIssues.md（RQ-016） |
| 原问题 | V0.1–V0.6完整逐版记录、早期逐字决策、职业全集及八类施法枚举不在当前22份资料中。 |
| 相关功能 | CLASS-007；SKILL-006；SPELL-008 |
| 关联测试 | TC-CLASS-007-01；TC-SKILL-006-01；TC-SPELL-008-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-017

| 字段 | 内容 |
| --- | --- |
| 原始来源 | 本轮用户指令与旧问题ID；08_Requirements/OpenIssues.md（RQ-017） |
| 原问题 | 本次P05表示功能需求分析阶段，旧OpenQuestions中的P05表示复合元素问题；本目录用RQ-005映射GDD-P05。 |
| 相关功能 | 仅管理追溯，无新增功能编号 |
| 关联测试 | 无直接运行用例；管理或来源追溯 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-018

| 字段 | 内容 |
| --- | --- |
| 原始来源 | PlayerGrowth：RPG经验；08_Requirements/OpenIssues.md（RQ-018） |
| 原问题 | 原版死亡经验损失、遗留物内容及回收条件仅有方向描述，不擅自选择保留比例。 |
| 相关功能 | PLAYER-004 |
| 关联测试 | TC-PLAYER-004-01；TC-PLAYER-003-02 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-019

| 字段 | 内容 |
| --- | --- |
| 原始来源 | ClassSystem、PlayerGrowth、ElementSystem；08_Requirements/OpenIssues.md（RQ-019） |
| 原问题 | 脱战允许属性/技能重配和主副元素切换，但进入脱离战斗条件、持续时间和多人边界未给出。 |
| 相关功能 | ATTR-003；ELEMENT-005；SKILL-003 |
| 关联测试 | TC-ATTR-003-01；TC-ELEMENT-005-01；TC-SKILL-003-01；TC-ELEMENT-005-02；TC-SKILL-003-02；TC-INTEGRATION-018-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-020

| 字段 | 内容 |
| --- | --- |
| 原始来源 | ClassSystem：基线；08_Requirements/OpenIssues.md（RQ-020） |
| 原问题 | 一个核心学派和一个隐藏职业分别限制激活，但是否同一激活槽或并列激活未说明；仅分开引用，等待确认。 |
| 相关功能 | CLASS-002；CLASS-005 |
| 关联测试 | TC-CLASS-002-01；TC-CLASS-005-01；TC-CLASS-002-02；TC-INTEGRATION-018-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

### RQ-021

| 字段 | 内容 |
| --- | --- |
| 原始来源 | SpellSystem操作与成长；WorldExploration区域信息；08_Requirements/OpenIssues.md（RQ-021） |
| 原问题 | 快捷栏/轮盘/探索法术书及地图/日志/探测器的并存或替代关系、信息粒度和自动记录均未确定。 |
| 相关功能 | SPELL-010；WORLD-006 |
| 关联测试 | TC-SPELL-010-01；TC-WORLD-006-01 |
| 本轮决定 | 未作新玩法/参数决定；详见分类表和PendingDecisions。 |

## 分类结论

RQ-001与RQ-003主要涉及数值，但精确结算/预算断言仍需确认；RQ-005/006/007/008/009/011/012等同时涉及机制或内容，不能简化为纯数值平衡。RQ-013主要属后续技术/环境验证，当前不执行P06。RQ-015/017为管理追溯，不阻塞游戏功能条件草案；RQ-014预算口径已澄清，不作为时间硬门槛。RQ-020主要影响后续隐藏激活关系，普通单核心行为仍可单独设计。

RQ-007只在选择诅咒/契约/禁忌内容时阻塞该分支；RQ-011仅在合作相应结算/权限分支，不能反向阻断普通单人。RQ-018原版损失未定不能抹掉已确定的永久成长死亡保护。

## 非功能指标确认单独管理

NFR编号独立于21个RQ。性能、稳定、网络、迁移、构建和诊断等工程指标尚未有实测阈值/最终方案，每项在NonFunctionalRequirementsMatrix的“当前阻塞事项”中追踪；不能为了消除阻塞就擅自选存储、协议、工具或最低硬件。
