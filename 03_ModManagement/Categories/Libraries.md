> 当前V0.7：P08-01～18静态资料已获本轮用户确认；19/20本轮资料交付待ChatGPT最终审核。156项目/151发行/149依赖/83兼容；60确认根+22支持=82主声明集合；64MRK/31TR未关闭，71MV/31PV/270TC/48NFR均未执行。以下旧时态/旧数量为历史，当前以本节及FinalDependencyClosureReport为准。

## P08-19最小必要库分类

P08选型资料V0.7｜2026-12-18T09:13:48+08:00｜P08-19/20静态资料；GDD V1.1/需求V1.4保持；未下载JAR、安装、锁版或运行

| 分类 | 数量 |
| --- | --- |
| 可选兼容依赖 | 1 |
| 备用／后续／可选依赖，具体父项目启用才引入 | 8 |
| 已确认必要依赖／正式根框架 | 23 |
| 当前无主动采用需求 | 2 |
| 条件Alex分支依赖；不混装 | 4 |
| 条件采用所需依赖（ExtraStorage） | 1 |


| 项目 | 名称 | 分类 |
| --- | --- | --- |
| MOD-013 | Cloth Config API | 已确认必要依赖／正式根框架 |
| MOD-014 | playerAnimator | 已确认必要依赖／正式根框架 |
| MOD-022 | MezzConfig | 已确认必要依赖／正式根框架 |
| MOD-024 | Rhino | 已确认必要依赖／正式根框架 |
| MOD-030 | Curios API | 已确认必要依赖／正式根框架 |
| MOD-038 | Simply Tooltips | 已确认必要依赖／正式根框架 |
| MOD-039 | Fzzy Config | 已确认必要依赖／正式根框架 |
| MOD-040 | Architectury API | 已确认必要依赖／正式根框架 |
| MOD-041 | oωo (owo-lib) | 备用／后续／可选依赖，具体父项目启用才引入 |
| MOD-042 | Placebo | 已确认必要依赖／正式根框架 |
| MOD-043 | Patchouli | 备用／后续／可选依赖，具体父项目启用才引入 |
| MOD-045 | Apothic-Spawners | 备用／后续／可选依赖，具体父项目启用才引入 |
| MOD-046 | Apothic-Enchanting | 备用／后续／可选依赖，具体父项目启用才引入 |
| MOD-047 | Geckolib | 已确认必要依赖／正式根框架 |
| MOD-048 | Puzzles Lib | 已确认必要依赖／正式根框架 |
| MOD-050 | Kotlin for Forge | 已确认必要依赖／正式根框架 |
| MOD-051 | Lionfish-API | 已确认必要依赖／正式根框架 |
| MOD-052 | Resourceful Lib | 备用／后续／可选依赖，具体父项目启用才引入 |
| MOD-074 | YUNG's API | 已确认必要依赖／正式根框架 |
| MOD-075 | Lithostitched | 已确认必要依赖／正式根框架 |
| MOD-076 | TerraBlender | 备用／后续／可选依赖，具体父项目启用才引入 |
| MOD-077 | GlitchCore | 备用／后续／可选依赖，具体父项目启用才引入 |
| MOD-078 | Cumulus | 备用／后续／可选依赖，具体父项目启用才引入 |
| MOD-102 | Searchables | 已确认必要依赖／正式根框架 |
| MOD-105 | FTB Library (NeoForge) | 已确认必要依赖／正式根框架 |
| MOD-106 | FTB Teams (NeoForge) | 已确认必要依赖／正式根框架 |
| MOD-107 | FTB XMod Compat | 可选兼容依赖 |
| MOD-114 | Citadel (Unofficial Port) | 条件Alex分支依赖；不混装 |
| MOD-115 | CodxLib | 条件Alex分支依赖；不混装 |
| MOD-116 | Citadel | 条件Alex分支依赖；不混装 |
| MOD-119 | Citadel Up | 条件Alex分支依赖；不混装 |
| MOD-134 | Sophisticated Core | 已确认必要依赖／正式根框架 |
| MOD-146 | Balm | 已确认必要依赖／正式根框架 |
| MOD-147 | libIPN | 已确认必要依赖／正式根框架 |
| MOD-148 | EdivadLib | 条件采用所需依赖（ExtraStorage） |
| MOD-149 | CodeChicken Lib | 已确认必要依赖／正式根框架 |
| MOD-150 | GuideME | 当前无主动采用需求 |
| MOD-151 | Iceberg | 已确认必要依赖／正式根框架 |
| MOD-153 | ValkyrieLib | 当前无主动采用需求 |

23主库为静态声明口径，真实最小安装集合仍待JAR/端/启动核查；Corpse内嵌Java库单列，不伪造Mod。

---

## 历史正文（保留原始时态）

# 前置库及依赖管理

P08调查资料V0.1｜2026-12-16 17:18:46 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜仅P08-01～03

