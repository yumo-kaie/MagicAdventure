# P06-01 基础技术能力

P06技术研究资料V0.1｜2026-12-16 11:18:45 +08:00｜设计GDD V1.1/需求V1.4保持｜仅P06-01～04，未原型/游戏验证

目标固定Minecraft Java1.21.1、NeoForge21.1.x、Java21；具体构建、工具链和依赖待确认。源码证据固定1.21.1分支提交`2ffbdab6d4ef41bce895fbeb14cca0795af239f0`，不是确定发行构建。以下F/E按“基础能力”计，不混同功能矩阵62项统计。

| 基础能力 | 已核入口 | 候选途径 | 来源ID | 能力级别 | 证据 | 限制 |
| --- | --- | --- | --- | --- | --- | --- |
| 注册 | DeferredRegister/注册表/数据包注册表 | NeoForge公开API＋数据驱动 | TS-002 | F1 | E1 | Java注册内容与数据包条目分开；命名空间防覆盖 |
| 生命周期/事件总线 | mod bus、NeoForge.EVENT_BUS、enqueueWork | NeoForge公开API | TS-003 | F1 | E1 | 并行生命周期不可随意操作非线程安全状态；不抄旧Forge总线包名 |
| 游戏事件及钩子 | PlayerXpEvent、PlayerEvent、LivingDamageEvent | NeoForge公开API＋自主逻辑 | TS-103；TS-105；TS-106；TS-108 | F2 | E2 | 事件是业务接入点，非现成RPG结算系统 |
| 配置 | ModConfigSpec、配置端类型 | 配置调整＋公开API | TS-005 | F1 | E1 | COMMON不自动同步；配置不是角色存档 |
| 数据包/资源包 | 动态DamageType、标签、服务器数据/客户端资源 | Minecraft原生＋数据驱动 | TS-010；TS-018 | F1 | E1 | 只能数据驱动受支持内容；覆盖冲突需可定位 |
| 序列化 | Codec/NBT/StreamCodec | 原生＋公开API＋自定义编码 | TS-006；TS-012；TS-209 | F2 | E2 | 存档/网络/迁移三个问题分开，未选结构 |
| 实体/玩家附加数据 | AttachmentType、SavedData、实体NBT | 公开API＋原生＋自主逻辑 | TS-101；TS-102；TS-008；TS-117 | F2 | E2 | 死亡/末地返回、迁移与异常保护须组合；同步有小版本差异 |
| 物品数据 | DataComponentType、ItemAttributeModifierEvent | 原生数据组件＋公开事件 | TS-009；TS-114 | F2 | E2 | 永久资格/研究不可仅等同可交易物品数据 |
| 方块/方块实体 | BlockEntity保存、置脏、网络视图 | 原生＋公开API | TS-017 | F1 | E1 | 不意味着跨方块和玩家事务，未确定仪式实现 |
| 自定义属性 | 注册Attribute、EntityAttributeModificationEvent | 原生＋NeoForge公开API＋自主计算 | TS-104；TS-203；TS-205 | F2 | E2 | STR等需自定义；MP并非现成通用原版资源 |
| 伤害类型/事件 | DamageSource、DamageContainer、Incoming/Pre/Post | 数据驱动＋公开API＋自主结算 | TS-010；TS-105；TS-106；TS-110 | F3 | E2 | 项目元素抗性/暴击/韧性需组合且兼容风险高 |
| 网络通信 | CustomPacketPayload、PayloadRegistrar | 原生＋公开API＋自主验证 | TS-011；TS-113；TS-119；TS-120 | F2 | E2 | 默认MAIN不等于持久原子；客户端不能提交权威余额 |
| 服务端/客户端边界 | 逻辑服务端、Dist、isClientSide | 原生＋公开API | TS-004 | F1 | E1 | 单人也需要逻辑端分离，独立服无客户端类 |
| 界面/菜单 | Screen/AbstractContainerMenu | 原生＋自主界面逻辑 | TS-013；TS-014 | F2 | E1 | 只研究能力，不选择轮盘/法术书/布局 |
| 按键 | KeyMapping/注册事件 | 原生＋公开API | TS-015 | F1 | E1 | 输入发意图，服务端核验，未定键位 |
| 命令/权限 | RegisterCommandsEvent、命令源权限谓词 | 公开API＋原生命令 | TS-112 | F2 | E2 | 只核入口，不新增项目命令或权限架构 |
| 测试/调试 | GameTest、运行配置、日志/诊断 | 原生/NeoForge设施＋未来自主样本 | TS-001；TS-016 | F1 | E1 | 已找到设施但未执行测试、编译或测性能 |
| Mod间通信/扩展 | Capabilities、InterModComms、公开事件/接口 | 公开API＋未来第三方扩展接口 | TS-003；TS-021 | F2 | E1 | 第三方接口未选型；Capability不自动负责保存/同步；Mixin不作为默认 |

