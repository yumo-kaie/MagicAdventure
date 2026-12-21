# 七类架构视图

架构研究V0.1｜2026-12-18T11:30:21+08:00｜GDD V1.1 /需求V1.4｜仅P09-01～04，候选架构待审核，未工程/代码/原型/运行

所有图为建议，不代表已经创建工程。逻辑模块图由97条AMD逐条生成；条件/开发边的具体作用以CSV为准，图上不能解读成独立服无条件加载客户端。协作者追踪不增加AMD边。

## 1 系统上下文

```mermaid
flowchart LR
  Player["玩家：单人或合作"] --> Client["客户端输入与显示"]
  Client --> Server["逻辑服务端：原创业务权威"]
  Server --> Save["玩家/世界/物品持久化"]
  Vanilla["Minecraft/NeoForge"] --> Server
  Third["第三方内容和动作"] --> Adapter["可选兼容事实翻译"]
  Adapter --> Server
```

## 2 逻辑模块（箭头表示使用/装配依赖）

```mermaid
flowchart TD
  AM001["AM-001 公共值类型与端口契约"]
  AM002["AM-002 定义与规则快照"]
  AM003["AM-003 玩家档案与持久化端口"]
  AM004["AM-004 等级成长"]
  AM005["AM-005 属性计算与分配"]
  AM006["AM-006 魔力资源"]
  AM007["AM-007 元素与反应"]
  AM008["AM-008 法术定义与执行"]
  AM009["AM-009 研究与知识"]
  AM010["AM-010 职业与技能"]
  AM011["AM-011 装备与物品语义"]
  AM012["AM-012 战斗与伤害"]
  AM013["AM-013 挑战资格与奖励事实"]
  AM014["AM-014 仪式与阶段突破"]
  AM015["AM-015 世界与环境"]
  AM016["AM-016 诅咒契约禁忌扩展"]
  AM017["AM-017 业务用例与一致性协调"]
  AM018["AM-018 网络入口与只读投影"]
  AM019["AM-019 客户端界面与表现"]
  AM020["AM-020 NeoForge平台与装配"]
  AM021["AM-021 第三方可选兼容"]
  AM022["AM-022 测试与诊断"]
  AM002 --> AM001
  AM003 --> AM001
  AM003 --> AM002
  AM004 --> AM001
  AM004 --> AM002
  AM004 --> AM003
  AM005 --> AM001
  AM005 --> AM002
  AM005 --> AM003
  AM005 --> AM004
  AM006 --> AM001
  AM006 --> AM002
  AM006 --> AM003
  AM006 --> AM005
  AM007 --> AM001
  AM007 --> AM002
  AM007 --> AM003
  AM007 --> AM005
  AM008 --> AM001
  AM008 --> AM002
  AM008 --> AM003
  AM008 --> AM006
  AM008 --> AM007
  AM009 --> AM001
  AM009 --> AM002
  AM009 --> AM003
  AM010 --> AM001
  AM010 --> AM002
  AM010 --> AM003
  AM010 --> AM005
  AM010 --> AM009
  AM011 --> AM001
  AM011 --> AM002
  AM011 --> AM003
  AM011 --> AM005
  AM012 --> AM001
  AM012 --> AM002
  AM012 --> AM005
  AM012 --> AM006
  AM012 --> AM007
  AM012 --> AM008
  AM012 --> AM010
  AM012 --> AM011
  AM013 --> AM001
  AM013 --> AM002
  AM013 --> AM003
  AM014 --> AM001
  AM014 --> AM002
  AM014 --> AM003
  AM014 --> AM004
  AM014 --> AM006
  AM014 --> AM013
  AM015 --> AM001
  AM015 --> AM002
  AM015 --> AM003
  AM016 --> AM001
  AM016 --> AM002
  AM016 --> AM003
  AM016 --> AM006
  AM016 --> AM007
  AM016 --> AM008
  AM017 --> AM001
  AM017 --> AM002
  AM017 --> AM003
  AM017 --> AM004
  AM017 --> AM005
  AM017 --> AM006
  AM017 --> AM008
  AM017 --> AM009
  AM017 --> AM010
  AM017 --> AM011
  AM017 --> AM012
  AM017 --> AM013
  AM017 --> AM014
  AM017 --> AM015
  AM017 --> AM016
  AM018 --> AM001
  AM018 --> AM003
  AM018 --> AM017
  AM019 --> AM001
  AM019 --> AM002
  AM020 --> AM001
  AM020 --> AM002
  AM020 --> AM003
  AM020 --> AM017
  AM020 --> AM018
  AM020 --> AM019
  AM020 --> AM021
  AM020 --> AM022
  AM021 --> AM001
  AM021 --> AM012
  AM021 --> AM013
  AM021 --> AM017
  AM022 --> AM001
  AM022 --> AM002
  AM022 --> AM003
  AM022 --> AM017

```

## 3 平台接口

```mermaid
flowchart LR
  Host["AM020 NeoForge宿主"] --> Ports["AM001/003 声明的端口"]
  Host --> App["AM017 用例"]
  App --> Domain["AM004至016 业务域"]
  Domain --> Ports
  Host --> Native["原版XP/库存/世界/保存"]
```

## 4 数据流

```mermaid
flowchart LR
  Intent["客户端或可信外部意图"] --> Gate["身份/权限/修订/加载状态检验"]
  Gate --> Plan["AM017协调域验证生成计划"]
  Plan --> Apply["受控业务与资源变更"]
  Apply --> Persistence["保存与恢复证据；非原子保证"]
  Apply --> Projection["完成后按授权投影"]
  Projection --> UI["客户端显示"]
```

## 5 客户端与服务端

```mermaid
flowchart LR
  Input["客户端：按键/菜单"] --> C2S["意图而非结果"]
  C2S --> Authority["服务端：验证/规则/数据"]
  Authority --> S2C["过滤的快照/修订"]
  S2C --> Display["客户端：展示/粒子/偏好"]
```

## 6 第三方兼容

```mermaid
flowchart LR
  External["外部类型/事件/版本"] --> Compat["AM021：确认信号并归一化"]
  Compat --> Contract["原创值契约/能力"]
  Contract --> App["AM017用例与AM012战斗"]
  Config["仅配置/内容类Mod"] --> Pack["整合包维护；无需原创专用接口"]
```

## 7 开发及发行环境

```mermaid
flowchart TD
  Dev["ML01最小原创环境：第三方空集"] --> Specific["ML02按需专项/客户端/独立服"]
  Specific --> Alpha["ML03 Alpha第三方联合建议63"]
  Alpha --> Full["ML04完整主候选82：未运行验证"]
  Backup["ML05备用/延期台账，不共装"] --> Specific
```
