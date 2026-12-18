# P08-19最终静态依赖闭包及缺口

P08选型资料V0.7｜2026-12-18T09:13:48+08:00｜P08-19/20静态资料；GDD V1.1/需求V1.4保持；未下载JAR、安装、锁版或运行

## 统计与算法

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

从US的60个“确认采用”且有真实MOD编号的项目出发，只沿Catalog所选MR的Required/Embedded声明（含明确同标签Required）递归；排除Optional、CompileOnly、非目标版本。产生82个唯一项目、47条已登记必需/内嵌边，22个诱导支持项目。外部记录MD-143是Corpse内嵌Java库坐标，不是假造缺失Mod。该算法只闭合已登记声明，不保证声明穷尽、两端闭合或实际功能可用。

依赖主源仍是ModDependencyMatrix.csv。裸名称、候选库、可选集成、开发工具不自动安装。所有149条原关系ID保留；83MX是兼容关系，不是新增必需边。主图与全登记Required/Embedded候选图的循环/引用检查见本批StaticVerification；运行结论为未执行。

## 八类语义

Required/Optional/Embedded/Incompatible是关系主类型；DevelopmentOnly/ClientOnly/ServerOnly/ConditionalIntegration是用途/端/触发标签，不能把客户端限定从逻辑图删除后说完整闭合。旧DependencyType原值保留用于追溯，分类并非将optional转required。平台项目依赖不提供版本区间时，显示未知。

| 原始类型 | 数量 |
| --- | --- |
| DescriptionNonTargetRequired | 1 |
| DescriptionRequired | 3 |
| MaintainerReportedRequired | 1 |
| SourceBranchRequired | 2 |
| SourceCompileOnlyOptional | 1 |
| SourceEmbedded | 3 |
| SourceEmbeddedLibrary | 1 |
| SourceNonTargetRequired | 1 |
| SourceOptional | 1 |
| SourceTagOptional | 10 |
| SourceTagOptionalIntegration | 2 |
| SourceTagRequired | 11 |
| UseCaseOptional | 1 |
| embedded | 2 |
| incompatible | 2 |
| optional | 31 |
| required | 76 |

ProbeJS只在ML-01开发组；IPN/libIPN、Highlighter和渲染client-only不进入独立服；LootJS为server用途。KubeJS的BetterAdvancedTooltips诱导关系不等于将所有调试工具发给玩家。

## 主环境全部项目

