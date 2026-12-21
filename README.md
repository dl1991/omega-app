# Omega 1.0.8 反编译源码（omega-1.0.8-source 分支）

这是 OmegaBot 1.0.8（versionCode 11，包名 `com.omegabot.app`，应用内部名 MinisApp）
安装包用 jadx 1.5.6 反编译得到的可读源码，2026-12-21 更新到 GitHub。

- 原包 SHA256：`c9d6b8bbc4d6efbf5ac529e45df0452bd2a275deff7e9b97e0ff5323b8e38cfb`
- 本分支内容：自有源码 `jadx/sources/com/openminis`（2851 个 java）、
  `com/mibot`（1662 个）、`com/omegabot`（234 个），共 4747 个 java；
  `jadx/resources` 全部 1362 个文件（AndroidManifest.xml、res、assets、lib .so）。
- 第三方库源码（androidx/kotlin 等约 2.7 万个 java）未入库，需要时从原包重新反编译。
- 完整度说明见 `README-完整度说明.txt`，仍缺的 332 个顶层类见 `still-missing.txt`。

## 边界（重要）

- 这是反编译源码，不是原工程：没有原 Gradle 工程结构、模块划分、Kotlin 原始写法和注释，
  **不能直接编译成原来的 APK**。用途是读逻辑、找缝、对照移植内核。
- native .so 只有二进制，没有源码。
- 脱敏：`AntigravityOAuthManager.java` 与 `GeminiOAuthManager.java` 中硬编码的
  Google OAuth client secret（GOCSPX- 开头）已在入库版本中替换为
  `REDACTED-GOOGLE-OAUTH-CLIENT-SECRET`，其余文件未改动。

## 许可

本分支自有源码以 MIT 许可证开源，见根目录 `LICENSE`（Copyright (c) 2026 dl1991）。
resources 中的第三方资源（字体、模型、.so 等）仍归各自权利方，按其原许可使用。

## 分支关系

- `main` 分支是新核 Omega 2.16.0（包子框架），与本分支是两条线，不要混。
- 本分支是 1.0.8 原版逻辑的对照源，内核移植以它为准。
