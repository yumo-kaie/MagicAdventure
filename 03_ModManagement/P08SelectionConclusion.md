# P08最终选型资料结论（待最终审核）

P08选型资料V0.7｜2026-12-18T09:13:48+08:00｜P08-19/20静态资料；GDD V1.1/需求V1.4保持；未下载JAR、安装、锁版或运行

| 统计对象 | 实际数量／边界 |
| --- | --- |
| projects | 156 |
| releases | 151 |
| dependencies | 149 |
| compatibility | 83 |
| user_records | 142 |
| roots | 60 |
| support | 22 |
| main | 82 |
| main_libraries | 23 |
| sources | 1019 |

| 156项目派生主状态（互斥） | 数量 |
| --- | --- |
| 不采用 | 4 |
| 优先调查 | 3 |
| 历史候选，当前无主动采用依据 | 2 |
| 后续扩展 | 3 |
| 备用 | 16 |
| 延期（无目标证据） | 3 |
| 开发环境采用 | 2 |
| 当前无主动采用需求 | 5 |
| 当前无目标版本，不纳入 | 1 |
| 按依赖采用（派生） | 22 |
| 按实际依赖采用 | 7 |
| 暂缓 | 1 |
| 条件依赖／可选兼容／备用依赖 | 9 |
| 条件采用 | 18 |
| 正式采用 | 60 |

| 142US记录状态（含系列/名称/原则） | 数量 |
| --- | --- |
| 不采用 | 12 |
| 优先调查 | 3 |
| 后续扩展 | 4 |
| 备用 | 16 |
| 开发环境采用 | 3 |
| 当前无主动采用需求 | 7 |
| 当前无目标版本，不纳入 | 1 |
| 按实际依赖采用 | 15 |
| 暂缓 | 1 |
| 条件采用 | 20 |
| 确认采用 | 60 |

| 决定 | 正式登记 | 保留未验证内容 |
| --- | --- | --- |
| SD-01 | MOD-129 Chicken Chunks确认采用；MOD-155 FTB Chunks备用；CCL4.6.1.529位于[4.6.0,5.0.0) | 每玩家/加载器范围/离线权限/跨维度/重启/全服预算/RS负载，参数未定；Chunky是预生成 |
| SD-02 | RS135/Quartz145/JEI137/Infinity138/Curios144确认；ExtraDisks140、ExtraStorage141条件；Edivad148按条件父依赖 | 目标联合启动/API/内容重叠及存档未测；136不强行引入；139暂缓且不为复刻全功能扩原创自动化 |
| SD-03 | RS E1 requireEnergy=false；Powah/SimpleGenerators/Flux及工业电源当前无主动RS需求；Pipez当前无主动需求；Iron142普通加工继续 | 不修改游戏配置；不推导所有附属一律免能；不做MP-FE；GuideME/Valkyrie无当前父用途 |
| SD-04 | BP-A基础背包+NR-B磁盘网络由早期FTB任务赠送；Controller或对应核心、Disk Drive、Disk、Crafting Grid及必要连接，不赠电源 | 背包等级/容量/升级、磁盘容量/数量、线缆数量/任务条件/个人团队重复规则未定；无线与卡正常获取；不是成长门槛 |

193FR/193唯一、88正式Alpha、375原关系（D88/F107/W18/O16/C79/S67），D/F无环且88闭包不变；270TC/48NFR未执行。四权威矩阵编号/字段、US/RSA/AA/ENV派生与引用分别检查；旧975来源和80MX记录不重写；原217ENV仅标历史，未改原ID/用途字段。主82逻辑依赖无已登记环/自引用/悬空MOD引用；实际JAR/端/范围/许可和运行闭包没有验证。

151行VC中13行有显式源码/模板交叉核运行范围，其中11行为主默认集合；其余明确未知，不拿构建pin替代运行范围。主82中ModID已登记可识别26、待核56，故不能声称重复ModID/全部嵌入已排净。平台项目ID去重不等真实ModID去重。

1019来源状态逐项为{"Success": 743, "Failed": 234, "WebReadable": 32, "WebFailed": 3, "WebExcerpt": 4, "WebPage": 3}。本轮追加44次实际请求（27 Success/17 Failed）；旧WebReadable/WebPage/WebExcerpt是网页可读级别，不能简单全部计Failed。Catalog历史EvidenceIDs含3个失败追溯编号，保留原文但不作肯定技术证据，失败明细见SourceEvidence；本轮新增失败不被作为新肯定结论引用。缓存复用只承接旧时间及SHA，不冒充本轮重新核验全部151发行。代码仓库标签/分支不能证明与发行JAR逐字一致；未下载目标JAR、未本地复算平台发行哈希。

60确认采用方向与主82静态集合已形成，不能声称实际可运行或最终NeoForge锁定。详细见FinalDependencyClosureReport、FinalModSelectionMatrix、FinalModEnvironmentPlan、AlphaIntegrationScopeProposal、P08FinalAcceptanceReport与P09InputPackage。

等待ChatGPT P08最终静态审核及用户后续授权；如进入P09，只做原创架构设计，按P07边界研究可选兼容/权威数据/保存/结算等。安装/运行/原型另行授权，MV-070平台文件先核；数据/经验PV-P0在关键实施选择前；RS奖励/E1、加载、死亡等按功能时机验证；Alex后续专项和M7不阻塞首单人普通路线。本轮停止，不自动P09。
