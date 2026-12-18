# P08第八批实际静态检查及Git安全摘要

P08选型资料V0.7｜2026-12-18T09:13:48+08:00｜P08-19/20静态资料；GDD V1.1/需求V1.4保持；未下载JAR、安装、锁版或运行

本记录只证明文档/CSV/声明图/文件/ZIP静态检查，不是游戏启动/功能/性能验证。

| 实际检查 | 结果/限制 |
| --- | --- |
| 磁盘检查时刻 | 2026-12-18T09:30:37.162276+08:00 |
| 结构/引用/旧文件保护断言 | 7207项程序检查通过；数量非游戏测试数 |
| FR/Alpha/TC/NFR | 193/88/270/48，需求关系375及88闭包不变；测试全未执行 |
| CSV主表 | 156×46 /151×24 /149×12 /83×12；US142×20/RSA9×22/AA156×10/ENV847×25；派生156×28/VC151×18 |
| 原编号/引用 | 编号唯一与所引用MOD/MR/MS/FR存在；新失败来源不作肯定证据；旧3失败追溯保留 |
| 图检查 | 当前所选及全登记required/embedded图无环/无自引用；静态主60+22=82；没有真实运行闭包结果 |
| 版本 | 已知部分[21.1.262,21.2)；未知范围/Java/JAR保留；Iris精确覆盖MR105，不改默认MR086；不锁NeoForge |
| 源证据 | 1019个来源；743 Success/237实际Failed类/39可读Web类；27新Success/17新Failed；历史975逐项保持 |
| 真实ModID | 主82中26有可识别登记、56未知；没有宣称全ID/内嵌重复排净 |
| 23基础库 | 当前静态共享库口径；不是已安装或真实最小集 |
| 端隔离 | server组排除已知client-only，但SimplyTooltips required端语义未解决；不声明独立服闭合 |
| 102验证场景 | 71MV+31PV逐项路线；原编号保留，均未执行/未验收；TR31/MRK64未关闭 |
| P09输入 | 62份实际存在且哈希匹配；准备输入，未执行P09 |
| 工作区保护 | 所有非本轮原文件SHA保持；GDD/193FR/88Alpha/NFR/P06/P07不变；修改前44原件+旧ZIP实际归档 |
| 报告同步 | LatestReport/P08CompletionReport与本批历史综合报告字节相同；两专题各18项格式，最终审核报告含19项 |
| 首次ZIP实际检查 | {"checked_at": "2026-12-18T09:30:37+08:00", "entries": 274, "crc": "PASS", "unique_paths": "PASS", "disk_byte_match": "PASS", "credential_pattern_scan": "PASS", "no_jar_git_cache": "PASS"} |
| 最终ZIP | 写本记录/清单后重建并再核全部CRC/唯一性/磁盘字节；最终SHA保存在包外sidecar，清单不自哈希 |
| 新增格式问题 | 无 |
| Git diff --check限制 | 仍有需求文件4项既有EOF空行，原件未改；开始LatestReport旧EOF问题已随更新消失；行尾转换提示不表示实际改写，不全仓宣称格式检查通过 |


## 执行前后Git

| 检查 | 执行前 | 执行后 |
| --- | --- | --- |
| 时间 | 2026-12-17T18:10:43.807843+08:00 | 2026-12-18T09:30:35+08:00 |
| 分支 | main | main |
| HEAD | 6bbcc63efc264abe6030cd9892b98cf061aa13db | 6bbcc63efc264abe6030cd9892b98cf061aa13db |
| 跟踪文件 | 139 | 139 |
| 状态计数 | {" M": 58, "??": 476} | {" M": 58, "??": 532} |
| 暂存区 | 空 | 空 |
| 索引SHA | 5bf09694a70bc69a7fe10640a351945023fa23f96c9a1643027d0c609b0ebef1 | 5bf09694a70bc69a7fe10640a351945023fa23f96c9a1643027d0c609b0ebef1 |
| 远程 | 仅名称 origin | 名称未变，URL/凭据不输出 |
| .gitignore SHA | 924626688b9fcb3273834790114545f1399b5a016187ea2b33c739b8a3eae8d2 | 924626688b9fcb3273834790114545f1399b5a016187ea2b33c739b8a3eae8d2 |


完整路径/实际numstat见同批ReadAndChangeIndex。未stage/commit/push、切分支、reset/clean，未记录远程URL/认证信息。

### 实际残留diff --check输出（既有）

```text
08_Requirements/AcceptanceCriteria.md:7252: new blank line at EOF.
08_Requirements/Alpha01AcceptanceBaseline.md:343: new blank line at EOF.
08_Requirements/Alpha01Scope.md:6604: new blank line at EOF.
08_Requirements/NonFunctionalRequirements.md:1014: new blank line at EOF.
```

未下载/解包/安装任何Mod JAR、未创建游戏实例/开发工程、未执行游戏/原型/服务器/性能测试、未实际修改RS/FTB任务。P08最终验收等待ChatGPT；停止，不进入P09。