| 项目 | 中英文名称 | 默认发行 | 根／支持 | 已知端要求 |
| --- | --- | --- | --- | --- |
| MOD-002 | 更好的战斗（Better Combat） | MR-002 2.4.0+1.21.1-neoforge | 正式采用根 | 平台声明 client=required / server=required |
| MOD-004 | 灵活闪避（Flexible Dodge） | MR-004 1.2.0 | 正式采用根 | 平台声明 client=required / server=required |
| MOD-005 | 盾牌扩展（Shield Expansion） | MR-005 1.4.3 | 正式采用根 | 平台声明 client=required / server=required |
| MOD-013 | Cloth Config API | MR-011 15.0.166+neoforge | 按依赖派生 | 平台声明 client=optional / server=optional |
| MOD-014 | 玩家动画库（playerAnimator） | MR-012 2.0.4+1.21.1-forge | 正式采用根 | 平台声明 client=required / server=required |
| MOD-015 | JEI物品配方查询（Just Enough Items (JEI)） | MR-013 19.76.1.484 | 正式采用根 | 平台声明 client=optional / server=optional |
| MOD-017 | 玉信息显示（Jade 🔍） | MR-015 15.11.0+neoforge | 正式采用根 | 平台声明 client=optional / server=optional |
| MOD-018 | KubeJS | MR-016 2101.7.2-build.381 | 正式采用根 | 平台声明 client=optional / server=optional |
| MOD-020 | spark | MR-018 1.10.124-neoforge | 正式采用根 | 平台声明 client=optional / server=optional |
| MOD-021 | 配置菜单（Configured） | MR-019 2.6.3 | 正式采用根 | 未核验（官方页Environment Not Set；不借同名项目补齐） |
| MOD-022 | MezzConfig | MR-020 0.7.4 | 按依赖派生 | 平台声明 client=optional / server=optional |
| MOD-024 | Rhino | MR-022 2101.2.8-build.91+Rhino-1.21 | 按依赖派生 | 平台声明 client=optional / server=optional |
| MOD-025 | 高级提示增强（Better Advanced Tooltips） | MR-023 2101.1.0-build.5 | 按依赖派生 | 平台声明 client=required / server=required |
| MOD-028 | 简易刀剑（Simply Swords） | MR-024 1.70.2-1.21.1 | 正式采用根 | 平台声明 client=required / server=required；未实际独立服验证 |
| MOD-029 | 史诗骑士（Epic Knights: Shields Armor and Weapons） | MR-025 10.17 | 正式采用根 | 平台声明 client=required / server=required；未实际独立服验证 |
| MOD-030 | Curios API | MR-026 9.6.1+1.21.1 | 正式采用根 | 平台声明 client=required / server=required；未实际独立服验证 |
| MOD-033 | Mowzie的生物（Mowzie's Mobs） | MR-029 1.8.2 | 正式采用根 | 平台声明 client=required / server=required；未实际独立服验证 |
| MOD-034 | 永恒之门（Gateways to Eternity） | MR-030 1.21.1-5.1.0 | 正式采用根 | 平台声明 client=required / server=required；未实际独立服验证 |
| MOD-035 | 灾厄侵扰（Illager Invasion） | MR-031 v21.1.6-1.21.1-NeoForge | 正式采用根 | 平台声明 client=required / server=required；未实际独立服验证 |
| MOD-037 | 战利品脚本扩展（LootJS: KubeJS Addon） | MR-033 1.21.1-3.7.0+neoforge | 正式采用根 | 平台声明 client=unsupported / server=required；未实际独立服验证 |
| MOD-038 | Simply Tooltips | MR-034 0.1.5 | 按依赖派生 | 平台声明 client=required / server=unsupported；未实际独立服验证 |
| MOD-039 | Fzzy Config | MR-035 0.7.7+fix1+1.21+neoforge | 按依赖派生 | 平台声明 client=required / server=required；未实际独立服验证 |
| MOD-040 | Architectury API | MR-036 13.0.12+neoforge | 按依赖派生 | 平台声明 client=required / server=required；未实际独立服验证 |
| MOD-042 | Placebo | MR-038 1.21.1-9.9.4 | 按依赖派生 | 平台声明 client=optional / server=optional；未实际独立服验证 |
| MOD-044 | Apothic Attributes | MR-040 1.21.1-2.11.0 | 按依赖派生 | 平台声明 client=required / server=required；未实际独立服验证 |
| MOD-047 | Geckolib | MR-043 4.9.6 | 正式采用根 | 平台声明 client=required / server=optional；未实际独立服验证 |
| MOD-048 | Puzzles Lib | MR-044 21.1.66 | 按依赖派生 | 平台声明 client=optional / server=optional；未实际独立服验证 |
| MOD-049 | 灾变（L_Ender's Cataclysm） | MR-045 3.33 | 正式采用根 | 平台声明 client=required / server=required；未实际独立服验证 |
| MOD-050 | Kotlin for Forge | MR-046 5.13.0 | 按依赖派生 | 平台声明 client=optional / server=optional；未实际独立服验证 |
| MOD-051 | Lionfish-API | MR-047 3.1 | 按依赖派生 | 平台声明 client=required / server=required；未实际独立服验证 |
| MOD-053 | 时装盔甲重制版（Cosmetic Armor Reworked） | MR-049 1.21.1-v1-neoforge | 正式采用根 | 官方项目Client & Server；所选文件独立服未验证 |
| MOD-054 | 暮色森林（The Twilight Forest） | MR-050 4.8.3345 | 正式采用根 | 官方项目Client & Server；所选文件独立服未验证 |
| MOD-055 | FTB任务（FTB Quests (NeoForge)） | MR-051 2101.1.41 | 正式采用根 | 官方项目Client & Server；所选文件独立服未验证 |
| MOD-057 | 地下城与酒馆（Dungeons and Taverns） | MR-053 v4.4.4+mod | 正式采用根 | 平台声明 client=optional / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接 |
| MOD-058 | 地牢浮现之时（When Dungeons Arise） | MR-054 2.1.68 | 正式采用根 | 平台声明 client=unsupported / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接 |
| MOD-059 | Terralith | MR-055 2.6.2 | 正式采用根 | 平台声明 client=optional / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接 |
| MOD-060 | Tectonic | MR-056 3.0.28-neoforge-21.1 | 正式采用根 | 平台声明 client=optional / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接 |
| MOD-063 | 生态扩展（Ecologics） | MR-059 2.3.12-NeoForge | 正式采用根 | 平台声明 client=required / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接 |
| MOD-066 | 更深更暗（Deeper and Darker） | MR-062 1.4.1-neoforge-1.21.1 | 正式采用根 | 平台声明 client=required / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接 |
| MOD-069 | 炽焰地狱旧版（Incendium Legacy） | MR-064 5.4.4 | 正式采用根 | 平台声明 client=optional / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接 |
| MOD-070 | Nullscape | MR-065 1.2.14 | 正式采用根 | 平台声明 client=optional / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接 |
| MOD-071 | YUNG的地牢优化（YUNG's Better Dungeons） | MR-066 1.21.1-NeoForge-5.1.4 | 正式采用根 | 平台声明 client=unsupported / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接 |
| MOD-072 | 结构变体（Repurposed Structures - Neoforge/Forge） | MR-067 7.5.22+1.21.1-neoforge | 正式采用根 | 平台声明 client=unsupported / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接 |
| MOD-073 | YUNG的要塞优化（YUNG's Better Strongholds） | MR-068 1.21.1-NeoForge-5.1.3 | 正式采用根 | 平台声明 client=unsupported / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接 |
| MOD-074 | YUNG's API | MR-069 1.21.1-NeoForge-5.1.9 | 按依赖派生 | 平台声明 client=required / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接 |
| MOD-075 | Lithostitched | MR-070 1.8.1-neoforge-21.1 | 按依赖派生 | 平台声明 client=unsupported / server=required；本项目还含原创Mod，不能据某server-only组件宣称整包原版客户端可连接 |
| MOD-079 | 键位冲突显示（Controlling） | MR-076 19.0.7 | 正式采用根 | 平台client=required / server=unsupported；项目说明与组合端要求另核 |
| MOD-080 | 鼠标手势（Mouse Tweaks） | MR-077 1.21-2.26.1-neoforge | 正式采用根 | 平台client=required / server=unsupported；项目说明与组合端要求另核 |
| MOD-081 | 食物信息显示（AppleSkin） | MR-078 3.0.9+mc1.21 | 正式采用根 | 平台client=optional / server=optional；项目说明与组合端要求另核 |
| MOD-082 | Xaero小地图（Xaero's Minimap） | MR-079 neoforge-1.21.1-26.6.0 | 正式采用根 | 平台client=required / server=optional；项目说明与组合端要求另核 |
| MOD-083 | Xaero世界地图（Xaero's World Map） | MR-080 neoforge-1.21.1-1.47.0 | 正式采用根 | 平台client=required / server=optional；项目说明与组合端要求另核 |
| MOD-085 | 更多第三人称动画（Not Enough Animations） | MR-082 1.12.8 | 正式采用根 | 平台client=required / server=unsupported；项目说明与组合端要求另核 |
| MOD-088 | 声音物理重制（Sound Physics Remastered） | MR-085 neoforge-1.21.1-1.5.5 | 正式采用根 | 平台client=required / server=optional；项目说明与组合端要求另核 |
| MOD-089 | 钠渲染优化（Sodium） | MR-086 mc1.21.1-0.8.15-neoforge | 正式采用根 | 平台client=required / server=unsupported；项目说明与组合端要求另核 |
| MOD-091 | 铁氧体磁芯（FerriteCore） | MR-088 7.0.3-neoforge | 正式采用根 | 平台client=optional / server=optional；项目说明与组合端要求另核 |
| MOD-092 | 现代化修复（ModernFix） | MR-089 5.28.0+mc1.21.1 | 正式采用根 | 平台client=optional / server=optional；项目说明与组合端要求另核 |
| MOD-094 | 实体剔除（Entity Culling） | MR-091 1.12.3 | 正式采用根 | 平台client=required / server=unsupported；项目说明与组合端要求另核 |
| MOD-095 | 即时渲染优化（ImmediatelyFast） | MR-092 1.6.15+1.21.1-neoforge | 正式采用根 | 平台client=required / server=unsupported；项目说明与组合端要求另核 |
| MOD-100 | 区块预生成工具（Chunky） | MR-097 1.4.23 | 正式采用根 | 平台client=optional / server=optional；项目说明与组合端要求另核 |
| MOD-101 | 简单备份（Simple Backups） | MR-098 1.21-4.0.30 | 正式采用根 | 平台client=optional / server=optional；项目说明与组合端要求另核 |
| MOD-102 | 搜索组件库（Searchables） | MR-099 1.0.2 | 按依赖派生 | 平台client=required / server=unsupported；项目说明与组合端要求另核 |
| MOD-105 | FTB界面基础库（FTB Library (NeoForge)） | MR-102 2101.1.41 | 按依赖派生 | 官方页/对应源码BOTH；实际独立服加载待验 |
| MOD-106 | FTB队伍库（FTB Teams (NeoForge)） | MR-103 2101.1.12 | 按依赖派生 | 官方页/对应源码BOTH；实际独立服加载待验 |
| MOD-123 | 一键背包整理Next（Inventory Profiles Next） | MR-120 neoforge-1.21.1-2.2.5 | 正式采用根 | 平台client=required / server=unsupported；独立服未执行 |
| MOD-124 | Lootr | MR-121 1.21.1-1.11.38.127 | 正式采用根 | 平台client=required / server=required；独立服未执行 |
| MOD-125 | 物品栏垃圾槽（TrashSlot） | MR-122 21.1.11+neoforge-1.21.1 | 正式采用根 | 平台client=required / server=required；独立服未执行 |
| MOD-126 | 新物品高亮（Item Highlighter） | MR-123 1.1.11 | 正式采用根 | 平台client=required / server=unsupported；独立服未执行 |
| MOD-127 | 可视工作台（Visual Workbench） | MR-124 21.1.2 | 正式采用根 | 平台client=required / server=required；独立服未执行 |
| MOD-128 | 遗体（Corpse） | MR-125 neoforge-1.21.1-1.1.22 | 正式采用根 | 平台client=required / server=required；独立服未执行 |
| MOD-129 | 区块载入器（Chicken Chunks） | MR-126 2.12.0.103 | 正式采用根 | 平台client=required / server=required；独立服未执行 |
| MOD-133 | 精妙背包（Sophisticated Backpacks） | MR-130 1.21.1-3.26.27.2292 | 正式采用根 | 平台client=required / server=required；独立服未执行 |
| MOD-134 | 精妙核心（Sophisticated Core） | MR-131 1.21.1-1.5.49.2524 | 按依赖派生 | 平台client=required / server=required；独立服未执行 |
| MOD-135 | 精致存储（Refined Storage） | MR-132 2.0.9 | 正式采用根 | 平台client=required / server=required；独立服未执行 |
| MOD-137 | 精致存储JEI集成（Refined Storage - JEI Integration） | MR-133 1.0.0 | 正式采用根 | 平台client=required / server=required；独立服未执行 |
| MOD-138 | 精致存储无限范围卡（RSInfinityBooster） | MR-134 2.0.0+neoforge-1.21.1 | 正式采用根 | 平台client=required / server=required；独立服未执行 |
| MOD-142 | 更多熔炉（Iron Furnaces） | MR-137 4.3.2 | 正式采用根 | 平台client=required / server=required；独立服未执行 |
| MOD-144 | 精致存储Curios集成（Refined Storage - Curios Integration） | MR-139 1.0.0 | 正式采用根 | 平台client=required / server=required；独立服未执行 |
| MOD-145 | 精致存储石英军械库（Refined Storage - Quartz Arsenal） | MR-140 1.0.8 | 正式采用根 | 平台client=required / server=required；独立服未执行 |
| MOD-146 | Balm基础库（Balm） | MR-141 21.0.68+neoforge-1.21.1 | 按依赖派生 | 平台client=optional / server=optional；独立服未执行 |
| MOD-147 | IPN基础库（libIPN） | MR-142 neoforge-1.21.1-6.6.3 | 按依赖派生 | 平台client=required / server=unsupported；独立服未执行 |
| MOD-149 | CodeChicken基础库（CodeChicken Lib） | MR-144 4.6.1.529 | 按依赖派生 | 平台client=optional / server=optional；独立服未执行 |
| MOD-151 | Iceberg基础库（Iceberg） | MR-146 1.3.3 | 按依赖派生 | 平台client=required / server=required；独立服未执行 |

