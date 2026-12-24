---
title: omega-next v2 交付说明：头像 · 赚钱引擎 · 小队群聊 · OpenSky 借鉴 · 插件全包 · 依赖台账
---

> 日期 2026-12-24。状态：**代码 + 效果图待审，主人批准前不打包、不编译进包**。
> 编译验证（Hark 沙箱）：主源码 53 个 Kotlin 文件 5,224 行。kotlinc 2.1.0 + Compose 插件，对 android-35 和真实依赖 jar 全量编译 0 错误；JUnit 32 个用例全部通过（原 18 个 + 新 14 个）。
> 没有跑 Gradle/AGP 打包，也**没有上真机**。下面凡写“真能跑”的，指的是代码路径完整、已编译、纯逻辑有单测；真机结论以 InstaBox 验收为准。

# 1. 智能体头像（主人审核反馈）

**形象“流光核”**：一颗圆润 glossy 的光核球体。

- 底色是偏心径向渐变，丁香紫 → 紫罗兰 → 深夜紫。
- 球内有一条青蓝/粉紫的流动光带（屏幕混合），左上角柔和高光，底部有反光，边缘一圈 1px 上冷下暖的描边。
- 不做脸、眼睛、机器人部件、包子褶皱/平底或卡通表情。

**实现**：100% Compose Canvas 矢量绘制（`design/OmegaAvatar.kt`），**不是图片资源**。

- 任意尺寸都锐利，没有解码开销。
- 颜色取自 OmegaPalette，换皮肤自动跟随。

**尺寸分三档**：

- Micro（≤20dp）：只画渐变和描边，胶囊、列表里不会糊。
- Small（≤40dp）：再加高光。
- Full（>40dp）：再加光带、波纹和光晕。

**状态动效**（`rememberInfiniteTransition`；系统开了“移除动画”就全部静止）：

| 状态 | 动效 |
|---|---|
| 待机 | 呼吸光晕，2.4s 一个周期 |
| 聆听 | 3 圈同心波纹向外扩，1.8s，错相 |
| 思考 | 光带 2.4s 转一圈 |
| 播报 | 光晕亮度和大小跟随真实播报电平（TtsPlayer 输出 dB，120ms 平滑） |
| 工作（操控中） | 光带 6s 转一圈，叠加呼吸 |
| 让出（小布占麦）/ 等待 | 降饱和，静止 |
| 离线 / 失败 | 降饱和，透明度 0.6 |

**用在哪**：

- 对话首页：顶部胶囊 26dp；智能体消息头 24dp；过程卡头 22dp。
- 语音状态胶囊：18dp。
- 语音主视觉：96dp。
- 虚拟屏：胶囊 16dp；展开卡 28dp；多窗 chips 14dp。
- 后台任务卡：22dp。
- 我的页头部：64dp。
- 小队成员：40 / 28 / 24 / 20dp。

小队成员是同一造型，只换色相：小欧（丁香紫）、寻（青）、行（琥珀）、校（薄荷）。

# 2. 赚钱引擎

**1）原先有没有**：没有。1.0.8 源码里只有钱包页的“充值 / 提现”文案（`mikova/wallet/WalletScreenKt`），没有任何赚钱逻辑；patch53 v1 里也没有。这次是新增。

**2）补了什么**：