P07已由本轮任务附件§2正式批准结束，归属V0.2（含WORLD-008/BOSS-007混合职责）通过静态审核。本轮只执行P08-01～03具体候选资料调查；未批准最终Mod/组合、未安装/下载Mod JAR、未修改Prism实例、未创建工程/安装依赖/编写功能或原型代码、未运行游戏/原型/性能测试。原193需求、88正式Alpha及设计/技术/归属基线不改。31TR未关闭，31PV、270TC、48NFR仍未执行。公开项目/发行/API证据不是本项目运行兼容通过。

通用格挡/闪避/翻滚/招架/近战动作/动画/状态机优先复用；原创RPG、魔法元素伤害、职业技能、战斗状态、魔法防御/位移/反击及永久数据权威保留。无独立体力规则不改，不把第三方默认数值/附魔/技能/架势当项目设计；缺口按既有GAP处理，不自动恢复通用动作自研。

## 范围

本分类为ModCatalog派生阅读视图，状态/名称/证据以主表为准。前置库按真实组件依赖启用，辅助工具不成为普通成长强制系统；不安装、不批准最终组合。

## MOD-013 Cloth Config API（配置界面库）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | 9s6osm5g |
| CandidateStatus | Candidate |
| SelectedReleaseID | MR-011 |
| SelectedVersion | 15.0.166+neoforge |
| ModID | cloth_config |
| ModIDVerification | 目标动作组件源码的required ModID引用可核；该库发行JAR自身仍待复核 |
| Features | 配置界面库，因Better Combat/Combat Roll目标文件required依赖引入调查 |
| Configuration | 为使用它的组件提供配置界面，不代表可修改任意原创规则 |
| DataDriven | 各组件使用的具体配置模型需对应版本核验 |
| PublicAPI | 项目公开源码存在；本轮仅核库及依赖元数据，未编译调用 |
| StaminaAssessment | 不适用 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=optional / server=optional |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | LGPL-3.0-only |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 仅在采用真实依赖它的候选时安装；不是全包统一必装前置 |
| PendingConditions | 固定候选所需最低范围，核15.0.166文件与组件加载；未安装 |
| EvidenceIDs | MS-039；MS-040；MS-093 |



## MOD-014 玩家动画库（playerAnimator）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | gedNE4y2 |
| CandidateStatus | Candidate |
| SelectedReleaseID | MR-012 |
| SelectedVersion | 2.0.4+1.21.1-forge |
| ModID | playeranimator |
| ModIDVerification | 目标动作组件源码的required ModID引用可核；该库发行JAR自身仍待复核 |
| Features | 玩家动画库，目标近战/翻滚文件required依赖 |
| Configuration | 动画承载，不能作为攻击命中或闪避成功真值 |
| DataDriven | 公开开发者入口，具体动画资源接口待版本复核 |
| PublicAPI | 目标发行标签含NeoForge，尽管版本字符串含forge；不能仅凭字符串排除或认为所有Forge文件可用 |
| StaminaAssessment | 不适用 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | Modrinth:aRnIEV0F / 外部待核项目 |
| ClientServerRequirements | 平台声明 client=required / server=required |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | MIT |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 库版本应由所选动作组件共同约束，不能替换为1.21.6+的另一Player Animation Library项目 |
| PendingConditions | 核2.0.4+1.21.1-forge实际元数据/加载器与双方依赖约束，做动画冲突隔离 |
| EvidenceIDs | MS-041；MS-042；MS-093 |



## MOD-022 MezzConfig（轻量配置库）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | 7tEfOcA7 |
| CandidateStatus | Candidate |
| SelectedReleaseID | MR-020 |
| SelectedVersion | 0.7.4 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | 轻量配置库，因当前JEI及MezzConfigGUI required依赖调查 |
| Configuration | 官方说明支持客户端/世界/服务端配置及同步，实际使用各字段由组件决定 |
| DataDriven | 提供配置schema/变更和重启要求；不是游戏规则授权来源 |
| PublicAPI | 公开源码/示例入口，本轮未编译或测试API |
| StaminaAssessment | 不适用 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=optional / server=optional |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | MIT |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 选择JEI目标发行才有相应必需关系，不能推广为全包必装 |
| PendingConditions | 检查精确JEI/GUI库版本范围及与Java21目标环境实际加载 |
| EvidenceIDs | MS-046；MS-051 |



## MOD-024 Rhino（供Mod使用的Rhino JavaScript引擎分支）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | sk9knFPE |
| CandidateStatus | Candidate |
| SelectedReleaseID | MR-022 |
| SelectedVersion | 2101.2.8-build.91+Rhino-1.21 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | 供Mod使用的Rhino JavaScript引擎分支，因KubeJS目标文件required调查 |
| Configuration | 不直接给玩家新增玩法 |
| DataDriven | 脚本引擎不等于允许脚本接管核心权威数据 |
| PublicAPI | 官方说明不依赖已移除Nashorn；本轮不运行脚本、不证明所有脚本安全或可用 |
| StaminaAssessment | 不适用 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=optional / server=optional |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | MPL-2.0 |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 仅采用KubeJS时按相容版本核，Java21兼容需对应文件和启动验证 |
| PendingConditions | 与KubeJS一起固定版本/重载和失败恢复边界 |
| EvidenceIDs | MS-050；MS-056 |

