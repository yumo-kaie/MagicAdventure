# 开发与辅助工具调查

P08调查资料V0.1｜2026-12-16 17:18:46 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜仅P08-01～03

P07已由本轮任务附件§2正式批准结束，归属V0.2（含WORLD-008/BOSS-007混合职责）通过静态审核。本轮只执行P08-01～03具体候选资料调查；未批准最终Mod/组合、未安装/下载Mod JAR、未修改Prism实例、未创建工程/安装依赖/编写功能或原型代码、未运行游戏/原型/性能测试。原193需求、88正式Alpha及设计/技术/归属基线不改。31TR未关闭，31PV、270TC、48NFR仍未执行。公开项目/发行/API证据不是本项目运行兼容通过。

通用格挡/闪避/翻滚/招架/近战动作/动画/状态机优先复用；原创RPG、魔法元素伤害、职业技能、战斗状态、魔法防御/位移/反击及永久数据权威保留。无独立体力规则不改，不把第三方默认数值/附魔/技能/架势当项目设计；缺口按既有GAP处理，不自动恢复通用动作自研。

## 范围

本分类为ModCatalog派生阅读视图，状态/名称/证据以主表为准。前置库按真实组件依赖启用，辅助工具不成为普通成长强制系统；不安装、不批准最终组合。

## MOD-015 JEI物品配方查询（Just Enough Items (JEI)）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | u6dRKJwZ |
| CandidateStatus | Candidate |
| SelectedReleaseID | MR-013 |
| SelectedVersion | 19.76.1.484 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | 物品与配方查询，项目FAQ允许整包；只作辅助，不能泄露/代替个人研究知识 |
| Configuration | 使用组件支持的查询/配置，不新增解锁奖励 |
| DataDriven | 公开集成生态可用于配方显示，原创知识解锁与显示条件需要单独适配 |
| PublicAPI | 源码公开，本轮没有实现原创研究可见性插件；项目元数据两端optional不代表一切功能仅客户端 |
| StaminaAssessment | 不适用 |
| RequiredDependencies | Modrinth:7tEfOcA7 / MOD-022（平台未约束精确版本） |
| OptionalDependencies | Modrinth:BOHUKqOz / MOD-023 |
| ClientServerRequirements | 平台声明 client=optional / server=optional |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | MIT |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 当前选定19.76.1.484新增MezzConfig required、GUI optional；不能沿用“JEI永远零前置”的旧假设 |
| PendingConditions | 与EMI作为查询替代先比较；公开配方可见性/知识隐私及可用运行端分别验证 |
| EvidenceIDs | MS-009；MS-030 |



## MOD-016 EMI物品配方查询（EMI）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | fRiHVvU7 |
| CandidateStatus | Candidate |
| SelectedReleaseID | MR-014 |
| SelectedVersion | 1.1.24+1.21.1+neoforge |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | 物品配方查询替代，当前NeoForge文件平台未列依赖 |
| Configuration | 查询/书签等辅助功能不自动改研究规则 |
| DataDriven | 有公开API说明，具体插件/同步能力待选定时验证 |
| PublicAPI | 公开源码与API文档入口可查，未核项目研究插件兼容 |
| StaminaAssessment | 不适用 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=required / server=optional |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | MIT |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | JEI/EMI同类覆盖不默认都装；元数据空依赖不证明所有生态插件都无要求 |
| PendingConditions | 作为与JEI对照的候选，核配方浏览/研究隐私和目标端需求 |
| EvidenceIDs | MS-011；MS-029 |