| 模块 | 文件 | 内容 |
|---|---|---|
| 机会发现 | earn/EarnEngine.kt `EarnPrompts.discover` | 开放式提示词，不给路线；把已验证路线（优先放大）和已淘汰路线（带原因，不再重复提）喂给模型 |
| 五问评估 | earn/EarnModels.kt `FiveQ` + `EarnLogic.evaluate`，提示词 `EarnPrompts.fiveQ` | 每问都要有依据，查不到就按最坏打分。不能提现直接淘汰；违规或封号风险直接淘汰。分三档：直接做 / 小成本实验 / 淘汰 |
| 实验管理 | `Experiment` + `EarnPrompts.experiment` + `EarnLogic.shouldKill` | 零成本优先、有预算上限、有截止时间。到期没到账、提现被拒、超预算，就停掉换路 |
| 台账 | `EarnStore`（filesDir/earn/ledger.jsonl，只追加） | 记投入、账面（不计入已赚）、提现申请、到账、被拒、失败原因 |
| 复盘进化 | `EarnPrompts.retro` | 只看真实到账；产出“放大哪条、停哪条、下一轮开几个、一句可复用的经验” |
| 大目标算账 | `EarnLogic.goalMath` + `pace` | 算出目标、已提现、占比、缺口、剩余天数、所需日均、净收益；按缺口和已验证日均决定同时开几个实验、多久复盘一次 |
| 收款入口 | `EarnStore.savePayout` | 主人自填，本机加密（AccountKeyVault）；模型只看到脱敏标签 |
| 分工 | 复用小队 | 寻负责发现，小欧负责五问评估和派实验，行负责执行实验，校负责记账、核验到账、复盘 |
| 界面 | earn/ui/EarnUi.kt | 效果图 14（赚钱目标）、15（机会五问） |

**3）模型怎么自主发现**：

- 提示词只给方法和约束（零成本优先、单账号、不泄露私人信息、能提现到主人入口），不给任何平台或路线清单。
- 每个机会必须写清钱从哪来、谁付、怎么到账，并附依据链接或条款原文。
- 淘汰过的机会带原因回灌给模型，避免反复提。
- 流程：发现 → 五问 → 小实验 → 首次提现 → 复盘，然后放大或换路，循环。

**4）怎么判定“真实赚钱”**：只有 `WITHDRAW_ARRIVED` 计入已赚。写入前 `EarnLogic.verifyArrival` 必须通过：

- 能对上一笔提现申请；
- 金额一致（允许平台手续费不超过 5%）；
- 到账时间晚于申请；
- 有收款端凭证（到账通知摘要或账单截图，只存本机）；
- 同一笔申请不能重复入账。

账面和积分单列显示，标“不计入”。

**关于“随机节奏”**：我没有写为了躲平台风控而做的随机化或“伪装人类”节奏。实验节奏只由目标缺口、实验结果和平台公开的频次限额决定。原因很直接：单账号一旦被封，账号和收益一起归零。五问里封号风险高的机会也直接淘汰。

**5）真机验收**：见第 8 节 E 组。

# 3. 小队群聊编排（借鉴 AgentUp）

**借了 AgentUp 的什么**（MorvanZhou/agentup，MIT，桌面 TS 应用；只借思路，不搬代码）：

- 一间房只有一个执掌者：主人的话只到协调者，由协调者拆活、派单、收口，成员不抢答。
- 派活 = 工作单：成员看不到整间群的记录，只看协调者写进单子的说明，加上依赖单的产出摘要。这样上下文隔离，也省 token。
- 同一成员同时只挂一张进行中的单；催促或补充 = 往这张单里插话，不另开一摊。
- 文件放群共享目录，成品所有人可见。
- 停止 = 取消名下所有进行中的单；之后迟到的结果不叫醒成员，也不写进汇总。
- 需要主人拍板的事，单子停在“等待”，协调者不代答。
- 协调者可以配强模型，成员配便宜模型。

**用的现成组件/模式**：Kotlin 协程（SupervisorJob、每单一个子协程）、StateFlow 驱动 UI、宿主现有 AgentLoop（作为成员执行器）、现有确认卡、VirtualWindowManager 多开。

**自己写的部分**：

- `TeamLogic`：DAG 校验（重复、缺失依赖、成环）、派单（依赖全部完成才派，一人一单，按技能匹配）、选人、失败重试和换人、下游级联取消、epoch 丢弃迟到结果、成员状态推导。
- `Orchestrator`：调度泵、隔离上下文构建、插话、主人答复、停止、汇总。

**代码级编排设计**：

