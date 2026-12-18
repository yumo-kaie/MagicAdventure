# Alex系列移植与联合依赖调查

P08补充调查V0.6｜2026-12-17T17:09:33+08:00｜仅P08-15/16；用户设计选型已登记，未下载/安装/锁版/运行

调查边界：公开检索/平台目标过滤/源码线索截至本轮时间；下面收录所有本轮找到且可追溯相关项目，不承诺互联网不存在其他分支。原作者AlexModGuy平台Alex Mobs `2cMuAZAp`、Caves `U6GY0xp0`本次1.21.1+NeoForge过滤为空；不能把非官方作者端口称原作者官方移植。原Citadel平台目标发行存在，不代表原作者背书各端口。

| ID | 中文（原名） | 维护者 | 平台身份 | 发行/版本 | 许可声明 | 证据 |
| --- | --- | --- | --- | --- | --- | --- |
| MOD-109 | Alex的生物（Raguto非官方移植）（Alex's Mobs (Unofficial Port)） | Raguto | Modrinth:EmNhnNnt | MR-107 / 1.22.17 | GPL-3.0-only | MS-476;MS-491;MS-512;MS-536;MS-537;MS-566;MS-567;MS-568;MS-570;MS-571 |
| MOD-110 | Alex的生物（Tyson非官方移植）（AlexsMobsNeo） | TysonTheEmber | Modrinth:uEjwLgfv | MR-108 / 1.22.10+neoforge-1.21.1 | LGPL-3.0-only | MS-485;MS-490;MS-516;MS-606;MS-612;MS-652;MS-653 |
| MOD-111 | Alex的洞穴（Raguto非官方移植）（Alex's Caves (Unofficial Port)） | Raguto | Modrinth:kSsLSjEt | MR-109 / 2.0.10 | LGPL-3.0-only | MS-480;MS-495;MS-507;MS-526;MS-530;MS-557;MS-561;MS-562;MS-564;MS-565;MS-578;MS-642;MS-643;MS-644;MS-645;MS-647;MS-648;MS-670 |
| MOD-112 | Alex的洞穴（Tyson非官方移植）（Alexs Caves Neo） | TysonTheEmber | Modrinth:EWeLZ8Wp | MR-110 / 2.0.4+neoforge-1.21.1 | LGPL-3.0-only | MS-475;MS-492;MS-517;MS-554;MS-613;MS-614;MS-635;MS-636;MS-637;MS-638;MS-639;MS-640;MS-646;MS-651;MS-668 |
| MOD-113 | Alex的洞穴（Codx延续版）（Alex's Caves Continued） | Codx | Modrinth:cO2CvXug | MR-111 / 1.1.3+neoforge-1.21.1 | LGPL-3.0-only | MS-477;MS-499;MS-506;MS-524;MS-587;MS-589;MS-591;MS-594;MS-620;MS-656;MS-660 |
| MOD-114 | Citadel（Raguto非官方移植）（Citadel (Unofficial Port)） | Raguto | Modrinth:XjY0RcQj | MR-112 / 2.7.6 | LGPL-3.0-only | MS-482;MS-497;MS-511;MS-533;MS-534;MS-535;MS-572;MS-573;MS-574;MS-576;MS-577;MS-584 |
| MOD-115 | Codx伴随库（CodxLib） | Codx | Modrinth:6oyMM4yX | MR-113 / 1.6.1+neoforge-1.21.1 | CC-BY-NC-ND-4.0 | MS-479;MS-496 |
| MOD-116 | Citadel（原项目平台）（Citadel） | AlexModGuy（原平台身份；不证明背书移植） | Modrinth:jJfV67b1 | MR-114 / 2.7.1 | LGPL-3.0-only | MS-484;MS-500 |
| MOD-117 | Alex的生物（Codx延续版）（Alex's Mobs Continued） | Codx | Modrinth:kYIaHHfw | MR-115 / 2.3.0+1.21.1-neoforge | GPL-3.0-only | MS-504;MS-518;MS-558;MS-595;MS-596;MS-599;MS-600;MS-602;MS-629;MS-657;MS-665 |
| MOD-118 | Alex的生物（Up移植）（Alex's Mobs Up） | PixellCubed | CurseForge:1539192 | MR-116 / alexsmobs-up-0.3.3 |  | MS-486 |
| MOD-119 | Citadel Up（移植库）（Citadel Up） | PixellCubed | CurseForge:1539190 | MR-117 / citadel-up-0.2.1 |  | MS-556 |
| MOD-120 | Alex的生物（osa非官方移植）（Alex's Mobs -Unofficial） | osa_faimal | CurseForge:1751219 | MR-118 / alexsmobs-1.22.9.jar |  | MS-623 |
| MOD-121 | Alex的洞穴（Ashley维护分支）（Alex's Caves (Ashley maintenance fork)） | ashleywr | GitHub:1350572890 | MR-119 / 2.0.10.1 | GPL-3.0 | MS-488;MS-514;MS-601;MS-603;MS-604;MS-605;MS-609;MS-611 |
| MOD-122 | Alex的洞穴（Foxified源码尝试）（Alexs-Foxified-Caves） | MildestToucan | GitHub:1049980061 |  /  | LGPL-3.0 | MS-503 |

