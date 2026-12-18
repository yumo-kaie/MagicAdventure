> 当前V0.7：P08-01～18静态资料已获本轮用户确认；19/20本轮资料交付待ChatGPT最终审核。156项目/151发行/149依赖/83兼容；60确认根+22支持=82主声明集合；64MRK/31TR未关闭，71MV/31PV/270TC/48NFR均未执行。以下旧时态/旧数量为历史，当前以本节及FinalDependencyClosureReport为准。

## P08-19发行级版本约束

P08选型资料V0.7｜2026-12-18T09:13:48+08:00｜P08-19/20静态资料；GDD V1.1/需求V1.4保持；未下载JAR、安装、锁版或运行

151行CandidateVersionConstraintMatrix是MR派生，每条未知明确保留；已知部分交集[21.1.262,21.2)，不代表全体已证。Iris独立组用MR-105 Sodium0.8.13；默认仍MR-086 0.8.15。候选验证268→264→262，未锁NeoForge。

---

## 历史正文（保留原始时态）

> 当前第七批（保留P08 V0.6基线）：仅17/18静态资料；156项目/151发行，61MRK Open、69MV未执行。用户选型与实际验证分离；旧时态保留追溯。当前入口见UserModSelectionBaseline及本批专题。

> 当前V0.6：S01～S13用户设计选型已登记；采用状态见03_ModManagement/UserModSelectionBaseline.md及UserModSelectionMatrix.csv（以项目根目录为相对基准）。旧未批准/候选数量文字保留历史时态；未安装/锁版/运行仍有效。当前122项目/119发行，50MRK Open，51MV未执行。

# 组合版本约束、分支闭包及文件检查缺口

P08调查资料V0.5｜2026-12-17 14:45:18 +08:00｜P08-13/14资料收敛；未安装/原型/运行，未批准最终名单或架构

GDD V1.1/需求V1.4/技术V0.4/归属V0.2及193功能、88普通Alpha保持。所有清单/版本/组合均为待审核候选；不形成最终Java架构或锁版。Approved/Installed/Validated=0，44MRK与31TR未关闭，40MV/31PV/270TC/48NFR未执行。本轮只做资料和静态检查，不下载JAR、不装Mod、不改Prism、不建工程、不写原型或功能代码、不运行游戏/服务器/性能测试，不进入P09。

| 约束 | 适用组/文件 | 已知声明 | 不能推定的部分 |
| --- | --- | --- | --- |
| MC/Java | 全部组 | MC1.21.1/NeoForge21.1.x/Java21/Windows11 | 具体JAR最高/最低平台及字节码仍待验，不能凭项目版本范围冻结构建 |
| Sodium0.8.15 | CLIENT-SODIUM / MOD-089 MR-086 | 目标tag NeoForge[21.1.262,)；embeddium[0.0.1,)互斥 | 与21.1.x求交，其他候选最大范围未知；旧Iris/Iceberg/Veil/simplebedrockmodel条件按实际对象核 |
| Iris精确Sodium | CLIENT-IRIS / MOD-087 MR-084 +MOD-089 MR-105 | 平台Iris KduFYu4t required uMOpc5uV=0.8.13；后者tag NeoForge[21.1.82,) | 不得用Catalog0.8.15或Embeddium替代；Iris自身更高下界/实际JAR/资产仍核 |
| FTB任务 | QUEST-FTB / ALPHA-JOINT | Quests2101.1.41→Arch>=13.0.11、Lib>=2101.1.41、Teams>=2101.1.9 | Arch13.0.12/Lib2101.1.41/Teams2101.1.12满足所列下界；不等所有平台/JAR/个人事务已解决 |
| FTB可选集成 | QUEST-FTB-JEI | XMod21.1.15自身required Arch>=13.0.8/Lib>=2101.1.41；optional Quests>=2101.1.40/JEI>=19.53.0.425/KubeJS>=2100.7.0等 | Lib对XMod>=21.1.14，Quests对XMod>=21.1.7；样本21.1.15满足下界；FTB开发Gradle其他项目非自动运行依赖 |
| Aether精确内嵌 | DIM-AETHER | Aether MR-061→Accessories MR-074 beta.48、Cumulus MR-075 2.0.7及owo MR-037 | MR-027 beta.54/ MR-073 2.0.8不替代内嵌MR；无证据不额外安装外置版本 |
| Photon包装 | VFX-PHOTON | 2.2.13当前源码：LDLib2>=2.2.49；jarJar KilaGraph首选21.1.0.18/声明>=18 | MR-100 KilaGraph21.1.0.19只外置比较；LDLib2-all MR-1012.2.51满足已知下界，实际嵌套/许可未核 |
| NeoForge研究范围 | ML-01及各分支 | R-base=21.1.x逐文件交集；R-S815=21.1.x∩[21.1.262,)；R-Iris含S813部分≥21.1.82 | 21.1.265在官方Maven列表存在且Quests用作编译参考，可作独立研究点；不是冻结版本或组合已支持，Quests声明最低21.1.0不等编译版本265为最低 |

