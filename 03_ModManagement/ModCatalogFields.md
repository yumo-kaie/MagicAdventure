> 当前V0.7：P08-01～18静态资料已获本轮用户确认；19/20本轮资料交付待ChatGPT最终审核。156项目/151发行/149依赖/83兼容；60确认根+22支持=82主声明集合；64MRK/31TR未关闭，71MV/31PV/270TC/48NFR均未执行。以下旧时态/旧数量为历史，当前以本节及FinalDependencyClosureReport为准。

## V0.7派生表与闭包口径

P08选型资料V0.7｜2026-12-18T09:13:48+08:00｜P08-19/20静态资料；GDD V1.1/需求V1.4保持；未下载JAR、安装、锁版或运行

保留46/24/12/12权威字段；US20字段独立记录用户状态，当前142条含非项目名称/原则。FinalModSelectionMatrix156×28仅按US/MD/Catalog派生；VC151×18逐MR记录运行范围/构建pin/适用组，未知不推断。环境25字段保持，旧217历史+156唯一当前处置+逐组用途=847。AA扩为156×10，仅静态，不等实际Jar扫描。六名称字段不变，项目ID/ModID/文件/技术接口不翻译。

---

## 历史正文（保留原始时态）

> 当前第七批（保留P08 V0.6基线）：仅17/18静态资料；156项目/151发行，61MRK Open、69MV未执行。用户选型与实际验证分离；旧时态保留追溯。当前入口见UserModSelectionBaseline及本批专题。

> 当前V0.6：S01～S13用户设计选型已登记；采用状态见03_ModManagement/UserModSelectionBaseline.md及UserModSelectionMatrix.csv（以项目根目录为相对基准）。旧未批准/候选数量文字保留历史时态；未安装/锁版/运行仍有效。当前122项目/119发行，50MRK Open，51MV未执行。

# Mod候选与发行矩阵字段说明

P08调查资料V0.1｜2026-12-16 17:18:46 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜仅P08-01～03


## 主源关系

ModCatalog.csv每独立项目一行；ModReleaseMatrix.csv每发行文件一行，项目摘要只引用SelectedReleaseID。依赖/兼容表均使用MOD/MR及真实平台ID。不得用中文译名或文件名串判断身份。

## 名称管理

中文名与项目身份分开管理。名称来源依次为官方中文名、官方汉化资源、MC百科等中文社区通用名、其他可靠社区译名、合理暂译；没有可靠译名时保留官方原名并给中文功能说明。TranslationStatus使用Official/Community/Provisional/Untranslated。暂译不能写成官方译名。

文档优先显示“中文译名（官方原名）”；无译名则显示原名与中文功能说明。CSV分别保存ChineseName、OriginalName、ModID、ChineseNameSource、ChineseNameSourceURL、TranslationStatus。项目ID、发行ID、文件名和技术接口名保持原文；ModID未核验时明确待核，不以文件名或slug猜定。相近中文名必须用作者/平台项目ID/官方来源区分，依赖关联使用稳定内部编号和真实平台ID，不使用中文名作为键。此规范适用于P08及后续调查、筛选、比较、安装、测试、版本维护和发布。

