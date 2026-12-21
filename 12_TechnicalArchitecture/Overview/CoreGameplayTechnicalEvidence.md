# 第二批目标版本API与证据限制

架构研究V0.2｜2026-12-18T13:56:14+08:00｜P09第二批；ADR001～012按本轮确认执行，新方案待审；未工程/代码/原型/游戏验证

本批只细化P09-05～08。193FR/88正式Alpha及GDD V1.1不改，曲线/公式/MP/成本/职业等未定参数保留待确认。文中模型和策略是架构方案，不是已通过P10或批准的游戏数值。

| 卡片 | 证据版本 | 类/方法或接口 | 真实语义/限制 | 成功AS来源 | P10验证 |
| --- | --- | --- | --- | --- | --- |
| API-001 Player经验字段 | Minecraft1.21.1映射声明 | Player.experienceLevel/experienceProgress/totalExperience；getXpNeededForNextLevel | 字段类型与方法存在；映射不含完整曲线/精度/所有消费实现 | AS-044 | PV-003 |
| API-002 经验点/等级事件 | NeoForge1.21.1固定提交 | PlayerXpEvent.XpChange/LevelChange、Player.giveExperiencePoints/giveExperienceLevels补丁 | 可取消/改量，附魔消费不同入口；不给事务/完整原版函数体证明 | AS-059 | PV-003;PV-005 |
| API-003 原生XP入口补丁 | NeoForge固定提交2ffbdab6d4ef41bce895fbeb14cca0795af239f0 | Player.java.patch经验入口/total计数/附魔等级变化 | int累计不等可靠可花费余额；实际后态/负数扣除/事件重入必须验证 | AS-058 | PV-003;PV-004;PV-005 |
| API-004 ServerPlayer设置 | Minecraft1.21.1映射声明 | setExperiencePoints/setExperienceLevels等 | 名字不证明设置“总余额”；不能未经体函数确认作为扣款实现 | AS-045 | PV-003 |
| API-005 属性实例 | Minecraft1.21.1映射声明 | AttributeInstance.getValue/setBaseValue/addTransientModifier/addPermanentModifier/removeModifier | API存在不证明重复ID/卸装/死亡/恢复的真实效果 | AS-046 | PV-010;PV-024 |
| API-006 修饰器ID/运算 | Minecraft1.21.1映射声明 | AttributeModifier(ResourceLocation,double,Operation)及三Operation常量 | 不能沿用旧UUID构造器或直接等同原创运算顺序 | AS-047;AS-048 | PV-001;PV-010 |
| API-007 原生硬范围 | Minecraft1.21.1映射声明 | RangedAttribute.sanitizeValue/Attributes.MAX_HEALTH等 | 原生硬范围不是玩法软上限；非有限数仍显式拒绝 | AS-049;AS-050 | PV-010 |
| API-008 属性注册/物品来源 | NeoForge固定提交 | EntityAttributeModificationEvent / ItemAttributeModifierEvent | 来源与ID处理机制存在；不能证明Curios/外观/动作/Apothic联合兼容 | AS-060;AS-061 | PV-010;PV-024 |
| API-009 数值表示 | Java SE21官方技术文档 | BigInteger/BigDecimal的精确表示和算术；Double.isFinite | 任意精度不等无限内存/无限输入；不确定经验或MP最终数值类型/舍入政策 | AS-055;AS-065;AS-057 | PV-006;PV-017 |
| API-010 Codec/重载 | NeoForge1.21.1官方文档及固定提交 | Codec校验与AddReloadListenerEvent | 编码/重载入口不提供跨域原子保存，需完整快照与失效策略 | AS-009;AS-064;AS-062 | PV-008;PV-015 |
| API-011 媒介物品数据 | NeoForge1.21.1官方文档 | DataComponentType、Codec/StreamCodec、ItemStack值 | 只支持候选类型化实例数据，不能推导玩家永久成果随物品存储 | AS-010;AS-053 | PV-001;PV-024 |
| API-012 战斗接缝 | NeoForge固定提交 | LivingIncomingDamageEvent等已有战斗研究基元 | AM012最终伤害职责保持；本轮不完成P09-10或宣称第三方成功信号可靠 | AS-063 | PV-011;PV-023 |


上一轮43源记录原样保留，本批追加22次真实请求（含失败/重试），详ArchitectureSourceEvidence.json及ArchitectureSources增量。HTTP200但请求未完整完成仍记Failed，后续成功重试不删除失败。新事实引用只取Success；映射只有声明，官方源码补丁只给上下文，不补出未核实完整原版函数体。

没有下载JAR/构建工程/运行Java或游戏。经验读取扣除、浮点取整与各消费路径是P10核心前置；属性桥接/重复清理/Curios/外观/BetterCombat/Apothic属于对应P09后续及PV实证。已存在API不等业务可行/无损迁移/联合运行验证通过。
