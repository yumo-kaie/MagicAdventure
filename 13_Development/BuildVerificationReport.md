# 实际构建及JAR验证

2026-12-21T09:33:50+08:00

| 执行 | 开始 | 完成 | 退出码 | 状态 |
| --- | --- | --- | --- | --- |
| build_proxy | 2026-12-18T16:47:37.365572+08:00 | 2026-12-18T16:47:45.975113+08:00 | 1 | Failed |
| build_proxy_retry | 2026-12-18T16:47:50.972223+08:00 | 2026-12-18T17:05:58.056315+08:00 | 0 | Passed |
| build_retry | 2026-12-18T16:44:58.822829+08:00 | 2026-12-18T16:47:37.024584+08:00 | 1 | Failed |
| dev_client | 2026-12-21T09:33:18.373435+08:00 | 未完成 | — | Running |
| failure_signal | 2026-12-21T09:32:40.744330+08:00 | 2026-12-21T09:32:52.145778+08:00 | 1 | Failed |
| final_build | 2026-12-21T09:33:00.631102+08:00 | 2026-12-21T09:33:09.896559+08:00 | 0 | Passed |
| initial_build | 2026-12-18T16:38:41.955270+08:00 | 2026-12-18T16:40:42.229857+08:00 | 1 | Failed |
| wrapper_version | 2026-12-18T16:34:59.210523+08:00 | 2026-12-18T16:44:11.078169+08:00 | 0 | Passed |

| JAR路径 | 字节 | SHA256 | 类版本 |
| --- | --- | --- | --- |
| 13_Development/MagicAdventureMod/build/libs/magicadventure-0.1.0-dev.jar | 3750 | 9fe056a907d7ad621b8536c925159fe5ff1703488a3abae3684aa5057945595f | 65 |

| 报告 | 总数 | 失败 | 错误 | 跳过 |
| --- | --- | --- | --- | --- |
| build/test-results/test/TEST-dev.magicadventure.EngineeringBaselineTest.xml | 3 | 0 | 0 | 1 |
| build/test-results/verifyFailureSignal/TEST-dev.magicadventure.EngineeringBaselineTest.xml | 1 | 1 | 0 | 0 |

完整参数及脱敏实际日志见Evidence对应execution.json/txt。首次并行构建因Wrapper锁120秒超时；直连依赖挂起后停止本轮拥有的Gradle进程；首次代理命令因PowerShell未引用带点-D参数而拆分失败，随后使用完整引用参数重试。网络代理仅单次进程，不写项目/全局配置。成功编译不等270条玩法测试通过。