以上Sodium/FTB新增目标证据及官方Maven查询见MS-444～452，历史Photon/Aether与平台MR证据复用原来源；源码标签不等发行字节。

## 按环境和实际候选分支的声明层检查

| 环境/组 | 项目数 | 已登记required/embedded关联 | 未激活optional | 外部/未登记 | 反向互斥 | 剩余缺口/结论 |
| --- | --- | --- | --- | --- | --- | --- |
| ML-01/DEV-BASE | 0 | 无已登记required边 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 平台实际构建/JAR未核 |
| ML-01/DEV-DIAG | 1 | 无已登记required边 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-01/DEV-RECIPE | 2 | MD-010 | MD-009（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/B-MAIN | 5 | MD-001；MD-002 | MD-006；MD-008（未激活） | MD-008 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/B-ROLL | 5 | MD-001；MD-002；MD-003；MD-004 | MD-006；MD-008（未激活） | MD-008 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/B-PARRY | 5 | MD-001；MD-002；MD-003；MD-004 | MD-008（未激活） | MD-008 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/C-BASE | 0 | 无已登记required边 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 平台实际构建/JAR未核 |
| ML-02/C-EXT | 2 | 无已登记required边 | MD-005；MD-006；MD-007（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/A-COND | 1 | 无已登记required边 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/EQ-SWORDS | 5 | MD-018；MD-019；MD-021；MD-040；MD-041；MD-042 | MD-020（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/EQ-KNIGHTS | 3 | MD-022；MD-023 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/EQ-CURIOS | 1 | 无已登记required边 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/EQ-ACCESS | 2 | MD-024 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/BOSS-GATE | 3 | MD-035；MD-036；MD-043 | MD-044（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/QUEST-FTB | 4 | MD-053；MD-054；MD-083；MD-084；MD-085；MD-086 | MD-055；MD-087（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/QUEST-FTB-JEI | 7 | MD-010；MD-053；MD-054；MD-083；MD-084；MD-085；MD-086；MD-090；MD-091 | MD-009；MD-093；MD-094；MD-095；MD-097；MD-098；MD-099；MD-100（未激活） | MD-093；MD-094；MD-095；MD-098；MD-099；MD-100 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/QUEST-ODY | 2 | MD-050；MD-051；MD-052 | 无（未激活） | MD-051；MD-052 | 未登记互斥边；不证明无冲突 | MD-051未独立登记内嵌/真实文件待核；MD-052未独立登记内嵌/真实文件待核 |
| ML-02/WORLD-ALPHA | 2 | MD-066 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/WORLD-DNT | 1 | 无已登记required边 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/WORLD-B | 3 | MD-056；MD-057 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/WORLD-BOP | 3 | MD-058；MD-059 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/DIM-AETHER | 4 | MD-061；MD-062；MD-063；MD-068 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/ANIM-PLAYER | 1 | 无已登记required边 | MD-008（未激活） | MD-008 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/ANIM-GECKO | 1 | 无已登记required边 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/VFX-PHOTON | 3 | MD-081；MD-088；MD-089 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | Photon平台required与当前源码jarJar首选21.1.0.18；MR-100仅外置比较样本，不据此安装 |
| ML-02/CLIENT-SODIUM | 1 | 无已登记required边 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/CLIENT-EMBED | 1 | 无已登记required边 | 无（未激活） | MD-076；MD-077 | MD-076；MD-077 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/CLIENT-IRIS | 2 | MD-073 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/PERF-BASE | 2 | 无已登记required边 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/SERVER-LITHIUM | 1 | 无已登记required边 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/SERVER-XP | 1 | 无已登记required边 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/SERVER-WORLDGEN | 1 | 无已登记required边 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/MAINT-DIAG | 3 | MD-078；MD-079 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/MAINT-CHUNK | 1 | 无已登记required边 | 无（未激活） | 无已登记外部目标 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-02/MAINT-BACKUP | 1 | 无已登记required边 | MD-082（未激活） | MD-082 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-03/ALPHA-JOINT | 25 | MD-001；MD-002；MD-010；MD-022；MD-023；MD-035；MD-036；MD-043；MD-053；MD-054；MD-066；MD-080；MD-083；MD-084；MD-085；MD-086 | MD-006；MD-008；MD-009；MD-044；MD-055；MD-087（未激活） | MD-008 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |
| ML-03/ALPHA-C0 | 5 | MD-001；MD-002 | MD-006；MD-008（未激活） | MD-008 | 未登记互斥边；不证明无冲突 | 缺实际JAR ModID/范围/端/许可/加载；不能称安装闭包完成 |


