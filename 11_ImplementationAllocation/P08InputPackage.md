# P07-08 P08筛选输入包（未进入P08）

P07候选归属基线V0.2｜2026-12-16 15:59:40 +08:00｜GDD V1.1/需求V1.4/P06技术V0.4保持｜P07-05～08资料分析，未开发/原型/游戏验证

P07-01～04已按本轮用户附件§2通过静态审核。本轮执行05～08及完成报告，形成候选归属基线V0.2，P07最终验收仍待ChatGPT。没有最终Mod列表/架构、没有候选Mod调查或API满足性结论。原193功能/88普通Alpha及GDD V1.1/需求V1.4/P06 V0.4保持，31TR未关闭，31PV/270TC/48NFR均未执行。所有工作类型、业务包与复杂度只为相对范围分析，不是独立Java模块/Mod、排期、人日、工时或代码行数。

整包负责完整交付，原创Mod保留RPG/属性/元素魔力/研究法术/职业技能/仪式/挑战资格/永久数据与原创战斗规则；平台/第三方提供通用能力和内容，配置/有限适配衔接，项目负责联合验收。通用格挡/闪避/招架/翻滚/近战动作/武器动作连招/状态机优先第三方，不默认自研；原创魔法防御/位移/反击独立，不因此新增具体法术/职业。缺可靠能力时只提交取舍/额外自研候选等待负责人确认，不能自动实施或降低核心Alpha范围。

## 完整输入索引

| 项目相对路径 | 用途 |
| --- | --- |
| MagicAdventure_GDD_V1.1.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 00_ProjectManagement/DesignDecisions_P05-10.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 08_Requirements/RequirementsMatrix.csv | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 08_Requirements/Alpha01ScopeMatrix.csv | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 08_Requirements/Alpha01AcceptanceBaseline.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 08_Requirements/TestCaseMatrix.csv | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 08_Requirements/NonFunctionalRequirementsMatrix.csv | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 10_TechnicalFeasibility/TechnicalFeasibilityMatrix.csv | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 10_TechnicalFeasibility/TechnicalSubrangeTracking.csv | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 10_TechnicalFeasibility/TechnicalSources.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 10_TechnicalFeasibility/SourceEvidence.json | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 10_TechnicalFeasibility/TechnicalRiskRegister.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 10_TechnicalFeasibility/PrototypeValidationPlan.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 10_TechnicalFeasibility/PrototypeExecutionRoadmap.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 11_ImplementationAllocation/ImplementationAllocationMatrix.csv | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 11_ImplementationAllocation/Alpha01ImplementationBoundary.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 11_ImplementationAllocation/OriginalDevelopmentScope.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 11_ImplementationAllocation/DevelopmentWorkPackages.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 11_ImplementationAllocation/DevelopmentWorkPackageMatrix.csv | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 11_ImplementationAllocation/ThirdPartyCapabilityMatrix.csv | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 11_ImplementationAllocation/ThirdPartySelectionCriteria.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 11_ImplementationAllocation/CompatibilityRequirements.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 11_ImplementationAllocation/CapabilityGapAndFallback.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 11_ImplementationAllocation/P07AllocationConclusion.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 09_AIReports/PendingDecisions.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |
| 09_AIReports/P07CompletionReport.md | 正式基线/当前归属或筛选主源、风险原型、未决与验收追溯；具体哈希见PackageManifest |



## 能力优先级/Alpha边界

见ThirdPartyCapabilityMatrix原TPC15逐项字段；P08-C0/C1/C2/C3仅能力核查顺序建议，不是游戏P0～P4/Mod排名。优先核Alpha通用闪避/格挡等可靠能力，再按当期内容与可选后期/工程条件分析；一个组件多能力/多组件一能力/原版已满足分别记录，不能默认全部安装。

## 筛选和版本来源核验

使用ThirdPartySelectionCriteria的SC-01～06与空字段模板，未来记录真实项目/来源页、精确文件版本/校验和、MC/NeoForge/Java/运行端/依赖、配置/公开语义、冲突/维护和许可证及所需分发证据。未知/有条件不标满足，其他版本/加载器或宣传不能代替目标证据。本轮所有具体名称/版本/排名/评价/选型结果留空，未发起查询。

## 设计保护与联合验收

原创RPG等级/十阶/经验转换/六属性/元素亲和/MP/职业学派技能/法术研究创造/个人资格和普通路线及无体力不被组件未经确认覆盖。WORLD-008和BOSS-007保留内容优先复用但归混合职责，必须有阶段/证据/奖励或不同构筑魔法职业元素联动联合验证，不能只看实体/结构存在。

## 兼容/缺口/原型/未决输入

CP8给所需语义/输出/权威/去重与验收要求；GAP9六步处理，仅可选/非核心体验可提出取舍，额外自研需负责人重确认；ALQ9说明当前/前置/阶段/责任及P08/开发分别阻塞。TR31未关闭、PV31未执行；第三方相关分支须候选/精确版本/语义和隔离配置后才可能执行，完整M7独立。

## 进入P08建议条件与停止

先由用户主动上传本轮P07审核包，等待ChatGPT最终资料审核和用户新授权。无需先关闭全部ALQ或执行全部PV；具体定案/开发/精确验收仍需当期规格与相应证据。当前只建立输入，不实际筛选任何Mod、不安装、不建工程或运行测试。

