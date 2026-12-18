# 性能诊断与服务端辅助分类索引

P08调查资料V0.4｜2026-12-17 10:22:18 +08:00｜仅P08-10～12；资料/静态检查，未安装/运行；GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

本文件是四矩阵的派生分析视图，不形成第二权威版本/候选列表。所有记录仅调查；无JAR下载/安装/原型/游戏或性能测试；Approved/Installed/Validated=0。当前组合均未批准。原193项功能、88项普通Alpha、270TC/48NFR与31TR/31PV保持；原型与用例仍未执行。

| 候选 | 名称 | 具体调查文件 | 职责 | 状态 | 证据 |
| --- | --- | --- | --- | --- | --- |
| MOD-089 | 钠渲染优化（Sodium） | MR-086 / mc1.21.1-0.8.15-neoforge | 客户端区块/地形渲染管线优化 | Conditional | MS-331；MS-355；MS-411 |
| MOD-090 | Embeddium渲染优化（Embeddium） | MR-087 / 1.0.15+mc1.21.1 | 基于历史Sodium分支的客户端地形及即时渲染优化 | Conditional | MS-333；MS-356 |
| MOD-091 | 铁氧体磁芯（FerriteCore） | MR-088 / 7.0.3-neoforge | 共享/紧凑数据表示等内存优化 | Conditional | MS-335；MS-357；MS-438 |
| MOD-092 | 现代化修复（ModernFix） | MR-089 / 5.28.0+mc1.21.1 | 启动、资源加载、内存及多类修复 | Conditional | MS-336；MS-367；MS-439 |
| MOD-093 | 锂游戏刻优化（Lithium） | MR-090 / mc1.21.1-0.15.4-neoforge | 游戏物理、方块tick、实体AI等通用服务端逻辑优化 | Conditional | MS-338；MS-359 |
| MOD-094 | 实体剔除（Entity Culling） | MR-091 / 1.12.3 | 客户端遮挡判断、实体/方块实体渲染及部分不可见实体客户端tick优化 | Conditional | MS-340；MS-360 |
| MOD-095 | 即时渲染优化（ImmediatelyFast） | MR-092 / 1.6.15+1.21.1-neoforge | 客户端即时渲染批处理优化 | Conditional | MS-339；MS-365 |
| MOD-096 | 经验球合并（Clumps） | MR-093 / 19.0.0.1 | 合并原版经验球实体并改变拾取表现 | Conditional | MS-341；MS-362 |
| MOD-097 | 噪声世界生成优化（Noisium） | MR-094 / 2.3.0+mc1.21-1.21.1 | 世界生成中噪声/方块状态写入等优化 | Conditional | MS-348；MS-361 |
| MOD-098 | 网络包限制修复（Packet Fixer） | MR-095 / 3.3.1 | 放宽多类网络包/NBT大小限制以处理大包错误 | Conditional | MS-343；MS-366 |
| MOD-099 | 运行成本观察器（Observable） | MR-096 / 5.4.4+neoforge | 实体/方块实体tick定位及可视化诊断 | Candidate | MS-344；MS-364 |
| MOD-100 | 区块预生成工具（Chunky） | MR-097 / 1.4.23 | 受控预生成、暂停/继续及生成进度观测 | Conditional | MS-346；MS-363 |
| MOD-101 | 简单备份（Simple Backups） | MR-098 / 1.21-4.0.30 | 按保留数量/磁盘配额管理世界备份 | Conditional | MS-371；MS-400 |

分类复用已有项目ID；本批不重复登记JEI/EMI/Jade/Configured/playerAnimator/Geckolib/spark。

比较及缺口见[PerformanceCandidateComparison.md](../PerformanceCandidateComparison.md)。
