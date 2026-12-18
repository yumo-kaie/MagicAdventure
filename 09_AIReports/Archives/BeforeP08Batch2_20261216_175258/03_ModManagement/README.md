# P08第三方Mod候选管理入口

P08调查资料V0.1｜2026-12-16 17:18:46 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜仅P08-01～03

P07已由本轮任务附件§2正式批准结束，归属V0.2（含WORLD-008/BOSS-007混合职责）通过静态审核。本轮只执行P08-01～03具体候选资料调查；未批准最终Mod/组合、未安装/下载Mod JAR、未修改Prism实例、未创建工程/安装依赖/编写功能或原型代码、未运行游戏/原型/性能测试。原193需求、88正式Alpha及设计/技术/归属基线不改。31TR未关闭，31PV、270TC、48NFR仍未执行。公开项目/发行/API证据不是本项目运行兼容通过。

通用格挡/闪避/翻滚/招架/近战动作/动画/状态机优先复用；原创RPG、魔法元素伤害、职业技能、战斗状态、魔法防御/位移/反击及永久数据权威保留。无独立体力规则不改，不把第三方默认数值/附魔/技能/架势当项目设计；缺口按既有GAP处理，不自动恢复通用动作自研。
| 口径 | 实际结果 |
| --- | --- |
| 独立调查登记项目 | 27 |
| 已逐字段核验目标发行 | 23 |
| 有目标1.21.1/NeoForge文件证据的项目 | 23 |
| 仅平台发布哈希，未本地比对 | 21 |
| 无可靠发布哈希 | 2 |
| 依赖关系 | 17 |
| 兼容/重叠/身份关系 | 12 |
| 候选风险/未来验证场景 | 12 / 12 |
| Approved/Installed/Validated | 0 / 0 / 0 |

| 候选状态 | 项目数 |
| --- | --- |
| Candidate | 11 |
| Conditional | 8 |
| Deferred | 4 |
| Shortlisted | 4 |


## 目录与数据权威

复用原03_ModManagement，原ModCandidates/ModCompatibility/ModConfiguration空目录保留，没有重复管理根目录。

[原则](ModSelectionPrinciples.md)、[筛选条件](ModSelectionCriteria.md)、[项目候选主表](ModCatalog.csv)、[发行文件主表](ModReleaseMatrix.csv)、[字段说明](ModCatalogFields.md)、[依赖](ModDependencyMatrix.csv)、[兼容](ModCompatibilityMatrix.csv)、[来源登记](ModSourceRegister.md)、[可机器读取证据](SourceEvidence.json)。

[前置库](Categories/Libraries.md)、[开发及辅助工具](Categories/DevelopmentTools.md)、[战斗候选](Categories/Combat.md)、[战斗比较](CombatCandidateComparison.md)、[三类组合](CombatIntegrationOptions.md)、[Alpha候选](Alpha01/CandidateMods.md)、[候选风险](CandidateRiskRegister.md)、[后续验证条件](Validation/ModValidationPlan.md)。候选主记录不替代11目录能力需求或08需求基线。

## 名称管理

中文名与项目身份分开管理。名称来源依次为官方中文名、官方汉化资源、MC百科等中文社区通用名、其他可靠社区译名、合理暂译；没有可靠译名时保留官方原名并给中文功能说明。TranslationStatus使用Official/Community/Provisional/Untranslated。暂译不能写成官方译名。

文档优先显示“中文译名（官方原名）”；无译名则显示原名与中文功能说明。CSV分别保存ChineseName、OriginalName、ModID、ChineseNameSource、ChineseNameSourceURL、TranslationStatus。项目ID、发行ID、文件名和技术接口名保持原文；ModID未核验时明确待核，不以文件名或slug猜定。相近中文名必须用作者/平台项目ID/官方来源区分，依赖关联使用稳定内部编号和真实平台ID，不使用中文名作为键。此规范适用于P08及后续调查、筛选、比较、安装、测试、版本维护和发布。


## 项目索引

