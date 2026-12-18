> 当前V0.7：P08-01～18静态资料已获本轮用户确认；19/20本轮资料交付待ChatGPT最终审核。156项目/151发行/149依赖/83兼容；60确认根+22支持=82主声明集合；64MRK/31TR未关闭，71MV/31PV/270TC/48NFR均未执行。以下旧时态/旧数量为历史，当前以本节及FinalDependencyClosureReport为准。

## 当前完整包/Alpha清单入口

P08选型资料V0.7｜2026-12-18T09:13:48+08:00｜P08-19/20静态资料；GDD V1.1/需求V1.4保持；未下载JAR、安装、锁版或运行

完整包当前60用户确认根、82静态集合；Alpha建议63；FinalModSelectionMatrix为156唯一项目派生视图。US为选型权威，Catalog为调查主源，不能用旧25/52/30处置覆盖当前决定。

---

## 历史正文（保留原始时态）

> 当前第七批（保留P08 V0.6基线）：仅17/18静态资料；156项目/151发行，61MRK Open、69MV未执行。用户选型与实际验证分离；旧时态保留追溯。当前入口见UserModSelectionBaseline及本批专题。

> 当前V0.6：S01～S13用户设计选型已登记；采用状态见03_ModManagement/UserModSelectionBaseline.md及UserModSelectionMatrix.csv（以项目根目录为相对基准）。旧未批准/候选数量文字保留历史时态；未安装/锁版/运行仍有效。当前122项目/119发行，50MRK Open，51MV未执行。

# Alpha 0.1候选来源与范围边界

P08调查资料V0.1｜2026-12-16 17:18:46 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜仅P08-01～03

P07已由本轮任务附件§2正式批准结束，归属V0.2（含WORLD-008/BOSS-007混合职责）通过静态审核。本轮只执行P08-01～03具体候选资料调查；未批准最终Mod/组合、未安装/下载Mod JAR、未修改Prism实例、未创建工程/安装依赖/编写功能或原型代码、未运行游戏/原型/性能测试。原193需求、88正式Alpha及设计/技术/归属基线不改。31TR未关闭，31PV、270TC、48NFR仍未执行。公开项目/发行/API证据不是本项目运行兼容通过。

通用格挡/闪避/翻滚/招架/近战动作/动画/状态机优先复用；原创RPG、魔法元素伤害、职业技能、战斗状态、魔法防御/位移/反击及永久数据权威保留。无独立体力规则不改，不把第三方默认数值/附魔/技能/架势当项目设计；缺口按既有GAP处理，不自动恢复通用动作自研。

## 与正式88项范围的关系

本文件只列来源候选，绝不把候选数量等同88功能或新增范围。I阶快速过渡/II阶基础研究法术创造保持，不要求所有动作/技能/架势教学，后期连招/全部职业/Boss/300+数量不提前。首个单人版本不以完整M7为门槛，但动作与收益权威不能只信客户端。
| 能力或职责 | 本批候选/边界 | 当前缺口 |
| --- | --- | --- |
| 基础近战与动作承载 | MOD-002重点比较；MOD-001有条件；原版是C基线 | 没有单独动作框架也不能省略已批功能，动作动画不是命中 |
| 普通闪避 | MOD-003与MOD-004互斥主来源；MOD-008有体力/范围条件 | 实际成功闪避语义、资源/窗口及版本组合未验证 |
| 格挡/精准防御/反制 | MOD-005重点比较；MOD-006/010有条件；MOD-007只反射子功能 | 不能把反射当全部近战精准防御，原反制防双结算 |
| 原创法术/属性/职业/永久成长 | 仍原创Mod/原版平台及既有业务工作包承担 | 不因第三方有自带技能/架势/伤害而完成原创需求 |
| 真实前置 | MOD-013/014及JEI/KubeJS等所选文件的库，随采用的来源而定 | 不是全包必装基础库合集 |
| 可选查询/HUD | MOD-015或016查询、MOD-017信息；按用途比较 | 研究/知识可见和私人数据需核，辅助UI非新增硬前置 |
| 开发/诊断 | MOD-018/019/020/021/023/025按用途条件使用 | 不决定架构、不将开发工具等同玩家必需，P08-11未执行 |
| 延期及身份参考 | MOD-011/012/026/027 | 不作为当前Alpha来源，保留可重新调查追溯 |


