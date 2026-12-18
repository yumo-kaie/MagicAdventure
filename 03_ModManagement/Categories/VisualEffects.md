# 动画特效及声音表现分类索引

P08调查资料V0.4｜2026-12-17 10:22:18 +08:00｜仅P08-10～12；资料/静态检查，未安装/运行；GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

本文件是四矩阵的派生分析视图，不形成第二权威版本/候选列表。所有记录仅调查；无JAR下载/安装/原型/游戏或性能测试；Approved/Installed/Validated=0。当前组合均未批准。原193项功能、88项普通Alpha、270TC/48NFR与31TR/31PV保持；原型与用例仍未执行。

| 候选 | 名称 | 具体调查文件 | 职责 | 状态 | 证据 |
| --- | --- | --- | --- | --- | --- |
| MOD-014 | 玩家动画库（playerAnimator） | MR-012 / 2.0.4+1.21.1-forge | 玩家动画库，目标近战/翻滚文件required依赖 | Candidate | MS-041；MS-042；MS-093 |
| MOD-047 | Geckolib（条件前置库） | MR-043 / 4.9.6 | 生物等对象的动画基础库；动画表现不直接证明伤害或挑战结果。仅因本轮真实依赖纳入，不构成独立玩法批准。 | Candidate | MS-166；MS-169 |
| MOD-085 | 更多第三人称动画（Not Enough Animations） | MR-082 / 1.12.8 | 补充进食、盾牌、攀爬及持物等第三人称表现 | Conditional | MS-383；MS-397 |
| MOD-086 | 光子特效编辑器（Photon Editor） | MR-083 / mc1.21.1-2.2.13-neoforge | 粒子、轨迹、光束及时间线等特效编辑/运行组件 | Conditional | MS-385；MS-396；MS-380；MS-380；MS-427；MS-428；MS-407；MS-431；MS-432；MS-379 |
| MOD-087 | Iris光影加载器（Iris Shaders） | MR-084 / 1.8.14-beta.1+1.21.1-neoforge | 可选光影加载及渲染扩展 | Conditional | MS-329；MS-354 |
| MOD-088 | 声音物理重制（Sound Physics Remastered） | MR-085 / neoforge-1.21.1-1.5.5 | 声源遮挡、混响、吸收及环境听觉表现 | Conditional | MS-332；MS-358 |
| MOD-103 | KilaGraph图形库（KilaGraph） | MR-100 / mc1.21.1-21.1.0.19-neoforge | Photon相关图形/渲染开发组件 | Conditional | MS-409；MS-417 |
| MOD-104 | 低拖拽开发库（LDLib） | MR-101 / 2.2.51 | LDLib2通用UI/渲染/同步开发组件；不能替代原创权威 | Conditional | MS-435；MS-433；MS-440 |

分类复用已有项目ID；本批不重复登记JEI/EMI/Jade/Configured/playerAnimator/Geckolib/spark。

比较及缺口见[AnimationVisualCandidateComparison.md](../AnimationVisualCandidateComparison.md)。