## 途径比较与使用边界

Minecraft原生提供属性、NBT、经验、数据包、菜单等基元；配置可承载批准参数但不凭空生成RPG系统；数据驱动覆盖已有注册表/标签/资源而非任意业务状态机；NeoForge公开API可注册/监听/同步；自主Java逻辑预计负责项目特有结算、精度、防重和迁移。未来第三方接口需独立核版本/行为，当前没有筛选第三方Mod。侵入性修改仅在公开入口证明确有缺口后再研究，本轮没有实施或默认采用Mixin。

## 已核能力与未核能力

Java21要求见[TS-001 NeoForge Getting Started](https://docs.neoforged.net/docs/1.21.1/gettingstarted/)；[TS-116 NeoForge NeoForge gradle properties](https://github.com/neoforged/NeoForge/blob/2ffbdab6d4ef41bce895fbeb14cca0795af239f0/gradle.properties)。Java21与Gradle运行的兼容性只作工具链约束参考，不选Gradle版本，见[TS-302 Gradle Java compatibility](https://docs.gradle.org/current/userguide/compatibility.html)。注册/事件/生命周期及配置都有1.21.1版本依据；真实运行、具体构建API差集、Prism实例、300+组合与性能完全未验证。未创建NeoForge工程、下载依赖或运行Gradle。


## 本轮功能子范围追踪

共有9项。原功能完整需求保持，不把本表的底层技术研究当整项实装；全部候选未获最终技术验收。

| 功能ID | 技术途径/本轮子范围 | F | E | 来源 | 风险 | 未来计划 |
| --- | --- | --- | --- | --- | --- | --- |
| CORE-001 | 公开生命周期/数据与配置入口可承载既定约束，仍需自主规则检查；只研究底层支持，不构造新玩法或完整十阶内容 | F2 | E1 | TS-002；TS-003；TS-004；TS-005 | TR-001；TR-018 | PV-001；PV-014 |
| CORE-002 | 公开生命周期/数据与配置入口可承载既定约束，仍需自主规则检查；只研究底层支持，不构造新玩法或完整十阶内容 | F2 | E1 | TS-002；TS-003；TS-004；TS-005 | TR-001；TR-018 | PV-001；PV-014 |
| CORE-003 | 公开生命周期/数据与配置入口可承载既定约束，仍需自主规则检查；只研究底层支持，不构造新玩法或完整十阶内容 | F2 | E1 | TS-002；TS-003；TS-004；TS-005 | TR-001；TR-018 | PV-001；PV-014 |
| CORE-004 | 公开生命周期/数据与配置入口可承载既定约束，仍需自主规则检查；只研究底层支持，不构造新玩法或完整十阶内容 | F2 | E1 | TS-002；TS-003；TS-004；TS-005 | TR-001；TR-018 | PV-001；PV-014 |
| CORE-005 | 公开生命周期/数据与配置入口可承载既定约束，仍需自主规则检查；只研究底层支持，不构造新玩法或完整十阶内容 | F2 | E1 | TS-002；TS-003；TS-004；TS-005 | TR-001；TR-018 | PV-001；PV-014 |
| CORE-006 | 公开生命周期/数据与配置入口可承载既定约束，仍需自主规则检查；只研究底层支持，不构造新玩法或完整十阶内容 | F2 | E1 | TS-002；TS-003；TS-004；TS-005 | TR-001；TR-018 | PV-001；PV-014 |
| CORE-007 | 已核1.21.1分支目标Java21及官方环境入口；不锁定构建、安装软件或宣称300+性能 | F1 | E2 | TS-001；TS-116；TS-302 | TR-001；TR-016 | PV-001；PV-013 |
| RITUAL-007 | 共享已批准规则/参数来源可保证普通转换无额外世界魔力成本及同仪式同效率；高级设施其他玩法未分析 | F2 | E1 | TS-005；TS-006 | TR-009；TR-012 | PV-001；PV-004 |
| RITUAL-008 | 共享已批准规则/参数来源可保证普通转换无额外世界魔力成本及同仪式同效率；高级设施其他玩法未分析 | F2 | E1 | TS-005；TS-006 | TR-009；TR-012 | PV-001；PV-004 |

