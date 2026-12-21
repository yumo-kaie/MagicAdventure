# 工程基础测试及业务测试边界

2026-12-18T16:44:55+08:00｜P10-B1，仅最小工程；后续业务未授权。

JUnit Jupiter5.11.4接入Gradle test。两项正常工程断言检查已展开元数据、类文件Java21及入口不引用客户端专用类；第三项受控失败夹具在普通test中跳过。verifyFailureSignal专门启用该夹具，预期Gradle非零退出；之后再次执行正向test/build恢复绿色基线。实际执行结果以BuildVerificationReport和Evidence收据为准。

runGameTestServer配置只是官方GameTest接入方向，本轮没有编写/执行业务GameTest。270条正式玩法TC、48项NFR及71MV均未执行；工程JUnit不替代这些记录。PV001只记录实际证明子范围，其余30PV保持NotExecuted。PV016/024依赖015，PV022依赖015+019，后续按依赖交错而非死按批次执行。
