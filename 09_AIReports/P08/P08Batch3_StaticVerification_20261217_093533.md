# P08第三批静态检查记录

P08调查资料V0.3｜2026-12-17 09:31:16 +08:00｜仅P08-07～09｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持

只检查资料/字节和Git，不是游戏或原型验证。草稿矩阵静态检查：

```json
{
  "result": "PASS",
  "mode": "draft",
  "matrices": [
    [
      78,
      46
    ],
    [
      75,
      24
    ],
    [
      70,
      12
    ],
    [
      43,
      12
    ]
  ],
  "functional_requirements": 193,
  "ordinary_alpha": 88,
  "old_release_dependency_compatibility_and_sources": "原52/55/29/226逐记录不变",
  "old_catalog_changes": "仅MOD-033/035/049/054授权关联字段；其他旧行逐字段不变",
  "new_target_releases_verified": 23,
  "new_target_projects": 21,
  "embedded_bindings": "MR-074 Accessories beta.48 / MR-075 Cumulus2.0.7；原项目不重复",
  "all_candidate_ids_and_references": "有效，无自引用或重复项目",
  "required_embedded_registered_graph": "无环；仅已登记范围，不证明完整闭包或联合版本兼容",
  "external_or_non_candidate_rows": 10,
  "new_source_access": {
    "Success": 60,
    "Failed": 19,
    "WebReadable": 17,
    "WebFailed": 2
  },
  "risk_count": 34,
  "validation_scenarios": 30,
  "msq_count": 19,
  "no_runtime_tests": true,
  "gitignore_unchanged": true,
  "formal_sources_and_wrapper_not_ignored": true,
  "fr_domains": {
    "CORE：核心基础": 7,
    "PLAYER：玩家管理": 5,
    "ATTR：属性系统": 8,
    "LEVEL：等级系统": 7,
    "RITUAL：仪式系统": 12,
    "ELEMENT：元素系统": 12,
    "CLASS：职业系统": 8,
    "SKILL：技能系统": 6,
    "MAGIC：魔力系统": 7,
    "SPELL：法术系统": 18,
    "RESEARCH：研究系统": 15,
    "CURSE：诅咒系统": 13,
    "CONTRACT：契约与禁忌魔法": 15,
    "COMBAT：战斗系统": 10,
    "EQUIP：装备系统": 9,
    "WORLD：世界与探索": 20,
    "BOSS：Boss与阶段突破": 10,
    "MULTI：多人系统": 11
  },
  "fr_states": {
    "Confirmed": 159,
    "Pending": 12,
    "Proposed": 16,
    "Deferred": 6
  },
  "fr_priorities": {
    "P0（建议）": 37,
    "P1（建议）": 98,
    "P2（建议）": 18,
    "P3（建议）": 34,
    "P4（建议）": 6
  }
}
```

最终磁盘/包/保护结果如下；未执行运行测试不记通过。

## 磁盘与审核包实际复核

2026-12-17T09:37:12.929901+08:00

| 检查 | 实际结果与限制 |
| --- | --- |
| 四CSV | 78×46/75×24/70×12/43×12，UTF-8 BOM/CRLF与文本回读通过 |
| 旧编号/记录 | 旧56项目ID保持，52MR/55MD/29MX及226来源原行/对象逐字段不变；4原Catalog行只补授权关联字段 |
| 新文件/引用 | 13新文档/19更新，MOD/MR/MD/MX/MS唯一有效；功能引用、选定文件摘要及三类分类集合一致 |
| 精确embedded | MR-074 Accessories beta.48、MR-075 Cumulus2.0.7匹配API文件/哈希；不是外置升级决定 |
| 依赖 | 已登记required/embedded图无环/无自引；10条外部/未独立登记目标，NS/CF/最低范围等缺口保留，不称闭包完整 |
| 正式基线与旧包 | 193功能/88Alpha、270TC/48NFR、31TR/31PV/原归属与设计文件哈希保持；旧P05/P06/P07最终ZIP不改 |
| Git保护 | HEAD/分支/index字节/空暂存与开始一致；AGENTS/.gitignore不改；初始所有非目标文件哈希保持 |
| Latest | 与最新时间戳第三批汇总完整逐字节一致 |
| 归档 | 19原件（含旧SHA）及192文件旧P08包原字节保存，档案清单可核 |
| 新版首轮包 | 205唯一相对条目，CRC无错；全部内容与磁盘逐字节一致；无.git/凭据/JAR/嵌套历史ZIP |
| 最终包 | 本记录与PackageManifest更新后再次打包并重复CRC/条目/磁盘及204条清单哈希检查；包外SHA保存最终ZIP哈希，不写入ZIP内部造成循环 |
| 必需文件缺失 | 无；未核ModID/资源键/CF或NS依赖/许可/API作为证据缺口，未生成运行日志因为未做运行 |
| 状态界限 | 34MRK均Open，30MV/31PV/270TC/48NFR仍未执行；本批仅资料/静态待ChatGPT审核 |

磁盘字段检查：

```json
{
  "result": "PASS",
  "mode": "disk",
  "matrices": [
    [
      78,
      46
    ],
    [
      75,
      24
    ],
    [
      70,
      12
    ],
    [
      43,
      12
    ]
  ],
  "functional_requirements": 193,
  "ordinary_alpha": 88,
  "old_release_dependency_compatibility_and_sources": "原52/55/29/226逐记录不变",
  "old_catalog_changes": "仅MOD-033/035/049/054授权关联字段；其他旧行逐字段不变",
  "new_target_releases_verified": 23,
  "new_target_projects": 21,
  "embedded_bindings": "MR-074 Accessories beta.48 / MR-075 Cumulus2.0.7；原项目不重复",
  "all_candidate_ids_and_references": "有效，无自引用或重复项目",
  "required_embedded_registered_graph": "无环；仅已登记范围，不证明完整闭包或联合版本兼容",
  "external_or_non_candidate_rows": 10,
  "new_source_access": {
    "Success": 60,
    "Failed": 19,
    "WebReadable": 17,
    "WebFailed": 2
  },
  "risk_count": 34,
  "validation_scenarios": 30,
  "msq_count": 19,
  "no_runtime_tests": true,
  "gitignore_unchanged": true,
  "formal_sources_and_wrapper_not_ignored": true,
  "fr_domains": {
    "CORE：核心基础": 7,
    "PLAYER：玩家管理": 5,
    "ATTR：属性系统": 8,
    "LEVEL：等级系统": 7,
    "RITUAL：仪式系统": 12,
    "ELEMENT：元素系统": 12,
    "CLASS：职业系统": 8,
    "SKILL：技能系统": 6,
    "MAGIC：魔力系统": 7,
    "SPELL：法术系统": 18,
    "RESEARCH：研究系统": 15,
    "CURSE：诅咒系统": 13,
    "CONTRACT：契约与禁忌魔法": 15,
    "COMBAT：战斗系统": 10,
    "EQUIP：装备系统": 9,
    "WORLD：世界与探索": 20,
    "BOSS：Boss与阶段突破": 10,
    "MULTI：多人系统": 11
  },
  "fr_states": {
    "Confirmed": 159,
    "Pending": 12,
    "Proposed": 16,
    "Deferred": 6
  },
  "fr_priorities": {
    "P0（建议）": 37,
    "P1（建议）": 98,
    "P2（建议）": 18,
    "P3（建议）": 34,
    "P4（建议）": 6
  }
}
```
