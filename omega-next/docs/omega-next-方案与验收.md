---
title: omega-next（patched53 候选）方案、接口对齐与真机验收清单
---

> 基线：源码仓 dl1991/omega-app 分支 omega-1.0.8-source（jadx 反编译）+ patched52 说明 / 架构梳理 / 依赖清单 / 交Hark详细需求 / UI设计规矩。日期 2026-12-24。
> **状态：代码方案 + 逐页效果图，待皖皖转主人审核。主人批准前不并入包、不出 APK。没测通不称完成。**

# 0. 一页结论

**语音为什么在 OPPO 上用不了（对照 1.0.8 源码查实，四个根因）**

1. 实包 `lib/arm64-v8a` 里没有 `libsherpa-onnx-jni.so`，dex 里也没有 `com.k2fsa.sherpa.onnx.*`。`SherpaJni.load()` 必然失败，`VoiceEngineFactory.build()` 于是回落到 `PlatformVoiceEngine`，也就是 `SpeechRecognizer` + `TextToSpeech`。这两个入口正被小布占着。
2. 聊天麦克风 `OmegaVoice.start()` 首选 `Engine.SYSTEM`（`SpeechRecognizer`），同样撞上小布。
3. `VoiceModelManager.CATALOG` 里的 TTS 地址 `vits-zh-aishell3-icefall.tar.bz2` 实测返回 **404**；ASR 标注约 50MB，实际 bilingual 包是 **511MB**。
4. Manifest 里没有 `FOREGROUND_SERVICE_MICROPHONE`，`AgentForegroundService` 只声明了 `mediaPlayback`。Android 14+ 息屏或切后台时麦克风会被系统静音，唤醒必断。

patched52 的文件差异只有 classes21/22/24 + manifest 版本号 + silero_vad.onnx。**patched52 包里到底有没有 sherpa .so，需要皖皖用 `unzip -l` 确认**（见第 12 节“缺什么”）。

**omega-next 的做法**：语音全部在 App 内完成，走 sherpa 官方 AAR 1.13.8。唤醒用 KWS 3.3M，识别用流式 zipformer 14M，播报用 VITS aishell3，VAD 用 Silero（已随包）。全程不调用任何 `android.speech.*`，不申请助手角色。新的 `OmegaVoiceService` 以 microphone 类型前台服务运行，保证息屏唤醒。被小布占麦时主动让出、自动恢复。

**编译验证（在 Hark 沙箱实做）**：38 个主源码 Kotlin 文件（另 1 个测试文件，合计 3,836 行）。用 kotlinc 2.1.0（与实包元数据 mv=2.1.0 一致），加 Compose 编译插件，对 android-35 android.jar + 真实依赖 jar 做全量编译：**0 错误，产出 287 个 class**。依赖包括 Compose 1.9.1、material3 1.3.2、sherpa 1.13.8 classes.jar、haze 1.6.10、AppAuth 0.11.1、work 2.9.1、webkit 1.12.1、okhttp 4.12.0。纯逻辑 **18 个 JUnit 用例全部通过**。没跑 AGP/Gradle 打包、资源合并和 R8，也**没有上真机**。

# 1. 交付物结构

```
omega-next/
├─ settings.gradle.kts / build.gradle.kts / gradle.properties / gradle/libs.versions.toml   【新增】
├─ scripts/fetch-sherpa.sh                          【新增】拉 sherpa AAR + SHA256 校验
├─ next/build.gradle.kts / consumer-rules.pro       【新增】
├─ next/src/main/AndroidManifest.xml                【新增】合并进宿主：+FOREGROUND_SERVICE_MICROPHONE、OmegaVoiceService
├─ next/src/main/assets/voice/vad/silero_vad.onnx   【新增】643,854 B，MIT，与 patched52 同一文件
├─ next/src/main/res/{drawable,values}              【新增】细线声波/流云体线标、颜色尺寸
├─ next/src/main/java/com/omegabot/next/
│   ├─ design/   OmegaDesign(令牌) ThemeBridge Glass Motion Components StateViews
│   ├─ voice/    VoiceConfig MicArbiter SherpaEngines DuplexStateMachine Listeners TtsPlayer
│   │            AudioFocusPolicy DuplexVoiceController OmegaVoiceService VoiceKeepAlive
│   │            models/{ModelCatalog ModelStore ModelDownloadWorker}  ui/VoiceUi
│   ├─ connect/  ConnectionModels AccountKeyVault TokenBroker WebPartition OAuthHandoff OtpMatcher ProbeScheduler ui/AppConnectionsScreen
│   ├─ vscreen/  CapsuleStateMachine OverlayHost FramePreview ForegroundWatcher VirtualWindowManager ui/CapsuleUi
│   ├─ background/ TaskContinuity
│   └─ mcp/      RemoteBrowserMcp ToolRegistry McpUi
├─ next/src/test/…/LogicTests.kt                    【新增】18 个用例
├─ hooks/挂点清单.md                                 【修改清单】宿主每个挂点：文件 → 改什么 → 调哪个入口
└─ mockups/*.png + build.py                         逐页效果图（10 页）
```

