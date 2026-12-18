# 遗体、饰品与背包死亡恢复专项

P08 V0.6第七批补充｜2026-12-17T17:57:52+08:00｜仅P08-17/18静态调查；保留V0.6历史基线，未下载/安装/锁版/运行

遗体（Corpse）：MOD-128 / MR-125 / neoforge-1.21.1-1.1.22。同版gradle.properties为1.21.1-1.1.22/corelib2.1.11，build.gradle显示shade并重定位到de.maxhenkel.corpse.corelib；目标实际内嵌字节/条款未下载检查。corelib DeathEvents在LOWEST收集LivingDrops并将未匹配原版栏位的物品放入additionalItems；源码证据只支持收集路径，不保证其他Mod先后顺序、所有额外栏捕获或原槽恢复。

| 对象 | 已读取线索 | 当前边界/缺口 |
| --- | --- | --- |
| 原版物品/护甲/副手 | corelib Death从player inventory分栏收集，Corpse接管并创建实体 | 原版栏位恢复需实际日志验证；keepInventory交互未测 |
| Curios | 死亡时若Curios确实产出LivingDrops，可落入additionalItems | 这不等于Curios物品原槽恢复；保留物/灵魂绑定/事件优先级须核 |
| Cosmetic Armor外观栏 | 可能独立控制死亡掉落/保留 | 没有可靠目标特定原位恢复证据；只外观、不参与属性收益 |
| SBP物品本身 | 普通ItemStack可被收集 | 其中内容UUID引用不能等同所有内容都在同一个ItemStack |
| 背包内部/嵌套 | BackpackStorage使用主世界DataStorage，需内容/升级/UUID联合恢复 | 同时备份玩家/世界/尸体与背包数据；嵌套/扩容/卸载恢复未测 |
| 任务物品/突破凭证 | 不可当普通不可重领消耗品随意销毁/复制 | 没有已开发特定物品，先列验证对象，不擅自创造保留规则 |
| 跨维度/虚空/流体 | 作者宣称尸体防掉虚空/烧毁等保护 | 目标自定义维度卸载/移除、安全位置/可访问性需实测 |
| 多人/权限 | Corpse服务端owner访问相关配置已读取 | 配置取值未定，检查非本人/OP/并发领取及消息重放 |
| 永久RPG成长 | 不属于尸体物品库存 | 死亡后RPG经验/等级/知识保留规则原样，不擅定原版XP损失 |
| 重启/恢复/重复取回 | corelib保存死亡记录、Corpse保存实体/附加库存 | 多时间点回档/断线/容器已满/双人操作均需防丢防复制 |

Corpse作为用户主方向，GraveStone备用，不同时开启两套接管死亡流程。MV-056/057/064/066覆盖以上对象；全部未执行。证据：MS-796;MS-837;MS-869;MS-870;MS-871;MS-884;MS-904；MS-934;MS-936；MS-898。
