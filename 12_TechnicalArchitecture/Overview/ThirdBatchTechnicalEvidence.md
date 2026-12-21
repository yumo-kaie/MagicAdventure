# 第三批API语义及证据限制

架构V0.3｜2026-12-18T14:55:53+08:00｜仅P09-09～12，待本批审核；实际兼容/运行未执行。

| 主题 | AS引用 | 版本 | 类/配置 | 真实语义/未验证限制 |
| --- | --- | --- | --- | --- |
| 伤害阶段 | AS-066;AS-067;AS-072;AS-073 | NeoForge固定提交2ffbdab6…，Minecraft1.21.1 | LivingIncomingDamageEvent/LivingDamageEvent.Pre/Post、DamageContainer、LivingEntity补丁 | Incoming改量；Pre在护甲/药水后，absorption后续，Post有最终结果；多个监听/旁路与精确发行仍须PV011，不照搬1.21.4顺序 |
| 格挡 | AS-068 | 同固定NeoForge提交 | LivingShieldBlockEvent.getOriginalBlock/getBlocked/getBlockedDamage | 未举盾也可发出事件；取消等同不具备格挡资格，事件发生不是成功结果，完美窗口非原生已批准合同 |
| 治疗/终态/掉落 | AS-069;AS-070;AS-071 | 同固定NeoForge提交 | LivingHealEvent、LivingDeathEvent、LivingDropsEvent | 治疗可改量/取消；死亡和掉落可被改动，多阶段Boss不一定真终态，掉落事件不等个人领取 |
| 伤害类型/依赖元数据 | AS-074;AS-076 | 官方1.21.1文档 | DamageType/DamageSource、neoforge.mods.toml dependencies type/side/ordering | 可选依赖元数据不是自动类隔离；顺序不是业务调用顺序；注册/加载仍需精确平台P10 |
| Better Combat | AS-077;AS-082;AS-083;AS-084;AS-085 | 2.4.0+1.21.1 tag→e4a6a4a2… | WeaponAttributes及相关声明 | 有武器属性定义，不证明稳定成功命中/防御回调；客户端PlayerAttackAnimatable不可当服务器事实 |
| Curios版本漂移 | AS-078;AS-087;AS-088;AS-089;AS-090;AS-100 | 1.21.x实际bd7df…；9.6.1标签请求失败 | CuriosApi、CurioChangeEvent、ICurioItem仅研究参考 | 观察到since12.0.0新增/废弃形态，不能绑定9.6.1；AS100失败不证明官方不存在该发行或API |
| Shield Expansion | AS-080;AS-091;AS-092;AS-093;AS-094;AS-095 | 1.21.1分支固定b7b99c…，不等已选1.4.3发行字节 | 配置与NeoForge装配，Fabric类仅反例对照 | 尚无可信完美格挡API；stamina命名需规则冲突核查，隐藏tooltip不解决独立体力问题 |
| Refined Storage | AS-081;AS-096;AS-098;AS-099 | v2.0.9→0dec63… | Config、NeoForge ConfigImpl requireEnergy boolean | define默认true且getter读取；支持既有SD03 requireEnergy=false配置候选依据，不证明全部附属免能/组合已启动 |
| FTB接口证据缺口 | AS-079;AS-097 | 两次目标分支请求失败 | 本轮没有确认目标版完成/领取事件名或签名 | 沿P08既有事实，保留团队/个人领取门槛；不使用main翻译文字或其他版Issue定目标行为 |



AS引用中允许出现失败记录的主题是“证据缺口”，明确不是肯定接口证据。所有源码定位只证明读到的声明/上下文，不证明所有MOD组合的真实时序。目标NeoForge未锁，原版hurt/盾牌/治疗/掉落全链路须P10；主动防御/Curios/任务及Boss专项须目标Mod/许可/实际文件和隔离场景。对外部枚举/类/方法没有证据时只用中立原创契约，不编造限定名。