## P08第二批由实际依赖新增的候选

P08调查资料V0.2｜2026-12-16 17:52:58 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜P08-04～06

| MOD | 名称 | 所选MR/版本 | 状态/边界 |
| --- | --- | --- | --- |
| MOD-038 | Simply Tooltips（条件前置库） | MR-034 0.1.5 | Candidate；前置库只有采用依赖它的项目时才需要；项目级依赖未给最低版本不推定兼容。 |
| MOD-039 | Fzzy Config（条件前置库） | MR-035 0.7.7+fix1+1.21+neoforge | Candidate；前置库只有采用依赖它的项目时才需要；项目级依赖未给最低版本不推定兼容。 |
| MOD-040 | Architectury API（条件前置库） | MR-036 13.0.12+neoforge | Candidate；前置库只有采用依赖它的项目时才需要；项目级依赖未给最低版本不推定兼容。 |
| MOD-041 | oωo (owo-lib)（条件前置库） | MR-037 0.12.15.6-beta.1+1.21 | Candidate；前置库只有采用依赖它的项目时才需要；项目级依赖未给最低版本不推定兼容。 |
| MOD-042 | Placebo（条件前置库） | MR-038 1.21.1-9.9.4 | Candidate；前置库只有采用依赖它的项目时才需要；项目级依赖未给最低版本不推定兼容。 |
| MOD-043 | Patchouli（条件前置库） | MR-039 1.21.1-93-neoforge | Candidate；前置库只有采用依赖它的项目时才需要；项目级依赖未给最低版本不推定兼容。 |
| MOD-044 | Apothic Attributes（条件前置库） | MR-040 1.21.1-2.11.0 | Conditional；独立内容模块有额外玩法副作用，不能按纯库处理。 |
| MOD-045 | Apothic-Spawners（条件前置库） | MR-041 1.21.1-1.4.0 | Conditional；独立内容模块有额外玩法副作用，不能按纯库处理。 |
| MOD-046 | Apothic-Enchanting（条件前置库） | MR-042 1.21.1-1.6.4 | Conditional；独立内容模块有额外玩法副作用，不能按纯库处理。 |
| MOD-047 | Geckolib（条件前置库） | MR-043 4.9.6 | Candidate；前置库只有采用依赖它的项目时才需要；项目级依赖未给最低版本不推定兼容。 |
| MOD-048 | Puzzles Lib（条件前置库） | MR-044 21.1.66 | Candidate；前置库只有采用依赖它的项目时才需要；项目级依赖未给最低版本不推定兼容。 |
| MOD-050 | Kotlin for Forge（条件前置库） | MR-046 5.13.0 | Candidate；前置库只有采用依赖它的项目时才需要；项目级依赖未给最低版本不推定兼容。 |
| MOD-051 | Lionfish-API（条件前置库） | MR-047 3.1 | Candidate；前置库只有采用依赖它的项目时才需要；项目级依赖未给最低版本不推定兼容。 |
| MOD-052 | Resourceful Lib（条件前置库） | MR-048 3.0.12 | Candidate；前置库只有采用依赖它的项目时才需要；项目级依赖未给最低版本不推定兼容。 |

Cloth Config、KubeJS、Rhino、BAT原编号不变，没有重复登记。FTB目标清单未取到，不凭当前26.1.2分支版本添加FTB外置库；保留MD证据缺口。Heracles的Resourceful Lib有1.21.1源码依据，Hermes/Olympus为嵌入线索，不列外置必装。

## P08第三批真实依赖增量

P08调查资料V0.3｜2026-12-17 09:31:16 +08:00｜仅P08-07～09｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

| MOD | 名称 | 所选MR | 职责/范围 |
| --- | --- | --- | --- |
| MOD-074 | YUNG's API（实际依赖驱动的条件前置） | MR-069 | YUNG系列结构公共API，仅由两个真实required使用者驱动。 |
| MOD-075 | Lithostitched（实际依赖驱动的条件前置） | MR-070 | 世界生成扩展基础能力；Terralith/Tectonic/RU所选发行均要求，不能据通用API推定任意组合互兼容。 |
| MOD-076 | TerraBlender（实际依赖驱动的条件前置） | MR-071 | 生物群系分布接入库；本轮BOP真实required，RU0.6不套其旧版依赖。 |
| MOD-077 | GlitchCore（实际依赖驱动的条件前置） | MR-072 | Glitchfiend公共基础库；BOP目标文件required，所选文件为beta。 |
| MOD-078 | Cumulus（实际依赖驱动的条件前置） | MR-073 | Aether使用的公共功能库；2.0.7为所选Aether嵌入声明，2.0.8仅单库调查样本，不默认外置升级。 |

复用MOD-031 Accessories、MOD-041 owo、MOD-052 Resourceful Lib，不重复登记。Aether绑定的嵌入Accessories beta.48/Cumulus2.0.7另有MR证据，保留现有外置选定样本；内嵌不等外置必装。Blue Skies无目标文件，不为其旧Structure Gel依赖额外添加候选。