## 共同依赖候选组合

| 候选组 | 具体记录 | 证据及限制 |
| --- | --- | --- |
| AG-R | MOD-109 MR-107 + MOD-111 MR-109 + MOD-114 MR-112 | 两平台required同Raguto库XjY0RcQj；源码citadel[2.6.0,)；库源码2.7.5与文件2.7.6不一致，未联合运行 |
| AG-T | MOD-110 MR-108 + MOD-112 MR-110 + MOD-116 MR-114 | 两平台required原Citadel jJfV67b1；源码范围分别[2.7.0,) /[2.7.1,)，目标库2.7.1数值可覆盖；API/包装仍未证 |
| AG-C | MOD-117 MR-115 + MOD-113 MR-111 + MOD-115 MR-113 | 平台均required CodxLib；构建脚本称Citadel分别重定位到自身包；Mobs build pin1.6.0、Caves1.3.6、所选库1.6.1，不能按latest自动保证兼容 |
| AG-U | MOD-118 MR-116 + MOD-119 MR-117 | Up作者指Citadel Up；未找到同维护者Caves；不默认拼入其他分支 |
| AG-A | MOD-121 MR-119 + 候选MOD-114 | Ashley作者目录称citadel[2.6.0,)且内置TACT；不是独立Mobs组合已验证 |
| AG-O | MOD-120 MR-118 | osa项目独立CF1751219，依赖/源码/许可缺口；不得以文件名1.22.9等同Tyson或Raguto |

## 源码与移植完整性

Raguto/Tyson均有相当源码树与生成/配置源文件；注册存在不证明实体、AI、动画、掉落、结构全功能完整。Codx有多节点构建脚本与六洞穴注册，可核内容仍未与1.21.1目标文件逐项对齐；CF Up/osa公开完整源码未取得；Foxified仅小规模源码尝试、没有目标发行，Deferred不能作为当前可运行移植。Ashley维护分支公开源码/目录但目标GitHub assetID接口未取，内含TACT需特别隔离。Thioc Fabric/NeoForge另一检索结果只见26.1.2，未纳入1.21.1目标候选；附属Exemplified不冒充基础Caves。

## 生物生成/配置/自定义维度

Tyson Mobs的AMConfig存在逐生物生成权重和voidWormSpawnDimensions；AMWorldRegistry引用Citadel SpawnBiomeData。它们支持配置/群系条件研究，但不足以证明所有生物可迁移到任意维度。数据包Biome Modifier和第三方群系标签须按目标文件核，不能从NeoForge普遍支持直接保证每个移植。Raguto/Codx/Up/osa若未读取对应实现，接口写未知，不沿用Tyson路径。生物环境要求（高度/水体/光照/群系/生成方式）、上限、性能及地图各自验证见MV-043。

## Accessories排查结果

新Modrinth目标文件的已列依赖中未见Accessories；这仅覆盖平台声明。Codx内联库/CF代理未完整声明/GitHub多mod包装尚无本地JAR证据，不可宣称‘全依赖不含Accessories’。既有Aether MR-061明确内嵌Accessories MR-074(beta48)，S02/S07当前排除其采用路线；默认Accessories MR-027(beta54)不是同一个发行。Gateways的Apothic Attributes/Placebo不等于被排除的Apotheosis，不能误删必要库。

## 许可与维护

许可证以项目平台、源码LICENSE/构建和目标字节分别确认。Raguto Caves平台LGPL-3.0-only与源码GPL-3.0声明有差异；Tyson平台LGPL，源码/说明沿袭条款仍需目标核；CodxLib平台CC-BY-NC-ND-4.0，应独立核分发和修改限制，不能因Caves/Mobs开源就放宽伴随库；Ashley含TACT上游权利也须核。GitHub公开源码不是完整构建可复现或分发许可已过审。网络失败留SourceEvidence Failed。

本轮未选最佳端口；优先补证AG-R/AG-T/AG-C代表不同路线的候选（助手建议，非用户最终分支决定），再按内容完整/许可/联合依赖/六维度改造验证作取舍。