| 主表字段 | 含义 |
| --- | --- |
| CandidateID | 稳定项目追踪键，不按版本或中文名重建 |
| ChineseName | 中文名称；Untranslated可留空并由Features给中文功能说明 |
| OriginalName | 平台正式原名，保持大小写/标点/官方前缀，中文翻译不修改 |
| ModID | 实际加载器标识；待核验不由slug/文件名推断 |
| ModIDVerification | 标明来自自身源码还是其他组件引用，未下载JAR不得称字节验证 |
| ChineseNameSource | 官方/汉化/社区/暂译的具体依据和限制 |
| ChineseNameSourceURL | 实际译名页；暂译可给作为功能依据的官方页并明确不是译名权威；Untranslated可空 |
| TranslationStatus | Official/Community/Provisional/Untranslated，与CandidateStatus分开 |
| DisplayName | 由中文名+官方原名派生，无中文时保留原名+功能说明，不作身份键 |
| Platform | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| PlatformProjectID | 真实平台项目身份，不是ModID或内部MOD号 |
| AuthorOrTeam | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| Category | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| RelatedTPC | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| RelatedFR | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| RelatedCP | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| Scope | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| OfficialProjectURL | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| OfficialSourceURL | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| OfficialDownloadSource | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| TargetMinecraft | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| TargetLoader | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| SelectedReleaseID | 关联发行表MR号，不新建独立项目 |
| SelectedVersion | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| SelectedFileID | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| FilePublished | 保留平台原始时间/仅日期，不编造时区与精度 |
| RequiredDependencies | 平台required和用途基底分别限定，未列出不代表实际无依赖 |
| OptionalDependencies | optional不强制安装，外部未解ID保持未知 |
| ClientServerRequirements | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| JavaEnvironment | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| License | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| DistributionConditions | 来源条款和分发方式待核，非法律或无限授权结论 |
| Features | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| Configuration | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| DataDriven | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| PublicAPI | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| StaminaAssessment | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| KnownCompatibilityAndRuleRisks | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| PendingConditions | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| RelatedTR | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| RelatedPV | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| CandidateStatus | 候选生命周期，本轮不自行升级Approved/Installed/Validated |
| EvidenceIDs | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| QueryDate | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |
| EvidenceLevel | 项目/文件/源码/运行层次限制，不重写P06 F/E |
| ConclusionAndLimits | 按字段名记录本轮来源支持的值/限制；未知明确待核验，不以候选/平台标记代替运行结果 |

| 发行字段 | 含义 |
| --- | --- |
| ReleaseID | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| CandidateID | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| Platform | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| PlatformProjectID | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| PlatformVersionOrFileID | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| Version | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| Filename | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| ReleaseType | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| Published | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| MinecraftVersions | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| Loaders | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| ClientServerRequirements | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| SHA1 | 平台发布的JAR文件哈希，仅记录未下载/未比对；不等HTTP响应哈希 |
| SHA512 | 平台发布的JAR文件哈希，仅记录未下载/未比对；不等HTTP响应哈希 |
| OtherPlatformHash | 平台发布的JAR文件哈希，仅记录未下载/未比对；不等HTTP响应哈希 |
| HashVerification | 平台发布的JAR文件哈希，仅记录未下载/未比对；不等HTTP响应哈希 |
| SourceURL | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| EvidenceIDs | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| DependencyDeclaration | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| JavaAndEnvironment | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| VerificationStatus | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| Downloaded | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| Installed | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |
| RuntimeValidated | 发行的稳定关联/平台原值/验证限制；无实际执行不升级状态 |


## CSV约定

UTF-8 BOM、CRLF、所有字段双引号转义。ID/版本/哈希为文本，保持前缀/大小写；不自动改成数值或日期。中文显示及空译名不影响唯一键。项目统计按CandidateID去重，文件统计按ReleaseID，required/optional/DescriptionRequired分开。没有可靠hash用待核验，绝不计算不存在本地JAR的假hash。

## V0.2字段解释补充

P08调查资料V0.2｜2026-12-16 17:52:58 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜P08-04～06

保留46个字段及原27行全部字段。ChineseName为中文名，OriginalName为官方当前名，Features为单独的中文功能说明。OriginalName变更须同平台项目ID与官方来源互证，Odyssey Quests保留Heracles别名及实际heracles标识，不能改发行名。SourceNonTargetRequired只记录非目标分支依赖线索，不视为目标版required已核；SourceEmbedded为嵌入构建线索，不作外置安装。空ToCandidateID配真实外部平台ID或显式未知时代表尚未调查，不是虚构本地候选。所有最新发行都是单项目调查样本，不是联合锁版。

## V0.3世界调查字段与复用

P08调查资料V0.3｜2026-12-17 09:31:16 +08:00｜仅P08-07～09｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

保持46字段，Features是独立中文功能说明。跨分类通过RelatedTPC/RelatedFR/RelatedCP/Scope及引用视图管理，旧Category、编号、选定发行与状态不随复用改动。精确embedded版本可追加MR，不新增同项目MOD，Catalog原外置样本不代表其自动可代替embedded文件。DescriptionNonTargetRequired/SourceNonTargetRequired仅保留非目标文案/分支线索，不视作目标required已核。无目标发行的延期项目不造MR，未核键不拼接。


