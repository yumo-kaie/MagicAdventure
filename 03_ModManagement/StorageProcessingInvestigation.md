> 当前V0.7：P08-01～18静态资料已获本轮用户确认；19/20本轮资料交付待ChatGPT最终审核。156项目/151发行/149依赖/83兼容；60确认根+22支持=82主声明集合；64MRK/31TR未关闭，71MV/31PV/270TC/48NFR均未执行。以下旧时态/旧数量为历史，当前以本节及FinalDependencyClosureReport为准。

## 第八批存储/加工边界更新

P08选型资料V0.7｜2026-12-18T09:13:48+08:00｜P08-19/20静态资料；GDD V1.1/需求V1.4保持；未下载JAR、安装、锁版或运行

RS5核心附属确认采用、2容量附属条件，具体见RSA；SD-03选择E1，SD-04选择BP-A/NR-B。IronFurnaces目标源码为Qelifern/IronFurnacesNeoForge/4.3.2；旧IronFurnaces仓库旧Forge分支不能当1.21.1证据。普通熔炉加工保持，发电不再作为RS前置。
### E1目标版本证据与边界

目标核心MR-132/RS2.0.9固定标签：NeoForge PlatformImpl注册ModConfig.Type.COMMON，ConfigImpl根键requireEnergy默认true；用户决定改false，但本轮未修改任何游戏实例。依据注册默认命名与NeoForge1.21.1配置规则，候选实际路径是客户端/物理服务端各自config/refinedstorage-common.toml；非默认world/serverconfig。COMMON双端加载且不自动网络同步，需包分发保持两端一致。路径为源码+平台规则推导，实际生成文件仍待运行确认。

RefinedStorageApiImpl.isEnergyRequired读取配置；基础网络节点calculateActive在false时绕过能量不足判定，但加载、红石、网络连接、安全/权限条件仍存在。无线共享NetworkItemContextImpl.isActive在false时返回激活，drainEnergy仍存在extract调用；EnergyItemHelperImpl隐藏能量条不是所有消耗已清零证据。Quartz1.0.8无线合成继承RS共享基类/上下文，同时保有独立容量与打开/合成/模式/清矩阵/配方转移能量字段，动作字段可配置0；是否所有调用路径符合E1必须MV-071实测。容量最小1不是必须发电的充分证据。

控制器仍有内部能量存储对象；关闭判定不证明全对象被移除。核心/自动合成/进出物品流体/外部存储/无线/Quartz/Curios/Infinity卡及可选附属逐项验证：零存量仍工作、正常获取和绑定/权限有效、跨维度网络区块加载、断连和保存恢复无丢物/复制。Infinity的距离扩展不是区块票据或权限授予。未取得证据证明独立附属全部免能时保持待验证，不主动增加发电或MP-FE。

requireEnergy邻近未见worldRestart标记，不能据此保证热重载即时覆盖缓存/菜单/客户端。后续验证建议停服备份→两端同配置→重启/重连→新旧档对照，并另测重载边界；本轮不能宣称“已确认必须重启”或“热更新已成功”。如果目标附属仍强制能量，先核其零耗字段/同版调用、隔离复测，必要时提交局部交付取舍；不擅改用户采用或恢复工业电源默认。