# 2. 双工语音（第一优先，硬约束：不依赖系统语音、避开小布）

## 2.1 管线与时序

```
AudioRecord(16k mono PCM16) ──omega-mic 线程，每帧 32ms/512 样本──► 扇出
   ├─ VadGate      Silero 概率 + 能量门（-50dBFS）；很静时不跑模型
   ├─ WakeWord     sherpa KWS：小欧小欧(:2.0 #0.20) / 皖皖(:1.5 #0.35 + 600ms 停顿二次确认)
   ├─ AsrSession   sherpa 流式识别（omega-asr 单线程解码，不阻塞采集）
   └─ BargeIn      仅 SPEAKING 时开：240ms duck → 750ms 确认打断 → 400ms 内消失则恢复

STANDBY ─唤醒─► LISTENING(切 VOICE_COMMUNICATION + 平台 AEC/NS，提示音) ─端点(静音1.0s+补300ms)─►
THINKING(VoiceBrain → 现有对话链路) ─首句合成完─► SPEAKING(omega-tts-gen 预合成 2 句 → omega-tts-play 写 AudioTrack)
   ─播完─► LISTENING(续聊 8s) ─无声─► STANDBY
任意态 ─小布占麦(isClientSilenced/全零帧)─► YIELDED ─解除─► STANDBY（不自动续对话）
SPEAKING ─失焦(小布/来电要播报)─► 立即停播 → STANDBY
```

代次号 generation：每轮回复 +1，旧代次的 TTS 和 LLM 回调一律丢弃，杜绝串音和重入。

## 2.2 线程模型

| 线程 | 职责 | 优先级 |
|---|---|---|
| omega-mic | `AudioRecord.read` → 转 float → 扇出 VAD/KWS/BargeIn | THREAD_PRIORITY_URGENT_AUDIO |
| omega-asr | 流式解码（单线程 executor） | 默认 |
| omega-tts-gen | sherpa 合成，回调返回 0 即中止 | 默认 |
| omega-tts-play | `AudioTrack.write`，每 20ms 一写，便于打断和估算电平 | 默认 |
| Dispatchers.Default | 状态机派发、LLM 调用 | — |

## 2.3 音频参数

- **AudioRecord**：16000Hz、MONO、PCM_16BIT，缓冲 = max(min, 512×2×8)。待机用 `VOICE_RECOGNITION`（无 AGC/AEC，省电）；对话用 `VOICE_COMMUNICATION`，开 AEC 和 NS，**关 AGC**（AGC 会放大回声）。
- **AudioTrack**：PCM_FLOAT、MONO、采样率取模型值，MODE_STREAM，`USAGE_ASSISTANT` + `CONTENT_TYPE_SPEECH`。只建一次，句间统一 120ms 静音（旧版句间停顿 600ms 以上）。
- **回声/啸叫**：平台 AEC，加 BargeIn 软件回声门（麦克风电平需高于预测回声 6dB，且 Silero ≥0.7），加回声转写丢弃（识别文本与刚播内容 2-gram 重合 >70% 即丢弃）。外放音量过大时建议用户降到 70%（验收 V-DUP-4 标定）。

## 2.4 与小布共存（逐条）

| 冲突点 | 处理 |
|---|---|
| 默认助手角色 | 不申请 ROLE_ASSISTANT，不实现 VoiceInteractionService / RecognitionService / TextToSpeechService |
| 系统识别/播报 | 默认路径完全不调 `SpeechRecognizer` / `TextToSpeech`（H-VOICE-1/3/4） |
| 唤醒词 | 只注册“小欧小欧/皖皖”，不写“小布小布”等别家唤醒词，omega 不响应 |
| 麦克风占用 | 不抢：系统静音我们时（Android 10+ 并发采集规则）检测到即让出，解除后自动恢复待机 |
| 音频焦点 | 采集不申请；播报只申请 `GAIN_TRANSIENT_MAY_DUCK`，失焦立即停，不抢回 |
| 通话中 | MODE_IN_CALL 不播报 |

## 2.5 前台服务、权限、息屏与功耗

