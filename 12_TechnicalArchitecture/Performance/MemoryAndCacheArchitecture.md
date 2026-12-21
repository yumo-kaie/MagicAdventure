# 缓存所有权、容量及清理

架构V1.0候选｜2026-12-18T15:34:08+08:00｜P09-13/14资料分析；未P10/工程/Java/运行验证，最终待审。

| 缓存/视图 | 所有者 | 键/版本 | 是否权威 | 失效/清理 | 容量/安全策略 |
| --- | --- | --- | --- | --- | --- |
| 属性快照 | AM-005 | 源集合/激活/规则修订 | 非权威派生 | 来源变化/退出/重生 | 按有效玩家和目标有界，重建不重复授点 |
| 法术计划 | AM-008 | definitionHash/runeRules/budget版本 | 可重建非授权 | 定义/知识使用条件重验/重载 | 容量/淘汰待测；删除计划不删法术成果 |
| 知识条件结果 | AM-009 | playerEvidenceRevision/condition/manifest | 非永久事实 | 新证据/奖励/定义/离队 | 私有隔离，不能全队复用个人通过结果 |
| 环境快照 | AM-015 | dimension/region/manifest/localRevision | 派生查询 | 移动/局部变动/区块卸载 | 有限区域；无实体强引用/远程强加载 |
| 装备来源 | AM-011 | itemIdentity/slot/definitionRevision | 派生有效贡献 | 槽变/耐久/重载/死亡 | 只自有贡献，清缓存不去清外部属性 |
| 战斗状态索引 | AM-012 | targetIdentity/generation/instance | 真实运行状态的索引，不可随意丢权威状态 | 终态/实体失效/政策退出 | 内存不足进入受控终止/诊断，不LRU删护盾余额 |
| Boss实例视图 | AM-013 | instance/lineage/phaseRevision | 运行事实视图；永久资格另存 | 真实终态/卸载异常/关闭 | 奖励/保底不能靠缓存淘汰清记录 |
| 设施验证 | AM-014 | dimension/position/layout/definition | 可重核观察 | 结构事件/启动重验/卸载 | 未加载Unknown，缓存不是长期执行授权 |
| 兼容能力 | AM-021 | mod/version/side/capabilityVersion | 技术健康状态 | 装配/版本/能力失败 | 失败隔离子能力，必需缺口不静默 |
| 客户端视图 | AM-019 | session/entityGeneration/projectionRevision | 非权威展示 | 登出/替换/缺口/权限撤销 | 清旧引用/待响应；不拿草案当服务端已保存 |



只存稳定ID/不可变值与有限必要句柄，长任务不捕获ServerPlayer/Level/Entity跨生命周期引用。缓存数据源保持域/定义原件，缓存丢失可重建；真实活跃实例/护盾/奖励账不因LRU任意抛弃，必须受控终止并保全。

内存上限和大数经验永久池不是同一件事。网络分页/缓存淘汰可以限制临时内存，不能截断已确认无人工上限的永久池或删知识。离线/死亡/维度卸载/重载/服务端关闭的release由各所有者执行；异常进程退出也要下次恢复，不能假定onClose必达。
