# P09第一批实际静态核验

2026-12-18T11:45:21+08:00

此记录只验证文档模型/CSV/文件/审核包，不是Java/游戏/原型运行。

| 检查 | 实际结果与限制 |
| --- | --- |
| 基线 | 193FR/88Alpha/48NFR/270TC，156候选/82主集合/63第三方Alpha建议，31TR/31PV/71MV；62输入文件存在且与原SHA一致 |
| CSV | ADR12×13，AM22×18，AMD97×9，AT193×21，PDD21×17；UTF8 BOM/CRLF及Artifact Tool回读一致 |
| 编号与引用 | 新命名空间无旧记录冲突；AM/AMD/ADR/PDD唯一；FR/PV/TR/TC/NFR引用存在，P07IM主辅/第三方/配置职责逐条一致 |
| 依赖/视图 | 97有向边、22节点无环/无自引用/重复边/无效端点；模块依赖及被依赖字段逆向一致；七视图的模块97边与CSV精确相同 |
| 数据所有权 | 21PDD每条恰一个有效所有者且名称唯一；字段语义经人工架构审查，静态检查不证明实现不会越权 |
| 193/88覆盖 | 每个FR恰一个主责，88Alpha标记与正式主记录精确一致；无候选升级或延期变Confirmed |
| ADR | 8 Proposed/4 ValidationRequired；Accepted0，实际验证均未执行 |
| 风险/验证 | 10AR Open，14AV引用已有PV；未增加/关闭原TR/MRK/PV或改执行状态 |
| 来源 | 43请求，24 Success/19 Failed；固定分支提交部分源码复查；失败不作正面证据，仍无最终发行API/运行证明 |
| 旧文件 | 所有非本轮旧文件SHA保持，7旧活动/管理文件复制后核验再更新；P08旧ZIP/历史事实原字节保留 |
| 报告 | 五正式报告各18项；LatestReport与历史综合报告及P09Batch01CompletionReport全文相同 |
| 包首次实检 | {"time": "2026-12-18T11:45:21+08:00", "entries": 223, "CRC": "PASS", "unique_paths": "PASS", "disk_bytes": "PASS", "credential_patterns": "PASS", "excluded_content": "PASS"} |
| 包最终处理 | 本记录/清单写入后再次打包，重复CRC/唯一性/磁盘字节核验；终检时刻及ZIP SHA在包外SHA文件 |
| 未完成 | 工程、Java/原型/游戏/独立服/性能/迁移实际验证全部未执行；P09-05/P10未执行 |


## Git前后安全摘要

| 检查 | 执行前 | 执行后 |
| --- | --- | --- |
| 分支 | main | main |
| HEAD | 9bea49c9702e8f7fc4ec041e070e940635ceec12 | 9bea49c9702e8f7fc4ec041e070e940635ceec12 |
| 索引SHA | 364a502c032ccf2f1660b22039fff3a0c0da2933c08c64dfb0c5b58abfccf246 | 364a502c032ccf2f1660b22039fff3a0c0da2933c08c64dfb0c5b58abfccf246 |
| 工作区 | 干净 | {" M": 7, "??": 47} |
| 暂存区 | 空 | 空 |
| 远程 | 仅名称 origin | 名称相同，不输出URL/凭据 |


未stage/commit/push/reset/clean/切分支或本项目fetch；远程只记录名称。完整路径见ReadAndChangeIndex。逻辑无环不等Java模块/类加载已验证，P08静态验收也不代表游戏已通过。
