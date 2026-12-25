# 挂点清单（原版 1.0.8 smali → omega 扩展）

原则：原版代码只动这 5 处，每处只加一行调用，全部调用 `com.omega.ext.OmegaExt` 的静态方法；
扩展里任何异常都吞掉，原版行为照常（fail-open）。`scripts/patch_base.py` 打挂点，锚点不在就报错停下，不会静默漏打。

| 编号 | 文件（apktool 解包后） | 方法 | 改动 | 作用 |
|---|---|---|---|---|
| H1 | smali_classes21/com/openminis/app/MinisApp.smali | onCreate() | super.onCreate() 后 `OmegaExt.init(this)` | 启动扩展：生命周期回调、毛绒头像落盘、主动巡检排期 |
| H2 | smali_classes19/com/openminis/app/ui/glass/GlassTabBarKt.smali | OmegaGlassBar(...) | 开头 `if (OmegaExt.hideTabBar()) return;` | 去掉底部任务栏（对话/任务/设备/我的） |
| H3 | 同上 | getGlassTabBarHeight() | 返回前 `OmegaExt.tabBarHeight(h)` | 任务栏隐藏后内容不再留底部空白 |
| H4 | smali_classes19/com/openminis/app/ui/glass/GlassNavigationKt.smali | GlassDrawerHost(nav, …) | 开头 `OmegaExt.attachNav(nav)` | 拿原版 NavHostController：左上角「主」进「我的」，「我的」里跳原版页面 |
| H5 | smali_classes22/com/openminis/app/ui/chat/ChatViewModel.smali 和 ChatViewModel$executeDelegateTask$childVm$1.smali | 组 HelperConfig 处 | `def.getInstructions()` → `OmegaExt.instructionsFor(def)` | 子智能体提示词 = 原版角色设定 + 当前工作模式 |

Manifest 新增：9 个 ext Activity、CapsuleService（悬浮窗）、KeepAliveService（specialUse 前台服务）、ProactiveScheduler（开机/升级/巡检闹钟）；
权限：悬浮窗、通知、前台服务、录音、开机广播（原版已有的不重复加）。

资产：assets/omega/avatars/{v1,v2,v3}/1..5.png（三套毛绒）、states/v3_1_*.png（Omega 七个表情）。

## 待接（本版没接，明说）

- H6 虚拟屏真任务 → 胶囊/流云体：原版自己的虚拟屏执行器（com.mibot.capsule / takeover）在开始、每步、结束时调用
  `OmegaCapsule.begin/step/frame/finish`；本版胶囊和流云体是完整可用的悬浮窗组件，用「我的 → 虚拟屏 · 流云体」里的模拟任务验证，
  还没挂到原版执行器上（需要在测试机上确认原版执行器的回调点后再加一处挂点）。
- 工作模式里的「能用的工具」「指定模型」：先记录，未接到原版工具门和模型组；提示词立即生效。
- 主 Agent（Omega 自己）的工作模式：本版只作用于子智能体（H5 两处）；主对话的系统提示词拼装点待在测试机上定位。
- 唤醒词（小欧小欧 / 皖皖）：需要本机关键词模型，本版语音页手动进入；不使用系统识别（避开小布）。
- 群聊分工、应用连接、记忆、主动、权限审批、Magpie、MCP、自检：原版 1.0.8 已有，本版不重复造，在「我的」里直接跳原版页面。