| 环节 | 做法 |
|---|---|
| 任务拆分 | 协调者按 `planPrompt` 输出 JSON 计划，字段为 id / title / brief / needs / dependsOn / acceptance → `validatePlan`；不合法就退化为单人执行 |
| 并行调度 | `pump()`：凡依赖全部完成、状态为待派的单，按“空闲 + 技能匹配”派出；同一人只挂一张单；并行上限 = 成员数（最多 4） |
| 依赖等待 | 依赖没完成的单不派，过程卡显示“等上游「X」” |
| 结果汇总 | 全部进入终态后，协调者按 `summaryPrompt` 给出一句结论，再逐单列出谁做的、证据文件、失败原因 |
| 失败重试 / 换人 | 一张单最多试 3 次，同一人最多 2 次。顺序：先换没试过且技能匹配的成员 → 再由协调者兜底 → 最后原成员再试。仍失败则判 FAILED，下游全部 CANCELLED |
| 上下文共享与隔离 | 成员只拿到自己的单子说明、验收标准、上游产出摘要和共享目录路径；整间群记录只有协调者看得到 |
| 主人确认 | 成员返回 NeedsUser → 单子进 WAITING_USER → 群里 @主人 → 主人回答后插进这张单，继续执行 |
| 与过程卡配合 | 每人一行：谁、哪张单、当前步骤、进度、卡在哪。单人任务时就是原来的过程卡 |
| 与虚拟屏配合 | PHONE 类工作单各开一块虚拟屏，按“成员 + 单号”分区；胶囊和多窗 chips 上显示成员头像 |

**默认小队**（4 人，含协调者）：小欧（协调）、寻（调研/浏览器）、行（操控手机/网页/代码）、校（核验/台账）。

# 4. OpenSky 借鉴（saadkamal/opensky，MIT）

**借了什么**：

- **语音时序**：本地转写，命中精确命令就本地执行、零模型调用（OpenSky 实测“scroll down”266ms）。落到 `screen/LocalCommands`，覆盖“向下滚动、返回、回桌面、截图”。另外“说停就停”和“打断”并进现有的双工状态机。
- **屏幕理解**：
  - 先查控件树，能定位就不发截图；
  - 控件编号（OpenSky 的 show numbers / click 2），执行前对同一编号再校验一次；
  - 截图按需发；
  - 历史只保留最近 4 步原文，更早的压成一句摘要。
- **动作有限集**：
  - 动作只来自结构化调用，共 11 种：Tap / LongPress / Type / Scroll / Back / Home / OpenApp / Wait / Expect / Screenshot；
  - 每个动作都做参数校验；
  - 点到支付、购买、下单、转账、发送、发布、删除、注销、提现类按钮前先给主人确认；
  - Expect 断言防止重放时跳步；
  - 失败重试 1 次；目标变了就重新观察；每步给出撤回提示。
- **权限编排**：仿 OpenSky 的设置向导（先试麦克风，再开电脑需要的权限，设置页里逐项显示谁被允许）。顺序是通知 → 麦克风 → 后台 → 悬浮窗 → 无障碍 → 使用情况；缺哪项只降级那一项功能。

**舍弃的桌面做法**：

- 全局快捷键、多显示器选择、蓝色虚拟鼠标；
- xdotool 和系统级输入注入；
- Electron 叠加层；
- “Live conversation 持续把屏幕和麦克风推到云端”：手机上费电、费流量，隐私风险也大；
- 自动更新器、桌面 Whisper 和 1.9GB 本地视觉模型（手机上用 sherpa 加云端或本地按需视觉）。

**隐私**：

- 密码框、敏感页的可编辑框，以及像手机号、身份证、银行卡号这样的数字串，在控件文字里一律替换成 [已隐藏]。
- 需要发截图时，先在本地缩放到长边 1080，再给这些区域打黑块。默认只发控件树文本。

**文件**：`screen/ScreenContext.kt`、`screen/ActionSet.kt`（ActionValidator / ActionRunner / LocalCommands）、`screen/PermissionPlan.kt`；效果图 18（权限编排）。