- **Manifest 增量**：`FOREGROUND_SERVICE_MICROPHONE`；`OmegaVoiceService` 声明 `foregroundServiceType="microphone|mediaPlayback"`。其余权限（RECORD_AUDIO、FOREGROUND_SERVICE、WAKE_LOCK、POST_NOTIFICATIONS、REQUEST_IGNORE_BATTERY_OPTIMIZATIONS）实包已有。
- **Android 14+ 限制**：麦克风前台服务只能在 App 前台时启动。所以开机不直接开麦，只发“点一下恢复唤醒”通知；进 App 自动恢复。这是系统硬规则，不是缺陷。
- **WakeLock**：只在唤醒开关打开期间持 PARTIAL，10 分钟续一次，关闭立即释放。
- **ColorOS**：电池优化豁免请求，加 ColorOS 耗电管理/自启动页直达（4 个候选，失败回落应用详情页），由用户手动允许。
- **功耗估算**（需真机实测，V-PWR）：KWS 3.3M int8 单线程；静音时每 4 帧才解码一次；VAD 在很静时跳过。目标是息屏待机每小时耗电 ≤3%。

## 2.6 模型下载管理

| 模型 | 包（实测 200） | 大小 | SHA256（实算） | 解包后 |
|---|---|---|---|---|
| 唤醒 KWS | kws-models/sherpa-onnx-kws-zipformer-wenetspeech-3.3M-2024-01-01.tar.bz2 | 32,654,866 | b2f7c896…f7f35f | 约 5MB |
| 识别 ASR | asr-models/sherpa-onnx-streaming-zipformer-zh-14M-2023-02-23.tar.bz2 | 74,004,050 | 2cbd71b6…1cba8b | 29.5MB |
| 播报 TTS | tts-models/vits-icefall-zh-aishell3.tar.bz2 | 31,559,701 | ab468db3…8c6ec1 | 31.2MB（排除 172MB 的 rule.far） |
| VAD | 随包 assets | 643,854 | 9e2449e1…1cbfd6 | — |

- **断点续传**：`.part` + `Range`，206 续写、200 重写；GitHub 302 跳转 OkHttp 自动跟随。
- **校验**：全文件 SHA256 比对，不符删档重下，最多 2 次。
- **解包**：commons-compress 流式解包，防目录穿越，excludeEntries 已对真包逐文件模拟验证。
- **版本**：`filesDir/voice-models/<id>/<version>/`，`current` 指针原子切换，装好后删旧版。
- **调度**：WorkManager（默认仅 Wi-Fi，可选“用流量下载”），前台 dataSync 通知显示进度；完成后广播通知语音服务重建引擎。

# 3. 应用连接

- **数据**：`ServiceAccount`（同服务多号各一行，partition=`acct-<id>`）+ `SessionInfo`。状态八态：LEDGER_ONLY / CONNECTING / VERIFYING / CONNECTED / STALE / EXPIRED / RELOGGING / FAILED。**只有探活通过才算 CONNECTED**，台账有号不算连通。
- **存储**：复用旧台账，`AccountLedger` 接口由宿主包装 `AccountStore` 实现（H-CONN-1），不另起一套。密钥按号加密：每号一把 Keystore AES-256-GCM 密钥，AAD 绑定“号+类型”，删号即删密钥。不用 EncryptedSharedPreferences，因为它已弃用且做不到按号隔离。
- **登录主路**：官方 OAuth 走系统浏览器（Custom Tabs + PKCE，`loginHint` + `prompt=select_account` 防串号），这样就解决了 Google 拒绝内置浏览器的问题。其次是分区 WebView 打开官方登录页、自动填该号凭据。验证码只从主人已连接的邮箱按“收件人 = 该号 + 发件域 = 官方 + 时间窗”取，不跨号。图片/滑块验证码仍交给主人处理。粘贴 Token 只作备选。
- **并发**：`TokenBroker` 每号一把 Mutex 做 single-flight 刷新，提前 2 分钟刷新；401 先强刷重试一次，仍 401 则判 EXPIRED，自动重登（同号串行，最多 3 次，验证码类直接转 FAILED 等人）。
- **探活**：WorkManager 每 30 分钟一次；回前台时补验超过 10 分钟未验证的号；网络或 5xx 不判失效；退避上限 4 小时。
- **网络身份隔离**：每号独立 WebView Profile（androidx.webkit 1.12.1 `ProfileStore` 正式 API）。WebView < 123 时退为串行模式，并在 UI 明说，不假装隔离。
- **安全遗留**：1.0.8 里 `AntigravityOAuthManager` / `GeminiOAuthManager` 硬编码的 Google client secret 应视为已泄露，需要主人去控制台轮换。新代码不放任何 secret。