## MOD-017 玉信息显示（Jade 🔍）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | nvQzSEkH |
| CandidateStatus | Candidate |
| SelectedReleaseID | MR-015 |
| SelectedVersion | 15.11.0+neoforge |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | 方块实体信息HUD，可客户端独立安装但部分服务器数据需要服务端配合 |
| Configuration | 可配置信息显示；客户端显示不是原创数据权威 |
| DataDriven | API/提供者用于信息展示，原隐藏知识与个人数据不能直接外泄 |
| PublicAPI | 官方说明客户端单装与部分功能服务端要求，元数据两端optional需要结合具体用途 |
| StaminaAssessment | 不适用 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | Modrinth:u6dRKJwZ / MOD-015 |
| ClientServerRequirements | 平台声明 client=optional / server=optional |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | CC-BY-NC-SA-4.0 |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 区域魔力/私有研究信息应按项目授权视图，不能HUD任意读取服务端全部数据 |
| PendingConditions | 核基础HUD、服务器扩展数据、隐私/过期视图和与查询组件集成 |
| EvidenceIDs | MS-013；MS-031 |



## MOD-018 KubeJS（脚本与整合开发工具；只在采用配置/脚本路线时条件使用）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | umyGl7zF |
| CandidateStatus | Conditional |
| SelectedReleaseID | MR-016 |
| SelectedVersion | 2101.7.2-build.381 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | 脚本与整合开发工具；只在采用配置/脚本路线时条件使用，不决定原创业务架构 |
| Configuration | 官方说明部分可reload，部分需要世界/游戏重启，不能一概热更 |
| DataDriven | 可用于已批准内容/配方/整合配置；不把RPG永久账与突破事务默认外包脚本 |
| PublicAPI | 本轮核项目/版本/依赖，未锁定1.21.1事件契约或最终脚本承担边界 |
| StaminaAssessment | 不适用 |
| RequiredDependencies | Modrinth:iHLDc0eo / MOD-025（平台未约束精确版本）；Modrinth:sk9knFPE / MOD-024（平台未约束精确版本） |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=optional / server=optional |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | LGPL-3.0-only |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 所选文件required Rhino与Better Advanced Tooltips；配置可执行能力须限制，候选不代表正式加入开发架构 |
| PendingConditions | 开发前确认脚本边界和重载生命周期；不创建脚本或工程 |
| EvidenceIDs | MS-016；MS-025 |



## MOD-019 ProbeJS（KubeJS开发辅助与类型信息/提示生成）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | JJNYRb4B |
| CandidateStatus | Conditional |
| SelectedReleaseID | MR-017 |
| SelectedVersion | 8.0.3 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | KubeJS开发辅助与类型信息/提示生成 |
| Configuration | 仅开发环境条件使用，不能自动要求玩家安装 |
| DataDriven | 生成辅助资料不等于游戏功能/兼容验证 |
| PublicAPI | 目标8.0.3及KubeJS required元数据可核；当前项目说明可能包含后续工具要求，未锁定精确Java/外部工具链，不安装额外工具 |
| StaminaAssessment | 不适用 |
| RequiredDependencies | Modrinth:umyGl7zF / MOD-018（平台未约束精确版本） |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=required / server=required |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | LGPL-2.1-only |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 平台两端required是该版本元数据，部署到开发测试组合要单独核；不能把开发工具推广为所有玩家依赖 |
| PendingConditions | 如果选用KubeJS再核ProbeJS与它的版本联动及外部依赖，不为当前任务安装任何工具 |
| EvidenceIDs | MS-014；MS-024 |



## MOD-020 spark（性能/线程及内存诊断候选）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | l6YH9Als |
| CandidateStatus | Candidate |
| SelectedReleaseID | MR-018 |
| SelectedVersion | 1.10.124-neoforge |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | 性能/线程及内存诊断候选，不是已验证性能优化方案 |
| Configuration | 按需采样，权限/日志/上传和成本需要后续授权确认 |
| DataDriven | 不接管游戏成长数据，诊断输出注意隐私 |
| PublicAPI | 官方说明原生采样有平台限制，并有Java ThreadMXBean路径；Windows11不能照搬Linux采样能力 |
| StaminaAssessment | 不适用 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=optional / server=optional |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动；Linux原生采样不外推到Windows，Java采样路径需验证 |
| License | GPL-3.0-only |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 本轮不进行P08-11完整优化调查，不测FPS/TPS/内存，也不声称已提速 |
| PendingConditions | 未来获授权后核Windows/Java21实际采样路径、权限、输出与诊断自身成本 |
| EvidenceIDs | MS-012；MS-027 |



