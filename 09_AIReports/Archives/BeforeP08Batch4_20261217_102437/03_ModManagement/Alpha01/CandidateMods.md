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