## 逐边追溯

| MD | 起点／所选发行 | 目标／当前版本 | 原始类型 | 声明范围 | 证据/限制 |
| --- | --- | --- | --- | --- | --- |
| MD-001 | MOD-002/MR-002 | MOD-013/15.0.166+neoforge | required | 平台未约束精确版本；待manifest/组合核验 | MS-007；MS-021；MS-083；MS-087；MS-091；MS-093；MS-098；MS-114；MS-106；目标JAR/运行未核 |
| MD-002 | MOD-002/MR-002 | MOD-014/2.0.4+1.21.1-forge | required | 平台未约束精确版本；待manifest/组合核验 | MS-007；MS-021；MS-083；MS-087；MS-091；MS-093；MS-098；MS-114；MS-106；目标JAR/运行未核 |
| MD-010 | MOD-015/MR-013 | MOD-022/0.7.4 | required | 平台未约束精确版本；待manifest/组合核验 | MS-009；MS-030；目标JAR/运行未核 |
| MD-012 | MOD-018/MR-016 | MOD-025/2101.1.0-build.5 | required | 平台未约束精确版本；待manifest/组合核验 | MS-016;MS-025;MS-994；目标JAR/运行未核 |
| MD-013 | MOD-018/MR-016 | MOD-024/2101.2.8-build.91+Rhino-1.21 | required | 平台未约束精确版本；待manifest/组合核验 | MS-016;MS-025;MS-994；目标JAR/运行未核 |
| MD-018 | MOD-028/MR-024 | MOD-038/0.1.5 | required | 平台仅项目级声明，未给最低范围 | MS-119；MS-147；MS-221；目标JAR/运行未核 |
| MD-019 | MOD-028/MR-024 | MOD-039/0.7.7+fix1+1.21+neoforge | required | 平台仅项目级声明，未给最低范围 | MS-119；MS-147；MS-221；目标JAR/运行未核 |
| MD-021 | MOD-028/MR-024 | MOD-040/13.0.12+neoforge | required | 平台仅项目级声明，未给最低范围 | MS-119；MS-147；MS-221；目标JAR/运行未核 |
| MD-022 | MOD-029/MR-025 | MOD-040/13.0.12+neoforge | required | 平台仅项目级声明，未给最低范围 | MS-128；MS-139；目标JAR/运行未核 |
| MD-023 | MOD-029/MR-025 | MOD-013/15.0.166+neoforge | required | 平台仅项目级声明，未给最低范围 | MS-128；MS-139；目标JAR/运行未核 |
| MD-034 | MOD-033/MR-029 | MOD-047/4.9.6 | required | 平台仅项目级声明，未给最低范围 | MS-120；MS-146；目标JAR/运行未核 |
| MD-035 | MOD-034/MR-030 | MOD-042/1.21.1-9.9.4 | required | 平台仅项目级声明，未给最低范围 | MS-122；MS-140；MS-224；目标JAR/运行未核 |
| MD-036 | MOD-034/MR-030 | MOD-044/1.21.1-2.11.0 | required | 平台仅项目级声明，未给最低范围 | MS-122；MS-140；MS-224；目标JAR/运行未核 |
| MD-037 | MOD-035/MR-031 | MOD-048/21.1.66 | required | 平台仅项目级声明，未给最低范围 | MS-125；MS-141；目标JAR/运行未核 |
| MD-039 | MOD-037/MR-033 | MOD-018/2101.7.2-build.381 | required | 平台仅项目级声明，未给最低范围 | MS-130；MS-143；目标JAR/运行未核 |
| MD-040 | MOD-038/MR-034 | MOD-039/0.7.7+fix1+1.21+neoforge | required | 平台仅项目级声明，未给最低范围 | MS-161；MS-174；目标JAR/运行未核 |
| MD-041 | MOD-038/MR-034 | MOD-040/13.0.12+neoforge | required | 平台仅项目级声明，未给最低范围 | MS-161；MS-174；目标JAR/运行未核 |
| MD-042 | MOD-039/MR-035 | MOD-050/5.13.0 | required | 平台仅项目级声明，未给最低范围 | MS-150；MS-162；目标JAR/运行未核 |
| MD-043 | MOD-044/MR-040 | MOD-042/1.21.1-9.9.4 | required | 平台仅项目级声明，未给最低范围 | MS-160；MS-159；目标JAR/运行未核 |
| MD-048 | MOD-049/MR-045 | MOD-051/3.1 | required | 平台仅项目级声明，未给最低范围 | MS-171；MS-173；MS-225；目标JAR/运行未核 |
| MD-049 | MOD-049/MR-045 | MOD-030/9.6.1+1.21.1 | required | 平台仅项目级声明，未给最低范围 | MS-171；MS-173；MS-225；目标JAR/运行未核 |
| MD-053 | MOD-055/MR-051 | MOD-105/2101.1.41 | SourceTagRequired | v2101.1.41目标标签展开范围 [2101.1.41,) | MS-204；MS-198；MS-389；MS-390；MS-392；目标JAR/运行未核 |
| MD-054 | MOD-055/MR-051 | MOD-106/2101.1.12 | SourceTagRequired | v2101.1.41目标标签展开范围 [2101.1.9,) | MS-204；MS-198；MS-389；MS-390；MS-392；目标JAR/运行未核 |
| MD-056 | MOD-059/MR-055 | MOD-075/1.8.1-neoforge-21.1 | required | 平台项目级声明；最低范围未给，不猜 | MS-232；MS-264；目标JAR/运行未核 |
| MD-057 | MOD-060/MR-056 | MOD-075/1.8.1-neoforge-21.1 | required | 平台项目级声明；最低范围未给，不猜 | MS-231；MS-260；目标JAR/运行未核 |
| MD-066 | MOD-071/MR-066 | MOD-074/1.21.1-NeoForge-5.1.9 | required | 平台项目级声明；最低范围未给，不猜 | MS-263；MS-265；MS-306；目标JAR/运行未核 |
| MD-067 | MOD-073/MR-068 | MOD-074/1.21.1-NeoForge-5.1.9 | required | 平台项目级声明；最低范围未给，不猜 | MS-268；MS-277；目标JAR/运行未核 |
| MD-080 | MOD-079/MR-076 | MOD-102/1.0.2 | required | 平台项目级；未列版本范围 | MS-381；MS-395；目标JAR/运行未核 |
| MD-083 | MOD-055/MR-051 | MOD-040/13.0.12+neoforge | SourceTagRequired | [13.0.11,) | MS-389；MS-390；MS-392；目标JAR/运行未核 |
| MD-084 | MOD-105/MR-102 | MOD-040/13.0.12+neoforge | SourceTagRequired | [13.0.11,) | MS-421；MS-419；目标JAR/运行未核 |
| MD-085 | MOD-106/MR-103 | MOD-040/13.0.12+neoforge | SourceTagRequired | [13.0.8,) | MS-422；MS-423；目标JAR/运行未核 |
| MD-086 | MOD-106/MR-103 | MOD-105/2101.1.41 | SourceTagRequired | [2101.1.37,) | MS-422；MS-423；目标JAR/运行未核 |
| MD-110 | MOD-123/MR-120 | MOD-050/5.13.0 | required | 平台未限定精确版本；完整源码/目标清单待核 | MS-681;MS-706;MS-917;MS-956;MS-910；目标JAR/运行未核 |
| MD-111 | MOD-123/MR-120 | MOD-147/neoforge-1.21.1-6.6.3 | required | 平台未限定精确版本；完整源码/目标清单待核 | MS-681;MS-706;MS-917;MS-956;MS-910；目标JAR/运行未核 |
| MD-112 | MOD-125/MR-122 | MOD-146/21.0.68+neoforge-1.21.1 | required | 平台未限定精确版本；完整源码/目标清单待核 | MS-682;MS-710;MS-743;MS-948；目标JAR/运行未核 |
| MD-113 | MOD-126/MR-123 | MOD-151/1.3.3 | required | 平台未限定精确版本；完整源码/目标清单待核 | MS-678;MS-705;MS-745;MS-822;MS-951；目标JAR/运行未核 |
| MD-114 | MOD-127/MR-124 | MOD-048/21.1.66 | required | [21.1.58,) | MS-679;MS-704;MS-746；目标JAR/运行未核 |
| MD-118 | MOD-129/MR-126 | MOD-149/4.6.1.529 | required | [4.6.0,5.0.0) | MS-685;MS-707;MS-755;MS-775;MS-800;MS-811;MS-843;MS-844;MS-874;MS-876;MS-877;MS-927;MS-821；目标JAR/运行未核 |
| MD-122 | MOD-133/MR-130 | MOD-134/1.21.1-1.5.49.2524 | required | 平台未限定精确版本；完整源码/目标清单待核 | MS-688;MS-726;MS-751;MS-778;MS-794;MS-798;MS-860;MS-886;MS-887;MS-889;MS-890;MS-891;MS-892;MS-895;MS-898;MS-909;MS-820；目标JAR/运行未核 |
| MD-129 | MOD-137/MR-133 | MOD-135/2.0.9 | required | 2.0.0-beta.1（原文单值；非[Beta]硬区间） | MS-689;MS-722;MS-756;MS-779;MS-783;MS-785;MS-846;MS-868;MS-907;MS-919；目标JAR/运行未核 |
| MD-130 | MOD-137/MR-133 | MOD-015/19.76.1.484 | required | [19.20.0,) | MS-689;MS-722;MS-756;MS-779;MS-783;MS-785;MS-846;MS-868;MS-907;MS-919；目标JAR/运行未核 |
| MD-131 | MOD-138/MR-134 | MOD-135/2.0.9 | required | [2.0.0,) | MS-700;MS-716;MS-760;MS-776;MS-787;MS-789;MS-849;MS-865;MS-923;MS-945;MS-952；目标JAR/运行未核 |
| MD-138 | MOD-144/MR-139 | MOD-030/9.6.1+1.21.1 | required | [9.2,) | MS-702;MS-723;MS-763;MS-781;MS-782;MS-864;MS-922；目标JAR/运行未核 |
| MD-139 | MOD-144/MR-139 | MOD-135/2.0.9 | required | 2.0.0-beta.1（原文单值；加载器语义仍需目标核） | MS-702;MS-723;MS-763;MS-781;MS-782;MS-864;MS-922；目标JAR/运行未核 |
| MD-140 | MOD-145/MR-140 | MOD-135/2.0.9 | required | [2.0.7,) | MS-703;MS-724;MS-761;MS-788;MS-791;MS-845;MS-863;MS-903;MS-918；目标JAR/运行未核 |
| MD-141 | MOD-147/MR-142 | MOD-050/5.13.0 | required | 平台未限定精确版本；完整源码/目标清单待核 | MS-744;MS-732;MS-769;MS-972；目标JAR/运行未核 |
| MD-143 | MOD-128/MR-125 | ExternalEmbeddedLibrary:de.maxhenkel.corelib:corelib/外部/内嵌，非Mod候选 | SourceEmbeddedLibrary | 1.21.1-2.1.11:api | MS-904;MS-796；目标JAR/运行未核 |