## 候选索引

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

## P08第二批Alpha候选补充（当前V0.2）

P08调查资料V0.2｜2026-12-16 17:52:58 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜P08-04～06

用户本轮已授权P08-04～06与Git管理，P08-01～03通过资料及静态结构审核；不是运行通过。本批未批准任何最终候选、组合、Boss名单或装备数值。193功能/88正式Alpha及设计、技术、归属基线不改；31TR未关闭，31PV/270TC/48NFR与全部MV均未执行。

普通单人成长不依赖诅咒、契约、禁忌、隐藏职业、势力/NPC、远距节点、强制主线或多人。第一阶快速过渡，2～4小时仍为候选预算；第二阶展开基础研究与法术改造。第三方提供内容/界面，原创六大属性、职业收益、元素法术、研究成果、经验封顶/待领取、个人资格/保底/突破仪式保持原创权威。通用动作优先复用，不恢复通用动作自研，无独立体力规则不改。

| 子范围 | 本轮候选输入 | 交付边界 |
| --- | --- | --- |
| I基础装备 | MOD-028 MOD-029 | 只比较基础替换装备；非要求全武器、随机词条、额外槽或多套强化 |
| II装备/魔法近战 | MOD-028 MOD-030 MOD-031 | 仅经确认的当期子集；原创法术媒介与收益需原创适配 |
| I突破 | 尚无本轮第三方Boss被批准 | 高难/稀有结构不强行塞第一阶；原资格/保底/仪式语义不变 |
| II挑战/探索 | MOD-034 MOD-035；其他Boss留条件 | 有限关卡或少量受控内容待批准与测难度；不默认整维度/全Boss |
| 开放任务引导 | MOD-055 MOD-056 | 仅界面/内容承载；共享任务不成为个人资格 |
| 内容工具 | MOD-018 MOD-019 MOD-036 MOD-037 | 按实际需要取最小工具组合，不迁移核心业务 |
| 后续/有条件 | MOD-049 MOD-054 MOD-032 | 高阶/维度/第二成长体系不自动进前两阶必需 |
| 多人 | 每个候选的端/团队/个人归因分开 | 保留未来兼容，M7门槛待原授权决策，不前置普通单人成长 |

依赖：饰品接口不能重复增加玩法数；灾变要求Curios不等于批准其Alpha内容。原91分析输入/88正式普通Alpha沿用08主表，本轮未增删任何功能。

## P08第三批：前两阶探索与世界子范围

P08调查资料V0.3｜2026-12-17 09:31:16 +08:00｜仅P08-07～09｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

本轮用户已明确P08-04～06通过资料/静态审核，现仅执行07～09。所有方案/Shortlisted仍是候选；不批准最终世界生成/维度/Boss名单。193原功能/88正式普通Alpha及十阶/设计/技术/归属基线保持；所有JAR下载、安装、Prism修改、工程/原型/游戏/性能测试均未执行。

开放世界/自由成长/主线非强制；第一阶快速过渡、第二阶基础研究与法术创造。魔力普遍存在，特殊节点/第三方维度/独立进度/NPC/特殊力量不作未经批准的普通路线门槛。区域差异不决定强制居住，研究不失败、证据有替代路径；文明/势力/NPC、赎罪及动态元素事件继续延期。第三方只提供内容/环境，原创魔力/研究成果/个人挑战/成长奖励与高阶法则权威保留。