没有给所有107项目求统一可安装集合。required/embedded登记图无环只是记录层检查；optional集成可形成关系回路（Quests→XMod、XMod→Quests），不是强制依赖环；加载顺序、端和范围按实际JAR核。37组中没有组标成运行通过或最终安装闭包完成，空Mod组也仍有平台研究条件。

## 13项旧外部关系与6项新可选目标逐条分流

| MD | 来源发行 | 类型 | 目标身份线索 | 实际组合相关性 | 最小处理 |
| --- | --- | --- | --- | --- | --- |
| MD-008 | MOD-014/MR-012 | optional | Modrinth:aRnIEV0F | B-MAIN；B-ROLL；B-PARRY；ANIM-PLAYER；ALPHA-JOINT；ALPHA-C0 | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-027 | MOD-032/MR-028 | optional | mH8wdmqr | 当前主组合无；后续父组件被采用才生效 | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-031 | MOD-032/MR-028 | optional | UVtY3ZAC | 当前主组合无；后续父组件被采用才生效 | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-038 | MOD-035/MR-031 | optional | 5WeWGLoJ | 当前主组合无；后续父组件被采用才生效 | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-051 | MOD-056/MR-052 | SourceEmbedded | 未独立外部项目：hermes | QUEST-ODY | 内嵌源码线索；仅选择该备用/后期父组件时核实际包，不新增外置库 |
| MD-052 | MOD-056/MR-052 | SourceEmbedded | 未独立外部项目：olympus | QUEST-ODY | 内嵌源码线索；仅选择该备用/后期父组件时核实际包，不新增外置库 |
| MD-064 | MOD-067/MR-063 | optional | Q2OqKxDG | 当前主组合无；后续父组件被采用才生效 | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-071 | MOD-082/MR-079 | optional | gF3BGWvG | 当前主组合无；后续父组件被采用才生效 | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-072 | MOD-083/MR-080 | optional | gF3BGWvG | 当前主组合无；后续父组件被采用才生效 | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-075 | MOD-088/MR-085 | optional | 9eGKb6K1 | 当前主组合无；后续父组件被采用才生效 | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-076 | MOD-090/MR-087 | incompatible | 4ZqxOvjD | CLIENT-EMBED | 反向互斥对象，不安装；将来同时存在才核禁用范围 |
| MD-077 | MOD-090/MR-087 | incompatible | S1tndFDa | CLIENT-EMBED | 反向互斥对象，不安装；将来同时存在才核禁用范围 |
| MD-082 | MOD-101/MR-098 | optional | 3azQ6p0W | MAINT-BACKUP | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-093 | MOD-107/MR-104 | SourceTagOptional | 未登记：modId=ftbchunks | QUEST-FTB-JEI | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-094 | MOD-107/MR-104 | SourceTagOptional | 未登记：modId=ftbranks | QUEST-FTB-JEI | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-095 | MOD-107/MR-104 | SourceTagOptional | 未登记：modId=ftbeconomy | QUEST-FTB-JEI | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-098 | MOD-107/MR-104 | SourceTagOptional | 未登记：modId=luckperms | QUEST-FTB-JEI | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-099 | MOD-107/MR-104 | SourceTagOptional | 未登记：modId=waystones | QUEST-FTB-JEI | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |
| MD-100 | MOD-107/MR-104 | SourceTagOptional | 未登记：modId=sg_economy | QUEST-FTB-JEI | 未选择的optional，不作为缺失必装；仅明确需要该集成/该对象已存在时补证 |

