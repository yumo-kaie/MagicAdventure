> 当前V0.7：P08-01～18静态资料已获本轮用户确认；19/20本轮资料交付待ChatGPT最终审核。156项目/151发行/149依赖/83兼容；60确认根+22支持=82主声明集合；64MRK/31TR未关闭，71MV/31PV/270TC/48NFR均未执行。以下旧时态/旧数量为历史，当前以本节及FinalDependencyClosureReport为准。

## SD-03 E1已选，历史能源比较保留

P08选型资料V0.7｜2026-12-18T09:13:48+08:00｜P08-19/20静态资料；GDD V1.1/需求V1.4保持；未下载JAR、安装、锁版或运行

用户已明确选择E1。旧E2/E3/E4发电方案只作历史/其他明确用途候选，不再作为RS默认或早期奖励组成。Powah、SimpleGenerators、FluxNetworks、工业电源当前无主动RS需求；Pipez当前无主动采用需求。IronFurnaces普通加工保持，发电增幅不再必需。ChargingGadgets只充物品的证据不构成网络发电。GuideME/Valkyrie因当前父项目未启用不进主图。

### E1目标版本证据与边界

目标核心MR-132/RS2.0.9固定标签：NeoForge PlatformImpl注册ModConfig.Type.COMMON，ConfigImpl根键requireEnergy默认true；用户决定改false，但本轮未修改任何游戏实例。依据注册默认命名与NeoForge1.21.1配置规则，候选实际路径是客户端/物理服务端各自config/refinedstorage-common.toml；非默认world/serverconfig。COMMON双端加载且不自动网络同步，需包分发保持两端一致。路径为源码+平台规则推导，实际生成文件仍待运行确认。

RefinedStorageApiImpl.isEnergyRequired读取配置；基础网络节点calculateActive在false时绕过能量不足判定，但加载、红石、网络连接、安全/权限条件仍存在。无线共享NetworkItemContextImpl.isActive在false时返回激活，drainEnergy仍存在extract调用；EnergyItemHelperImpl隐藏能量条不是所有消耗已清零证据。Quartz1.0.8无线合成继承RS共享基类/上下文，同时保有独立容量与打开/合成/模式/清矩阵/配方转移能量字段，动作字段可配置0；是否所有调用路径符合E1必须MV-071实测。容量最小1不是必须发电的充分证据。

控制器仍有内部能量存储对象；关闭判定不证明全对象被移除。核心/自动合成/进出物品流体/外部存储/无线/Quartz/Curios/Infinity卡及可选附属逐项验证：零存量仍工作、正常获取和绑定/权限有效、跨维度网络区块加载、断连和保存恢复无丢物/复制。Infinity的距离扩展不是区块票据或权限授予。未取得证据证明独立附属全部免能时保持待验证，不主动增加发电或MP-FE。

requireEnergy邻近未见worldRestart标记，不能据此保证热重载即时覆盖缓存/菜单/客户端。后续验证建议停服备份→两端同配置→重启/重连→新旧档对照，并另测重载边界；本轮不能宣称“已确认必须重启”或“热更新已成功”。如果目标附属仍强制能量，先核其零耗字段/同版调用、隔离复测，必要时提交局部交付取舍；不擅改用户采用或恢复工业电源默认。