**与群聊、过程卡、虚拟屏的配合**：

- 行（以及接手的成员）执行 PHONE 类单时走 ActionRunner。
- 每步的 ActionRecord 同时写进这张单的进度（过程卡显示）和虚拟屏标题。
- 需要确认的动作变成该单的 NeedsUser。

# 5. 插件全包

| 插件 | 现在写了什么 | 真能跑 / 接口 | 还缺 |
|---|---|---|---|
| DSH 插件 | `plugins/DshPluginDriver`：起子进程（宿主给 proot+node 命令）→ ping 握手 → status 等就绪（phase=failed 或 missing 非空即报错）→ tools.list → tools.execute → shutdown，超时后强杀。协议字段已对照 1.0.8 `assets/mibot/dsh-host/host.mjs` 逐个核过（返回 `{ok, output, images[]}`，images 是沙箱路径） | 驱动代码完整、已编译；宿主 node 环境已核：Alpine 3.21 源里 nodejs 是 22.23.5，满足 host 要求的 ≥22.12 | 宿主侧要提供 `DshLaunchSpec` 和路径映射（H-PLUG-1）；首次需要联网 `apk add nodejs`（约 17MB，离线包缓存是可选项）；需真机验证 |
| Chrome DevTools MCP | `mcp/RemoteMcpClient`（Streamable HTTP + Bearer + 会话过期自动重握手）、`ToolRegistry`（动态注册、分 6 组、风险分级）、`McpUi`（结果卡和截图全屏）、`RemoteMcpConfigStore`（每个插件一份加密配置）；`RemoteMcpPluginDriver` 接入插件管理器 | 客户端完整、已编译 | 云端 HTTPS 端点和鉴权由皖皖实现；与 v1 接口清单对齐联调 |
| Simular box | `BuiltinCatalog.SIMULAR_BOX`：远程 MCP，默认地址 `https://mcp.box.simular.ai/mcp`，个人密钥按 secret 字段填 | 复用 RemoteMcp 驱动，配置即用 | 第三方云服务，是否收费以其官网为准，**默认不启用**；需要主人自己有账号和密钥 |
| 插件市场 / 生命周期 | `PluginModels`（清单、状态机、权限、兼容校验、熔断）+ `PluginManager`（安装 / 启用授权 / 启动 / 调用 / 停用 / 恢复 / 卸载）+ `PluginUi`（列表、授权弹窗） | 状态机和策略有单测；管理器已编译 | 在线插件源（远程目录 JSON）还没做，目前只有内置目录和本地安装包；DSH 安装包解压沿用宿主 DshHostManager |

**借鉴 Simular box 插件的路子**（simular-ai/box-plugin，Hermes 的 Agent Plugins v1 格式）：

- 插件 = 声明式清单（plugin.json）+ 连接描述（mcp.json：远程地址加 Bearer 头）+ 技能说明（SKILL.md）。
- 插件本身不写代码、不存凭据；凭据由宿主设置页按 secret 字段收，再注入请求头。
- omega 的 `PluginManifest` 就是 plugin.json 的超集，所以远程 MCP 类插件零代码，填地址加令牌即可用。

**失败隔离**：

- DSH 插件跑在独立子进程，崩了只是子进程退出，所有在等的调用立即失败，不会卡住主 App。
- 每次调用有超时（调用 120s，启动 45s）。
- 60s 内崩 3 次进入“已隔离”，不再自动拉起，需要手动恢复。

**权限**：

- 敏感权限不授权，只摘掉对应的工具（例如不授权就没有 upload_file），插件照常可用。
- 卸载会删文件和密钥，属于不可逆操作，先确认。

**防“装完点不开”**：安装前先校验 id、semver、宿主 kit 版本、https，装不上就当场说原因，不让装。

# 6. 依赖台账（逐项“存在 + 能加载”）

