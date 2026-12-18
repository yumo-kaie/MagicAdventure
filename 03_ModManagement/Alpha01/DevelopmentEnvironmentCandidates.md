> 当前V0.7：P08-01～18静态资料已获本轮用户确认；19/20本轮资料交付待ChatGPT最终审核。156项目/151发行/149依赖/83兼容；60确认根+22支持=82主声明集合；64MRK/31TR未关闭，71MV/31PV/270TC/48NFR均未执行。以下旧时态/旧数量为历史，当前以本节及FinalDependencyClosureReport为准。

## 当前ML环境入口

P08选型资料V0.7｜2026-12-18T09:13:48+08:00｜P08-19/20静态资料；GDD V1.1/需求V1.4保持；未下载JAR、安装、锁版或运行

五类ML沿用；FinalModEnvironmentPlan/847行环境矩阵为当前；DEV-BASE第三方空集。原ENV001～217标历史且ID保留；不修改真实实例、不创建工程。

---

## 历史正文（保留原始时态）

> 当前第七批（保留P08 V0.6基线）：仅17/18静态资料；156项目/151发行，61MRK Open、69MV未执行。用户选型与实际验证分离；旧时态保留追溯。当前入口见UserModSelectionBaseline及本批专题。

> 当前V0.6：S01～S13用户设计选型已登记；采用状态见03_ModManagement/UserModSelectionBaseline.md及UserModSelectionMatrix.csv（以项目根目录为相对基准）。旧未批准/候选数量文字保留历史时态；未安装/锁版/运行仍有效。当前122项目/119发行，50MRK Open，51MV未执行。

# 五类逻辑环境与原创独立开发边界

P08调查资料V0.5｜2026-12-17 14:45:18 +08:00｜P08-13/14资料收敛；未安装/原型/运行，未批准最终名单或架构

GDD V1.1/需求V1.4/技术V0.4/归属V0.2及193功能、88普通Alpha保持。所有清单/版本/组合均为待审核候选；不形成最终Java架构或锁版。Approved/Installed/Validated=0，44MRK与31TR未关闭，40MV/31PV/270TC/48NFR未执行。本轮只做资料和静态检查，不下载JAR、不装Mod、不改Prism、不建工程、不写原型或功能代码、不运行游戏/服务器/性能测试，不进入P09。

| 环境 | 用途 | 跨环境去重候选数 | 主处置数/边界 |
| --- | --- | --- | --- |
| ML-01 | 原创Mod最小开发平台及按需工具 | 3 | 核心第三方空集；3个仅按需工具及前置，不是3个必装 |
| ML-02 | 第三方分组隔离验证 | 54 | 54个可分组比较；不是同一组合同时安装 |
| ML-03 | 前两阶Alpha候选池 | 25 | 25主处置；15主动用途候选+10声明必需前置，含可裁剪可选工具 |
| ML-04 | 长期扩展储备 | 52 | 52主处置；不用先验证完才开始原创核心设计 |
| ML-05 | 备用/暂缓/延期 | 30 | 30主处置，含5Deferred；不等Rejected |


## ML-01 最小平台及工具

平台：MC Java1.21.1、Java21、Windows11、候选NeoForge21.1.x研究范围，原版世界。Prism只是未来承载工具，本轮未创建/修改实例。原创Mod尚未创建；不存在已证明必须提前装全套动作/世界/Boss/维度/视觉/脚本框架的核心开发依赖。平台/Gradle与架构依赖由后续获授权设计决定，不把候选目录当开发依赖声明。

DEV-BASE第三方空集是核心研究起点；DEV-DIAG只按具体观测加入spark；DEV-RECIPE仅有配方/物品内容开发需求时加JEI及其required MezzConfig。后两分支为按需开发辅助，不影响原版世界的永久数据/成长/研究法术业务独立性。ProbeJS依赖KubeJS，当前没有批准脚本开发需求，不默认放入ML-01。

## ML-02 验证方向与共享环境