## 平台候选交集

MC1.21.1/NeoForge21.1.x/Java21为目标环境；VC表151行按MR记录运行范围与构建pin。已明确的主集合运行下限中Sodium默认0.8.15要求NeoForge≥21.1.262，RS2.0.9≥21.1.181，Lootr目标分支≥21.1.195；Chicken≥21.1.72。结合“仅21.1.x”目标，已知约束部分相交为[21.1.262,21.2)，不能声称所有未知上下限均已满足。没有取得足够证据证明全体最大上界或Java字节码要求。

官方Maven元数据本次实际读取到21.1.268，候选验证顺序为268→264（部分源码构建线索）→262（已知下限对照）；均须先核未知范围，不锁版本。Iris条件组精确依赖Sodium uMOpc5uV=MR-105 0.8.13（NeoForge≥21.1.82），覆盖仅CLIENT-IRIS，不改MOD-089默认MR-086 0.8.15；两版本不共装，不和Embeddium共装。RSInfinity的构建NeoForge21.1.264不能擅作运行最低值。

## 许可与再分发逐项输入

以下沿用Catalog登记的公开许可证/分发限制，只是后续文件核查输入，不是已经获得重新打包许可。目标JAR的LICENSE、嵌入依赖许可、平台分发机制与移植分支授权均需按实际文件确认；不复制第三方源码/二进制来绕过限制。

