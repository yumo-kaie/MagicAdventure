# P08最终逻辑环境计划

P08选型资料V0.7｜2026-12-18T09:13:48+08:00｜P08-19/20静态资料；GDD V1.1/需求V1.4保持；未下载JAR、安装、锁版或运行

仍沿用ML-01～05、VT验证路线和原ENV编号。旧217行作为HistoricalReference保留；新增156条唯一CurrentPrimaryDisposition及逐逻辑组用途，CSV共847行，不等847个Mod。ML-01最小原创环境第三方空集；未创建实际工程。ML-02容纳专项、客户端/独立服子组，不另建重复的第六环境。ML-03为第三方Alpha建议，ML-04为完整内容主候选，ML-05是台账，绝不全部共装。

| ML | 逻辑组 | 根数量 | 去重项目数 | 用途／条件 |
| --- | --- | --- | --- | --- |
| ML-01 | DEV-BASE | 0 | 0 | 原创最小开发环境：第三方空集；平台/工程未创建 |
| ML-01 | DEV-DIAGNOSTIC | 3 | 8 | 按需开发辅助；ProbeJS仅此类开发环境 |
| ML-02 | COMBO-01 | 7 | 11 | 通用战斗/魔法优先/动作与成功语义 |
| ML-02 | COMBO-02 | 5 | 7 | Curios/外观/背包/死亡槽位与重复属性 |
| ML-02 | COMBO-03 | 8 | 10 | 主世界/结构/资源可达，不定生成参数 |
| ML-02 | COMBO-04 | 4 | 4 | 暮色前期；主世界→暮色→下界→更深更暗→末地仅引导顺序 |
| ML-02 | COMBO-05 | 0 | 0 | Alex分支须AG-R/T/C分别验证；禁止混装，不作为Alpha核心阻塞 |
| ML-02 | COMBO-06 | 6 | 8 | 任务脚本与个人权威；ProbeJS单列开发 |
| ML-02 | COMBO-07 | 5 | 5 | 默认Sodium；Iris另设精确覆盖组，禁止Embeddium同装 |
| ML-02 | COMBO-08 | 8 | 14 | 整理/个人战利品/加载/死亡/界面 |
| ML-02 | COMBO-09 | 3 | 3 | 背包Core/Curios与Corpse、整理联合 |
| ML-02 | COMBO-10 | 5 | 8 | RS核心附属联合，E1及无线条件独立验证 |
| ML-02 | COMBO-11 | 1 | 1 | 普通加工；不为RS引入发电体系 |
| ML-02 | AG-R | 3 | 3 | 互斥Alex分支：目标发行/实际JAR/许可/启动/内容/单洞穴/多维度按序 |
| ML-02 | AG-T | 3 | 3 | 互斥Alex分支：目标发行/实际JAR/许可/启动/内容/单洞穴/多维度按序 |
| ML-02 | AG-C | 3 | 3 | 互斥Alex分支：目标发行/实际JAR/许可/启动/内容/单洞穴/多维度按序 |
| ML-02 | CLIENT-IRIS | 6 | 6 | 条件Iris精确覆盖；只在此组用MR-105，不装默认MR-086或Embeddium |
| ML-02 | EXTRA-DISKS | 2 | 2 | 可选RS扩展独立组，运行范围/配方/容量/存档与E1仍待测 |
| ML-02 | EXTRA-STORAGE | 3 | 3 | 可选RS扩展独立组，运行范围/配方/容量/存档与E1仍待测 |
| ML-02 | EXTRA-BOTH | 4 | 4 | 可选RS扩展独立组，运行范围/配方/容量/存档与E1仍待测 |
| ML-03 | ALPHA-JOINT | 43 | 63 | 第三方Alpha联合候选建议；非原88功能变更/最终发布批准 |
| ML-03 | ALPHA-WIRELESS-OPTION | 4 | 5 | 正常获得的可选无线；不是早期奖励或普通成长门槛 |
| ML-04 | FULL-MAIN | 60 | 82 | 60确认根+22支持；只声明闭包，非安装清单已验证 |
| ML-02 | CLIENT-SIDE | 76 | 76 | 主集合客户端用途；服务端专用排除；仅端过滤不重新引入被排除端 |
| ML-02 | SERVER-SIDE | 71 | 71 | 主集合独立服用途；client-only排除；SimplyTooltips required端缺口仍开放 |
| ML-05 | REFERENCE-ONLY | 74 | 74 | 备选/条件/排除/延期/当前无需求，仅台账，不共装 |


客户端/独立服子组只按已知side字段过滤主82，未知端字段仍需核；SERVER-SIDE不能因排除client-only而自动称依赖已满足，SimplyTooltips端缺口保留。COMBO-05为分支入口，无共装成员；AG-R/T/C互斥。CLIENT-IRIS唯一覆盖MR-105，其余默认不变；EXTRA三组独立，不进FULL-MAIN。ProbeJS不进入Alpha/Full/独立服正式候选；BetterAdvancedTooltips因KubeJS声明而被诱导，与开发直接用途分开。

ML编号表示管理环境，COMBO表示检查场景；两者不替代原创Java架构。原107项目25/52/30的V0.5处置统计为历史，本轮以US+最终派生表为当前处置，不能把旧候选再次推入主环境。当前任何ENV均未安装或通过启动。