# 4. 虚拟屏 / 多开

- **状态机 R1–R6**（已单测）：只有真操控才出现；出现时只能是胶囊；只有点胶囊才展开；切到其他 App 全部隐藏；回来只恢复胶囊、不自动展开；全部结束就全部消失；遇到敏感页强制收起并模糊。
- **WindowManager**：TYPE_APPLICATION_OVERLAY。胶囊 WRAP_CONTENT + NOT_FOCUSABLE + NOT_TOUCH_MODAL，其余区域全穿透。展开卡 92%×62%，点卡外收起，**不可聚焦，所以不拦返回键/返回手势**。只用 2 个系统窗，多屏切换在卡内完成，z-order 可控。
- **前台判定**：主路是无障碍 `TYPE_WINDOW_STATE_CHANGED`（只看 displayId=0），兜底是 UsageStats 每秒轮询（只在悬浮层可见时）。
- **真帧**：来自宿主 `MikovaDisplayManager` 的 ImageReader(720×1280) → `VdScreen.frames`。胶囊 1fps、1/8 尺寸；展开 12fps、360×640；不可见时 0fps。连续 6 帧黑屏会显示“画面未输出”并用 screencap 兜底。
- **多开隔离**：每窗带 `partition`，WebView/Cookie 走 WebPartition。虚拟屏里原生 App 的账号隔离依赖系统多用户/应用双开，App 内无法伪造，需按机型确认（缺口 G-4）。
- **版本差异**：8.0+ 只能用 APPLICATION_OVERLAY；`canDrawOverlays` 没授权时只显示“去授权”行，不崩溃；10+ 后台不能启动 Activity，展开和接管都在悬浮层内完成；12+ 不可信触摸规则不影响（可触摸、非全屏）。

# 5. 后台运行

- **前台服务类型**：长任务用 specialUse（H-BG-1），不再用 mediaPlayback 冒充，也不用 dataSync（Android 15 每 24 小时上限 6 小时）。语音用 microphone，下载用 dataSync。
- **断点**：每步原子写 `TaskCheckpoint`。被杀后由 `TaskResumeWorker`（expedited）从 nextStep 续跑，已完成步骤带证据、不重做。
- **进度主动报**：`TaskCheckpoint.report()` 生成“做到哪步、产出几件、还差几步、卡在哪”。
- **合规**：所有保活手段由用户在“后台运行”页主动开启；通知常驻，可一键停止。

# 6. 云浏览器插件（Chrome DevTools MCP）—— 与皖皖云端对齐的接口清单

**omega 侧设计**：配置只有“HTTPS 地址 + Bearer 令牌”，令牌存本机、按设备密钥加密，只写不回显。工具从 tools/list 动态注册，加前缀 `cloud_chrome__` 分组分级。结果卡保留截图。

| 项 | 约定 |
|---|---|
| 传输 | MCP **Streamable HTTP**，单一端点 `POST <url>`（如 `https://<域名>/mcp`）；`DELETE <url>` 关闭会话 |
| 协议版本 | 客户端发 `MCP-Protocol-Version: 2025-06-18`；服务端在 initialize 回实际版本（2025-03-26 也兼容） |
| 鉴权 | `Authorization: Bearer <token>`，**每个请求都校验**；缺失或错误回 401（令牌过期也是 401），不回 200 加错误体 |
| 会话 | initialize 响应头回 `Mcp-Session-Id`，后续请求带上；会话过期回 **404**，客户端会自动重新握手并重试一次 |
| 请求头 | `Content-Type: application/json`；`Accept: application/json, text/event-stream` |
| 响应 | `application/json`（推荐）或 `text/event-stream`（data 行内为 JSON-RPC，按 id 匹配） |
| 方法 | `initialize` → `notifications/initialized` → `tools/list`（支持 nextCursor 分页）→ `tools/call` |
| 工具注解 | 建议服务端透传 `annotations.readOnlyHint / destructiveHint`；有 destructiveHint=true 的工具会先弹确认 |
| 截图格式 | `tools/call` 结果 `content[]` 里 `{"type":"image","data":<base64>,"mimeType":"image/png"/"image/jpeg"/"image/webp"}`；建议 jpeg/webp 质量 80、长边 ≤1600px、单张 ≤1.5MB（手机流量和解码都受益）；**不要用 filePath 回传**（手机拿不到云盘路径） |
| 错误 | JSON-RPC `error{code,message}` 表示协议级错误；工具执行失败返回 `result.isError=true` + text 说明。HTTP：401/403 鉴权、404 会话、429 限流（建议带 Retry-After）、5xx 服务端 |
| 超时 | 客户端 connect 10s / read 90s / 单次调用上限 120s；服务端对 performance trace 类工具建议自限 ≤100s |
| 并发 | 同一会话串行调用；多窗口并行时每窗一个会话（服务端可按会话开独立页面/上下文） |
| 安全 | 只开 HTTPS（固定域名 + 正式证书）；不依赖 Quick Tunnel；令牌可轮换（建议支持同时有效两枚，方便平滑切换）；服务端日志不记 Authorization |
| 环境事实 | 云 Chrome 是空档案，不带手机任何登录态；需要登录的站点在云端走登录流程，或交给主人 |

