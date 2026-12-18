# 界面与辅助体验分类索引

P08调查资料V0.4｜2026-12-17 10:22:18 +08:00｜仅P08-10～12；资料/静态检查，未安装/运行；GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

本文件是四矩阵的派生分析视图，不形成第二权威版本/候选列表。所有记录仅调查；无JAR下载/安装/原型/游戏或性能测试；Approved/Installed/Validated=0。当前组合均未批准。原193项功能、88项普通Alpha、270TC/48NFR与31TR/31PV保持；原型与用例仍未执行。

| 候选 | 名称 | 具体调查文件 | 职责 | 状态 | 证据 |
| --- | --- | --- | --- | --- | --- |
| MOD-013 | Cloth Config API（配置界面库） | MR-011 / 15.0.166+neoforge | 配置界面库，因Better Combat/Combat Roll目标文件required依赖引入调查 | Candidate | MS-039；MS-040；MS-093 |
| MOD-015 | JEI物品配方查询（Just Enough Items (JEI)） | MR-013 / 19.76.1.484 | 物品与配方查询，项目FAQ允许整包；只作辅助，不能泄露/代替个人研究知识 | Candidate | MS-009；MS-030 |
| MOD-016 | EMI物品配方查询（EMI） | MR-014 / 1.1.24+1.21.1+neoforge | 物品配方查询替代，当前NeoForge文件平台未列依赖 | Candidate | MS-011；MS-029 |
| MOD-017 | 玉信息显示（Jade 🔍） | MR-015 / 15.11.0+neoforge | 方块实体信息HUD，可客户端独立安装但部分服务器数据需要服务端配合 | Candidate | MS-013；MS-031 |
| MOD-021 | 配置菜单（Configured） | MR-019 / 2.6.3 | MrCrayfish的配置菜单项目；CF457570，非Modrinth同名HlpEBg3R服务端规则项目 | Conditional | MS-055；MS-100 |
| MOD-022 | MezzConfig（轻量配置库） | MR-020 / 0.7.4 | 轻量配置库，因当前JEI及MezzConfigGUI required依赖调查 | Candidate | MS-046；MS-051 |
| MOD-023 | Mezz配置界面（MezzConfigGUI） | MR-021 / mc1.21.1-0.7.1 | MezzConfig的可选配置界面；JEI目标发行列optional | Candidate | MS-045；MS-049 |
| MOD-025 | 高级提示增强（Better Advanced Tooltips） | MR-023 / 2101.1.0-build.5 | 高级提示信息，当前KubeJS目标文件已拆为required依赖 | Candidate | MS-057；MS-058 |
| MOD-038 | Simply Tooltips（条件前置库） | MR-034 / 0.1.5 | 简易刀剑所需的物品提示信息辅助库。仅因本轮真实依赖纳入，不构成独立玩法批准。 | Candidate | MS-161；MS-174 |
| MOD-079 | 键位冲突显示（Controlling） | MR-076 / 19.0.7 | 按键搜索、冲突筛选及空闲键提示 | Candidate | MS-381；MS-395；MS-436 |
| MOD-080 | 鼠标手势（Mouse Tweaks） | MR-077 / 1.21-2.26.1-neoforge | 拖拽、滚轮及Shift批量移动物品 | Conditional | MS-337；MS-351；MS-437 |
| MOD-081 | 食物信息显示（AppleSkin） | MR-078 / 3.0.9+mc1.21 | 饥饿/饱和度及食物HUD信息 | Candidate | MS-326；MS-350 |
| MOD-082 | Xaero小地图（Xaero's Minimap） | MR-079 / neoforge-1.21.1-26.6.0 | 小地图、路径点、实体雷达、洞穴显示 | Conditional | MS-330；MS-353 |
| MOD-083 | Xaero世界地图（Xaero's World Map） | MR-080 / neoforge-1.21.1-1.47.0 | 已探索区域全屏地图及导航 | Conditional | MS-342；MS-352 |
| MOD-084 | 旅行地图（JourneyMap） | MR-081 / 1.21.1-6.0.11+neoforge | 客户端探索地图、小地图/全屏及可选Web显示 | Conditional | MS-325；MS-368 |
| MOD-102 | 搜索组件库（Searchables） | MR-099 / 1.0.2 | 按键搜索框等可复用客户端搜索基础库 | Candidate | MS-382；MS-394 |

分类复用已有项目ID；本批不重复登记JEI/EMI/Jade/Configured/playerAnimator/Geckolib/spark。

比较及缺口见[InterfaceCandidateComparison.md](../InterfaceCandidateComparison.md)。