| 依赖 | 坐标 / 来源 | 版本 | 用途 | 状态 | 验证方式 | 许可证 |
|---|---|---|---|---|---|---|
| sherpa-onnx | GitHub Release AAR | 1.13.8 | 唤醒 / 识别 / 播报 / VAD | **已补**（实包缺 jni.so） | 下载后 SHA256 = 633c2432…；`unzip -l` 见 arm64 下 4 个 .so；classes.jar 里能找到 KeywordSpotter / OnlineRecognizer / OfflineTts / Vad / SileroVadModelConfig；Java 侧只 loadLibrary("sherpa-onnx-jni") | Apache-2.0 |
| **ORT 冲突** | 实包 libonnxruntime.so 1.20.0 vs sherpa 自带 1.28.2 | — | — | **已修（更正 v1 方案）** | 用 pyelftools 读 ELF：RealtimeCutVad 的 verneed 要求 VERS_1.20.0；sherpa-jni 要求 VERS_1.28.2；1.28.2 的 verdef 里只有 VERS_1.28.2。v1 写的“pickFirst 统一成 1.28.2”会让旧 VAD 加载失败。现改为 patchelf 把 sherpa 的 ORT 改名为 libonnxruntime_sherpa.so，并把 sherpa 三个 .so 的 NEEDED/verneed 指过去。改后复查：NEEDED 和 verneed 都正确，LOAD 段对齐 16K/64K，满足 Android 15 的 16KB 页要求 | MIT（ORT） |
| AAR 引用方式 | next/build.gradle.kts | — | — | **已修** | AGP 不允许 library 模块直接依赖本地 .aar，改为 classes.jar + jniLibs（由 fetch-sherpa.sh 生成） | — |
| KWS 模型 | kws-models/…wenetspeech-3.3M-2024-01-01 | — | 唤醒 | 已补 | HTTP 200，32,654,866 B，SHA256 已核；解包后 5.27MB | Apache-2.0 |
| ASR 模型 | asr-models/…streaming-zipformer-zh-14M-2023-02-23 | — | 流式识别 | **替代**（1.0.8 标 50MB，实际是 511MB 的双语包） | HTTP 200，74,004,050 B；解包后 29.5MB | Apache-2.0 |
| TTS 模型 | tts-models/vits-icefall-zh-aishell3 | — | 播报 | **替代**（1.0.8 地址 vits-zh-aishell3-icefall 今天复测仍是 404） | HTTP 200，31,559,701 B | Apache-2.0 |
| Silero VAD | assets/voice/vad/silero_vad.onnx | v4 | VAD | 已有（随包） | 643,854 B，SHA256 9e2449e1… | MIT |
| FOREGROUND_SERVICE_MICROPHONE | next Manifest | — | 息屏唤醒 | **已补** | 合并后的清单里有；服务声明 microphone\|mediaPlayback | — |
| FOREGROUND_SERVICE_SPECIAL_USE / DATA_SYNC / SYSTEM_ALERT_WINDOW / PACKAGE_USAGE_STATS / POST_NOTIFICATIONS / WAKE_LOCK / REQUEST_IGNORE_BATTERY_OPTIMIZATIONS | next Manifest | — | 长任务 / 下载 / 胶囊 / 前台判定 / 通知 / 保活 | 已补或已有 | 清单逐项核过 | — |
| Compose BOM | androidx.compose:compose-bom | 2025.09.00 | UI | 已有（与实包同版本） | Google Maven 能解析到 POM；全量编译通过 | Apache-2.0 |
| Haze | dev.chrisbanes.haze:haze | 1.6.10 | 毛玻璃 | 已补 | Maven Central 能解析；它的 POM 依赖 ui/foundation 1.8.0 和 activity 1.10.1（会被宿主 1.9.1 覆盖，activity 1.10.1 要求 compileSdk 35，满足） | Apache-2.0 |
| AppAuth | net.openid:appauth | 0.11.1 | OAuth PKCE | 已补 | 能解析；编译通过 | Apache-2.0 |
| androidx.browser | androidx.browser:browser | 1.8.0 | Custom Tabs | 已补 | 能解析 | Apache-2.0 |
| WorkManager | androidx.work:work-runtime-ktx | 2.9.1 | 下载 / 探活 / 续跑 | 已有 | 能解析；编译通过 | Apache-2.0 |
| webkit | androidx.webkit:webkit | 1.12.1 | 多号 Profile | 已有 | 能解析；代码里用到的 ProfileStore 类存在 | Apache-2.0 |
| okhttp / okio | com.squareup.okhttp3:okhttp | 4.12.0 | 下载 / MCP | 已有 | 能解析 | Apache-2.0 |
| commons-compress | org.apache.commons:commons-compress | 1.27.1 | tar.bz2 解包 | 已补 | 能解析；会传递拉入 commons-io / lang3 / codec | Apache-2.0 |
| core-ktx | androidx.core:core-ktx | 1.13.1 | ContextCompat | **已补**（v1 漏写，改为显式声明） | 能解析 | Apache-2.0 |
| lifecycle / savedstate / coroutines | 见 libs.versions.toml | 2.8.7 / 1.2.1 / 1.9.0 | 服务、协程 | 已有 | 能解析 | Apache-2.0 |
| security-crypto | androidx.security:security-crypto | — | — | **已删** | 代码里没有用到，属于死依赖 | — |
| Node（DSH 宿主） | Alpine v3.21 main：nodejs | 22.23.5-r0 | 跑 DSH 插件 | 已有（在线 apk） | 查 APKINDEX 得到版本和全部 so 依赖；满足 ≥22.12；minirootfs 3.21.3 下载地址 200 | MIT（node） |
| DSH host kit | assets/mibot/dsh-host | 1.2.0（kit 3） | 插件宿主 | 已有 | package.json 和 host.mjs 方法表已核 | GPL-3.0-only（随宿主分发，注意合规） |
| AGP / Kotlin 插件 | com.android.library / kotlin.android / kotlin.plugin.compose | 8.7.3 / 2.1.0 / 2.1.0 | 构建 | 已核 | Plugin Portal 和 Google Maven 都能解析 | Apache-2.0 |
| **仍缺** | — | — | — | — | ① patched52 实包里有没有 sherpa .so 要皖皖 `unzip -l` 确认；② patchelf 改名后的 .so 要真机 dlopen 验证（V-DEP-1）；③ DSH 离线 nodejs apk 缓存（可选） | — |

