# Alpha 0.1候选来源与范围边界

P08调查资料V0.1｜2026-12-16 17:18:46 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜仅P08-01～03

P07已由本轮任务附件§2正式批准结束，归属V0.2（含WORLD-008/BOSS-007混合职责）通过静态审核。本轮只执行P08-01～03具体候选资料调查；未批准最终Mod/组合、未安装/下载Mod JAR、未修改Prism实例、未创建工程/安装依赖/编写功能或原型代码、未运行游戏/原型/性能测试。原193需求、88正式Alpha及设计/技术/归属基线不改。31TR未关闭，31PV、270TC、48NFR仍未执行。公开项目/发行/API证据不是本项目运行兼容通过。

通用格挡/闪避/翻滚/招架/近战动作/动画/状态机优先复用；原创RPG、魔法元素伤害、职业技能、战斗状态、魔法防御/位移/反击及永久数据权威保留。无独立体力规则不改，不把第三方默认数值/附魔/技能/架势当项目设计；缺口按既有GAP处理，不自动恢复通用动作自研。

## 与正式88项范围的关系

本文件只列来源候选，绝不把候选数量等同88功能或新增范围。I阶快速过渡/II阶基础研究法术创造保持，不要求所有动作/技能/架势教学，后期连招/全部职业/Boss/300+数量不提前。首个单人版本不以完整M7为门槛，但动作与收益权威不能只信客户端。
| 能力或职责 | 本批候选/边界 | 当前缺口 |
| --- | --- | --- |
| 基础近战与动作承载 | MOD-002重点比较；MOD-001有条件；原版是C基线 | 没有单独动作框架也不能省略已批功能，动作动画不是命中 |
| 普通闪避 | MOD-003与MOD-004互斥主来源；MOD-008有体力/范围条件 | 实际成功闪避语义、资源/窗口及版本组合未验证 |
| 格挡/精准防御/反制 | MOD-005重点比较；MOD-006/010有条件；MOD-007只反射子功能 | 不能把反射当全部近战精准防御，原反制防双结算 |
| 原创法术/属性/职业/永久成长 | 仍原创Mod/原版平台及既有业务工作包承担 | 不因第三方有自带技能/架势/伤害而完成原创需求 |
| 真实前置 | MOD-013/014及JEI/KubeJS等所选文件的库，随采用的来源而定 | 不是全包必装基础库合集 |
| 可选查询/HUD | MOD-015或016查询、MOD-017信息；按用途比较 | 研究/知识可见和私人数据需核，辅助UI非新增硬前置 |
| 开发/诊断 | MOD-018/019/020/021/023/025按用途条件使用 | 不决定架构、不将开发工具等同玩家必需，P08-11未执行 |
| 延期及身份参考 | MOD-011/012/026/027 | 不作为当前Alpha来源，保留可重新调查追溯 |


## 候选索引

| MOD | 展示名（不作身份键） | 平台项目ID | 当前状态 | 目标发行追踪 |
| --- | --- | --- | --- | --- |
| MOD-001 | 史诗战斗（Epic Fight） | Modrinth:vu3NZ5Ma | Conditional | MR-001 |
| MOD-002 | 更好的战斗（Better Combat） | Modrinth:5sy6g3kz | Shortlisted | MR-002 |
| MOD-003 | 战斗翻滚（Combat Roll） | Modrinth:wGKYL7st | Shortlisted | MR-003 |
| MOD-004 | 灵活闪避（Flexible Dodge） | Modrinth:HBbTRMVS | Shortlisted | MR-004 |
| MOD-005 | 盾牌扩展（Shield Expansion） | Modrinth:sjxWxSao | Shortlisted | MR-005 |
| MOD-006 | 盾牌与招架（Shield &amp; Parry） | Modrinth:6rqDqhrb | Conditional | MR-006 |
| MOD-007 | 盾牌弹反（Shield Parry） | CurseForge:293702 | Candidate | MR-007 |
| MOD-008 | 跑酷！（ParCool!） | Modrinth:Fsvx2bdR | Conditional | MR-008 |
| MOD-009 | 官方史诗跑酷兼容（[Official] Epic ParCool） | Modrinth:NfOLe8St | Conditional | MR-009 |
| MOD-010 | 盾牌弹反（Shield Parry） | Modrinth:L8Q2k01z | Conditional | MR-010 |
| MOD-011 | 盾牌招架（Shield Parry） | Modrinth:tQ6QcxFQ | Deferred | 无已核目标发行 |
| MOD-012 | 史诗战斗跑酷兼容旧版（Epic Compat: ParCool） | Modrinth:2hNqxmi2 | Deferred | 无已核目标发行 |
| MOD-013 | Cloth Config API（配置界面库） | Modrinth:9s6osm5g | Candidate | MR-011 |
| MOD-014 | 玩家动画库（playerAnimator） | Modrinth:gedNE4y2 | Candidate | MR-012 |
| MOD-015 | JEI物品配方查询（Just Enough Items (JEI)） | Modrinth:u6dRKJwZ | Candidate | MR-013 |
| MOD-016 | EMI物品配方查询（EMI） | Modrinth:fRiHVvU7 | Candidate | MR-014 |
| MOD-017 | 玉信息显示（Jade 🔍） | Modrinth:nvQzSEkH | Candidate | MR-015 |
| MOD-018 | KubeJS（脚本与整合开发工具；只在采用配置/脚本路线时条件使用） | Modrinth:umyGl7zF | Conditional | MR-016 |
| MOD-019 | ProbeJS（KubeJS开发辅助与类型信息/提示生成） | Modrinth:JJNYRb4B | Conditional | MR-017 |
| MOD-020 | spark（性能/线程及内存诊断候选） | Modrinth:l6YH9Als | Candidate | MR-018 |
| MOD-021 | 配置菜单（Configured） | CurseForge:457570 | Conditional | MR-019 |
| MOD-022 | MezzConfig（轻量配置库） | Modrinth:7tEfOcA7 | Candidate | MR-020 |
| MOD-023 | Mezz配置界面（MezzConfigGUI） | Modrinth:BOHUKqOz | Candidate | MR-021 |
| MOD-024 | Rhino（供Mod使用的Rhino JavaScript引擎分支） | Modrinth:sk9knFPE | Candidate | MR-022 |
| MOD-025 | 高级提示增强（Better Advanced Tooltips） | Modrinth:iHLDc0eo | Candidate | MR-023 |
| MOD-026 | Mining Master（只核Shield Expansion目标文件列出的可选Mining Master身份；不开展其装备内容筛选） | Modrinth:Xu8V0UlK | Deferred | 无已核目标发行 |
| MOD-027 | Configured（Jack的同名Configured：服务端细粒度规则项目） | Modrinth:HlpEBg3R | Deferred | 无已核目标发行 |



