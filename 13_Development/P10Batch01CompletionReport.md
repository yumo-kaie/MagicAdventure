# P10-B1 独立服与三端验证

## 1. 任务

P10-B1 独立服补证

## 2. 时间

dedicated_server 2026-12-21T09:54:53.490084+08:00 → 2026-12-21T09:56:03.546545+08:00 exit=1 至 2026-12-21T09:57:21.707993+08:00

## 3. 范围

仅本地独立服和三端核对

## 4. 读取

三端验证文档、运行日志、工程收据、服务器配置、PV 矩阵、上轮报告

## 5. 文件变更

更新独立服验证、工程结果、隔离配置快照、PV 矩阵、完成报告、交接及审核包。新增 stdin.gradle 与本报告。原件见 09_AIReports\Archives\BeforeRuntime_20261221_095721

## 6. 实际完成

P10-B1 三端工程验证通过，待 ChatGPT 审核及负责人批准。Minecraft 1.21.1、NeoForge 21.1.262、MagicAdventure 0.1.0-dev 一致。开发端和 Prism 均完成单人探针与保存退出，Prism 数值退出码未取得。独立服已正常停止，端口已释放。PV-001 已执行，验收状态仍为 NotAccepted。

## 7. 数量

沿用 193 FR、88 Alpha、270 TC、48 NFR

## 8. 领域

{'CORE': 7, 'PLAYER': 5, 'ATTR': 8, 'LEVEL': 7, 'RITUAL': 12, 'ELEMENT': 12, 'CLASS': 8, 'SKILL': 6, 'MAGIC': 7, 'SPELL': 18, 'RESEARCH': 15, 'CURSE': 13, 'CONTRACT': 15, 'COMBAT': 10, 'EQUIP': 9, 'WORLD': 20, 'BOSS': 10, 'MULTI': 11}

## 9. 设计状态

{'Confirmed': 159, 'Pending': 12, 'Proposed': 16, 'Deferred': 6}

## 10. 优先级

{'P0（建议）': 37, 'P1（建议）': 98, 'P2（建议）': 18, 'P3（建议）': 34, 'P4（建议）': 6}

## 11. 依赖

沿用基线依赖核验，本轮未改依赖。离线运行成功。

## 12. 编号

31 PV 仅更新 PV-001 执行字段，其余 30 未执行。

## 13. 文档一致性

三端日志版本一致，工程收据与独立服报告一致。

## 14. 冲突

未发现新增设计冲突。

## 15. 待确认

EULA 已确认。P10-B1 最终验收待审。

## 16. 未完成

未执行多人联机及玩法测试。ADR-004/005/007/008 仍需验证。

## 17. 问题与处理

用户明确接受 EULA 后，仅将 runs/server/eula.txt 设为 true。实测监听 127.0.0.1:25585，正版验证开启，Query 和 RCON 关闭。首次控制台输入未生效，向隔离服单独发送 Ctrl+C 后保存了全部维度，Gradle 返回 1。第二次使用临时输入转发脚本，服务端确认 dedicated=true，探针成功，save-all 和 stop 均有回执，全部维度保存，退出码 0。未改项目构建配置。

复现时在 MagicAdventureMod 下运行 gradlew.bat runServer --offline -I ../Evidence/stdin.gradle，待启动完成后依次输入 magicadventure_probe、save-all、stop。

## 18. 建议

等待审核，不进入 P10-B2。

