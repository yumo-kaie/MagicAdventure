# 候选协议及消息分类

架构V1.0候选｜2026-12-18T15:34:08+08:00｜P09-13/14资料分析；未P10/工程/Java/运行验证，最终待审。

NM是分析追踪号，不是最终消息枚举/注册名/数值协议。每族固定有限类型、方向、版本和大小策略；错误方向/不支持版本拒绝，不能由客户端自选Java class。实际每族payload注册粒度待实现阶段。

| MessageDesignID | Category | DirectionAudience | AllowedInput | AuthoritativeOutput | VersionLengthPolicy | Status | RelatedRequirements |
| --- | --- | --- | --- | --- | --- | --- | --- |
| NM-001 | 档案查询 | C2S query / S2C owner snapshot | 域掩码/查看自身 | 身份门闩/公开身份概况，不发原始档 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | PLAYER-001;PLAYER-002 |
| NM-002 | RPG等级经验 | S2C owner result | 请求关联/域修订 | 允许展示等级/XP/阶段，权威来自004/014 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | LEVEL-001;LEVEL-002;LEVEL-006 |
| NM-003 | 属性查询及分配 | C2S intent / S2C owner view | 期望分配/预算版本 | 不接收最终属性；提交复核脱战与点数 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | ATTR-001;ATTR-002 |
| NM-004 | 魔力状态 | S2C owner coalesced view | 域修订/时间锚点 | 当前/最大/必要恢复显示，预测不授权消费 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | MAGIC-001;MAGIC-002 |
| NM-005 | 元素专精切换 | C2S intent / S2C owner result | 主副ID/修订 | 已解锁/脱战/组合，亲和不由客户端改 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | ELEMENT-004;ELEMENT-005 |
| NM-006 | 职业技能配置 | C2S intent / S2C owner result | 已学引用/激活集合 | 预算/单核心和隐藏/脱战；无最终学习事实上传 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | CLASS-002;SKILL-002;SKILL-003 |
| NM-007 | 法术构筑修改 | C2S bounded draft / S2C saved result | 结构节点/版本/来源法术ID | 类型/已学符文/有界Loop/成本预算；编辑草案非永久成果 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | SPELL-003;SPELL-004 |
| NM-008 | 施法请求 | C2S intent / S2C ack+FX | 法术引用/媒介/有限目标意图 | 不传权威伤害/MP成本/最终命中；服务器生成实例 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | SPELL-001;SPELL-014 |
| NM-009 | 施法取消 | C2S owner intent / S2C terminal | 实例引用/期望修订 | 只取消有权实例，重复取消不重退款 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | SPELL-014 |
| NM-010 | 研究状态操作 | C2S intent / S2C private view | 研究项目/证据引用 | 个人验证与共享理论分离，不公开全部私人成果 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | RESEARCH-001;RESEARCH-008 |
| NM-011 | 仪式操作 | C2S intent / S2C preview/result | 仪式/设施位置/模式 | 位置维度距离/设施/原生XP，预览需重验 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | RITUAL-001;RITUAL-006 |
| NM-012 | 突破请求 | C2S explicit intent / S2C result | 阶段/完整路线/仪式/预览版本 | 普通或100最终均主动提交；无客户端Boss成功/突破标志 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | RITUAL-010;BOSS-001;BOSS-006 |
| NM-013 | 挑战资格查询 | C2S query / S2C owner view | 挑战引用/分页 | 个人资格与允许公开Boss状态分视图，不上传击败事实 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | BOSS-002;BOSS-004 |
| NM-014 | 装备及能力显示 | C2S query / S2C authorized view | 可见槽位/物品引用 | 只读已允许信息，不上传最终词条/拥有量；外观无属性 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | EQUIP-001;EQUIP-006 |
| NM-015 | 提示诊断与公开表现 | S2C audience-filtered / admin query | 错误码/关联ID/最小表现参数 | 重要提示不可被皮肤隐藏；诊断管理员授权；不广播私有原档 | TypedSchema+session/entityGeneration/domainRevision/ruleManifest；长度/列表/嵌套/分页总预算待P10 | 逻辑追踪ID，非最终wire编号/注册名 | CORE-007;SPELL-013 |


## 平台证据与长度

目标1.21.1文档及固定提交PayloadRegistrar可核playToServer/playToClient/common/configuration、versioned、optional、executesOn。业务层协议schema/规则版本/域修订不同，不拿一个版本值代替全部。optional网络协商不等原核心可缺失/客户端兼容所有Mod。

官方文档描述clientbound至多1MiB、serverbound小于32KiB，这是平台上界资料，不是本项目推荐包大小、节点预算或实测吞吐。业务应更小且在解码分配前限字符串/列表/嵌套/总字节；StreamCodec不能默认可信客户端TAG。分页/分片还要单请求总量、并发/超时/内存限额，不借分片绕限或把大池永久余额截断。具体业务阈值保持待P10。
