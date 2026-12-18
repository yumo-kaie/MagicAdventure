# 传说怪物（Legendary Monsters）专项调查

P08补充调查V0.6｜2026-12-17T17:09:33+08:00｜仅P08-15/16；用户设计选型已登记，未下载/安装/锁版/运行

| 字段 | 实际调查 |
| --- | --- |
| 身份 | MOD-108 / Modrinth9d9Bkqva / CF944035；同项目跨平台不重复建立MOD；作者Miauczel |
| 中文名称 | 用户称传说怪物，本轮按Provisional暂译；不虚构官方中文名 |
| 目标发行 | MR-106 / zkH9rSlF / 2.2.4 / legendary_monsters-2.2.4 MC 1.21.1.jar / 2026-10-23T19:36:12.549978Z |
| 内容 | 作者介绍及ModEntities/ModItems源文件有怪物/Boss与战利装备。例：Skeletosaurus关联骨制棍/盾，Warped Fungussus具有攻击后传送及位移道具，Shulker Mimic涉及浮空/引力效果与盾盔，Cloud Golem有多阶段云/闪电攻击及装备；仅原作者内容线索，目标2.2.4完整实体/能力/掉落/生成仍未核，不使用其数值作项目参数 |
| 必要依赖 | 目标平台dependencies为空；已读源码声明只见平台基础，不能等同目标JAR已验证无其他/内嵌依赖；不擅自补GeckoLib依赖 |
| 源码 | 公开仓库Miauczel/Legendary-Monsters-1.21.1-NeoForge；当前gradle.properties仍mod_version2.1.15，非所选2.2.4；资源声明版本/NeoForge范围也异常，需目标文件核 |
| 生成配置 | 已补取ModConfig.java：可见伤害/生命倍率、眩晕/装备能力、Boss回出生点及双Boss同伴复活选项；该文件未见统一自然生成开关，不证明没有其他配置/数据路径。逐怪物/结构/召唤控制仍需目标资源核；不采用其默认数值 |
| 许可 | 平台LicenseRef-All-Rights-Reserved、构建All Rights Reserved；公开源码不代表可修改再分发；整合包引用/外链与改包权利分别核 |
| 战斗兼容 | Better Combat/Flexible Dodge/Shield Expansion、Cataclysm并存仅候选；特殊攻击防御/击退/无敌帧/法术伤害及重复结算须MV-051 |
| 成长风险 | 第三方Boss成就/装备强度/掉落和原创阶段资格不能混同；不新增硬性Boss突破前置，不以特殊装备绕过普通成长规则 |
| 结论 | 仅调查候选；目标文件已找到、完整行为/内容/生成/许可兼容未知；未确认采用/安装/运行 |
| 证据 | MS-478;MS-493;MS-509;MS-527;MS-528;MS-579;MS-580;MS-581;MS-582;MS-585;MS-672;MS-673;MS-674;MS-675;MS-676;MS-677；MS-509;MS-527;MS-528;MS-579;MS-580;MS-581;MS-582;MS-585;MS-672;MS-673;MS-674;MS-675;MS-676;MS-677 |

若无法控制生成/统一资格/伤害或条款不满足，保留候选或不用该具体分支；不改原创规则来适配。