**工具分级**（只落实主人定的两条规矩）：观察类和交互类直接执行；`upload_file`（会把手机本地文件传出去，属于私人信息出手机）以及服务端标了 destructiveHint 的工具，执行前问一次。

**与宿主的关系**：宿主 `com.mibot.core.cap.mcp.HttpMcpEndpoint` 已经实现 Streamable HTTP，但 `McpResult` 只保留 text，截图会丢。所以这里带一个约 200 行的独立客户端。若皖皖给 McpResult 加上 images 字段，就可以删掉它，直接复用宿主端点（H-MCP-3）。

**风险**：Node 不在包内，所以本插件走 Kotlin 直连，不依赖 DSH Node 宿主，离线首装也能配置。若必须以 DSH 插件形态出现，只在 DSH 清单里登记一个指向本原生实现的条目。

# 7. 全 App UI 精致化：页面与组件清单

**令牌**（`design/OmegaDesign.kt`，按 1.0.8 OmegaSkins.OpenBot 实值）：bg #121212 / surface #1B1B1C / surface2 #242426 / edge #303033 / ink #F5F5F6 / ink2 #9D9DA3 / accent #C9A8F5。间距用 4pt 栅格，圆角沿用 OmegaRadius（10/14/20/24/28/30），描边 0.5dp 发丝线和 1dp 玻璃边。动效只用五种：呼吸光晕 2.4s、弹簧（阻尼 0.82 / 刚度 380）、点按缩放 0.96、顶部滑入 260ms、选中发光 220ms，并尊重系统“移除动画”设置。换皮肤自动跟随（H-UI-1）。

| 页面/组件 | 宿主位置 | 改动 | 效果图 |
|---|---|---|---|
| 对话首页 | OmegaChatHomeKt / OmegaOpenBotKt | 毛玻璃顶栏/底栏、语音胶囊、过程卡精致化 | 01 |
| 底部五页导航 | OmegaNavBarsKt | 细线图标、选中发光、毛玻璃 | 01 |
| 过程卡 | OmegaActivityPanelKt | 任务胶囊/真计时/进度/工具胶囊/终端小窗 | 01 |
| 应用连接 | patched ConnectPanel → AppConnectionsScreen | 列表 + 管理弹窗 | 02 03 |
| 语音设置 | VoiceSettingsScreenKt | 三个新分组 | 04 |
| 语音对话态 | OmegaChatHomeKt | 呼吸光晕、可打断提示 | 05 |
| 功能页 / 虚拟屏 | OmegaDisplaysKt / VdPoolScreenKt | 入口行、胶囊、展开、多开 | 06 07 |
| 后台运行 | 新页 | 任务卡、保活自检 | 08 |
| 我的 | OmegaMeKt | 分组统一、新入口 | 09 |
| 插件 / 云浏览器 | OmegaLibraryPagesKt.OmegaMcpScreen | 配置页、结果卡 | 10 |
| 通用组件 | OmegaComponentsKt / OmegaFormKt | 页眉、分组标题、分组卡、行、药丸、状态点、搜索胶囊、空/载/错三件套 | 全部 |
| 其余页（记忆、技能、人设、计划、主动、口味、自检、外观、引导） | OmegaLibraryPagesKt / OmegaScreensKt / OmegaSetup108Kt / OmegaAppearanceKt | 只换间距、圆角、描边、状态组件，不改布局，不出单独效果图，真机截图对比 | — |

不画团子/包子形象，不加机器人或脸部元素。效果图只取质感和氛围，不照抄参考图的布局和文字。

# 8. 依赖（成熟开源优先，全部免费）

