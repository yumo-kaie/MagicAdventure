> 当前V0.7：P08-01～18静态资料已获本轮用户确认；19/20本轮资料交付待ChatGPT最终审核。156项目/151发行/149依赖/83兼容；60确认根+22支持=82主声明集合；64MRK/31TR未关闭，71MV/31PV/270TC/48NFR均未执行。以下旧时态/旧数量为历史，当前以本节及FinalDependencyClosureReport为准。

## SD-02/03当前共同核心及E1

P08选型资料V0.7｜2026-12-18T09:13:48+08:00｜P08-19/20静态资料；GDD V1.1/需求V1.4保持；未下载JAR、安装、锁版或运行

| 决定 | 正式登记 | 保留未验证内容 |
| --- | --- | --- |
| SD-01 | MOD-129 Chicken Chunks确认采用；MOD-155 FTB Chunks备用；CCL4.6.1.529位于[4.6.0,5.0.0) | 每玩家/加载器范围/离线权限/跨维度/重启/全服预算/RS负载，参数未定；Chunky是预生成 |
| SD-02 | RS135/Quartz145/JEI137/Infinity138/Curios144确认；ExtraDisks140、ExtraStorage141条件；Edivad148按条件父依赖 | 目标联合启动/API/内容重叠及存档未测；136不强行引入；139暂缓且不为复刻全功能扩原创自动化 |
| SD-03 | RS E1 requireEnergy=false；Powah/SimpleGenerators/Flux及工业电源当前无主动RS需求；Pipez当前无主动需求；Iron142普通加工继续 | 不修改游戏配置；不推导所有附属一律免能；不做MP-FE；GuideME/Valkyrie无当前父用途 |
| SD-04 | BP-A基础背包+NR-B磁盘网络由早期FTB任务赠送；Controller或对应核心、Disk Drive、Disk、Crafting Grid及必要连接，不赠电源 | 背包等级/容量/升级、磁盘容量/数量、线缆数量/任务条件/个人团队重复规则未定；无线与卡正常获取；不是成长门槛 |

### E1目标版本证据与边界

目标核心MR-132/RS2.0.9固定标签：NeoForge PlatformImpl注册ModConfig.Type.COMMON，ConfigImpl根键requireEnergy默认true；用户决定改false，但本轮未修改任何游戏实例。依据注册默认命名与NeoForge1.21.1配置规则，候选实际路径是客户端/物理服务端各自config/refinedstorage-common.toml；非默认world/serverconfig。COMMON双端加载且不自动网络同步，需包分发保持两端一致。路径为源码+平台规则推导，实际生成文件仍待运行确认。

RefinedStorageApiImpl.isEnergyRequired读取配置；基础网络节点calculateActive在false时绕过能量不足判定，但加载、红石、网络连接、安全/权限条件仍存在。无线共享NetworkItemContextImpl.isActive在false时返回激活，drainEnergy仍存在extract调用；EnergyItemHelperImpl隐藏能量条不是所有消耗已清零证据。Quartz1.0.8无线合成继承RS共享基类/上下文，同时保有独立容量与打开/合成/模式/清矩阵/配方转移能量字段，动作字段可配置0；是否所有调用路径符合E1必须MV-071实测。容量最小1不是必须发电的充分证据。

控制器仍有内部能量存储对象；关闭判定不证明全对象被移除。核心/自动合成/进出物品流体/外部存储/无线/Quartz/Curios/Infinity卡及可选附属逐项验证：零存量仍工作、正常获取和绑定/权限有效、跨维度网络区块加载、断连和保存恢复无丢物/复制。Infinity的距离扩展不是区块票据或权限授予。未取得证据证明独立附属全部免能时保持待验证，不主动增加发电或MP-FE。

requireEnergy邻近未见worldRestart标记，不能据此保证热重载即时覆盖缓存/菜单/客户端。后续验证建议停服备份→两端同配置→重启/重连→新旧档对照，并另测重载边界；本轮不能宣称“已确认必须重启”或“热更新已成功”。如果目标附属仍强制能量，先核其零耗字段/同版调用、隔离复测，必要时提交局部交付取舍；不擅改用户采用或恢复工业电源默认。

公开依据：[NeoForge1.21.1配置规则](https://docs.neoforged.net/docs/1.21.1/misc/config/)、[RS2.0.9注册](https://github.com/refinedmods/refinedstorage2/blob/v2.0.9/refinedstorage-neoforge/src/main/java/com/refinedmods/refinedstorage/neoforge/PlatformImpl.java)、[RS2.0.9无线上下文](https://github.com/refinedmods/refinedstorage2/blob/v2.0.9/refinedstorage-common/src/main/java/com/refinedmods/refinedstorage/common/support/network/item/NetworkItemContextImpl.java)。源码/官方文档不等目标发行字节或运行结果；对应MS见SourceEvidence与RSA/VC。

ExtraDisks构建pin不作运行范围，ExtraStorage与Edivad分别核。旧RSAddons不引入，RSIntegration暂缓；SI-002不要求全自动工业或复刻旧附属功能。

---

## 历史正文（保留原始时态）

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