当前19条外部/未独立登记关系：原13保持，本轮XMod标签新增6个用途可选目标（ftbchunks/ftbranks/ftbeconomy/luckperms/waystones/sg_economy），未新增MOD候选。不要由Gradle开发依赖追加整套FTB生态；optional范围在目标不存在时不强制拉取。ML-01和ML-03可按未激活关系保持最小，Odyssey/Photon内嵌分支要在授权文件检查时先明确实际包。版本证据不足就保留缺口，不用参数或名字猜测。

## 后续文件检查清单

获授权后从MR对应官方平台取确切文件，先比平台SHA1/SHA512和本地SHA256/对应发布哈希（当前本地均未取得）；读取neoforge.mods.toml/manifest、jar-in-jar metadata及嵌套JAR，记录每层modId/版本/依赖范围/端、Java和NeoForge条件、许可及重复包。源码tag与文件不符时保存证据，更新相同编号及原因，不静默迁移主选版本；未同意新的分发用途前不重托管。此文件是待执行计划，无下载/内部读取/本地哈希或实际加载结果。

## V0.6补充调查接续

P08补充调查V0.6｜2026-12-17T17:09:33+08:00｜仅P08-15/16；用户设计选型已登记，未下载/安装/锁版/运行

当前选型以UserModSelectionBaseline.md及UserModSelectionMatrix.csv的S01～S13为准；旧V0.5全部候选/25普通Alpha池/52储备/30备用、217用途记录/37逻辑组是历史调查建议，不能覆盖用户正式决定。原ModCatalog调查状态保留不表示用户未作决定；未安装/锁版/运行仍是真实状态。原193功能/88Alpha不改，SI-001/002用户方向已确认但范围/规格需审查；P08-17/18/19与P09未执行。

## 第七批P08-17/18接续

P08 V0.6第七批补充｜2026-12-17T17:57:52+08:00｜仅P08-17/18静态调查；保留V0.6历史基线，未下载/安装/锁版/运行

本批仅P08-17/18：P08-01～16静态资料审核通过（来源本轮用户附件）；当前总量156项目/151发行/149依赖/80兼容，193FR/88Alpha不变。S01～S13与SI-001/002用户方向保留，原125US编号/主状态不改，只补S11/12项目身份/证据并追加助手候选/必要库追踪。当前140US；实际采用状态独立于候选调查/安装/锁版/运行。P08-19/20/P09未执行。