## MOD-021 配置菜单（Configured）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | 457570 |
| CandidateStatus | Conditional |
| SelectedReleaseID | MR-019 |
| SelectedVersion | 2.6.3 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | MrCrayfish的配置菜单项目；CF457570，非Modrinth同名HlpEBg3R服务端规则项目 |
| Configuration | 目标文件更改说明涉及Framework配置类型支持；不能据此推定Framework必需依赖 |
| DataDriven | 为其他组件提供配置菜单，不能任意覆盖原创规则 |
| PublicAPI | 官方GitHub存在；本轮目标源码/文件依赖页访问失败，ModID/精确端/最低依赖待核 |
| StaminaAssessment | 不适用 |
| RequiredDependencies | 待核验：目标关系页/源码访问不足，不从Framework改动说明推定必需依赖 |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 未核验（官方页Environment Not Set；不借同名项目补齐） |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | LGPL-3.0（官方页面） |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 已核目标CF文件但硬依赖与运行端不足，保留Conditional；不把同名项目MIT许可套用到此LGPL项目 |
| PendingConditions | 补目标文件依赖、实际ModID及运行端证据后再决定是否纳入候选组合 |
| EvidenceIDs | MS-055；MS-100 |



## MOD-023 Mezz配置界面（MezzConfigGUI）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | BOHUKqOz |
| CandidateStatus | Candidate |
| SelectedReleaseID | MR-021 |
| SelectedVersion | mc1.21.1-0.7.1 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | MezzConfig的可选配置界面；JEI目标发行列optional |
| Configuration | 发现已注册schema并编辑，不能直接写原创永久成长数据 |
| DataDriven | UI扩展能力有官方说明，未做目标版API验证 |
| PublicAPI | required MezzConfig，不能误写为JEI必需GUI |
| StaminaAssessment | 不适用 |
| RequiredDependencies | Modrinth:7tEfOcA7 / MOD-022（平台未约束精确版本） |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=optional / server=optional |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | MIT |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 可选界面不应导致查询基本功能强制引入额外组件 |
| PendingConditions | 按所需配置入口决定是否比较，核只客户端/服务端要求 |
| EvidenceIDs | MS-045；MS-049 |



## MOD-025 高级提示增强（Better Advanced Tooltips）

| 字段 | 本轮结果 |
| --- | --- |
| PlatformProjectID | iHLDc0eo |
| CandidateStatus | Candidate |
| SelectedReleaseID | MR-023 |
| SelectedVersion | 2101.1.0-build.5 |
| ModID | 待核验 |
| ModIDVerification | 未下载JAR且无足够源码元数据，未由slug/文件名猜定 |
| Features | 高级提示信息，当前KubeJS目标文件已拆为required依赖 |
| Configuration | 调试/提示用途，不能自动暴露个人知识或敏感内容 |
| DataDriven | 显示组件/标签信息不代表编辑全部游戏内容的权力 |
| PublicAPI | 本轮核项目说明和依赖链，无项目集成代码 |
| StaminaAssessment | 不适用 |
| RequiredDependencies | 平台所选发行未列required；不证明实际/捆绑/描述依赖均无 |
| OptionalDependencies | 平台所选发行未列optional；不证明不存在可选兼容 |
| ClientServerRequirements | 平台声明 client=required / server=required |
| JavaEnvironment | 目标Java21/Windows11/MC1.21.1/NeoForge21.1.x；组件最低Java和精确平台构建需包/源码另核，当前未启动 |
| License | MIT |
| DistributionConditions | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| KnownCompatibilityAndRuleRisks | 虽然是辅助功能，采用所选KubeJS发行时是它的required依赖；开发/玩家部署范围需分开 |
| PendingConditions | 按KubeJS实际采用与运行端条件处理，不因辅助额外功能新增玩法 |
| EvidenceIDs | MS-057；MS-058 |