| 范围 | 候选输入 | 约束 |
| --- | --- | --- |
| I简单探索 | 原版+近处小结构；不预定具体必装 | 保持快速过渡，不强制长途找结构/稀有群系/节点/第三方维度 |
| II研究证据 | YUNG地牢/RS/DnT少量场所；Ecologics样本可选 | 文献/样本/观察多入口，未知频率不承诺可达，不强制NPC交易 |
| 全局地形/群系 | WOPT-B候选，不默认全选 | 验证旅行成本、原版资源、研究替代来源和已有Boss结构，未改变88功能 |
| III后内容保留 | WDA大型场所、要塞重做、完整独立维度流程 | 推荐阶段非硬锁；I/II不必先开发全部内容 |
| 可选维度 | MOD-054、Aether/Bumblezone/DD及原版下界末地增强 | I不要求，II不要求完成独立进度；普通路线不强制任何一个 |
| 世界/存档 | 未来隔离新档/副本，现有Prism不动 | 旧区块回填、移除/升级/返回安全待验证 |
| 多人 | 独立服、维度往返与个人数据另核 | 单人普通闭环不依赖完整多人验证；正式多人支持前按既定规则验收 |

详情见WorldIntegrationOptions及三类比较；方案只是候选，不增删Alpha主矩阵。


# P08第四批 Alpha候选补充及全量约束

P08调查资料V0.4｜2026-12-17 10:22:18 +08:00｜仅P08-10～12；资料/静态检查，未安装/运行；GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

本文件是四矩阵的派生分析视图，不形成第二权威版本/候选列表。所有记录仅调查；无JAR下载/安装/原型/游戏或性能测试；Approved/Installed/Validated=0。当前组合均未批准。原193项功能、88项普通Alpha、270TC/48NFR与31TR/31PV保持；原型与用例仍未执行。

原88正式普通Alpha范围未修改，第三方107候选不是Alpha必装数。此前OPT/WOPT与装备/Boss/任务视图原文保留，以下仅当期通用辅助/工程候选。