| 用途 | 坐标 | 版本 | 许可证 | 为什么 | 备选 |
|---|---|---|---|---|---|
| 唤醒/识别/播报/VAD | sherpa-onnx Android AAR（GitHub Release） | 1.13.8 | Apache-2.0 | 一个库覆盖 KWS+ASR+TTS+VAD，全离线，中文模型齐 | Vosk（Apache-2.0，无 TTS/KWS）、Picovoice（商用收费，排除） |
| VAD 模型 | silero_vad.onnx | v4（sherpa 发布） | MIT | 已随包 | TEN VAD（许可不适合移动终端分发） |
| KWS/ASR/TTS 模型 | 见 2.6 | — | Apache-2.0 | 已实测地址与哈希 | matcha-icefall-zh-baker + vocos（更好听，+129MB） |
| 毛玻璃 | dev.chrisbanes.haze:haze | 1.6.10 | Apache-2.0 | 真背景模糊，自动降级；1.7+/2.x 需要 Compose 1.12+，与实包冲突 | 自写 RenderEffect（只能模糊自身，做不到背景模糊） |
| OAuth | net.openid:appauth | 0.11.1 | Apache-2.0 | PKCE + Custom Tabs 标准实现 | 手写（不建议） |
| Custom Tabs | androidx.browser:browser | 1.8.0 | Apache-2.0 | AppAuth 依赖 | — |
| WebView 分区 | androidx.webkit:webkit | 1.12.1（实包已有） | Apache-2.0 | ProfileStore 正式 API | 多进程 + setDataDirectorySuffix |
| 后台任务 | androidx.work:work-runtime-ktx | 2.9.1 | Apache-2.0 | 探活、下载、续跑 | — |
| 下载 | com.squareup.okhttp3:okhttp | 4.12.0（实包已有） | Apache-2.0 | Range 续传 | — |
| 解包 | org.apache.commons:commons-compress | 1.27.1 | Apache-2.0 | tar.bz2 流式解包 | — |
| UI | Compose BOM | 2025.09.00（=1.9.1 / m3 1.3.2，与实包一致） | Apache-2.0 | 不引入第二套版本 | — |
| 加密 | Android Keystore（系统） | — | — | 按号密钥 | security-crypto（已弃用） |

**打包注意**：sherpa AAR 自带 ORT 1.28.2，实包里是 ORT 1.20.0，必须统一成 1.28.2（pickFirst），并验证旧的 RealtimeCutVad 仍能加载（V-REG-6）。

# 9. 分阶段落地（每阶段过真机再进下一阶段）

1. **P0 语音根因**（第一优先）：加 sherpa AAR、统一 ORT、Manifest 增量、OmegaVoiceService、ModelCatalog 替换、H-VOICE-1/3 去掉系统路径。验收 V-* 全组 + 小布组。
2. **P1 UI 令牌与组件**：OmegaDesign + ThemeBridge + 毛玻璃顶栏/底栏 + 通用组件。按效果图审批结果逐页落地，**未批准的页面不打包**。
3. **P2 应用连接**：LedgerAdapter、TokenBroker、探活、AppConnectionsScreen、OAuthHandoff（Google 先行）、WebPartition。
4. **P3 虚拟屏/多开**：VirtualWindowManager 挂点 H-VD-1..6、真帧预览、隐藏/恢复规则。
5. **P4 后台**：AgentForegroundService 改 specialUse、断点续跑、进度报。
6. **P5 云浏览器插件**：配置页、工具注册、结果卡，与皖皖云端联调。

# 10. 风险点

| 风险 | 影响 | 缓解 |
|---|---|---|
| 反编译工程不能直接编译 | 挂点需要 smali/源码手接 | omega-next 独立成模块；挂点清单逐条写明 |
| ORT 版本统一 | 旧 VAD .so 可能加载失败 | V-REG-6 真机验证；失败时把旧 VAD 改为 sherpa Silero |
| “皖皖”只有两个音节 | 误报偏高 | 阈值 0.35 + 600ms 停顿确认；验收误报率；必要时只留“小欧小欧” |
| 外放回声 | 自打断 | 平台 AEC + 软件回声门 + 转写丢弃；V-DUP-4 标定 |
| ColorOS 息屏冻结 | 唤醒断 | microphone FGS + WakeLock + 用户白名单；V-PWR 实测 |
| Android 14+ 开机不能开麦 | 重启后需点一下 | 通知引导（系统硬限制） |
| WebView < 123 | 多号不能并行 | 串行兜底并明说 |
| 虚拟屏原生 App 多号 | 依赖系统双开/多用户 | 按机型确认 |
| Haze 在低端机 | 掉帧 | 只给顶栏/底栏/弹窗/胶囊用，列表区不模糊 |
| McpResult 丢图 | 截图回不来 | 独立客户端，或改宿主 |

# 11. 真机验收清单（InstaBox 测试机；每项截图或录屏为证，全部通过才出包）

**语音核心**