公开依据：[NeoForge1.21.1配置规则](https://docs.neoforged.net/docs/1.21.1/misc/config/)、[RS2.0.9注册](https://github.com/refinedmods/refinedstorage2/blob/v2.0.9/refinedstorage-neoforge/src/main/java/com/refinedmods/refinedstorage/neoforge/PlatformImpl.java)、[RS2.0.9无线上下文](https://github.com/refinedmods/refinedstorage2/blob/v2.0.9/refinedstorage-common/src/main/java/com/refinedmods/refinedstorage/common/support/network/item/NetworkItemContextImpl.java)。源码/官方文档不等目标发行字节或运行结果；对应MS见SourceEvidence与RSA/VC。

---

## 历史正文（保留原始时态）

# 存储、加工及能源专项调查

P08 V0.6第七批补充｜2026-12-17T17:57:52+08:00｜仅P08-17/18静态调查；保留V0.6历史基线，未下载/安装/锁版/运行

用户方向：只主动采用精妙背包与精致存储及适用附属；更多熔炉已采用。Sophisticated Storage/Storage Drawers/Functional Storage/Iron Chests/Ender Storage/Tom’s Simple Storage不重新作为主要方案。Powah/Simple Generators/Quartz Arsenal等新增为助手候选建议，没有自动批准。

| 候选 | 中文（原名） | 发行 | 版本 | ModID | required | 端 | 许可 | 证据 |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| MOD-133 | 精妙背包（Sophisticated Backpacks） | MR-130 | 1.21.1-3.26.27.2292 | sophisticatedbackpacks | [{"version_id": null, "project_id": "nmoqTijg", "file_name": null, "dependency_type": "required"}] | 平台client=required / server=required；独立服未执行 | LicenseRef-All-Rights-Reserved | MS-688;MS-726;MS-751;MS-778;MS-794;MS-798;MS-860;MS-886;MS-887;MS-889;MS-890;MS-891;MS-892;MS-895;MS-898;MS-909;MS-820 |
| MOD-134 | 精妙核心（Sophisticated Core） | MR-131 | 1.21.1-1.5.49.2524 | sophisticatedcore | [] | 平台client=required / server=required；独立服未执行 | LicenseRef-All-Rights-Reserved | MS-695;MS-718;MS-752;MS-799;MS-801;MS-848;MS-878;MS-881;MS-858 |
| MOD-135 | 精致存储（Refined Storage） | MR-132 | 2.0.9 | refinedstorage | [] | 平台client=required / server=required；独立服未执行 | MIT | MS-692;MS-712;MS-753;MS-771;MS-784;MS-786;MS-847;MS-866;MS-879;MS-880;MS-896;MS-905;MS-906;MS-921;MS-856 |
| MOD-136 | 精致存储附属（Refined Storage Addons） |  |  | 待核验 | 未知；平台未列不等于无依赖 | 平台client=required / server=required；独立服未执行 | MIT | MS-691;MS-714;MS-754;MS-853;MS-857 |
| MOD-137 | 精致存储JEI集成（Refined Storage - JEI Integration） | MR-133 | 1.0.0 | refinedstorage_jei_integration | [{"version_id": null, "project_id": "KDvYkUg3", "file_name": null, "dependency_type": "required"}, {"version_id": null, "project_id": "u6dRKJwZ", "file_name": null, "dependency_type": "required"}] | 平台client=required / server=required；独立服未执行 | MIT | MS-689;MS-722;MS-756;MS-779;MS-783;MS-785;MS-846;MS-868;MS-907;MS-919 |
| MOD-138 | 精致存储无限范围卡（RSInfinityBooster） | MR-134 | 2.0.0+neoforge-1.21.1 | rsinfinitybooster | [{"version_id": null, "project_id": "KDvYkUg3", "file_name": null, "dependency_type": "required"}] | 平台client=required / server=required；独立服未执行 | LicenseRef-Custom | MS-700;MS-716;MS-760;MS-776;MS-787;MS-789;MS-849;MS-865;MS-923;MS-945;MS-952 |
| MOD-139 | 共振存储（RS Integration） |  |  | 待核验 | 未知；平台未列不等于无依赖 | 平台client=required / server=required；独立服未执行 | LicenseRef-All-Rights-Reserved | MS-694;MS-715;MS-759;MS-859;MS-908;MS-916 |
| MOD-140 | 额外存储磁盘（Extra Disks） | MR-135 | 1.21.1-4.0.15 | extradisks | [{"version_id": null, "project_id": "KDvYkUg3", "file_name": null, "dependency_type": "required"}] | 平台client=required / server=required；独立服未执行 | MIT | MS-699;MS-719;MS-757;MS-850;MS-867;MS-872 |
| MOD-141 | 扩展存储设备（ExtraStorage） | MR-136 | 5.1.0 | extrastorage | [{"version_id": null, "project_id": "KDvYkUg3", "file_name": null, "dependency_type": "required"}, {"version_id": null, "project_id": "a8Jk9kpK", "file_name": null, "dependency_type": "required"}] | 平台client=required / server=required；独立服未执行 | AGPL-3.0-only | MS-696;MS-720;MS-758;MS-795;MS-797;MS-836;MS-873 |
| MOD-144 | 精致存储Curios集成（Refined Storage - Curios Integration） | MR-139 | 1.0.0 | refinedstorage_curios_integration | [{"version_id": null, "project_id": "vvuO3ImH", "file_name": null, "dependency_type": "required"}, {"version_id": null, "project_id": "KDvYkUg3", "file_name": null, "dependency_type": "required"}] | 平台client=required / server=required；独立服未执行 | MIT | MS-702;MS-723;MS-763;MS-781;MS-782;MS-864;MS-922 |
| MOD-145 | 精致存储石英军械库（Refined Storage - Quartz Arsenal） | MR-140 | 1.0.8 | refinedstorage_quartz_arsenal | [{"version_id": null, "project_id": "KDvYkUg3", "file_name": null, "dependency_type": "required"}] | 平台client=required / server=required；独立服未执行 | MIT | MS-703;MS-724;MS-761;MS-788;MS-791;MS-845;MS-863;MS-903;MS-918 |
| MOD-142 | 更多熔炉（Iron Furnaces） | MR-137 | 4.3.2 | ironfurnaces | [] | 平台client=required / server=required；独立服未执行 | Apache-2.0 | MS-697;MS-721;MS-768;MS-777;MS-803;MS-806;MS-855;MS-901;MS-966;MS-967;MS-970;MS-915 |
| MOD-143 | Powah能源设备（Powah!） | MR-138 | 6.2.10-neoforge | powah | [{"version_id": null, "project_id": "9s6osm5g", "file_name": null, "dependency_type": "required"}, {"version_id": null, "project_id": "Ck4E7v7R", "file_name": null, "dependency_type": "required"}] | 平台client=required / server=required；独立服未执行 | LGPL-3.0-only | MS-698;MS-725;MS-762;MS-805;MS-807;MS-912;MS-960;MS-962;MS-969;MS-974 |
| MOD-152 | 简易发电机（Simple Generators） | MR-147 | 1.21.1-3.3.1 | 待核验 | [{"version_id": null, "project_id": "58d5Rm2F", "file_name": null, "dependency_type": "required"}] | 平台client=required / server=required；独立服未执行 | LicenseRef-All-Rights-Reserved | MS-937;MS-940 |
| MOD-153 | Valkyrie基础库（ValkyrieLib） | MR-148 | 1.21.1-3.2.2 | 待核验 | [] | 平台client=required / server=required；独立服未执行 | LicenseRef-All-Rights-Reserved | MS-938;MS-939 |
| MOD-156 | 燃料物品充电站（候选）（Charging Gadgets） | MR-151 | ChargingGadgets-1.14.1 | charginggadgets | 代理文件列表不含完整依赖；未知不等无依赖 | CF文件声明Client/Server；用途/协商待目标文件核 | 目标条款待核；不据源码展示直接授予分发权 | MS-733;MS-815;MS-852;MS-894;MS-929;MS-942;MS-946 |

## MOD-133 精妙背包（Sophisticated Backpacks）

| 核验项 | 实际结果/限制 |
| --- | --- |
| 名称/译名 | MC百科社区名称；不证明目标文件兼容；Community；https://www.mcmod.cn/class/3739.html |
| 平台身份 | Modrinth:TyCTlI4b；https://modrinth.com/mod/TyCTlI4b |
| 目标发行 | MOD-133 / MR-130 / 1.21.1-3.26.27.2292；sophisticatedbackpacks-1.21.1-3.26.27.2292.jar |
| Mod ID | sophisticatedbackpacks；公开源码/模板/依赖方声明；非目标JAR验证 |
| 必要/可选/内嵌 | [{"version_id": null, "project_id": "nmoqTijg", "file_name": null, "dependency_type": "required"}]；可选：[{"version_id": null, "project_id": "u6dRKJwZ", "file_name": null, "dependency_type": "optional"}, {"version_id": null, "project_id": "WRaRZdTd", "file_name": null, "dependency_type": "optional"}, {"version_id": null, "project_id": "DMu0oBKf", "file_name": null, "dependency_type": "optional"}, {"version_id": null, "project_id": "BAscRYKm", "file_name": null, "dependency_type": "optional"}, {"version_id": null, "project_id": "vRYk0bv7", "file_name": null, "dependency_type": "optional"}, {"version_id": null, "project_id": "vvuO3ImH", "file_name": null, "dependency_type": "optional"}, {"version_id": null, "project_id": "b1fMg6sH", "file_name": null, "dependency_type": "optional"}]；目标JAR未检查，实际内嵌未知 |
| 端要求 | 平台client=required / server=required；独立服未执行 |
| 功能/配置 | 扩容、升级、拾取、补充、过滤、磁吸及嵌套等原有能力；Config可调库存/升级插槽、嵌套升级和升级嵌套行为；原厂默认不是项目参数 |
| 源码/接口 | https://github.com/P3pp3rF1y/SophisticatedBackpacks；BackpackWrapper/BackpackStorage/CuriosCompat已有源码；内容UUID和DataStorage联合保存 |
| 许可/分发 | LicenseRef-All-Rights-Reserved；公开源码/平台条款不等任意改包授权，目标文件及嵌入另核 |
| 已选项目兼容 | Curios代码已读；IPN、Corpse/外观槽与目标数据完整性未运行；非运行结果 |
| 原创规则边界 | 不擅定赠送等级/容量/数量/升级；XP泵/修补/自动加工若启用必须审查是否绕过原创仪式，不自行改数值 |
| 实际验证计划 | MV-052/057/064/065/066/068，均未执行/未验收 |
| 证据 | MS-688;MS-726;MS-751;MS-778;MS-794;MS-798;MS-860;MS-886;MS-887;MS-889;MS-890;MS-891;MS-892;MS-895;MS-898;MS-909;MS-820 |

## MOD-135 精致存储（Refined Storage）

| 核验项 | 实际结果/限制 |
| --- | --- |
| 名称/译名 | MC百科社区名称；不证明目标文件兼容；Community；https://www.mcmod.cn/class/691.html |
| 平台身份 | Modrinth:KDvYkUg3；https://modrinth.com/mod/KDvYkUg3 |
| 目标发行 | MOD-135 / MR-132 / 2.0.9；refinedstorage-neoforge-2.0.9.jar |
| Mod ID | refinedstorage；公开源码/模板/依赖方声明；非目标JAR验证 |
| 必要/可选/内嵌 | []；可选：[]；目标JAR未检查，实际内嵌未知 |
| 端要求 | 平台client=required / server=required；独立服未执行 |
| 功能/配置 | 2.0.9（RS2），物品/流体磁盘及Storage Block、外部库存接口、模式自动合成、基础无线和安全设备；requireEnergy默认true、各设备能耗可配；见能源对照；不默认设零 |
| 源码/接口 | https://github.com/refinedmods/refinedstorage2；v2.0.9多子项目API，NeoForge模板modId=refinedstorage、NeoForge>=21.1.181；不是旧RS1.x配方/自动化/数据格式 |
| 许可/分发 | MIT；公开源码/平台条款不等任意改包授权，目标文件及嵌入另核 |
| 已选项目兼容 | 官方JEI/Curios/Quartz及其他附属按9行联合矩阵核；非运行结果 |
| 原创规则边界 | 存储/模式自动合成不替代原创研究/法术图/魔力灌注或仪式，数据升级不宣称直接兼容旧格式 |
| 实际验证计划 | MV-059～066/069，均未执行/未验收 |
| 证据 | MS-692;MS-712;MS-753;MS-771;MS-784;MS-786;MS-847;MS-866;MS-879;MS-880;MS-896;MS-905;MS-906;MS-921;MS-856 |

## MOD-142 更多熔炉（Iron Furnaces）

| 核验项 | 实际结果/限制 |
| --- | --- |
| 名称/译名 | MC百科社区名称；不证明目标文件兼容；Community；https://www.mcmod.cn/class/3027.html |
| 平台身份 | Modrinth:yPlaLxD1；https://modrinth.com/mod/yPlaLxD1 |
| 目标发行 | MOD-142 / MR-137 / 4.3.2；ironfurnaces-neoforge-1.21.1-4.3.2.jar |
| Mod ID | ironfurnaces；公开源码/模板/依赖方声明；非目标JAR验证 |
| 必要/可选/内嵌 | []；可选：[]；目标JAR未检查，实际内嵌未知 |
| 端要求 | 平台client=required / server=required；独立服未执行 |
| 功能/配置 | 多级普通熔炉、燃料/工厂/发电增幅、侧面输入输出；已定位官方描述链接的IronFurnacesNeoForge/4.3.2，旧IronFurnaces仓库不能代替目标源码；Config含生成/效率相关项 |
| 源码/接口 | https://github.com/Qelifern/IronFurnacesNeoForge/tree/4.3.2；同版BlockIronFurnaceTileBase/Config读取，发电/工厂模式分开；实际FE出口/配方/目标字节待核 |
| 许可/分发 | Apache-2.0；公开源码/平台条款不等任意改包授权，目标文件及嵌入另核 |
| 已选项目兼容 | JEI和普通配方/自动化可行性候选，生成增幅可作为E2但仍需能量传输验证；非运行结果 |
| 原创规则边界 | 不把普通熔炉配方覆盖原创魔法加工/灌注/仪式；不自动赠送熔炉或发电增幅 |
| 实际验证计划 | MV-060/062/067/069，均未执行/未验收 |
| 证据 | MS-697;MS-721;MS-768;MS-777;MS-803;MS-806;MS-855;MS-901;MS-966;MS-967;MS-970;MS-915 |

各指定/额外RS附属详情、范围交集、能力保留及许可详RefinedStorageAddonMatrix.csv及RefinedStorageCompatibilityPlan.md；供能详BasicEnergySolutionComparison；两套完整奖励候选详EarlyStorageRewardProposal。

## 第七批P08-17/18接续

P08 V0.6第七批补充｜2026-12-17T17:57:52+08:00｜仅P08-17/18静态调查；保留V0.6历史基线，未下载/安装/锁版/运行

RS2存档边界：已核NeoForge物品/流体外部能力适配及Config，具体磁盘标识、独立存储文件布局/版本字段、压缩/组件格式与RS1.x迁移协议未逐字段核实；不能笼统称同为NBT就能直接升级。后续目标持久层源码与隔离副本迁移验证前，不确定正式存档兼容承诺。