公开依据：[NeoForge1.21.1配置规则](https://docs.neoforged.net/docs/1.21.1/misc/config/)、[RS2.0.9注册](https://github.com/refinedmods/refinedstorage2/blob/v2.0.9/refinedstorage-neoforge/src/main/java/com/refinedmods/refinedstorage/neoforge/PlatformImpl.java)、[RS2.0.9无线上下文](https://github.com/refinedmods/refinedstorage2/blob/v2.0.9/refinedstorage-common/src/main/java/com/refinedmods/refinedstorage/common/support/network/item/NetworkItemContextImpl.java)。源码/官方文档不等目标发行字节或运行结果；对应MS见SourceEvidence与RSA/VC。

---

## 历史正文（保留原始时态）

# 前期基础能源E1～E4比较

P08 V0.6第七批补充｜2026-12-17T17:57:52+08:00｜仅P08-17/18静态调查；保留V0.6历史基线，未下载/安装/锁版/运行

RS2.0.9 requireEnergy默认true，Controller接收/缓冲网络能源，不是持续发电设备。EnergyStorageAdapter/ConfigImpl及DefaultEnergyUsage已读取，不复用RS1.x旧Wiki功率。启动/持续需求由实际设备/配置组成，当前无性能实测和最终参数。

| 路径 | 候选及目标记录 | 启动/持续供能、资源与运输 | 依赖/内容代价 | 状态与建议 |
| --- | --- | --- | --- | --- |
| E1 原生配置 | requireEnergy=false合法配置能力已在v2.0.9 ConfigImpl见到 | 可取消需求但并非发电；不默认改零/不将Controller缓冲视作无限电源 | 无额外发电Mod | 仅列能力；用户未批准此取舍，当前不作为奖励默认 |
| E2 复用已采用设备 | 更多熔炉（Iron Furnaces） MOD-142 / MR-137 / 4.3.2 | 4.3.2发电增幅代码支持燃料→能量与输出路径，Config可调；需核增幅配方、燃料与输出侧/有效FE预算 | 已采用项目，无需另引发电Mod；工厂增幅是耗能加工，不是发电 | 额外依赖最少的候选；是否能在前期取得增幅/是否允许任务包含另议，不自动赠送 |
| E3 职责明确能源Mod | Powah能源设备（Powah!） MOD-143 / MR-138 / 6.2.10-neoforge | 选最小Furnator普通燃料路线，不要求反应堆/全科技；目标标签FurnatorTile继承AbstractEnergyProvider，生成逻辑已读；标签gradle.properties仍5.1.0-alpha，版本注入/目标字节未核 | required Cloth Config（已有）+GuideME；可能引入额外材料/矿物与其他能源设备 | 保留候选，不批准整个能源体系；如NR-A另行确认设备/初始燃料及补给 |
| E4 独立单方块发电组 | 简易发电机（Simple Generators） MOD-152 / MR-147 / 1.21.1-3.3.1 | 作者目标发行说明为FE单方块发电器；选Simple Combustion普通燃料路线，ValkyrieLib>=3.2.1且3.x；流体/高级燃料均非前提 | Simple Generators+ValkyrieLib；包含多种发电器的完整内容成本，不能声称只安装一个方块 | NR-B候选；接口/配方/能量预算/许可与真实输出待验证，不自动采用 |
| E4 排除误用（仍留调查记录） | 燃料物品充电站（候选）（Charging Gadgets） MOD-156 / MR-151 / ChargingGadgets-1.14.1 | 作者说明是燃料给物品充电；没有取得对外FE方块输出证据，不可当Controller电源 | 目标文件1.14.1存在但功能不充分；不是无文件 | 不纳入两套有效供能方案；如只需物品充电再另行讨论 |

候选优先次序（助手建议）：若E2能满足前期资源和合法奖励分工，则额外项目最少；否则比较E3/E4的最小燃料设备与必要依赖。供能例必须满足G_min≥P_network，并有应对瞬时消耗的缓冲；燃料总能量≥当期运行预算。若用太阳能还须夜间缓冲，不把有太阳能方块视作全天稳定；本轮两奖励例使用普通燃料候选。具体FE/t、燃料时长/容量只记录厂商来源或符号约束，不确定项目平衡值。

不引入Mekanism或Industrial Foregoing整套工业，不实现MP/FE转换，不搭额外运输Mod作为必需条件；优先直邻布局，确需线材仅考虑同候选自带并验证。大型整合包/区块加载/服务器成本、初期配方/矿物/资源侵入和分发许可均保留验证，MV-060/065/067/069未执行。证据：MS-879；MS-905；MS-966;MS-967;MS-970；MS-969；MS-937;MS-940；MS-733;MS-815;MS-852;MS-894;MS-929;MS-942;MS-946。