- [ ] V-1 安装后 `unzip -l` 可见 lib/arm64-v8a/libsherpa-onnx-jni.so，且语音页不出现“已用系统识别兜底”
- [ ] V-2 模型三件 Wi-Fi 下载完成，大小与 SHA256 一致，解包目录与 2.6 节一致
- [ ] V-3 下载到 50% 时断网，恢复后从断点继续（看进度不归零）；杀进程后重开同样续传
- [ ] V-4 “小欧小欧”唤醒：安静环境 20 次 ≥18 次成功；1 米外正常音量
- [ ] V-5 “皖皖”唤醒：20 次 ≥16 次成功
- [ ] V-6 误报：播放 30 分钟新闻/综艺音频，误唤醒 ≤1 次
- [ ] V-7 识别：说一句 10~20 字中文，尾字不截断（10 句抽检）；8 秒不说话回到待机
- [ ] V-8 播报：首句出声 ≤800ms（从回复文本就绪算起）；句间停顿无明显空白
- [ ] V-TTS-3 数字、日期、电话号码读法正确（无 rule.far 时）

**小布开启状态（硬约束）**

- [ ] X-1 小布唤醒开启，omega 唤醒开启：说“小欧小欧”只有 omega 响应，小布不响应
- [ ] X-2 说“小布小布”只有小布响应；omega 胶囊显示“其他应用正在使用麦克风，已让出”，小布结束后 omega 自动回到待机
- [ ] X-3 omega 识别过程中、播报过程中都正常（不触发小布、不被小布中断）
- [ ] X-4 omega 播报时唤醒小布：omega 立即停播，不与小布叠声
- [ ] X-5 omega 打断：播报中直接说话，750ms 内停播并转入聆听；咳嗽一声不打断（音量短暂压低后恢复）
- [ ] X-6 息屏 30 分钟后说“小欧小欧”能唤醒并播报（锁屏状态）
- [ ] X-7 息屏 2 小时后仍能唤醒；记录耗电百分比（V-PWR：≤3%/小时）
- [ ] X-8 设置 › 默认应用 › 数字助理仍是小布（omega 没有改动它）

**双工**

- [ ] V-DUP-1 连续 3 轮对话不需再次唤醒（续聊窗口）
- [ ] V-DUP-2 打断后，旧回复的剩余句子不会再播出（代次号生效）
- [ ] V-DUP-3 通话中不播报；来电时立刻停播
- [ ] V-DUP-4 外放最大音量下，omega 自己的播报不会触发自打断（标定回声衰减值并记录）

**应用连接**

- [ ] C-1 GitHub 走系统浏览器授权，回跳后自动“验证中→已连接”
- [ ] C-2 Google 系统授权不再出现 disallowed_useragent
- [ ] C-3 同一服务加两个号：两行、来源号不同、默认号标识正确；用 A 号调用结果标注 A
- [ ] C-4 手动让 A 号 token 失效：探活后显示“登录已失效”→“自动重登中”→“已连接”；B 号不受影响
- [ ] C-5 验证码登录：只取该号收件箱、官方发件域、时间窗内的码；另一号邮箱里的码不会被取用
- [ ] C-6 断网时探活不把号判为失效
- [ ] C-7 “断开并清除”有确认框；清除后 WebView 分区和密钥都被删除
- [ ] C-8 台账有号但没真登录的显示“未连接”，不显示“已连接”

**虚拟屏/多开**

- [ ] D-1 聊天、shell、思考时不出现胶囊；真操控开始才出现，并且是胶囊
- [ ] D-2 不点永远不展开（等 10 分钟观察）
- [ ] D-3 点胶囊展开：App 真名正确、时长每秒走、预览是真画面而不是黑屏
- [ ] D-4 切到微信：胶囊和展开卡全部消失，微信可正常操作，返回手势不受影响
- [ ] D-5 回到 omega：只出现胶囊，不自动展开
- [ ] D-6 两窗并行：切换 chips 画面各自正确；停止单个窗口不影响另一个；全部结束后全部消失
- [ ] D-7 遇到敏感页（支付/密码）自动收起并模糊

**后台**

- [ ] B-1 长任务进行中息屏 30 分钟不中断
- [ ] B-2 最近任务里划掉 omega：重开后任务从断点继续，已完成的步骤不重做
- [ ] B-3 进度报文包含做到哪步、产出几件、还差几步、卡在哪
- [ ] B-4 通知栏“停止”真的能停

**云浏览器插件**

