# Alex洞穴独立维度化静态可行性

P08补充调查V0.6｜2026-12-17T17:09:33+08:00｜仅P08-15/16；用户设计选型已登记，未下载/安装/锁版/运行

用户方向已确认：六洞穴各一独立维度且不在主世界自然生成。下述是静态候选路径，不是实现批准/实际验证；本轮不实现维度、不更改原Alpha。

| 原洞穴（名称保持） | Raguto MOD-111 | Tyson MOD-112 | Codx MOD-113 | Ashley MOD-121/Fox MOD-122 |
| --- | --- | --- | --- | --- |
| Magnetic Caves | Registry key存在 | Registry key存在 | Registry key存在；目标内容未逐项核 | Ashley沿袭源码/目标完整性未核；Fox未知 |
| Primordial Caves | Registry key存在 | Registry key存在 | Registry key存在；目标内容未逐项核 | Ashley沿袭源码/目标完整性未核；Fox未知 |
| Toxic Caves | Registry key存在 | Registry key存在 | Registry key存在；目标内容未逐项核 | Ashley沿袭源码/目标完整性未核；Fox未知 |
| Abyssal Chasm | Registry key存在 | Registry key存在 | Registry key存在；目标内容未逐项核 | Ashley沿袭源码/目标完整性未核；Fox未知 |
| Forlorn Hollows | Registry key存在 | Registry key存在 | Registry key存在；目标内容未逐项核 | Ashley沿袭源码/目标完整性未核；Fox未知 |
| Candy Cavity | Registry key存在 | Registry key存在 | Registry key存在；目标内容未逐项核 | Ashley沿袭源码/目标完整性未核；Fox未知 |

表中三分支注册存在只证明源码键，不证明六洞穴全部实体/结构/资源/渲染已完整移植。

| 调查项 | 候选实现归类 | 实际线索/限制 | 必要后续 |
| --- | --- | --- | --- |
| 禁止主世界自然生成 | 配置候选+Java/源码检查 | BiomeGenerationNoiseCondition.disabledCompletely可禁止；全禁也会影响目标维度，不能直接当完成；Raguto MultiNoise显式只在OVERWORLD插入 | 按选中源码与目标文件核，黑名单/白名单+旁路组合须原型 |
| 自定义维度注册 | 数据包候选+Java兼容 | 可研究dimension/dimension_type与生成器数据；未读取目标平台当前完整注册链 | 静态资源可用不证明洞穴机制可运行 |
| 六生物群系迁移 | 数据包+Java/可能源码修改 | 已核Raguto/Tyson/Codx六Registry key，Raguto ExpandedBiomes固定OVERWORLD | 单一biome源不会自动拥有洞穴形状/设施 |
| 独立地形 | 数据包+Java/可能源码修改 | Raguto采样函数非OVERWORLD直接返回；Tyson条件另路，维度上下文/噪声要求仍需核 | 不能只改dimensions数组即承诺成功 |
| 矿物资源 | 数据包候选/未知 | placed/configured feature与biome引用、采样高度/标签/配方需逐洞核 | 不能把所有世界资源复制到六界 |
| 结构地物 | 数据包+兼容候选 | structure_set/biome tags及Java放置条件需核 | 区域尺度/地形和罕见结构验证 |
| 生物生成 | 配置/数据包+Java候选 | 实体环境条件/群系绑定/事件生成路径分项核 | 原spawn限制不可只靠biome key推断 |
| 特殊环境 | Java兼容/可能源码修改 | 辐射、磁力、水压/水体、黑暗、糖果等行为与群系/维度/距离绑定待逐项追踪 | 例子是原洞穴环境审查维度，不擅定原创数值或新增机制 |
| 洞穴定位与地图 | Java兼容/可能源码修改 | CaveMapItem已读取，定位工作器类未取到；未证明支持六独立维度 | 地图目标维度/坐标/玩家提示需新规格，不编造具体API |
| Boss特殊实体 | Java兼容/可能源码修改 | 召唤条件、领地/高度/水体及跨维AI未证 | 不能用注册存在替代行为验证 |
| 雾光天空音效渲染 | 资源+Java兼容/未知 | Registry存在群系颜色/光照辅助；自定义天空/渲染注入及Iris兼容未测 | 原版/Sodium/Iris各自对照，不能默认完全兼容 |
| 进入返回 | 脚本/Java候选，未定 | 用户只定六维度，没有定传送入口或成本/门槛 | 不新增传送玩法；先确定最小返回/安全落点规格 |
| 存档多人同步 | 平台基础+Java兼容/未知 | 维度/实体数据与个人资格要独立保存，实际包/断线重载未测 | 测试世界副本验证，不能碰正式存档 |
| Terralith Tectonic Sodium Iris | 配置/数据+Java兼容/未知 | 主世界噪声和渲染侵入可能交叉；Sodium/Iris需联合锁版 | 单分支成功不等整包或六维度成功 |
| 源码修改与分发 | 许可门槛/未知 | 各移植许可冲突与CodxLib/TACT单独条款；ARR不许默认分发改版 | 选定分支后许可核，不能用其他分支许可证替代 |

脚本可作为任务/进入返回编排候选，尚无依据保证KubeJS可替代侵入的采样和渲染Java逻辑；‘必须修改源码’只在目标版本无法从配置/事件/数据/兼容层安全改动后才能最终确定。本轮没有足够证据将全部15项归为已解决。

关键源码证据：MS-638;MS-642；MS-636;MS-643；MS-639;MS-647；MS-637;MS-645;MS-660；MS-640;MS-648。精确URL/读取时间/成功失败见ModSourceRegister及SourceEvidence。
