# 候选工程与包结构

架构研究V0.1｜2026-12-18T11:30:21+08:00｜GDD V1.1 /需求V1.4｜仅P09-01～04，候选架构待审核，未工程/代码/原型/运行

已确认玩法仍以GDD V1.1、正式AD和需求V1.4为准；本文件的接口、模块和载体是架构建议。未定曲线/公式/MP/成本/职业/死亡掉落参数不赋任意默认值；不创建工程、不写Java/原型、不运行游戏、不锁具体NeoForge发行。

推荐候选为一个主发行的Gradle工程、内部按域组织。以下只有文档中的目录草案，本轮没有创建src/Gradle工程，不填写最终ModID、包名或发布坐标。

```text
<future-project>/
  src/main/java/<approved-base-package>/
    shared/ definitions/ profile/
    growth/ attributes/ mana/ elements/ spells/ research/
    classes/ equipment/ combat/ challenges/ rituals/ world/ special/
    application/ network/ platform/neoforge/ compat/<optional-provider>/
    client/                 # 物理客户端加载隔离
    diagnostics/
  src/main/resources/
    META-INF/               # 目标NeoForge声明，最终ID待确认
    assets/<approved-namespace>/
    data/<approved-namespace>/
  src/generated/resources/  # 数据生成候选输出，与手写输入分开
  src/test/java/            # 纯值/端口单元测试候选
  <approved-gametest-source-set>/ # 目标插件配置先核，不假造现成源集
  docs/                     # 工程级维护指引；设计权威继续本项目目录
```

资源ID先定义逻辑稳定键，不把中文显示名当键；未批准namespace以占位符表达。assets供表现，data供数据包定义；动态数据条目不必一条一静态注册表。兼容类只在检测目标Mod/版本且运行端允许时加载，公共类型不引用可选JAR；开发/GameTest依赖不得无意进入正式产物。

单元测试应尽量接纯Java值/受控端口；需要注册/世界/实体的测试由GameTest或独立服承担。是否将纯库或兼容器拆为Gradle子项目属于ADR-001后续权衡，不是本轮锁定。构建工具/Wrapper/JDK发行具体版本未选择或安装。
