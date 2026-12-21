# 网络/线程/编解码最终证据卡

架构V1.0候选｜2026-12-18T15:34:08+08:00｜P09最终资料待审，实际运行均未执行。

| 证据 | 版本/AS | 可支持的结论 | 限制/P10 |
| --- | --- | --- | --- |
| Payload协议 | 1.21.1官方AS101/102；固定提交AS107/108/110/111 | RegisterPayloadHandlersEvent/CustomPacketPayload/StreamCodec；Registrar默认MAIN，可显式NETWORK；PLAY与CONFIGURATION/方向分别注册 | MAIN不等所有底层解码在业务线程；错误方向/阶段/类隔离与实际发行须验证 |
| 线程回交 | 固定提交AS109；官方AS101 | IPayloadContext.player仅PLAY；enqueueWork在NETWORK调度到主线程、MAIN直接执行；需会话/域修订重验 | 接口描述自动guard与文档异常提示有差异，业务明确catch/诊断，不靠未来兜底猜成功 |
| 长度与堆分配 | AS101/102 | 文档有clientbound1MiB/serverbound小于32KiB平台上界；列表/嵌套/分片仍需项目自身解码预算 | 不把平台上界当项目阈值；trusted tag不用于不可信客户端任意数据，不截永久经验余额 |
| 平台Tick | 固定提交AS112 | ServerTickEvent.Pre/Post及hasTime可核，支持宿主调度入口 | hasTime非足够性能预算保证；分域活跃队列和时长阈值需测 |
| GameTest/Attachments | 本轮AS104/105失败；原AS035等成功资料 | 保留已有版本原型方向/测试层次；失败访问仅记缺口 | 目标Gradle插件/精确API/坏档保全/复制及启动仍P10，不宣称安装通过 |



官方文档与固定源码只证明读取到的API基元，实际目标发行差集、客户端/独立服类加载和线上语义仍待测试。源码和声明不得升级E3/E4运行证据；本轮无Java执行。