| 主集合项目 | 官方原名 | 已登记许可证 | 分发条件/未验证 |
| --- | --- | --- | --- |
| MOD-002 | Better Combat | LicenseRef-All-Rights-Reserved | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| MOD-004 | Flexible Dodge | MIT | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| MOD-005 | Shield Expansion | Apache-2.0 | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| MOD-013 | Cloth Config API | LGPL-3.0-only | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| MOD-014 | playerAnimator | MIT | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| MOD-015 | Just Enough Items (JEI) | MIT | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| MOD-017 | Jade 🔍 | CC-BY-NC-SA-4.0 | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| MOD-018 | KubeJS | LGPL-3.0-only | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| MOD-020 | spark | GPL-3.0-only | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| MOD-021 | Configured | LGPL-3.0（官方页面） | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| MOD-022 | MezzConfig | MIT | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| MOD-024 | Rhino | MPL-2.0 | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| MOD-025 | Better Advanced Tooltips | MIT | 平台许可证已记录；采用/发布前按实际官方清单引用、再分发、修改与资产分别核条件，未知不当作已获任意重分发许可 |
| MOD-028 | Simply Swords | LicenseRef-Custom | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-029 | Epic Knights: Shields Armor and Weapons | LicenseRef-All-Rights-Reserved | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-030 | Curios API | LGPL-3.0-or-later | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-033 | Mowzie's Mobs | LicenseRef-Mowzies-Mobs-License | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-034 | Gateways to Eternity | LicenseRef-All-Rights-Reserved | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-035 | Illager Invasion | MIT | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-037 | LootJS: KubeJS Addon | LGPL-3.0-only | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-038 | Simply Tooltips | LicenseRef-Timefall-Development-License-1.2 | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-039 | Fzzy Config | LicenseRef-TDL-M | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-040 | Architectury API | LGPL-3.0-only | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-042 | Placebo | MIT | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-044 | Apothic Attributes | LicenseRef-All-Rights-Reserved | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-047 | Geckolib | MIT | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-048 | Puzzles Lib | MPL-2.0 | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-049 | L_Ender's Cataclysm | CC-BY-NC-ND-4.0 | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-050 | Kotlin for Forge | LGPL-2.1-only | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-051 | Lionfish-API | LGPL-3.0-only | 平台许可证字段已核；代码/资产/修改/重打包条件及采用时官方清单仍需分别核，不表示本轮批准分发 |
| MOD-053 | Cosmetic Armor Reworked | Custom License | 分发前核代码/资产及平台清单引用条件；公开可下载不等允许任意重打包、移植或修改 |
| MOD-054 | The Twilight Forest | CF Custom License；源码LGPL-2.1/资产分开，详见README | 分发前核代码/资产及平台清单引用条件；公开可下载不等允许任意重打包、移植或修改 |
| MOD-055 | FTB Quests (NeoForge) | All Rights Reserved | 分发前核代码/资产及平台清单引用条件；公开可下载不等允许任意重打包、移植或修改 |
| MOD-057 | Dungeons and Taverns | LicenseRef-All-Rights-Reserved | 平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| MOD-058 | When Dungeons Arise | LicenseRef-All-Rights-Reserved | 平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| MOD-059 | Terralith | LicenseRef-Stardust-Labs-License | 平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| MOD-060 | Tectonic | MIT | 平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| MOD-063 | Ecologics | LicenseRef-Multiple | 平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| MOD-066 | Deeper and Darker | AGPL-3.0-only | 平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| MOD-069 | Incendium Legacy | LicenseRef-Stardust-Labs-License | 平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| MOD-070 | Nullscape | LicenseRef-Stardust-Labs-License | 平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| MOD-071 | YUNG's Better Dungeons | LGPL-3.0-only | 平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| MOD-072 | Repurposed Structures - Neoforge/Forge | LGPL-3.0-only | 平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| MOD-073 | YUNG's Better Strongholds | LGPL-3.0-only | 平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| MOD-074 | YUNG's API | LGPL-3.0-only | 平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| MOD-075 | Lithostitched | MIT | 平台许可字段与代码/资产/发布方式分开核；不据能下载认获准修改/再分发。采用前按目标文件许可再审。 |
| MOD-079 | Controlling | MIT | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-080 | Mouse Tweaks | BSD-3-Clause | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-081 | AppleSkin | Unlicense | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-082 | Xaero's Minimap | LicenseRef-All-Rights-Reserved | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-083 | Xaero's World Map | LicenseRef-All-Rights-Reserved | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-085 | Not Enough Animations | LicenseRef-tr7zw-Protective-License | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-088 | Sound Physics Remastered | GPL-3.0-only | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-089 | Sodium | LicenseRef-Polyform-Shield-1.0.0 | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-091 | FerriteCore | MIT | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-092 | ModernFix | LGPL-3.0-only | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-094 | Entity Culling | LicenseRef-tr7zw-Protective-License | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-095 | ImmediatelyFast | LGPL-3.0-or-later | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-100 | Chunky | GPL-3.0-only | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-101 | Simple Backups | Apache-2.0 | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-102 | Searchables | MIT | 按目标文件与资产许可逐用途复核；平台可下载≠无限重托管/修改授权 |
| MOD-105 | FTB Library (NeoForge) | All Rights Reserved（CF项目标注；具体分发条款待核） | 未取得无条件重托管授权；各目标文件/内嵌库/资产许可分别核 |
| MOD-106 | FTB Teams (NeoForge) | All Rights Reserved（CF项目标注；具体分发条款待核） | 未取得无条件重托管授权；各目标文件/内嵌库/资产许可分别核 |
| MOD-123 | Inventory Profiles Next | AGPL-3.0-or-later | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-124 | Lootr | LicenseRef-All-Rights-Reserved | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-125 | TrashSlot | LicenseRef-All-Rights-Reserved | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-126 | Item Highlighter | CC-BY-NC-ND-4.0 | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-127 | Visual Workbench | MPL-2.0 | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-128 | Corpse | LicenseRef-All-Rights-Reserved | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-129 | Chicken Chunks | MIT | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-133 | Sophisticated Backpacks | LicenseRef-All-Rights-Reserved | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-134 | Sophisticated Core | LicenseRef-All-Rights-Reserved | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-135 | Refined Storage | MIT | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-137 | Refined Storage - JEI Integration | MIT | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-138 | RSInfinityBooster | LicenseRef-Custom | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-142 | Iron Furnaces | Apache-2.0 | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-144 | Refined Storage - Curios Integration | MIT | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-145 | Refined Storage - Quartz Arsenal | MIT | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-146 | Balm | LicenseRef-All-Rights-Reserved | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-147 | libIPN | AGPL-3.0-or-later | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-149 | CodeChicken Lib | LGPL-2.1-or-later | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |
| MOD-151 | Iceberg | CC-BY-NC-ND-4.0 | 逐目标文件/源码/嵌入条款核验；公开源码不代表无限改包分发 |