| MOD | 展示名（不作身份键） | 平台项目ID | 当前状态 | 目标发行追踪 |
| --- | --- | --- | --- | --- |
| MOD-001 | 史诗战斗（Epic Fight） | Modrinth:vu3NZ5Ma | Conditional | MR-001 |
| MOD-002 | 更好的战斗（Better Combat） | Modrinth:5sy6g3kz | Shortlisted | MR-002 |
| MOD-003 | 战斗翻滚（Combat Roll） | Modrinth:wGKYL7st | Shortlisted | MR-003 |
| MOD-004 | 灵活闪避（Flexible Dodge） | Modrinth:HBbTRMVS | Shortlisted | MR-004 |
| MOD-005 | 盾牌扩展（Shield Expansion） | Modrinth:sjxWxSao | Shortlisted | MR-005 |
| MOD-006 | 盾牌与招架（Shield &amp; Parry） | Modrinth:6rqDqhrb | Conditional | MR-006 |
| MOD-007 | 盾牌弹反（Shield Parry） | CurseForge:293702 | Candidate | MR-007 |
| MOD-008 | 跑酷！（ParCool!） | Modrinth:Fsvx2bdR | Conditional | MR-008 |
| MOD-009 | 官方史诗跑酷兼容（[Official] Epic ParCool） | Modrinth:NfOLe8St | Conditional | MR-009 |
| MOD-010 | 盾牌弹反（Shield Parry） | Modrinth:L8Q2k01z | Conditional | MR-010 |
| MOD-011 | 盾牌招架（Shield Parry） | Modrinth:tQ6QcxFQ | Deferred | 无已核目标发行 |
| MOD-012 | 史诗战斗跑酷兼容旧版（Epic Compat: ParCool） | Modrinth:2hNqxmi2 | Deferred | 无已核目标发行 |
| MOD-013 | Cloth Config API（配置界面库） | Modrinth:9s6osm5g | Candidate | MR-011 |
| MOD-014 | 玩家动画库（playerAnimator） | Modrinth:gedNE4y2 | Candidate | MR-012 |
| MOD-015 | JEI物品配方查询（Just Enough Items (JEI)） | Modrinth:u6dRKJwZ | Candidate | MR-013 |
| MOD-016 | EMI物品配方查询（EMI） | Modrinth:fRiHVvU7 | Candidate | MR-014 |
| MOD-017 | 玉信息显示（Jade 🔍） | Modrinth:nvQzSEkH | Candidate | MR-015 |
| MOD-018 | KubeJS（脚本与整合开发工具；只在采用配置/脚本路线时条件使用） | Modrinth:umyGl7zF | Conditional | MR-016 |
| MOD-019 | ProbeJS（KubeJS开发辅助与类型信息/提示生成） | Modrinth:JJNYRb4B | Conditional | MR-017 |
| MOD-020 | spark（性能/线程及内存诊断候选） | Modrinth:l6YH9Als | Candidate | MR-018 |
| MOD-021 | 配置菜单（Configured） | CurseForge:457570 | Conditional | MR-019 |
| MOD-022 | MezzConfig（轻量配置库） | Modrinth:7tEfOcA7 | Candidate | MR-020 |
| MOD-023 | Mezz配置界面（MezzConfigGUI） | Modrinth:BOHUKqOz | Candidate | MR-021 |
| MOD-024 | Rhino（供Mod使用的Rhino JavaScript引擎分支） | Modrinth:sk9knFPE | Candidate | MR-022 |
| MOD-025 | 高级提示增强（Better Advanced Tooltips） | Modrinth:iHLDc0eo | Candidate | MR-023 |
| MOD-026 | Mining Master（只核Shield Expansion目标文件列出的可选Mining Master身份；不开展其装备内容筛选） | Modrinth:Xu8V0UlK | Deferred | 无已核目标发行 |
| MOD-027 | Configured（Jack的同名Configured：服务端细粒度规则项目） | Modrinth:HlpEBg3R | Deferred | 无已核目标发行 |



## 统计范围

只登记已实际读取元数据/官方文件身份的27项目。4个Deferred不是凭资料缺失判不可用：包含旧版或不属于当前目标的身份/可选依赖参考。搜索结果中的其他名称不自动登记或算已调查。所选发行23份按项目各一条，读取过滤列表中的其他版本不计为独立项目或本轮逐项发行核验。

## 停止边界

本批01～03资料待ChatGPT审核及负责人取舍，不自动P08-04/11，不安装或验证组合。历史时间戳中的“P07待审核/不筛选”为旧状态，本轮附件授权优先。

