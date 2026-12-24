// 【新增】omega-next：独立 Android library 模块，编译成 AAR/dex 后并入 patched 线。
// 不依赖 1.0.8 反编译源码（那份不能直接编译），与宿主的耦合全部走 hooks/ 里的挂点清单。
pluginManagement {
    repositories { google(); mavenCentral(); gradlePluginPortal() }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories { google(); mavenCentral() }
}
rootProject.name = "omega-next"
include(":next")
