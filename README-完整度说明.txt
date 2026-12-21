OmegaBot 1.0.8 反编译源码工程（2026-12-18）

原包：~/workspace/OmegaBot-original.apk，与主人上传 OmegaBot-1.0.8-11_1_c3nc.apk 哈希一致
包名 com.omegabot.app，versionCode 11，versionName 1.0.8
原包 SHA256 c9d6b8bbc4d6efbf5ac529e45df0452bd2a275deff7e9b97e0ff5323b8e38cfb
签名 CN=Mibot Fork, O=ddfc1991，证书 SHA256 4e98d0fa1492cfd1373a3ded5eb90c647eaa5fa80102b11f1b29a040d242c789

工具：jadx 1.5.6，--show-bad-code。整包跑到 96% 被 OOM 杀（28012 类），
后按 dex 分块低内存补齐缺失顶层类并合并。

产出：
- jadx/sources：32029 个 .java，约 299M+补齐
  - com/openminis 2851 个，com/mibot 1662 个，com/omegabot 234 个，其余为第三方库
- jadx/resources：1362 个文件，含 AndroidManifest.xml、res、assets、lib（.so 原样）
- still-missing.txt：仍缺 332 个顶层类名清单
- missing-classes.txt：首轮缺失清单（补齐前 947 个顶层类）

完整度边界（明说）：
1. 这是可读反编译源码，不是原工程：没有原 Gradle 工程结构、模块划分、
   Kotlin 原始写法（协程/Compose 编译后展开）、注释、变量原名全貌。
   直接拿去编译成原样 APK 不行；读逻辑、找缝、对照 smali 填缝够用。
2. 仍缺 332 个顶层类名，多为合成/内联类：自有包缺的 36 个全是
   ComposableSingletons（Compose 合成，内容已内联进调用处）；
   其余多为 androidx value class、coil 的 -Xxx 文件类、Google za* 混淆类
   （jadx 改名/移位，内容在 supplement 合并时已部分落位）。
   真逻辑类基本齐。
3. 自有包 257 个文件带 jadx 反编译错误标记（共 329 处 JADX ERROR），
   这些方法要对照 smali 看，不能只信 Java 还原。
4. native .so（proot、mlkit、onnxruntime、jieba 等）只有二进制，没有源码。
5. assets 里的脚本/提示词/技能文件是原样解出的，可直接读改。

原钥匙结论见同目录 找原钥匙结论.txt：本地没有 Mibot Fork 原钥匙。