| 候选 | 名称 | 用途/主文件 | 边界 | 状态 |
| --- | --- | --- | --- | --- |
| MOD-079 | 键位冲突显示（Controlling） | 按键搜索、冲突筛选及空闲键提示；MR-076 | 只帮助发现冲突；不能判定战斗/轮盘上下文优先级，RQ-021仍待定 | Candidate |
| MOD-080 | 鼠标手势（Mouse Tweaks） | 拖拽、滚轮及Shift批量移动物品；MR-077 | 不增加容量，但批量移动可能绕过特殊菜单假设；仪式/媒介/任务奖励槽须逐项排除及服务端校验 | Conditional |
| MOD-081 | 食物信息显示（AppleSkin） | 饥饿/饱和度及食物HUD信息；MR-078 | 原版饥饿exhaustion不等于新增独立体力；不能拿食物HUD代替MP/原创六属性 | Candidate |
| MOD-082 | Xaero小地图（Xaero's Minimap） | 小地图、路径点、实体雷达、洞穴显示；MR-079 | 雷达/洞穴/坐标/传送可能暴露未探索Boss或降低探索成本；功能保留范围待负责人确认 | Conditional |
| MOD-083 | Xaero世界地图（Xaero's World Map） | 已探索区域全屏地图及导航；MR-080 | 单独可用，与小地图互补；地图缓存和共享/全存档导入不能默认批准 | Conditional |
| MOD-084 | 旅行地图（JourneyMap） | 客户端探索地图、小地图/全屏及可选Web显示；MR-081 | 与Xaero路线部分替代；Web/实体/洞穴/路径点和权限需要裁剪，不能自动开放远程访问 | Conditional |
| MOD-085 | 更多第三人称动画（Not Enough Animations） | 补充进食、盾牌、攀爬及持物等第三人称表现；MR-082 | 动作框架/playerAnimator可能竞争肢体姿势；盾牌动画不是服务器完美格挡或招架事实 | Conditional |
| MOD-086 | 光子特效编辑器（Photon Editor） | 粒子、轨迹、光束及时间线等特效编辑/运行组件；MR-083 | Photon同名项目mlsxuFON不属此项目；许可文件与Gradle字段不同，LDLib2/KilaGraph内嵌及精确接口需后续确认 | Conditional |
| MOD-087 | Iris光影加载器（Iris Shaders） | 可选光影加载及渲染扩展；MR-084 | 所选beta依赖精确Sodium0.8.13；不可默认搭最新0.8.15或Embeddium；光影包另有许可和硬件成本 | Conditional |
| MOD-088 | 声音物理重制（Sound Physics Remastered） | 声源遮挡、混响、吸收及环境听觉表现；MR-085 | 遮挡可能削弱Boss/法术重要声音预警，不能默认为原创声音规则；语音集成是optional | Conditional |
| MOD-089 | 钠渲染优化（Sodium） | 客户端区块/地形渲染管线优化；MR-086 | 目标标签明确与Embeddium互斥；要求NeoForge>=21.1.262；Iris版本限制另见依赖复核 | Conditional |
| MOD-090 | Embeddium渲染优化（Embeddium） | 基于历史Sodium分支的客户端地形及即时渲染优化；MR-087 | 与Sodium替代且有明确互斥；不受CaffeineMC支持；平台另声明Rubidium/旧设置扩展不兼容 | Conditional |
| MOD-091 | 铁氧体磁芯（FerriteCore） | 共享/紧凑数据表示等内存优化；MR-088 | 可能与ModernFix共享内存对象路径；数据重载/缺定义/客户端模型与存档回归待测 | Conditional |
| MOD-092 | 现代化修复（ModernFix） | 启动、资源加载、内存及多类修复；MR-089 | 多处补丁/缓存改变需按具体目标配置核；重载后知识/法术/区域定义旧值不可残留 | Conditional |
| MOD-093 | 锂游戏刻优化（Lithium） | 游戏物理、方块tick、实体AI等通用服务端逻辑优化；MR-090 | 保持原版语义是作者目标，不证明Boss/持续法术/第三方自定义AI语义未变 | Conditional |
| MOD-094 | 实体剔除（Entity Culling） | 客户端遮挡判断、实体/方块实体渲染及部分不可见实体客户端tick优化；MR-091 | 不仅是渲染；隐藏预警/投射物/持续效果可见性、取消和恢复需核白名单及关闭对照 | Conditional |
| MOD-095 | 即时渲染优化（ImmediatelyFast） | 客户端即时渲染批处理优化；MR-092 | 与Sodium/Embeddium、HUD、粒子/字体/自定义渲染存在部分路径重叠，非已知全面互斥 | Conditional |
| MOD-096 | 经验球合并（Clumps） | 合并原版经验球实体并改变拾取表现；MR-093 | 不是RPG经验；必须核原版余额守恒、拾取事件次数/归属、修补与转化资源，不可双计或自动转换RPG | Conditional |
| MOD-097 | 噪声世界生成优化（Noisium） | 世界生成中噪声/方块状态写入等优化；MR-094 | 绕过部分抽象写入路径；与地形/群系/结构/维度/注册版本联合验生成一致性，作者原版等价主张不是实测 | Conditional |
| MOD-098 | 网络包限制修复（Packet Fixer） | 放宽多类网络包/NBT大小限制以处理大包错误；MR-095 | 不是带宽优化或安全校验替代；放宽会增加内存/拒绝服务风险，原创仍需有界结构/频率/权限 | Conditional |
| MOD-099 | 运行成本观察器（Observable） | 实体/方块实体tick定位及可视化诊断；MR-096 | 采样自身有开销和权限/隐私成本；项目平台双端required，不等于整包所有客户端必装 | Candidate |
| MOD-100 | 区块预生成工具（Chunky） | 受控预生成、暂停/继续及生成进度观测；MR-097 | 预生成是管理员写世界操作，不降低同场景运行成本；冻结世界版本前不预生成，无操作执行 | Conditional |
| MOD-101 | 简单备份（Simple Backups） | 按保留数量/磁盘配额管理世界备份；MR-098 | 自动保留删除是组件行为，不在本轮执行；须确认覆盖playerdata/data/维度/外置原创档和一致时间点；恢复另验 | Conditional |
| MOD-102 | 搜索组件库（Searchables） | 按键搜索框等可复用客户端搜索基础库；MR-099 | 仅Controlling真实required触发；不把搜索组件升级为完整原创UI架构 | Candidate |
| MOD-103 | KilaGraph图形库（KilaGraph） | Photon相关图形/渲染开发组件；MR-100 | Photon平台required与作者all包jarJar说明不同；调查外置样本不能据此额外安装 | Conditional |
| MOD-104 | 低拖拽开发库（LDLib） | LDLib2通用UI/渲染/同步开发组件；不能替代原创权威；MR-101 | LDLib/LDLib2同项目多代名称须按实际modId区分，all包嵌套版本待验 | Conditional |
| MOD-105 | FTB界面基础库（FTB Library (NeoForge)） | FTB通用GUI/SNBT配置基础；管理员编辑功能必须权限隔离；MR-102 | 个人/团队、原版经验/RPG直奖、重复奖励与管理员权限边界；架构不定 | Conditional |
| MOD-106 | FTB队伍库（FTB Teams (NeoForge)） | FTB团队数据承载；不得把团队进度当个人资格；MR-103 | 个人/团队、原版经验/RPG直奖、重复奖励与管理员权限边界；架构不定 | Conditional |
| MOD-107 | FTB跨模组兼容（FTB XMod Compat） | FTB与脚本/配方等可选集成；仅选相关用途时需要；MR-104 | 个人/团队、原版经验/RPG直奖、重复奖励与管理员权限边界；架构不定 | Conditional |