## 缺口与后续处理

| 缺口 | 状态及影响 | 后续动作／时机 |
| --- | --- | --- |
| 端范围：SimplySwords→SimplyTooltips | 平台required关系与Tooltip client-only并存；未证明独立服需要/能加载，主逻辑图闭合不等两端闭合；MRK-062 | MV-070检查实际双方manifest/side约束，再独立服最小加载；不强装client-only或删除声明 |
| KubeJS→BetterAdvancedTooltips | GDXCpKlp实际发行平台required；该工具平台双端，不是已证client-only；原US开发用途保留，正式组有诱导依赖 | 目标JAR核强弱依赖；未核前按声明追踪，不将直接可选用途抹掉必需边 |
| 平台完整交集 | 可算部分范围，仍有项目缺min/max/Java字节码/Jar-in-Jar；MRK-064 | VC逐发行缺口；MV-070授权后查JAR/许可/实际加载，不锁最终NeoForge |
| RS裸版本单值 | JEI/Curios原文2.0.0-beta.1不等[2.0.0-beta.1]；Maven推荐值语义不能证明目标API兼容 | MV-059/070核目标FML解析/JAR/API，不能宣告必须beta或全兼容 |
| ExtraDisks | 构建pin2.0.0，不代表运行范围；非主82 | EXTRA-DISKS/EXTRA-BOTH条件组前核manifest；ExtraStorage/Edivad独立 |
| 内嵌与排除 | 主声明图未到MOD-031/032/065/068；尚未扫描真实JAR，未知嵌入不能写无 | 156AA仅静态审计；MD-143 Corpse corelib是内嵌Java库，非独立Mod；MV-070 |
| 许可证/再分发 | Catalog许可/DistributionConditions是项目/声明层；源码分支和实际文件许可仍有缺口 | 取得文件后逐项核许可与包平台导出机制；未确认不重打包/改移植分支 |
| E1与无线 | COMMON不自动同步；共享上下文存在免能激活和无条件drainEnergy两种逻辑，不等所有计量归零；MRK-063 | MV-069/071核核心/自动合成/无线/Quartz/卡/附属，停服分发并重启为建议验证方法，非已证必须重启 |
| Alex | AG-R/T/C互斥；Citadel范围/源码标签差异/Codx端/权限/六维度原型缺证 | 按SI-001路线后续专项，非Alpha原创核心阻塞；不混Citadel，不自动额外装TACT |

