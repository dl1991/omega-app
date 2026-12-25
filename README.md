# OmegaBot 1.0.8 + omega 扩展（源码工程）

底子只用原版 OmegaBot 1.0.8（com.omegabot.app，versionCode 11，SHA256 c9d6b8bb…8cfb）。
原版没有原始源码，所以工程是：**原版 APK（apktool 可逆解包）+ 5 处一行挂点 + 全新的扩展源码（Java，只依赖 Android 框架）**。
不含 包子新版 / 新核 / patched51–55 / Hark v1–v3 的任何代码。

## 目录

```
ext/src/com/omega/ext/     扩展全部源码
  OmegaExt.java            挂点入口（H1–H5）
  avatar/                  毛绒形象库（三套）、头像动效（呼吸 / 弹簧 / 柔光）、写进原版头像文件
  agents/                  工作模式（每个智能体多套提示词）、编辑页
  nav/                     去掉底部任务栏后的导航（左上角「主」→ 我的）
  hub/                     「我的」页：入口全收在这里，原版已有的能力直接跳原版页面
  vd/                      虚拟屏胶囊 / 流云体悬浮窗（拖动、吸边、展开、多开散开、接管 / 停止）
  voice/                   语音双工（播报时也在听，一开口就停播；OpenAI 兼容识别 + 对话；本机播报）
  earn/                    赚钱台账（只追加；只有真到账才算；按剩余天数算缺口）
  lessons/                 教训沉淀（自我进化）
  runtime/                 后台常驻 + 断点续跑
  proactive/               主动巡检节奏（2–4 小时随机，安静时段只记不打扰）
  core/                    本机 JSON 存储、Keystore 加密
ext/assets/omega/avatars/  形象图
scripts/patch_base.py      打挂点（幂等，锚点不在就报错）
scripts/build.sh           一键：校验底包 → 解包 → 打挂点 → 编译扩展 → 回包 → 加 dex → 对齐 → 签名
.github/workflows/build.yml  GitHub Actions 编译
docs/HOOKS.md              挂点清单 + 待接清单
```

## 在 GitHub 上编译（皖皖）

1. 建私有仓库，推这个工程。
2. 原版底包二选一：Git LFS 提交 `base/OmegaBot-1.0.8.apk`（已写好 .gitattributes；.gitignore 默认忽略，要提交用 `git add -f`），或者设 secret `BASE_APK_URL`（直链）。
3. 签名 secrets：`WANWAN_KEYSTORE_B64`（jks 的 base64）、`WANWAN_KS_PASS`、`WANWAN_KEY_ALIAS`、`WANWAN_KEY_PASS`。
   不设就用临时测试钥匙，文件名带 TESTKEY，只能本地验包。
4. Actions → build-omega-108-ext → Run workflow，产物在 Artifacts。

## 本地编译

```
export ANDROID_JAR=…/platforms/android-34/android.jar BUILD_TOOLS=…/build-tools/34.0.0 APKTOOL_JAR=…/apktool_2.10.0.jar
bash scripts/build.sh            # aarch64 机器另给 AAPT2= 和 ZIPALIGN=
```

## 安装

签名和原版（CN=Mibot Fork）不同，**不能覆盖安装**：先用原版备份导出数据，卸载 1.0.8，再装新包。

## 测试机验收清单

1. 冷启动不闪退；底部任务栏没了，对话页底部只剩输入框和麦克风。
2. 左上角「主」→「我的」；里面「任务 / 设备与虚拟屏 / 原版我的」能跳过去，左上角变「‹」能回对话。
3. 原版智能体列表头像变成毛绒小怪；「我的 → 智能体 → 编辑 → 从形象库换」后回列表能看到新形象。
4. 新建工作模式、切换，给子智能体派任务，提示词里带上「【当前工作模式：…】」（可在原版调试/日志里看）。
5. 虚拟屏 · 流云体：授权悬浮窗 → 单任务胶囊可拖、吸边、点开展开；多开 3 个团成流云，点开散开，点「收回流云」收回。
6. 语音：填服务地址/密钥/模型 → 说话识别并回复；Omega 播报时直接开口，播报立刻停、转「在听」。
7. 赚钱台账：设目标、记到账（没有提现编号和凭证会被拒）、看缺口和日均。
8. 后台常驻开 → 常驻通知出现；断网恢复触发续跑广播。