基础单人数据/成长/法术优先原版世界；正式世界研究WOPT-B、C后续扩展；动作研究OPT-B优先、A条件、C保留。第三方UI/高级特效/光影/优化/地图不自动成为第一阶强制任务或高端硬件门槛。普通单人不依赖特殊力量、隐藏职业、主线、NPC/势力、特定节点、维度自有进度或多人。M7单列，候选端声明并不代表整包多人验证通过。

优先补目标ModID/平台范围/许可、C0可靠动作、个人Boss/任务事实、Aether/Photon内嵌解析；诊断/性能只在获授权代表环境中执行。见ModDependencyReview、ModCompatibilityReview、ThirdPartyCapabilityCoverage与PerformanceValidationPlan。本轮停止，P08-13/14和P09未执行。


# V0.5当前Alpha候选入口

P08调查资料V0.5｜2026-12-17 14:45:18 +08:00｜P08-13/14资料收敛；未安装/原型/运行，未批准最终名单或架构

旧版本原文仅追溯。当前主处置25项目，15主动用途+10依赖；不是必装数量或已批准清单。最新候选取舍见[AlphaCandidateSelection](AlphaCandidateSelection.md)，环境用途主表[ModEnvironmentMatrix.csv](ModEnvironmentMatrix.csv)，精确分支[CandidateVersionConstraints](CandidateVersionConstraints.md)，基础环境[DevelopmentEnvironmentCandidates](DevelopmentEnvironmentCandidates.md)。原88正式范围不变；所有单组件/组合/运行仍未执行，后期/备用另列。

## V0.6补充调查接续

P08补充调查V0.6｜2026-12-17T17:09:33+08:00｜仅P08-15/16；用户设计选型已登记，未下载/安装/锁版/运行

当前选型以UserModSelectionBaseline.md及UserModSelectionMatrix.csv的S01～S13为准；旧V0.5全部候选/25普通Alpha池/52储备/30备用、217用途记录/37逻辑组是历史调查建议，不能覆盖用户正式决定。原ModCatalog调查状态保留不表示用户未作决定；未安装/锁版/运行仍是真实状态。原193功能/88Alpha不改，SI-001/002用户方向已确认但范围/规格需审查；P08-17/18/19与P09未执行。

## 第七批P08-17/18接续

P08 V0.6第七批补充｜2026-12-17T17:57:52+08:00｜仅P08-17/18静态调查；保留V0.6历史基线，未下载/安装/锁版/运行

本批仅P08-17/18：P08-01～16静态资料审核通过（来源本轮用户附件）；当前总量156项目/151发行/149依赖/80兼容，193FR/88Alpha不变。S01～S13与SI-001/002用户方向保留，原125US编号/主状态不改，只补S11/12项目身份/证据并追加助手候选/必要库追踪。当前140US；实际采用状态独立于候选调查/安装/锁版/运行。P08-19/20/P09未执行。
