# P08第二批静态检查记录

P08调查资料V0.2｜2026-12-16 17:52:58 +08:00｜GDD V1.1/需求V1.4/技术V0.4/归属V0.2保持｜P08-04～06

本文件仅静态文档/字段/ZIP/Git检查，不是游戏/原型运行报告。

草稿独立校验结果：

```json
{
  "result": "PASS",
  "mode": "staged",
  "matrix_dimensions": [
    [
      56,
      46
    ],
    [
      52,
      24
    ],
    [
      55,
      12
    ],
    [
      29,
      12
    ]
  ],
  "original_rows_and_source_ids_preserved": true,
  "requirements": 193,
  "ordinary_alpha": 88,
  "external_dependency_rows": 9,
  "required_registered_dependency_graph": "acyclic；只检查已登记边，不代表CF/未知依赖完整闭包已核",
  "new_release_vs_api": "25个Modrinth文件元数据/哈希一致；4个CF文件页字段来源可追溯，无哈希不填",
  "source_access_new": {
    "Failed": 24,
    "Success": 70,
    "WebReadable": 15
  },
  "no_runtime_tests": true,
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
  },
  "dependency_types": {
    "required": 34,
    "optional": 13,
    "DescriptionRequired": 2,
    "SourceBranchRequired": 1,
    "SourceEmbedded": 2,
    "SourceNonTargetRequired": 2,
    "DescriptionIntegrationRequired": 1
  },
  "new_modid_unknown": 27
}
```

落盘、Git与ZIP结果补充如下；不将未执行验证记通过。

## 落盘及审核包实检

时间：2026-12-16T17:59:59.562431+08:00

| 检查 | 实际结果与边界 |
| --- | --- |
| 四CSV磁盘回读 | 56×46 / 52×24 / 55×12 / 29×12，BOM/CRLF；原行逐字段不变 |
| 编号/引用/依赖 | 193功能保持；稳定MOD/MR/MD/MX/MS有效；已登记必需图无环；9外部/嵌入/非目标记录不当作闭包已满足 |
| 正式基线 | 原08需求/Alpha/测试/NFR、10技术、11归属等未改文件哈希与执行前一致；原P05/P06/P07最终ZIP保持 |
| Latest同步 | 与最新时间戳P08Batch2正式汇总逐字节一致 |
| Git | main/HEAD/index字节和空暂存保持；原用户非目标文件不变；忽略规则探针按预期 |
| 旧包 | 179文件旧P08已原字节归档，SHA-256 6e6805ad2c8c3f8d001d39c8d4cb078fbc7f7256deb3f70937d1caaae82aeb16 |
| 新包首轮实检 | 192个唯一相对路径，CRC无错误，各条目与磁盘逐字节一致；无.git/凭据/JAR/嵌套ZIP |
| 最终复核 | 本记录和清单生成后再次打包并重复CRC/路径/磁盘比对；最终ZIP SHA写入PackageManifest.md.zip.sha256（包外）及交付结果，避免哈希循环 |
| 缺失项 | 本轮要求的文档/矩阵/报告/安全Git摘要无缺失；未取得API/CF依赖/ModID/文件哈希列为证据缺口，未下载/未运行不是已完成的测试产物 |
| 验证限制 | 没有游戏/原型/性能/独立服/多人运行；MV/PV/TC/NFR状态不升级 |

原始磁盘字段核查：

```json
{
  "result": "PASS",
  "mode": "disk",
  "matrix_dimensions": [
    [
      56,
      46
    ],
    [
      52,
      24
    ],
    [
      55,
      12
    ],
    [
      29,
      12
    ]
  ],
  "original_rows_and_source_ids_preserved": true,
  "requirements": 193,
  "ordinary_alpha": 88,
  "external_dependency_rows": 9,
  "required_registered_dependency_graph": "acyclic；只检查已登记边，不代表CF/未知依赖完整闭包已核",
  "new_release_vs_api": "25个Modrinth文件元数据/哈希一致；4个CF文件页字段来源可追溯，无哈希不填",
  "source_access_new": {
    "Failed": 24,
    "Success": 70,
    "WebReadable": 15
  },
  "no_runtime_tests": true,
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
  },
  "dependency_types": {
    "required": 34,
    "optional": 13,
    "DescriptionRequired": 2,
    "SourceBranchRequired": 1,
    "SourceEmbedded": 2,
    "SourceNonTargetRequired": 2,
    "DescriptionIntegrationRequired": 1
  },
  "new_modid_unknown": 27
}
```

## 最终复核补记

2026-12-16T18:02:16.984262+08:00：新前置库Features已补为中文功能说明；四CSV回读、旧行/引用、UTF-8 BOM/CRLF、原179快照非目标文件、追加文档旧内容前缀、21原件归档及旧包、Latest逐字节副本、Git HEAD/分支/index与空暂存均复核通过。实际变更12份入包新文件、21份更新；另1份包外SHA旁置文件。所有原正式基线未改。Git最终58未暂存修改/289未跟踪含既有状态与归档；未执行Git提交或推送。

本次复核只检查文档与字节，不执行游戏/原型。最终清单及ZIP在此补记写入后重建并验证192条目CRC/唯一性/逐字节；ZIP自身哈希仅旁置，不循环写入包内。