战斗、装备/饰品、Boss/挑战、任务/奖励、世界生成、维度、动画/特效、客户端性能、服务端性能、Alpha联合共10个方向。37条候选场景（包含ML-01/03分支）只是可复用基础环境的逻辑输入集合，非37个永久Prism实例或并行安装要求。先保存同一干净平台快照/配置、复制隔离工作数据，顺序切换候选输入；未来每次切换要明确实际MR、配置/资源包、存档副本和加载器解析，互斥组件不进入同一快照。

| 环境/组 | 验证用途 | 具体候选文件集合 | 前置及限制 |
| --- | --- | --- | --- |
| ML-01/DEV-BASE | 原创最小平台 | 第三方Mod空集；MC/NeoForge/Java平台另列 | MC1.21.1+Java21+NeoForge研究范围；当前没有已经证明必须引入的第三方原创运行依赖，不创建实例 |
| ML-01/DEV-DIAG | 按需开发观测 | MOD-020 spark（性能/线程及内存诊断候选） MR-018 | spark只在具体诊断任务获授权后临时加入，不是原创运行必需 |
| ML-01/DEV-RECIPE | 配方内容开发辅助 | MOD-015 JEI物品配方查询（Just Enough Items (JEI)） MR-013；MOD-022 MezzConfig（轻量配置库） MR-020 | 仅开发配方/物品内容时的JEI观察，不提前引入整个脚本体系 |
| ML-02/B-MAIN | 战斗主验证分支 | MOD-002 更好的战斗（Better Combat） MR-002；MOD-004 灵活闪避（Flexible Dodge） MR-004；MOD-005 盾牌扩展（Shield Expansion） MR-005；MOD-013 Cloth Config API（配置界面库） MR-011；MOD-014 玩家动画库（playerAnimator） MR-012 | OPT-B：BC近战、Flexible闪避、Shield Expansion防御；精准结果/反制重叠和无体力仍待核 |
| ML-02/B-ROLL | 战斗翻滚备用 | MOD-002 更好的战斗（Better Combat） MR-002；MOD-003 战斗翻滚（Combat Roll） MR-003；MOD-005 盾牌扩展（Shield Expansion） MR-005；MOD-013 Cloth Config API（配置界面库） MR-011；MOD-014 玩家动画库（playerAnimator） MR-012 | 只替换核心闪避；不与Flexible双装，翻滚开始不是成功避开攻击 |
| ML-02/B-PARRY | 防御备用 | MOD-002 更好的战斗（Better Combat） MR-002；MOD-003 战斗翻滚（Combat Roll） MR-003；MOD-006 盾牌与招架（Shield & Parry） MR-006；MOD-013 Cloth Config API（配置界面库） MR-011；MOD-014 玩家动画库（playerAnimator） MR-012 | Shield & Parry替代Shield Expansion，额外盾冲/回充/跌落招架待裁剪 |
| ML-02/C-BASE | 原版战斗对照 | 第三方Mod空集；MC/NeoForge/Java平台另列 | 原版攻防对照，不声称满足全部C0闪避/精准防御 |
| ML-02/C-EXT | 原版增强备用 | MOD-004 灵活闪避（Flexible Dodge） MR-004；MOD-005 盾牌扩展（Shield Expansion） MR-005 | OPT-C保留独立闪避/防御，不恢复通用动作自研 |
| ML-02/A-COND | 综合框架条件分支 | MOD-001 史诗战斗（Epic Fight） MR-001 | Epic Fight先证明无独立体力/外部技能门槛可隔离，再谈对应动作/魔法联合 |
| ML-02/EQ-SWORDS | 基础刀剑比较 | MOD-028 简易刀剑（Simply Swords） MR-024；MOD-038 Simply Tooltips（条件前置库） MR-034；MOD-039 Fzzy Config（条件前置库） MR-035；MOD-040 Architectury API（条件前置库） MR-036；MOD-050 Kotlin for Forge（条件前置库） MR-046 | 与骑士装备比基础武器子集，独特主动/稀有成长后置 |
| ML-02/EQ-KNIGHTS | 武器护甲盾比较 | MOD-013 Cloth Config API（配置界面库） MR-011；MOD-029 史诗骑士（Epic Knights: Shields Armor and Weapons） MR-025；MOD-040 Architectury API（条件前置库） MR-036 | 基础护甲与武器；与盾组件穿甲/双手等不得重复 |
| ML-02/EQ-CURIOS | 饰品载体比较A | MOD-030 Curios API（饰品槽接口） MR-026 | 当期确需额外槽或已选项目required时才考虑 |
| ML-02/EQ-ACCESS | 饰品载体比较B | MOD-031 Accessories（饰品槽接口） MR-027；MOD-041 oωo (owo-lib)（条件前置库） MR-037 | Beta/owo独立分支；无证据不与Curios默认双装 |
| ML-02/BOSS-GATE | 有限挑战载体 | MOD-034 永恒之门（Gateways to Eternity） MR-030；MOD-042 Placebo（条件前置库） MR-038；MOD-044 Apothic Attributes（条件前置库） MR-040 | 有限整场成功/个人资格/奖励桥接；Apothic Attributes是有语义影响的前置 |
| ML-02/QUEST-FTB | 任务框架主比较 | MOD-040 Architectury API（条件前置库） MR-036；MOD-055 FTB任务（FTB Quests (NeoForge)） MR-051；MOD-105 FTB界面基础库（FTB Library (NeoForge)） MR-102；MOD-106 FTB队伍库（FTB Teams (NeoForge)） MR-103 | 只先验证当期个人状态/奖励桥接，不接收团队进度作为永久资格 |
| ML-02/QUEST-FTB-JEI | 任务可选配方集成 | MOD-015 JEI物品配方查询（Just Enough Items (JEI)） MR-013；MOD-022 MezzConfig（轻量配置库） MR-020；MOD-040 Architectury API（条件前置库） MR-036；MOD-055 FTB任务（FTB Quests (NeoForge)） MR-051；MOD-105 FTB界面基础库（FTB Library (NeoForge)） MR-102；MOD-106 FTB队伍库（FTB Teams (NeoForge)） MR-103；MOD-107 FTB跨模组兼容（FTB XMod Compat） MR-104 | 只有确需JEI/XMod用途才增加107，不能将所有optional生态引入 |
| ML-02/QUEST-ODY | 任务备用 | MOD-052 Resourceful Lib（条件前置库） MR-048；MOD-056 奥德赛任务（Odyssey Quests） MR-052 | Odyssey2.0.3 Beta、Resourceful Lib及hermes/olympus内嵌待核 |
| ML-02/WORLD-ALPHA | 少量地牢候选 | MOD-071 YUNG的地牢优化（YUNG's Better Dungeons） MR-066；MOD-074 YUNG's API（实际依赖驱动的条件前置） MR-069 | YUNG地牢单独研究；前两阶多来源，不设唯一稀有入口 |
| ML-02/WORLD-DNT | 结构备用 | MOD-057 地下城与酒馆（Dungeons and Taverns） MR-053 | DnT与YUNG先分开，许可/结构和战利品重复另核 |
| ML-02/WORLD-B | 正式世界重点 | MOD-059 Terralith（主世界生物群系/地形与洞穴扩展） MR-055；MOD-060 Tectonic（主世界全局地形塑形/高度与大陆海洋） MR-056；MOD-075 Lithostitched（实际依赖驱动的条件前置） MR-070 | WOPT-B Terralith/Tectonic+Lithostitched一条分支；原版世界为原创基础 |
| ML-02/WORLD-BOP | 群系替代比较 | MOD-061 超多生物群系（Biomes O' Plenty） MR-057；MOD-076 TerraBlender（实际依赖驱动的条件前置） MR-071；MOD-077 GlitchCore（实际依赖驱动的条件前置） MR-072 | 与全群系叠加分开，不默认全装 |
| ML-02/DIM-AETHER | 后期维度/内嵌 | MOD-031 Accessories（饰品槽接口） MR-074（内嵌）；MOD-041 oωo (owo-lib)（条件前置库） MR-037；MOD-065 天境（The Aether） MR-061；MOD-078 Cumulus（实际依赖驱动的条件前置） MR-075（内嵌） | WOPT-C后续；Accessories/Cumulus取精确MR-074/075内嵌，不装主调查外置版 |
| ML-02/ANIM-PLAYER | 玩家动画基础 | MOD-014 玩家动画库（playerAnimator） MR-012 | 仅具体动作/玩家表现需求成立时采用；bendy optional不装 |
| ML-02/ANIM-GECKO | 实体物品动画 | MOD-047 Geckolib（条件前置库） MR-043 | 按实际实体/物品动画用途研究，不替代法术业务 |
| ML-02/VFX-PHOTON | 视觉开发组件 | MOD-086 光子特效编辑器（Photon Editor） MR-083；MOD-103 KilaGraph图形库（KilaGraph） MR-100（包装待核）；MOD-104 低拖拽开发库（LDLib） MR-101 | Photon/LDLib2及KilaGraph包装/许可先核，暂不选最终法术渲染技术 |
| ML-02/CLIENT-SODIUM | 客户端无光影Sodium | MOD-089 钠渲染优化（Sodium） MR-086 | 0.8.15→NeoForge>=21.1.262，不与Embeddium同组 |
| ML-02/CLIENT-EMBED | 客户端Embeddium备用 | MOD-090 Embeddium渲染优化（Embeddium） MR-087 | 与Sodium独立，外部incompatible不是需装前置 |
| ML-02/CLIENT-IRIS | 可选光影精确分支 | MOD-087 Iris光影加载器（Iris Shaders） MR-084；MOD-089 钠渲染优化（Sodium） MR-105 | Iris+平台绑定Sodium0.8.13，不使用主记录0.8.15 |
| ML-02/PERF-BASE | 内存加载基础 | MOD-091 铁氧体磁芯（FerriteCore） MR-088；MOD-092 现代化修复（ModernFix） MR-089 | 先分别开关再组合，未证明实际收益 |
| ML-02/SERVER-LITHIUM | 游戏刻/AI单测 | MOD-093 锂游戏刻优化（Lithium） MR-090 | Boss/持续法术/仪式tick语义回归 |
| ML-02/SERVER-XP | 经验球单测 | MOD-096 经验球合并（Clumps） MR-093 | 原版余额/归属/修补与RPG转化守恒 |
| ML-02/SERVER-WORLDGEN | 噪声生成单测 | MOD-097 噪声世界生成优化（Noisium） MR-094 | 新档相同种子/群系/结构生成对照 |
| ML-02/MAINT-DIAG | 实体诊断 | MOD-040 Architectury API（条件前置库） MR-036；MOD-050 Kotlin for Forge（条件前置库） MR-046；MOD-099 运行成本观察器（Observable） MR-096 | 与spark短时开关对照，自身开销/隐私权限 |
| ML-02/MAINT-CHUNK | 区块预生成 | MOD-100 区块预生成工具（Chunky） MR-097 | 版本冻结/区域授权后，仅副本；不在当前执行 |
| ML-02/MAINT-BACKUP | 备份恢复 | MOD-101 简单备份（Simple Backups） MR-098 | 覆盖/保留/一致点/恢复先确认；不触碰实际存档 |
| ML-03/ALPHA-JOINT | 后续Alpha联合候选（有条件） | MOD-002 更好的战斗（Better Combat） MR-002；MOD-004 灵活闪避（Flexible Dodge） MR-004；MOD-005 盾牌扩展（Shield Expansion） MR-005；MOD-013 Cloth Config API（配置界面库） MR-011；MOD-014 玩家动画库（playerAnimator） MR-012；MOD-015 JEI物品配方查询（Just Enough Items (JEI)） MR-013；MOD-017 玉信息显示（Jade 🔍） MR-015；MOD-020 spark（性能/线程及内存诊断候选） MR-018；MOD-022 MezzConfig（轻量配置库） MR-020；MOD-029 史诗骑士（Epic Knights: Shields Armor and Weapons） MR-025；MOD-034 永恒之门（Gateways to Eternity） MR-030；MOD-040 Architectury API（条件前置库） MR-036；MOD-042 Placebo（条件前置库） MR-038；MOD-044 Apothic Attributes（条件前置库） MR-040；MOD-055 FTB任务（FTB Quests (NeoForge)） MR-051；MOD-071 YUNG的地牢优化（YUNG's Better Dungeons） MR-066；MOD-074 YUNG's API（实际依赖驱动的条件前置） MR-069；MOD-079 键位冲突显示（Controlling） MR-076；MOD-080 鼠标手势（Mouse Tweaks） MR-077；MOD-081 食物信息显示（AppleSkin） MR-078；MOD-091 铁氧体磁芯（FerriteCore） MR-088；MOD-092 现代化修复（ModernFix） MR-089；MOD-102 搜索组件库（Searchables） MR-099；MOD-105 FTB界面基础库（FTB Library (NeoForge)） MR-102；MOD-106 FTB队伍库（FTB Teams (NeoForge)） MR-103 | 当单组件/所需规格/原型与各自依赖获准后才联合；optional/UI/性能/装备内容可裁剪，不是现在全装命令 |
| ML-03/ALPHA-C0 | 普通Alpha通用动作主分支 | MOD-002 更好的战斗（Better Combat） MR-002；MOD-004 灵活闪避（Flexible Dodge） MR-004；MOD-005 盾牌扩展（Shield Expansion） MR-005；MOD-013 Cloth Config API（配置界面库） MR-011；MOD-014 玩家动画库（playerAnimator） MR-012 | C0必需能力的候选提供者，不代表三项目已满足完整行为或已批准 |

