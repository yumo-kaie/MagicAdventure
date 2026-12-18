# RS2核心与附属联合候选计划

P08 V0.6第七批补充｜2026-12-17T17:57:52+08:00｜仅P08-17/18静态调查；保留V0.6历史基线，未下载/安装/锁版/运行

核心固定调查样本MOD-135 / MR-132 / 2.0.9，实际目标2.0.9，不是最终构建锁版。原版物品/流体存储、External Storage和模式自动合成已有核心能力；基础无线是核心能力，无线合成由Quartz Arsenal候选补。不能把旧RS1.x Addons或机器接口/配方/存档格式直接套入RS2。

| 项目 | 目标类别 | RS范围 | 交集/限制 | 能力 |
| --- | --- | --- | --- | --- |
| 精致存储（Refined Storage） / MOD-135 | 有符合目标的发行 | 核心2.0.9 | 核心本身 | 物品/流体存储、外部接口、模式自动合成、基础无线、网络与安全 |
| 精致存储附属（Refined Storage Addons） / MOD-136 | 未取得可靠目标发行 | 无目标发行 | 不适用：无目标发行 | 旧无线合成终端；由Quartz Arsenal接替（替代待批准） |
| 精致存储JEI集成（Refined Storage - JEI Integration） / MOD-137 | 有符合目标的发行 | 2.0.0-beta.1（源码原文单值） | 未完全确定；单值按Maven原语义不是[Beta]精确锁，FML/目标清单与API仍需核 | 配方转移/查询联动；JEI>=19.20.0 |
| 精致存储无限范围卡（RSInfinityBooster） / MOD-138 | 有符合目标的发行 | [2.0.0,) | 2.0.9落在显式范围内（静态）；不等运行兼容 | 无限范围卡/跨维度卡；不等于区块常加载 |
| 共振存储（RS Integration） / MOD-139 | 未取得可靠目标发行 | 仅1.20.1 Forge/RS1.x；不用于本目标 | 不适用：无目标发行 | 远程机器调度/递归计划/跨模组材料源；核心与模式只能部分替代 |
| 额外存储磁盘（Extra Disks） / MOD-140 | 有符合目标的发行 | 构建pin2.0.0；目标运行声明范围未取全 | 只有构建pin线索；目标运行范围/接口待核 | 更大物品/流体磁盘；容量扩展非初始奖励必需 |
| 扩展存储设备（ExtraStorage） / MOD-141 | 有符合目标的发行 | [2.0.0,) | 2.0.9落在显式范围内（静态）；不等运行兼容 | 自动合成/容量/设备扩展；与Extra Disks功能可能交叉 |
| 精致存储Curios集成（Refined Storage - Curios Integration） / MOD-144 | 有符合目标的发行 | 2.0.0-beta.1（源码原文单值） | 未完全确定；单值按Maven原语义不是[Beta]精确锁，FML/目标清单与API仍需核 | 无线设备进入Curios并联动；非Accessories |
| 精致存储石英军械库（Refined Storage - Quartz Arsenal） / MOD-145 | 有符合目标的发行 | [2.0.7,) | 2.0.9落在显式范围内（静态）；不等运行兼容 | 无线合成终端；不是凭名称新增武器或战斗装备 |

## 用户指定四项逐项结论

| 指定项目 | 实际分类/处理 |
| --- | --- |
| Refined Storage Addons MOD-136 | 未取得目标发行；官方README明确1.21.1起由Quartz Arsenal替代。目标核心有基础无线，不能说无线合成已原生完整替代；Quartz MOD-145/MR-140有目标发行，仅建议替代待批准 |
| Refined Storage - JEI Integration MOD-137 | 有目标1.0.0；目标源码要求JEI>=19.20.0，既有JEI19.76.1.484数值覆盖。RS原文单值2.0.0-beta.1不等于[2.0.0-beta.1]硬锁；按Maven原语义不是精确限制，仍保留目标FML/实际包/API验证 |
| RSInfinityBooster MOD-138 | 有目标2.0.0+neoforge-1.21.1；v2.0.0目标节点rs_version2.0.9/rs_version_range[2.0.0,)；2.0.9有静态交集。不以旧1.0.0.48分支替代证据；无限/跨维度仍要加载和权限 |
| RS Integration（共振存储）MOD-139 | 当前公开README明确1.20.1 Forge47+，目标过滤为空。核心模式合成/Interface/JEI仅可覆盖部分能力；远程任意机器编排/跨模组材料与背包源缺口未得到完整等价替代，不删除能力，不自动要求Java重写或批准无关工业Mod |

单值版本语义线索：Apache Maven VersionRange.createFromVersionSpec对无括号单值添加EVERYTHING restriction，官方NeoForge1.21.1说明使用Maven范围；目标FML适配与实际模板展开未运行核验。因此本轮既不编造‘Beta专用冲突’，也不认定完整API兼容。证据：MS-959；MS-947。

## 候选组合（不是安装名单）

| 组 | 同核心候选 | 目的/边界 |
| --- | --- | --- |
| RS-BASIC | RS2.0.9 + 已选JEI + JEI Integration1.0.0 + 候选电源 | 先验证基础访问/存储/供能；JEI端要求来自平台矩阵，不把所有工具装到独立服 |
| RS-WIRELESS | BASIC + Quartz1.0.8 + InfinityBooster2.0.0；Curios Integration1.0.0按需 | 无线合成/范围卡/Curios分别可开；范围交集不是运行通过；不要求初期全部赠送 |
| RS-CAPACITY | BASIC + Extra Disks4.0.15 或 ExtraStorage5.1.0（需EdivadLib3.0.0） | 容量/合成设备可能重复；先选确实需要的子集，不默认两套全开；Extra Disks目标范围未取全 |
| RS-FULL-TEST | 以上经过文件/许可核查的目标子集统一验证 | 各自同MC/NeoForge不等组合可用；不加入无目标Addons/RS Integration，不引入Mekanism/AE2等附属前置体系 |

客户端/服务端、许可、声明依赖、MS证据及未决范围均在9×22联合矩阵，不复制成另一权威。各自license/嵌入/目标文件另核；未下载JAR故没有运行日志。无限范围与跨维度卡不保持区块加载，不越过网络Security Manager/玩家权限。FTB Chunk loading备用与Chicken加载、完整网络路径/电源必须共同验证。MV-059/061/062/063/064/065/066均未执行。
