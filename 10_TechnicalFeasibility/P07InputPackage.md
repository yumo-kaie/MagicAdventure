# P07分析输入包（尚未执行P07）

P06技术研究资料V0.4｜2026-12-16 14:55:12 +08:00｜GDD V1.1/需求V1.4保持｜P06-13/14资料整合与静态核验，未原型/游戏验证

研究覆盖不是实现验证。F1仅限所列公开基础能力，F2组合/自主业务候选，F3兼容/性能风险较高，F4关键问题需验证，F5无可靠路径，FX原延期；E0线索/缺口、E1同版文档、E2版本API/源码基元或映射声明，E3/E4为0。原F/E按首次主记录范围统计，不是整项功能结论、开发顺序或审批。主矩阵193行×23字段原字节保持；后补研究按功能ID+技术任务关联，不拿最高级别拼成完整功能证明。31风险均未关闭；31PV、270TC、48NFR均未执行。具体21.1.x发行构建/架构/协议未定，所有未来运行步骤都需另行授权。

## 输入与职责

本文件整理输入，不批准最终实现归属或具体第三方列表。原需求管理领域不是Java模块/独立Mod数量。输入有未定规格是显式阻塞，不要求靠臆造参数使文件看似完备。

<a id="reuse-boundary"></a>

## 本轮明确的原创与第三方复用约束

本轮用户§3/4明确的后续实现归属约束：整合包提供完整魔法RPG体验；原创Mod重点负责RPG成长、突破、原创属性、元素魔力、法术创造与执行、研究、职业技能、仪式、诅咒契约禁忌、原创战斗规则和永久数据。通用格挡/闪避/招架、通用近战动作、攻击动画、武器连招及通用动作状态机优先第三方复用，原创Mod研究兼容层接收可靠行为并触发原创效果。该方向已由本轮明确提出，不再作为“是否优先第三方”的未决问题；具体功能归属、API、适配及Java模块尚未确定，P07未执行。

原整合包193项需求与88项Alpha子范围不删改。通用防御/位移动作与原创魔法防御、魔法位移、魔法反击必须分开辨认；第三方优先不意味着删除原创能力或把它们交给同一通用状态机。原自主通用动作路径只保留历史/备用研究，不能默认进入原创开发清单，也未自动授权启动备用实现。尚无具体第三方候选，不能凭NeoForge基元或方法名推定某Mod接口/事件/许可状态。本轮未检索或筛选任何具体Mod。


## 实际输入清单

| 相对项目路径 | 用途/定位 |
| --- | --- |
| MagicAdventure_GDD_V1.1.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 00_ProjectManagement/DesignDecisions_P05-10.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 08_Requirements/RequirementsMatrix.csv | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 08_Requirements/FunctionalRequirements.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 08_Requirements/Alpha01ScopeMatrix.csv | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 08_Requirements/Alpha01Scope.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 08_Requirements/Alpha01AcceptanceBaseline.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 08_Requirements/RequirementDependencies.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 08_Requirements/DevelopmentOrder.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 08_Requirements/TestCaseMatrix.csv | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 08_Requirements/NonFunctionalRequirementsMatrix.csv | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 08_Requirements/OpenIssues.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 10_TechnicalFeasibility/TechnicalFeasibilityMatrix.csv | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 10_TechnicalFeasibility/TechnicalSubrangeTracking.csv | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 10_TechnicalFeasibility/TechnicalSources.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 10_TechnicalFeasibility/SourceEvidence.json | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 10_TechnicalFeasibility/TechnicalRiskRegister.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 10_TechnicalFeasibility/PrototypeValidationPlan.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 10_TechnicalFeasibility/PrototypeExecutionRoadmap.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 10_TechnicalFeasibility/P06-14_FeasibilityConclusion.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 09_AIReports/PendingDecisions.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |
| 09_AIReports/P06CompletionReport.md | 正式基线/当前研究或管理记录；旧版本时态按CurrentStatus区分，具体哈希由PackageManifest记录 |



## P07需要回答的问题

| 问题 | 所需输入/约束 | 当前结论 |
| --- | --- | --- |
| 哪些由原创Mod负责 | 负责人列明的原创重点+逐功能子范围/现有业务证据 | 重点方向明确，最终逐项边界未分析 |
| 哪些复用第三方 | 通用动作优先方向+MC/NeoForge精确版本/行为完成证据、装备/Boss/世界潜力 | 候选未选，未填写具体Mod/API |
| 哪些用配置/数据驱动 | 已批准参数/定义及加载/重载机制、引用/迁移和数据覆盖 | 只列候选，不把候选数值当正式配置 |
| 哪些需要兼容层 | 第三方动作/伤害/装备/Boss真实信号与原创语义的职责 | 防重复命中/MP扣款/奖与资格，未确定适配实现 |
| 缺可靠候选或接口怎么办 | F4/E0/风险/PV记录和具体业务必要条件 | 比较配置/公开接口适配等；备用自研需另行讨论授权，不自动回退 |
| 何时执行原型 | 31PV分组、优先级、候选条件及依赖图 | 对应核心选择/系统开发/选型后/M7分支分别安排，不全部先做 |



## 原型/规格门槛

核心实施前：构建差集、权威数据/复制/恢复、XP真值/精度/事件取消、物品与突破/池一致性、法术合法性/资源预算。对应系统前：当期属性/脱战/反应/知识/仪式/装备/技能。选型后：动作/装备/Boss/结构维度对应版本接口。完整多人/性能：M7和代表性实际规模。特殊力量/终局：对应可选阶段，不阻塞普通Alpha。AD-02/03/06/07/10/11和21RQ继续追溯；100最终池不擅定。

## 交接与停止

先由用户主动上传本轮P06审核包；待ChatGPT最终审核及用户新指令。无具体Mod筛选、无架构/归属最终确定、无原型/游戏/性能验证。