## 基础库口径

当前主声明集合有23项基础库/共享工具框架：20项诱导支持库+3项已确认根框架（playerAnimator/Curios/Gecko）。共享工具库口径包含Simply Tooltips和Searchables；BetterAdvancedTooltips是工具、ApothicAttributes是独立属性内容组件，不计基础库。22个支持组件包含20库+上述工具及内容组件，因此22不等基础库数。该“必要”仅指当前声明推导，安装/真实最低集合未验证。其他库按条件/可选/开发/内嵌/无主动用途/备用分类，不因被调查就加入。

| 基础库项目 | 名称 | 当前角色 |
| --- | --- | --- |
| MOD-013 | Cloth Config API | 必要依赖（静态声明） |
| MOD-014 | 玩家动画库（playerAnimator） | 正式根框架 |
| MOD-022 | MezzConfig | 必要依赖（静态声明） |
| MOD-024 | Rhino | 必要依赖（静态声明） |
| MOD-030 | Curios API | 正式根框架 |
| MOD-038 | Simply Tooltips | 必要依赖（静态声明） |
| MOD-039 | Fzzy Config | 必要依赖（静态声明） |
| MOD-040 | Architectury API | 必要依赖（静态声明） |
| MOD-042 | Placebo | 必要依赖（静态声明） |
| MOD-047 | Geckolib | 正式根框架 |
| MOD-048 | Puzzles Lib | 必要依赖（静态声明） |
| MOD-050 | Kotlin for Forge | 必要依赖（静态声明） |
| MOD-051 | Lionfish-API | 必要依赖（静态声明） |
| MOD-074 | YUNG's API | 必要依赖（静态声明） |
| MOD-075 | Lithostitched | 必要依赖（静态声明） |
| MOD-102 | 搜索组件库（Searchables） | 必要依赖（静态声明） |
| MOD-105 | FTB界面基础库（FTB Library (NeoForge)） | 必要依赖（静态声明） |
| MOD-106 | FTB队伍库（FTB Teams (NeoForge)） | 必要依赖（静态声明） |
| MOD-134 | 精妙核心（Sophisticated Core） | 必要依赖（静态声明） |
| MOD-146 | Balm基础库（Balm） | 必要依赖（静态声明） |
| MOD-147 | IPN基础库（libIPN） | 必要依赖（静态声明） |
| MOD-149 | CodeChicken基础库（CodeChicken Lib） | 必要依赖（静态声明） |
| MOD-151 | Iceberg基础库（Iceberg） | 必要依赖（静态声明） |


内嵌Java库MD-143不计独立Mod数量；The Aether历史MR-061的Accessories/Cumulus嵌入与MR-027默认Accessories发行分开，不进入当前主图。排除Accessories/相关兼容层、Apotheosis、BlueSkies及当前Aether的用户决定保持；独立ApothicAttributes不因同作者自动等同Apotheosis。目标JAR实际内嵌/重复ModID/重复库、加载器/Java和许可的最终检查均待后续授权。