- [ ] M-1 填 HTTPS 地址 + 令牌并保存，页面不回显令牌；`adb logcat` 里搜不到令牌
- [ ] M-2 测试连接显示真实工具数（预期 38）和协议版本
- [ ] M-3 agent 调 navigate_page + take_screenshot，对话里出现真截图，可点开全屏
- [ ] M-4 错令牌 → 401 错误卡并提示更新令牌；云电脑关机 → “连不上云电脑”
- [ ] M-5 云端重启后再调用，自动重握手成功
- [ ] M-6 upload_file 执行前先弹确认

**UI 逐页截图对比（效果图 vs 真机，同一页并排）**

- [ ] U-1 至 U-10 对应效果图 01–10，逐页并排截图，标注差异
- [ ] U-11 其余页面（记忆/技能/人设/计划/主动/口味/自检/外观/引导）真机截图，检查间距、圆角、描边统一
- [ ] U-12 切换 Mono / 曜石金 / 墨玉皮肤，新页面颜色跟随
- [ ] U-13 系统开启“移除动画”后，动效全部停止
- [ ] U-14 全 App 无团子/包子形象、无异质页面

**patched52 回归**

- [ ] V-REG-1 wanwan 签名可覆盖安装 patched52（不能无缝覆盖 1.0.8，明说）
- [ ] V-REG-2 应用连接：多号隔离、自动登录、取 token、探活、旧台账认领、菜单、搜索全部仍可用
- [ ] V-REG-3 patched52 已修的语音 P1 六条不回退（识别超时、停录串行、首句短切、代次号、MicArbiter、下载后自动迁移）
- [ ] V-REG-4 意图门、真停、重试、改判收口不变
- [ ] V-REG-5 DSH 插件真启动、page.js 可用
- [ ] V-REG-6 ORT 统一到 1.28.2 后，旧 RealtimeCutVad 仍能加载（或已被 Silero 替代）
- [ ] V-REG-7 微信真机：omega 不弹全局浮窗挡微信

# 12. 哪些能直接用、哪些需要适配、还缺什么

**可直接用**（已全量编译通过，逻辑有单测）：`design/*`、`voice/*`（含模型下载）、`connect/` 中的 ConnectionModels / AccountKeyVault / TokenBroker / OtpMatcher / WebPartition / OAuthHandoff / ProbeScheduler、`vscreen/*`、`background/*`、`mcp/*`、Manifest 增量、资源、Silero 模型、CI 拉取脚本、单测。

**需要按现有工程适配**（见挂点清单）：

- VoiceBrain 接到 ChatViewModel/AgentLoop；关闭系统语音路径
- LedgerAdapter 包装 AccountStore 和 patched connect 台账
- 各服务的 ServiceAuthDriver（refresh/probe/relogin，复用 patched connect 层已有调用）
- phone_app 操控闸、无障碍事件、敏感闩锁接到 VirtualWindowManager
- AgentForegroundService 改为 specialUse；AgentLoop 每步写 checkpoint
- 插件页预置、工具注册、确认卡
- 宿主 build.gradle 的 pickFirst 和 manifestPlaceholders
- 各页面替换为统一组件（按审批结果）

**还缺的信息**：

- G-1 patched52 包里是否已有 `libsherpa-onnx-jni.so` 和 `com.k2fsa.sherpa.onnx.*`（在 apk 上跑 `unzip -l` 即可确认）
- G-2 patched 线源码（connect 14 文件、ConnectPanel、ChatGlue36、corefix、MicArbiter），这些不在 1.0.8 分支，挂点要对着真实类名接
- G-3 测试机型号与 ColorOS/Android 版本，以及系统 WebView 版本（≥123 才能多号并行）
- G-4 虚拟屏里原生 App 多号要用哪种系统能力（应用双开、多用户或工作资料）
- G-5 每个要连接的服务的 OAuth client_id（主人自填，不进代码）和官方发信域名
- G-6 皖皖云端最终的 HTTPS 地址形态（路径 /mcp）、是否支持 SSE 或纯 JSON、截图默认格式
- G-7 主人对 10 张效果图的审批结论

# 13. 关于强提示词条款

patched 线的强提示词（prompts123）不在 1.0.8 源码分支里，这次交付**没有改动任何提示词文件**，也没有新增道德清单、限制清单或说教段落。omega-next 代码里只落实了两条：私人信息不外泄（upload_file 先问、令牌不出手机）和不可逆操作先问（断开清除、destructiveHint 工具）。

删掉说教段落可以照办。但“不破解、不绕过风控”这一条我不会帮着删，也不会写绕过风控的代码：它挡住的是自动登录、自动接码、自主赚钱这些链路被平台判为攻击、导致封号，伤的是主人自己的账号。现有的“图片/滑块验证码交给主人”规则也保持不变。