# V0.4来源与跨发行补充

P08调查资料V0.4｜2026-12-17 10:22:18 +08:00｜仅P08-10～12；资料/静态检查，未安装/运行；GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

字段数保持46/24/12/12不增列。MR补充精确Sodium分支文件不替换项目SelectedReleaseID；SourceTagRequired/SourceTagOptionalIntegration分别表示目标版本标签展开的必需/用途可选，SourceBranchRequired/SourceEmbedded表示当前目标分支线索及内嵌，不能混为实际加载通过。MD平台required与源码内嵌可能描述同一依赖不同证据范围，不按两次安装计数；incompatible不是需安装项。旧ExternalUnresolved键保留原始值，Status补身份解析，仍不视为完整版本/ModID证据。WebExcerpt仅中文名检索旁证无响应哈希；Failed原文保留，CFWidget代理与官网/标签旁证分开。本批所有Downloaded/Installed/RuntimeValidated均No，平台哈希与HTTP哈希严格区分。


# V0.5环境派生矩阵字段

P08调查资料V0.5｜2026-12-17 14:45:18 +08:00｜P08-13/14资料收敛；未安装/原型/运行，未批准最终名单或架构

ModEnvironmentMatrix.csv每条为EnvironmentID+GroupID+CandidateID用途记录，EnvironmentRecordID为独立追踪键，不创建新MOD身份。中文名/原名/用途/证据为主目录派生快照，SuggestedReleaseID引用发行权威；MR-105可覆盖该分支的Sodium主目录建议，不能反写主目录或双装。Root/Required/Embedded/PackagingPending表示关系，不是安装状态；PrimaryDisposition保证107项目各一主处置，不能把多环境行数加成独立项目数。五类环境是逻辑清单，可复用临时环境，不创建Prism实例。SourceTagOptional表示已有目标存在才校验的源码范围，非自动安装；原矩阵字段数46/24/12/12保持。

## V0.6补充调查接续

P08补充调查V0.6｜2026-12-17T17:09:33+08:00｜仅P08-15/16；用户设计选型已登记，未下载/安装/锁版/运行

UserModSelectionMatrix.csv独立权威保存SelectionRecordID(US)/DecisionID(S01～S13)/CandidateID（未调查名留空）及名称、ModID、真实平台ID、UserSelectionStatus、附加标签、条件、范围、调查/锁版/安装/验证独立状态、授权原文位置及SHA、后续任务/证据/限制。一个明确项目一条当期主状态，系列/分支追踪及原则另标，不能相加为安装Mod数。优先采用是用户正式设计选择；数据项未调查不补造身份或版本。原CandidateStatus保留调查时态，不替代本轮用户决定。

## 第七批P08-17/18接续

P08 V0.6第七批补充｜2026-12-17T17:57:52+08:00｜仅P08-17/18静态调查；保留V0.6历史基线，未下载/安装/锁版/运行

本批仅P08-17/18：P08-01～16静态资料审核通过（来源本轮用户附件）；当前总量156项目/151发行/149依赖/80兼容，193FR/88Alpha不变。S01～S13与SI-001/002用户方向保留，原125US编号/主状态不改，只补S11/12项目身份/证据并追加助手候选/必要库追踪。当前140US；实际采用状态独立于候选调查/安装/锁版/运行。P08-19/20/P09未执行。

## 第七批P08-17/18接续

P08 V0.6第七批补充｜2026-12-17T17:57:52+08:00｜仅P08-17/18静态调查；保留V0.6历史基线，未下载/安装/锁版/运行

RefinedStorageAddonMatrix.csv（RSA-001～009）是固定核心2.0.9下的派生兼容视图，引用MOD/MR/MS；版本区间交集不等运行通过。AccessoriesDependencyAudit.csv（AA-001～034）仅本批新增项目声明/部分源码初查，所有实际JAR嵌入仍未知；compileOnly/条件兼容代码不能当必装/捆绑。原主表46/24/12/12字段与旧记录保持。UserModSelectionMatrix原125US主状态不变，S11/12仅身份补证；新US126～140的助手候选与条件依赖必须看Authority/Conditions，不当正式批准。
