# MagicAdventure Alpha 0.1候选验收子范围

资料版本：V1.2｜生成时间：2026-12-15 15:42:45 +08:00｜功能矩阵基线：V1.1（193项/28字段，保持不变）｜设计基线：GDD V1.0

本文件保留P05-07原91项候选输入的追溯；当前交付取舍以本次Alpha01Scope/Alpha01AcceptanceBaseline为准。91项均直接取自V1.1“普通Alpha候选子范围”集合且为Confirmed，数据/功能依赖闭包仍为同91项。功能Confirmed不等于Alpha范围批准；CORE-006仍Proposed，P05-08未执行。

## 前两阶边界

只核对I 1–10、II 11–20已有子范围和两次突破；不要求全部十阶、全十二最高亲和、全职业/隐藏、四法则、完整诅咒契约禁忌、高级研究/结构或实际300+Mod。第一阶快速过渡不变，2–4小时仅体验预算。对应TC含完整长期场景时，Alpha只选下表当期子范围，不能据链接要求运行完整TC的后期部分。

开局自选诅咒权利仍保留；它属于额外可选候选内容，不在这91项普通集合中，若后续纳入Alpha须先确认相应代价及安全条件。多人合作边界另看MULTI用例与NFR-NET，不反向加入普通单人91项硬前置。