## 主清单与派生字段

ModEnvironmentMatrix.csv为唯一环境用途追踪表，217条用途行引用107个既有MOD/105个MR；每个项目仅一条DISPOSITION主处置（25+52+30=107），可同时有多个隔离/开发用途，不相加为新项目。中文译名/原名和主说明是ModCatalog派生快照，SuggestedReleaseID只引用发行矩阵；无目标发行的5Deferred留空MR并保留原因。字段覆盖用途、TPC/FR、优先级、三类依赖、端/版本、冲突/备用、必验/缺证、理由及采用状态。基础平台不伪造为第三方MOD。

主记录未改变候选状态，不将主处置为ML-03自动升级Shortlisted/Approved。版本条件、闭包和剩余阻塞分别见CandidateVersionConstraints、ModSelectionDecisionSummary；核心数据/法术架构输入可先于全部第三方运行验证，但不直接决定类/包/最终模块。

## V0.6补充调查接续

P08补充调查V0.6｜2026-12-17T17:09:33+08:00｜仅P08-15/16；用户设计选型已登记，未下载/安装/锁版/运行

当前选型以UserModSelectionBaseline.md及UserModSelectionMatrix.csv的S01～S13为准；旧V0.5全部候选/25普通Alpha池/52储备/30备用、217用途记录/37逻辑组是历史调查建议，不能覆盖用户正式决定。原ModCatalog调查状态保留不表示用户未作决定；未安装/锁版/运行仍是真实状态。原193功能/88Alpha不改，SI-001/002用户方向已确认但范围/规格需审查；P08-17/18/19与P09未执行。

## 第七批P08-17/18接续

P08 V0.6第七批补充｜2026-12-17T17:57:52+08:00｜仅P08-17/18静态调查；保留V0.6历史基线，未下载/安装/锁版/运行

本批仅P08-17/18：P08-01～16静态资料审核通过（来源本轮用户附件）；当前总量156项目/151发行/149依赖/80兼容，193FR/88Alpha不变。S01～S13与SI-001/002用户方向保留，原125US编号/主状态不改，只补S11/12项目身份/证据并追加助手候选/必要库追踪。当前140US；实际采用状态独立于候选调查/安装/锁版/运行。P08-19/20/P09未执行。
