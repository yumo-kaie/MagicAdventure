# P10-B1 运行补证 20261221_095721

P10-B1 三端工程验证通过，待 ChatGPT 审核及负责人批准。Minecraft 1.21.1、NeoForge 21.1.262、MagicAdventure 0.1.0-dev 一致。开发端和 Prism 均完成单人探针与保存退出，Prism 数值退出码未取得。独立服已正常停止，端口已释放。PV-001 已执行，验收状态仍为 NotAccepted。

用户明确接受 EULA 后，仅将 runs/server/eula.txt 设为 true。实测监听 127.0.0.1:25585，正版验证开启，Query 和 RCON 关闭。首次控制台输入未生效，向隔离服单独发送 Ctrl+C 后保存了全部维度，Gradle 返回 1。第二次使用临时输入转发脚本，服务端确认 dedicated=true，探针成功，save-all 和 stop 均有回执，全部维度保存，退出码 0。未改项目构建配置。

复现时在 MagicAdventureMod 下运行 gradlew.bat runServer --offline -I ../Evidence/stdin.gradle，待启动完成后依次输入 magicadventure_probe、save-all、stop。

等待审核，不进入 B2。

## 历史快照

# P10-B1 运行补证 20261221_095303

开发端和 Prism 均通过注册、公共初始化、集成服、探针及保存退出检查。独立服待用户明确接受 EULA，无法核对三端运行版本。本轮仅补充 P10-B1 运行证据。基线、构建和工程测试已获有条件通过。PV-001 部分执行，尚未整体验收。

ClientRunVerification

原 PID 32328 已结束，旧记录 Running 已失效，退出码未知。确认无活动客户端后重启 runClient。用户截图与 09:47:05 探针日志一致。09:47:18 保存所有维度，09:47:47 关闭，09:47:48 Gradle 退出码 0。使用 Prism 缓存补齐资源，按索引 17 核对 3890/3890 个 SHA1。

运行日志摘录如下。

入口有日志记录。

公共初始化有日志记录。

集成服有日志记录。

探针有日志记录。

世界保存有日志记录。

客户端关闭请求有日志记录。

PrismInstanceVerification

09:43:32 通过 Prism 12.0.0 --launch MagicAdventure-Dev-1.21.1 启动。启动器下载资源出现 QNetworkReply::TimeoutError。补齐 23 个缺失对象后重新校验 3890/3890 个资源通过。用户截图与实例日志相符。探针、全维度保存、Stopping! 和游戏进程结束均已核实。日志无 ERROR/FATAL。未取得游戏数值退出码。保留日志原始时间。运行版本 MC 1.21.1 和 NeoForge 21.1.262。重新复制的唯一测试 JAR 与源文件 SHA256 相同，均为 9fe056a907d7ad621b8536c925159fe5ff1703488a3abae3684aa5057945595f。

运行日志摘录如下。

入口有日志记录。

公共初始化有日志记录。

集成服有日志记录。

探针有日志记录。

世界保存有日志记录。

客户端关闭请求有日志记录。

DedicatedServerVerification

仅核对配置 127.0.0.1:25585，online-mode=true，RCON/Query 关闭。未收到 EULA 明确接受，保持 false，启动、探针、save-all 和 stop 未执行。

未取得游戏运行证据。

等待审核，不进入 B2。

## 历史快照

# 项目当前实际状态

2026-12-21T09:33:50+08:00

GDD V1.2、需求V1.5、架构正式V1.0。P09已获本轮负责人最终验收；P10-B1执行交付待ChatGPT审核。193FR/88Alpha/270TC/48NFR不变，39ADR35Accepted/4VR。

| 项目 | 实际状态 |
| --- | --- |
| 正式基线发布 | 已执行/静态验证；本轮用户明确批准 |
| 最小工程创建 | 已执行 |
| Wrapper版本 | 执行通过：9.2.1 / Java21.0.13.1 |
| 编译、资源、测试、JAR | 执行通过 |
| 受控失败传播 | 已验证非零退出 |
| 开发客户端加载 | 未证实 |
| 开发客户端世界 | 需要用户操作/未证实入世界及探针 |
| 开发客户端正常退出 | 未证实正常退出 |
| 独立服务端 | 需要用户EULA确认，未验证运行 |
| Prism隔离实例 | 配置已建立；运行证据见PrismInstanceVerification.md |
| 270 TC /48 NFR/71 MV | 均未执行 |
| PV001 | 仅本表已证明子范围；未宣告整体通过 |
| 其他30 PV | NotExecuted |

当前阻塞及待确认：继续保留RQ-001～021及AD/AMS/AR/TR未闭项。具体突破路线、Boss/材料/概率、物品本人掉落/交易限制、最终100级余池、跨对象恢复等未定或需PV；不因本轮最小工程关闭。原创代码正式许可待负责人确认。服务端EULA尚待明确答复（若已完成见DedicatedServerVerification）。客户端/Prism图形交互证据缺口按各专题记录；未自动推进B2。

最近正式报告：09_AIReports/P10/P10-B1_ArchitecturePublicationAndEngineering_20261221_093350.md。下一步等待本轮审核及必要用户运行操作，不自动进入P10-B2。
