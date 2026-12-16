# Omega 私人管家
正常 App 开发流程：需求 -> 设计 -> 架构 -> 开发 -> 单元测试 -> 编译 -> 真机验收 -> 迭代。
技术：Kotlin + Jetpack Compose + MVVM + StateFlow，Gradle 构建，包名 com.omega.app。

## 源码地图
- core/OmegaCore.kt 核心规矩：高风险判定、密钥擦除、角色选择、子智能体表、单源提示词
- core/TaskEngine.kt 任务闭环：排队、规划、审批、重试、熔断
- core/Evolution.kt 自我进化沉淀：教训自动生效能回滚、技能版本化
- core/PluginHost.kt 装备包插件：清单预检、熔断；转化层
- data/Repository.kt 数据家、记忆、事件流、Magpie 模型调用
- hands/OmegaAccessibilityService.kt 手脚：读屏、点按，密码框不读
- sandbox/SandboxRunner.kt 沙箱：写文件、跑命令、超时熔断
- account/AccountLedger.kt 账号层台账，密码不落盘
- ui/MainViewModel.kt 状态管理
- MainActivity.kt Compose 界面：对话、动态、子智能体、记忆、设置、审批弹窗

## 原则
一个核心，其他转换。统一管理，自治执行，高风险主人批准。唯一底线：账号密码隐私不外露。