# 7. 皖皖同步学习：我查依赖的方法

1. **先拿实物，不信文档**：直接解实包（jadx 加 `unzip -l`）。版本看 META-INF/*.version 和 Kotlin 元数据 mv，so 看 lib/<abi>/。
2. **每个下载地址都实测**：`curl -sIL` 看 200/404 和 content-length；下载后算 SHA256，再写进脚本。不写“约 50MB”这种没测过的数。
3. **验证类和符号真的存在**：
   - Java/Kotlin：解出 classes.jar，用 `unzip -l` 搜类名；
   - native：用 pyelftools 读 DT_NEEDED / SONAME / verneed / verdef / LOAD 段对齐。ORT 冲突就是这一步查出来的。
4. **验证能编译**：kotlinc（与实包同版本 2.1.0）+ Compose 插件 + android-35 android.jar + 真实依赖 jar 做全量编译；纯逻辑写 JUnit。脚本是 `scripts/typecheck-setup.sh`，不需要 Gradle。
5. **验证坐标能解析**：对 Google Maven / Maven Central / Plugin Portal 请求 POM；顺手看 POM 里的传递依赖有没有冲突版本。
6. **选替代的顺序**：已在包里的同版本 → 官方或大厂成熟开源（看许可证、最近发布、对宿主版本的要求）→ 自己写。凡是要付费、要换核心版本、或者许可证不兼容的，都不选。
7. **最后一定上真机**：“存在、能加载”的最终证据是真机 logcat 里 dlopen 和类加载没有报错。沙箱结论只算前置证据。

# 8. 新增真机验收项（叠加到 v1 清单）

**头像**

- [ ] A-1 七种状态录屏
- [ ] A-2 14/16dp 在胶囊里能辨认
- [ ] A-3 播报时光晕随声音起伏
- [ ] A-4 开“移除动画”后头像静止
- [ ] A-5 换皮肤后头像色调跟随

**小队**

- [ ] T-1 并行真跑：两张无依赖的单在 10 秒内同时变成“工作中”，进度各自推进（录屏）
- [ ] T-2 依赖：下游在上游完成前一直显示“等上游”
- [ ] T-3 失败换人：让“行”的单失败一次，过程卡显示换人，新成员真的执行
- [ ] T-4 主人确认：等待中的单在主人点确认后继续
- [ ] T-5 停止：所有进行中的单取消；之后迟到的结果不出现在汇总里
- [ ] T-6 汇总真出结果：一句结论加逐单证据，证据文件在共享目录里能打开
- [ ] T-7 两个 PHONE 单各占一块虚拟屏，胶囊和 chips 上显示对应成员头像

**赚钱**

- [ ] E-1 主人设目标 → 目标卡的数字与台账一致
- [ ] E-2 模型给出至少 3 个机会，每个都有五问和依据；不能提现的被自动淘汰
- [ ] E-3 涉及花钱、填收款信息、发起提现时，全部先问主人
- [ ] E-4 一笔真实提现：申请 → 收款端到账凭证 → verifyArrival 通过 → 已提现数增加；金额对不上的被拒
- [ ] E-5 账面和积分不计入已提现
- [ ] E-6 实验到期未到账时自动停掉，并写明原因
- [ ] E-7 复盘输出“放大 / 停 / 下一轮”
- [ ] E-8 `adb logcat` 和导出的数据里搜不到收款明文

**OpenSky 部分**

- [ ] O-1 说“向下滚动”：本地执行，不产生模型调用（看日志）
- [ ] O-2 发给模型的上下文里，密码框和手机号显示为 [已隐藏]
- [ ] O-3 需要截图时，敏感区域已打黑块
- [ ] O-4 点“提交订单 / 发送”类按钮前弹出确认
- [ ] O-5 页面刷新导致目标变化时，不会点错，而是重新观察
- [ ] O-6 权限页 6 项状态与系统设置一致；拒绝无障碍后对话、云浏览器、插件仍然可用

**插件**

- [ ] P-1 真安装：安装内置云浏览器，并安装一个 DSH 示例插件包
- [ ] P-2 真启停：启用 → 运行中（显示真实工具数）→ 停用 → 进程退出（`ps` 看不到 node 子进程）
- [ ] P-3 真调用、真返回：DSH 工具返回文本（带图的工具显示图片）；MCP 的 take_screenshot 返回截图
- [ ] P-4 权限拒绝降级：不授权上传文件 → upload_file 不出现，其余工具照常
- [ ] P-5 失败隔离：kill 插件进程，Omega 不崩，插件自动重启；1 分钟内崩 3 次显示“已隔离”，点“恢复”后可再用
- [ ] P-6 不兼容的包安装前被拦下，并给出原因
- [ ] P-7 卸载前先确认；卸载后插件目录和密钥都已删除
- [ ] P-8 Simular box 默认不启用；主人自填密钥后能列出工具

**依赖**

- [ ] V-DEP-1 真机 logcat：libsherpa-onnx-jni.so 和 libonnxruntime_sherpa.so 加载成功，同时旧 VoiceActivityDetector（ORT 1.20.0）仍能工作
- [ ] V-DEP-2 Android 15 的 16KB 页设备上能装、能运行
- [ ] V-DEP-3 首次安装 DSH：在线 `apk add nodejs` 成功，`node -v` ≥ 22.12
- [ ] V-DEP-4 Gradle 构建无重复类、无 .so 冲突（`./gradlew :app:mergeDebugNativeLibs`）