| 功能编号 | 名称 | I阶需要验证 | II阶需要验证 | 后续保留 | 关联用例（按子范围选用） | 当前阻塞 |
| --- | --- | --- | --- | --- | --- | --- |
| CORE-001 | 开放探索与自由构筑 | 在I对应现有基础内容中验证：检查普通成长任务图，并选择探索、研究、构筑的已有入口逐段追踪 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-CORE-001-01 | RQ-010；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| CORE-002 | 单人核心成长可完成 | 只核对单人I阶到10级突破路径 | 只核对单人II阶到20级突破路径 | III–X与最终突破的完整单人可达性 | TC-CORE-002-01；TC-INTEGRATION-001-01；TC-INTEGRATION-002-01；TC-INTEGRATION-003-01；TC-INTEGRATION-004-01；TC-INTEGRATION-005-01；TC-INTEGRATION-006-01；TC-INTEGRATION-007-01；TC-INTEGRATION-008-01；TC-INTEGRATION-009-01；TC-INTEGRATION-010-01 | RQ-009；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| CORE-003 | 普通路线可完成 | I不要求诅咒契约禁忌 | II普通路线继续不要求特殊力量 | 其他八阶的常规/特殊路线内容验证 | TC-CORE-003-01；TC-INTEGRATION-001-01；TC-INTEGRATION-002-01；TC-INTEGRATION-003-01；TC-INTEGRATION-004-01；TC-INTEGRATION-005-01；TC-INTEGRATION-006-01；TC-INTEGRATION-007-01；TC-INTEGRATION-008-01；TC-INTEGRATION-009-01；TC-INTEGRATION-010-01；TC-INTEGRATION-016-01 | RQ-009；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| CORE-004 | 推荐节奏与硬门槛区分 | 在I对应现有基础内容中验证：比较推荐阶段文本与实际解锁条件，检查开局自选、提前探索与挑战 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-CORE-004-01 | RQ-010；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| CORE-005 | 第一阶快速过渡 | 在I对应现有基础内容中验证：沿I阶必经流程记录施法、战斗、转化与突破内容 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-CORE-005-01；TC-INTEGRATION-011-01 | RQ-014；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| CORE-007 | 目标运行环境 | 版本方向和实际早期内容清单 | 沿用同档环境并记录实际内容变化 | 最终300+规模、服务器容量与最低配置验证 | TC-CORE-007-01 | RQ-013；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| PLAYER-001 | 角色创建预设与自定义 | 在I对应现有基础内容中验证：分别从预设、自定义入口创建角色，读取属性、元素与学派记录 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-PLAYER-001-01 | RQ-004；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| PLAYER-002 | 个人成长记录 | 在I对应现有基础内容中验证：记录角色成长快照，正常保存退出后重新读取逐字段比对 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-PLAYER-002-01；TC-PLAYER-002-02；TC-INTEGRATION-013-01；TC-INTEGRATION-014-01；TC-INTEGRATION-020-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| PLAYER-003 | 死亡保留永久成长 | 在I对应现有基础内容中验证：对已有等级、经验、知识和技能角色执行一次死亡并重新读取 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-PLAYER-003-01；TC-PLAYER-003-02；TC-INTEGRATION-014-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| PLAYER-005 | 玩家独立开局身份 | 在I对应现有基础内容中验证：用不同玩家分别完成开局身份记录并检查其归属 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-PLAYER-005-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| ATTR-001 | 六项基础属性 | 在I对应现有基础内容中验证：读取角色六属性名称、值和对应成长记录 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-ATTR-001-01 | RQ-003；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| ATTR-002 | 等级增长与自由分配 | 在I对应现有基础内容中验证：按已确认升级样本升级，分别核对基础增长及自由点预算 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-ATTR-002-01 | RQ-003；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| ATTR-003 | 脱战免费重配属性 | 在I对应现有基础内容中验证：分别在战斗中、已脱战状态尝试属性重配，比较资源和点数 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-ATTR-003-01；TC-INTEGRATION-018-01 | RQ-019；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| ATTR-004 | 通用生命资源 | 在I对应现有基础内容中验证：读取HP并改变一项已确认会影响生命的属性或装备 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-ATTR-004-01 | RQ-003；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| LEVEL-001 | 独立RPG等级经验 | 在I对应现有基础内容中验证：先只改变原版经验，再通过合法仪式或任务改变RPG经验，分别读取 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-LEVEL-001-01；TC-LEVEL-001-02；TC-INTEGRATION-013-01；TC-INTEGRATION-014-01 | RQ-001；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| LEVEL-002 | 百级十阶上限 | 仅10级封顶与首次突破边界 | 仅20级封顶与第二次突破边界 | 30～100级各节点及100级最终状态 | TC-LEVEL-002-01；TC-LEVEL-002-02；TC-INTEGRATION-001-01；TC-INTEGRATION-002-01；TC-INTEGRATION-003-01；TC-INTEGRATION-004-01；TC-INTEGRATION-005-01；TC-INTEGRATION-006-01；TC-INTEGRATION-007-01；TC-INTEGRATION-008-01；TC-INTEGRATION-009-01；TC-INTEGRATION-010-01 | 参数追溯：RQ-002；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| LEVEL-003 | 任务直接奖励RPG经验 | 在I对应现有基础内容中验证：在不同仪式或设施条件下领取同一类直接RPG任务奖励并比较 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-LEVEL-003-01；TC-LEVEL-003-02 | RQ-002；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| LEVEL-004 | 允许正常原版经验农场 | 在I对应现有基础内容中验证：取得正常原版农场经验后检查可转化性及其他成长记录 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-LEVEL-004-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RITUAL-001 | 原版经验转化仪式 | 在I对应现有基础内容中验证：在指定法阵以有效经验输入预览并执行转换，比较两套经验前后值 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-RITUAL-001-01；TC-RITUAL-001-02；TC-RITUAL-001-03；TC-INTEGRATION-011-01；TC-INTEGRATION-013-01 | RQ-001；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RITUAL-002 | 指定经验数量转化 | 在I对应现有基础内容中验证：输入指定数量原版经验点，预览后执行并比对扣除 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-RITUAL-002-01；TC-INTEGRATION-019-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RITUAL-003 | 全部经验转化 | 在I对应现有基础内容中验证：选择全部可用经验模式并记录前后余额 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-RITUAL-003-01；TC-RITUAL-003-02；TC-INTEGRATION-019-01 | RQ-002；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RITUAL-004 | 保留原版等级转化 | 在I对应现有基础内容中验证：设置保留原版等级后转换其余点数，核对结果 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-RITUAL-004-01；TC-RITUAL-004-02；TC-INTEGRATION-019-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RITUAL-005 | 目标RPG等级转化 | 在I对应现有基础内容中验证：设置当前阶内目标RPG等级，预览所需点数再执行 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-RITUAL-005-01；TC-RITUAL-005-02；TC-INTEGRATION-019-01 | RQ-001；RQ-002；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RITUAL-006 | 执行前结果预览 | 在I对应现有基础内容中验证：在确认执行前读取预计消耗和结果，执行后逐项比较 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-RITUAL-006-01；TC-RITUAL-006-02；TC-RITUAL-006-03；TC-INTEGRATION-013-01；TC-INTEGRATION-019-01 | RQ-001；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RITUAL-007 | 普通转换仅消耗原版经验 | 在I对应现有基础内容中验证：记录MP及区域状态，执行普通经验转换并比较资源 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-RITUAL-007-01；TC-INTEGRATION-019-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RITUAL-008 | 同仪式不同设施同效率 | 基础设施执行口径；同仪式同效率可先作规则审查 | 同规则沿用，不要求先实现全部高级设施 | 具备对应高级设施后做同仪式双设施运行比较 | TC-RITUAL-008-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RITUAL-009 | 十阶独立仪式与比例 | 仅I阶法阵及其未定比例子集 | 仅II阶法阵及其未定比例子集 | III–X仪式及全部转化比例 | TC-RITUAL-009-01 | RQ-001；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RITUAL-010 | 突破仪式执行 | 只首次突破的已确认仪式条件 | 只第二次突破的已确认仪式条件 | 其余八次及终局突破仪式完整验证 | TC-RITUAL-010-01；TC-INTEGRATION-001-01；TC-INTEGRATION-002-01；TC-INTEGRATION-003-01；TC-INTEGRATION-004-01；TC-INTEGRATION-005-01；TC-INTEGRATION-006-01；TC-INTEGRATION-007-01；TC-INTEGRATION-008-01；TC-INTEGRATION-009-01；TC-INTEGRATION-010-01 | RQ-009；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RITUAL-011 | 自由仪式结构约束 | 不作为I阶段运行前置；仅保留既有方向 | 原91输入追溯；本轮建议RITUAL-011列A5后续，不作为I/II普通Alpha交付必需 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-RITUAL-011-01 | RQ-006；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RITUAL-012 | 实体仪式符文 | 在I对应现有基础内容中验证：分别只持有实体符文、只掌握知识及二者均有时检查仪式条件 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-RITUAL-012-01 | RQ-006；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| ELEMENT-001 | 正式十二元素分类 | 正式十二名称分类与开局八种范围；不要求全部可用 | 延续名单及已有学习记录 | 全十二最高亲和、全部独立试炼 | TC-ELEMENT-001-01 | RQ-005；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| ELEMENT-002 | 开局元素选择 | 在I对应现有基础内容中验证：在角色创建中分别选择基础和衍生元素并检查特殊项 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-ELEMENT-002-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| ELEMENT-004 | 独立元素亲和与试炼 | 当前已学元素亲和和记录不丢 | 已有亲和学习及当期基础成长 | III试炼深化与全十二最高亲和路径 | TC-ELEMENT-004-01；TC-ELEMENT-004-02 | RQ-005；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| ELEMENT-005 | 主副元素顺序配置 | 在I对应现有基础内容中验证：脱战交换主副顺序并切换到其他已学元素，对照学习记录 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-ELEMENT-005-01；TC-ELEMENT-005-02；TC-INTEGRATION-018-01 | RQ-005；RQ-019；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| ELEMENT-006 | 附着与伤害独立结算 | 在I对应现有基础内容中验证：使用带元素的命中，分别读取附着状态与伤害结算 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-ELEMENT-006-01 | RQ-005；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| ELEMENT-007 | 消耗附着的元素反应 | 在I对应现有基础内容中验证：按已确认配方与顺序触发反应，比较对应附着消耗 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-ELEMENT-007-01 | RQ-005；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| CLASS-001 | 多学派与分支学习 | 在I对应现有基础内容中验证：先学习一个既有学派，再学习另一学派并比较永久记录 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-CLASS-001-01 | RQ-004；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| CLASS-002 | 单核心学派激活 | 在I对应现有基础内容中验证：切换已学核心学派并读取当前生效核心数量 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-CLASS-002-01；TC-CLASS-002-02；TC-INTEGRATION-018-01 | RQ-020；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SKILL-001 | 永久技能学习 | 在I对应现有基础内容中验证：学习已有技能，停用、重配后重新读取学习状态 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-SKILL-001-01；TC-INTEGRATION-014-01 | RQ-004；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SKILL-002 | 技能激活预算 | 当前技能激活记录与已确认预算子集 | 当期技能合法激活和重配 | III完整构筑深化及满级预算 | TC-SKILL-002-01 | RQ-003；RQ-004；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SKILL-003 | 脱战重配技能 | 在I对应现有基础内容中验证：分别在战斗及脱战状态调整激活组合，比较学习记录 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-SKILL-003-01；TC-SKILL-003-02；TC-INTEGRATION-018-01 | RQ-019；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SKILL-004 | 通用技能可用性 | 在I对应现有基础内容中验证：切换核心学派后尝试已学通用技能与专属技能 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-SKILL-004-01 | RQ-004；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| MAGIC-001 | 通用MP资源 | 在I对应现有基础内容中验证：读取MP并执行已确认常规施法，比较MP、HP及承载字段 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-MAGIC-001-01 | RQ-003；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| MAGIC-002 | 完整法术结构消耗 | 现有预设模板完整结构费用 | II合法改造/简单创造结构费用 | VI转换循环、禁忌代偿与法则修饰费用 | TC-MAGIC-002-01 | RQ-006；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| MAGIC-004 | 普遍魔力与局部循环 | 在I对应现有基础内容中验证：在不同普通区域检查正常魔力活动和局部状态 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-MAGIC-004-01 | RQ-012；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| MAGIC-005 | 普通施法不过度枯竭区域 | 在I对应现有基础内容中验证：在普通基地进行已确认正常施法样本并记录区域变化 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-MAGIC-005-01 | RQ-012；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SPELL-001 | 预设法术使用 | 在I对应现有基础内容中验证：选择已具备资格的预设模板，在有效条件下施放并记录结果 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-SPELL-001-01；TC-INTEGRATION-011-01 | RQ-006；RQ-010；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SPELL-002 | 既有法术改造 | 不作为I阶段运行前置；仅保留既有方向 | 在II对应当期子范围验证：分别修改投射、范围、速度和基础串联，比较改造前后用途 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-SPELL-002-01；TC-SPELL-002-02；TC-INTEGRATION-012-01 | RQ-006；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SPELL-003 | 自由创造法术 | 不作为I阶段运行前置；仅保留既有方向 | 在II对应当期子范围验证：用已知模块创建合法简单法术，再用未掌握模块尝试创建 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-SPELL-003-01；TC-INTEGRATION-012-01 | RQ-006；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SPELL-004 | 法术结构组合 | 预设结构数据可核对，不要求编辑器全量 | 基础串联与简单创造的已确认子集 | III并联条件、IV/V持续蓄力复合、VI转换有限循环 | TC-SPELL-004-01；TC-INTEGRATION-012-01 | RQ-006；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SPELL-005 | 普通法术不随机失败 | 在I对应现有基础内容中验证：在相同有效条件重复施放普通法术，并审查随机判定路径 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-SPELL-005-01；TC-SPELL-005-02 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SPELL-006 | 修饰与循环防套利 | 预设不出现既有非法无界效果 | 首次改造防修饰无限叠加，按II模块核对 | 循环开放后才验证完整循环边界 | TC-SPELL-006-01 | RQ-006；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SPELL-007 | 多种施法媒介 | 在I对应现有基础内容中验证：用已有不同媒介及徒手施法，比较合法能力范围 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-SPELL-007-01 | RQ-006；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SPELL-009 | 法术熟练与知识成长 | 不作为I阶段运行前置；仅保留既有方向 | 在II对应当期子范围验证：对已知法术分别进行练习、知识解锁和合法改造，读取成长 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-SPELL-009-01 | RQ-006；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SPELL-014 | 手动施法连招 | 不作为I阶段运行前置；仅保留既有方向 | 在II对应当期子范围验证：手动先后施放已有法术，记录连招与单次施放结果 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-SPELL-014-01 | RQ-006；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| SPELL-016 | 法术内部组合执行 | 不作为I阶段运行前置；仅保留既有方向 | 在II对应当期子范围验证：执行含多个已允许结构的合法法术，比较实际内部顺序 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-SPELL-016-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RESEARCH-001 | 开放知识网络 | I简易线索记录不等完整网络毕业 | II已确认节点与多入口基本研究 | 全部研究方向及高级网络内容 | TC-RESEARCH-001-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RESEARCH-002 | 研究材料与证据 | I已有文献/样本线索记录 | II当期证据类型与替代来源 | 后续维度/法则/特殊力量证据全集 | TC-RESEARCH-002-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RESEARCH-003 | 不完整与矛盾文献处理 | 不作为I阶段运行前置；仅保留既有方向 | 在II对应当期子范围验证：阅读不完整、加密或矛盾文献，再补观察对照证据 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-RESEARCH-003-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RESEARCH-004 | 研究流程记录 | 简易已有记录保留 | II发现到验证的已有基础流程 | 高级复杂节点与全系统研究流程 | TC-RESEARCH-004-01；TC-INTEGRATION-012-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RESEARCH-005 | 研究不失败且保留进度 | 在I对应现有基础内容中验证：在证据不足时重复尝试验证，再补齐证据比较进度 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-RESEARCH-005-01；TC-RESEARCH-005-02 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RESEARCH-006 | 实验异常记录 | 不作为I阶段运行前置；仅保留既有方向 | 在II对应当期子范围验证：触发已定义实验异常，读取实验日志和永久成果 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-RESEARCH-006-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RESEARCH-007 | 玩家完成关键验证 | 不强制I深入验证内容 | II关键验证由玩家完成，条件缺失保留进度 | 全部高阶研究与高级设施验证 | TC-RESEARCH-007-01；TC-INTEGRATION-012-01；TC-INTEGRATION-015-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RESEARCH-008 | 永久知识解锁 | 已获得知识记录及材料分离 | II有效验证后的永久解锁 | 全部法则/特殊力量/复杂结构永久知识 | TC-RESEARCH-008-01；TC-RESEARCH-008-02；TC-INTEGRATION-012-01；TC-INTEGRATION-014-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RESEARCH-009 | 基础与模块化研究设施 | 不把高级模块设为I前置 | 基础研究台与当期节点条件 | V高级模块及复杂设施全集 | TC-RESEARCH-009-01；TC-INTEGRATION-012-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| RESEARCH-012 | 永久符文知识 | 在I对应现有基础内容中验证：比较永久符文知识和实体持有状态，消耗实体后重新读取 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-RESEARCH-012-01 | RQ-006；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| COMBAT-001 | 基础攻击 | 在I对应现有基础内容中验证：用普通角色对合法目标使用基础攻击并读取伤害 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-COMBAT-001-01；TC-INTEGRATION-011-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| COMBAT-002 | 格挡 | 在I对应现有基础内容中验证：对已知可格挡攻击执行格挡并比较防御结果 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-COMBAT-002-01 | RQ-003；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| COMBAT-003 | 闪避 | 在I对应现有基础内容中验证：对可闪避场景执行闪避并记录效果 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-COMBAT-003-01 | RQ-003；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| COMBAT-004 | 完美格挡 | 不作为I阶段运行前置；仅保留既有方向 | 在II对应当期子范围验证：在普通格挡与完美格挡窗口分别操作，比较效果 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-COMBAT-004-01 | RQ-003；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| COMBAT-005 | 反制 | 不作为I阶段运行前置；仅保留既有方向 | 在II对应当期子范围验证：在已有反制机会出现前后操作，比较结果 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-COMBAT-005-01 | RQ-003；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| COMBAT-006 | 物理魔法与元素抗性 | 在I对应现有基础内容中验证：分别对物理、魔法及元素样本进行结算比对 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-COMBAT-006-01 | RQ-003；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| COMBAT-009 | 软上限与少量乘区 | 在I对应现有基础内容中验证：对多来源伤害/属性叠加样本检查乘区与软上限 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-COMBAT-009-01 | RQ-003；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| EQUIP-001 | 自由装备使用 | 在I对应现有基础内容中验证：未激活对应核心学派时穿戴/使用已有装备，再比较专属收益 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-EQUIP-001-01；TC-EQUIP-001-02 | RQ-004；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| EQUIP-002 | 固定装备词条 | 基础固定属性/词条定义 | 沿用当期已确认装备定义 | III完整套装词条及有限重构争议内容 | TC-EQUIP-002-01 | RQ-008；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| EQUIP-003 | 装备替换成长 | 在I对应现有基础内容中验证：更换不同已有装备，比较属性或功能变化 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-EQUIP-003-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| WORLD-001 | 普通基地正常魔法活动 | 在I对应现有基础内容中验证：在普通基地进行基础研究和普通施法，检查有无节点门槛 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-WORLD-001-01；TC-INTEGRATION-011-01 | RQ-012；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| WORLD-002 | 区域元素差异 | 在I对应现有基础内容中验证：读取不同区域已有十二元素环境信息并比较差异 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-WORLD-002-01 | RQ-012；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| WORLD-003 | 环境有限共鸣 | 在I对应现有基础内容中验证：同法术在对应和非对应区域施放，比较共鸣与可用性 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-WORLD-003-01 | RQ-012；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| WORLD-004 | 探索证据与替代来源 | 不作为I阶段运行前置；仅保留既有方向 | 在II对应当期子范围验证：按已有探索和替代途径取得研究证据，检查核心可达 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-WORLD-004-01 | RQ-012；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| WORLD-007 | 区域固定难度分布 | 在I对应现有基础内容中验证：用不同等级普通角色检查同一区域难度分布 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-WORLD-007-01 | RQ-010；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| WORLD-008 | 遗迹地下城与维度探索 | 已有可选小遗迹/基础探索 | II已有遗迹和地下城 | IV大型遗迹、VI多维度及所有维度细节 | TC-WORLD-008-01 | RQ-009；RQ-010；RQ-012；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| WORLD-010 | 八条基础公理约束 | 仅早期已有规则案例遵守八公理 | 同一公理边界约束基础研究和创造 | VIII法则研究与终局规则重构案例 | TC-WORLD-010-01 | 尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| BOSS-001 | 阶段突破资格汇总 | 10级本阶资格/物品/仪式条件 | 20级本阶资格/物品/仪式条件 | 30～100级突破与全部最终内容 | TC-BOSS-001-01；TC-BOSS-001-02；TC-INTEGRATION-001-01；TC-INTEGRATION-002-01；TC-INTEGRATION-003-01；TC-INTEGRATION-004-01；TC-INTEGRATION-005-01；TC-INTEGRATION-006-01；TC-INTEGRATION-007-01；TC-INTEGRATION-008-01；TC-INTEGRATION-009-01；TC-INTEGRATION-010-01；TC-INTEGRATION-011-01 | RQ-009；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| BOSS-002 | 指定挑战与资格记录 | I已有有效挑战资格及提前记录 | II对应有效资格记录 | 其余挑战全集与最终试炼 | TC-BOSS-002-01；TC-INTEGRATION-001-01；TC-INTEGRATION-002-01；TC-INTEGRATION-003-01；TC-INTEGRATION-004-01；TC-INTEGRATION-005-01；TC-INTEGRATION-006-01；TC-INTEGRATION-007-01；TC-INTEGRATION-008-01；TC-INTEGRATION-009-01；TC-INTEGRATION-010-01 | RQ-009；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| BOSS-003 | 等难度替代挑战 | I有效Boss或同难度任务OR | II有效Boss或同难度任务OR | 其余八阶的实际替代内容 | TC-BOSS-003-01；TC-BOSS-003-02；TC-INTEGRATION-001-01；TC-INTEGRATION-002-01；TC-INTEGRATION-003-01；TC-INTEGRATION-004-01；TC-INTEGRATION-005-01；TC-INTEGRATION-006-01；TC-INTEGRATION-007-01；TC-INTEGRATION-008-01；TC-INTEGRATION-009-01；TC-INTEGRATION-010-01 | RQ-009；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| BOSS-004 | 提前完成挑战保留 | 在I对应现有基础内容中验证：提前完成挑战，升级到封顶后读取资格并尝试突破 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-BOSS-004-01；TC-BOSS-004-02；TC-INTEGRATION-001-01；TC-INTEGRATION-002-01；TC-INTEGRATION-003-01；TC-INTEGRATION-004-01；TC-INTEGRATION-005-01；TC-INTEGRATION-006-01；TC-INTEGRATION-007-01；TC-INTEGRATION-008-01；TC-INTEGRATION-009-01；TC-INTEGRATION-010-01；TC-INTEGRATION-014-01 | RQ-009；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| BOSS-005 | 关键成长奖励保底 | I关键成长物品保底与资格 | II关键物品保底与资格 | 所有后期奖励、装备及掉落全集 | TC-BOSS-005-01；TC-BOSS-005-02；TC-INTEGRATION-001-01；TC-INTEGRATION-002-01；TC-INTEGRATION-003-01；TC-INTEGRATION-004-01；TC-INTEGRATION-005-01；TC-INTEGRATION-006-01；TC-INTEGRATION-007-01；TC-INTEGRATION-008-01；TC-INTEGRATION-009-01；TC-INTEGRATION-010-01；TC-INTEGRATION-017-01 | RQ-009；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| BOSS-007 | Boss多解机制 | 在I对应现有基础内容中验证：用不同普通构筑应对同一Boss，记录前摇、弱点和窗口 | 沿用I基础行为并核对II数据，不扩成整项全部后期形态 | 按StageRequirementMapping保留III以后深化，不将完整后期内容提前列为Alpha要求 | TC-BOSS-007-01 | RQ-009；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| BOSS-008 | 多来源Boss承担阶段职责 | 已确认I挑战来源能承担职责，不筛具体Mod | 已确认II挑战来源职责，不强改第三方机制 | 全部十阶Boss适配与原创内容 | TC-BOSS-008-01 | RQ-009；RQ-013；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |
| BOSS-010 | 阶段目标挑战奖励衔接 | I目标、挑战、有效奖励与衔接 | II到下一阶的边界说明，不要求开发III内容 | III–X与终局全路径实际可达性 | TC-BOSS-010-01；TC-INTEGRATION-016-01 | RQ-009；RQ-010；尚无已实现游戏环境与执行证据；未确认内容须先补齐 |

## 候选验收开始前的条件

先准备对应参数、内容与已实现环境，确认候选范围及样本，才可执行当期用例。RQ-001/002/003/004/005/006/009等按适用子集影响精确结算与可达性，不能以覆盖率或无环图代替这些内容。数值不全不阻碍本轮设计条件草案，但阻碍实际运行通过判定。未执行用例0条通过，全部仍未执行。

## P05-08范围调整追溯

资料版本V1.3｜P05-08范围基线候选｜2026-12-16 09:19:52 +08:00｜GDD V1.0/功能V1.1/验收NFR V1.2原件保持

原91行保留为分析输入而非全部实现承诺。当前主类与子范围见[Alpha01Scope](Alpha01Scope.md)；247 TC/48 NFR全部适用分类见[Alpha01AcceptanceBaseline](Alpha01AcceptanceBaseline.md)。其中9项体验转A3，RITUAL-011自由仪式构筑转后续A5；它不改变经验转化/突破仪式，不删除原需求或TC。原长期用例不能全部成为Alpha通过条件。
