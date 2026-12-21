# 需求到模块的覆盖与实现归属

架构研究V0.1｜2026-12-18T11:30:21+08:00｜GDD V1.1 /需求V1.4｜仅P09-01～04，候选架构待审核，未工程/代码/原型/运行

追踪主源RequirementArchitectureTraceability.csv：193行/193唯一FR，88正式Alpha标记；每项恰一个PrimaryModule，原P07主/辅助实现类别、第三方/配置职责、设计状态及延期字段保留。模块主责含约束审查和接入责任，不把IM-03/04自动改成原创Java实现。

| AM | 模块名 | 主要FR数量 | 其中正式Alpha | 原设计状态分布 |
| --- | --- | --- | --- | --- |
| AM-001 | 公共值类型与端口契约 | 0 | 0 | {} |
| AM-002 | 定义与规则快照 | 0 | 0 | {} |
| AM-003 | 玩家档案与持久化端口 | 6 | 4 | {'Confirmed': 6} |
| AM-004 | 等级成长 | 9 | 7 | {'Confirmed': 8, 'Pending': 1} |
| AM-005 | 属性计算与分配 | 8 | 4 | {'Confirmed': 5, 'Proposed': 3} |
| AM-006 | 魔力资源 | 5 | 2 | {'Confirmed': 3, 'Proposed': 1, 'Deferred': 1} |
| AM-007 | 元素与反应 | 12 | 6 | {'Confirmed': 10, 'Proposed': 1, 'Pending': 1} |
| AM-008 | 法术定义与执行 | 18 | 8 | {'Confirmed': 15, 'Pending': 3} |
| AM-009 | 研究与知识 | 17 | 8 | {'Confirmed': 16, 'Deferred': 1} |
| AM-010 | 职业与技能 | 14 | 6 | {'Confirmed': 10, 'Pending': 2, 'Proposed': 2} |
| AM-011 | 装备与物品语义 | 9 | 3 | {'Confirmed': 7, 'Proposed': 1, 'Pending': 1} |
| AM-012 | 战斗与伤害 | 11 | 7 | {'Confirmed': 10, 'Proposed': 1} |
| AM-013 | 挑战资格与奖励事实 | 10 | 7 | {'Confirmed': 9, 'Proposed': 1} |
| AM-014 | 仪式与阶段突破 | 14 | 12 | {'Confirmed': 14} |
| AM-015 | 世界与环境 | 23 | 9 | {'Confirmed': 14, 'Proposed': 5, 'Deferred': 4} |
| AM-016 | 诅咒契约禁忌扩展 | 28 | 0 | {'Confirmed': 25, 'Proposed': 1, 'Pending': 2} |
| AM-017 | 业务用例与一致性协调 | 1 | 0 | {'Confirmed': 1} |
| AM-018 | 网络入口与只读投影 | 1 | 0 | {'Confirmed': 1} |
| AM-019 | 客户端界面与表现 | 0 | 0 | {} |
| AM-020 | NeoForge平台与装配 | 6 | 5 | {'Confirmed': 5, 'Pending': 1} |
| AM-021 | 第三方可选兼容 | 1 | 0 | {'Pending': 1} |
| AM-022 | 测试与诊断 | 0 | 0 | {} |


AM001/002/017/018/019/020/021/022可为跨域基础/协作角色，没有主要FR不等无职责，不应为了凑数新增需求。延期6项保留归属和边界，完整详细域设计尚未执行；候选/待确认FR不会因模块已分配自动成为Confirmed。88Alpha每项有主责不等已实现，也不等第一阶完整教学。原法术/职业/研究等详细实现留后续批次。
