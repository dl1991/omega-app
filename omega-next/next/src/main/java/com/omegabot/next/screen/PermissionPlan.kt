package com.omegabot.next.screen

// 【新增】权限编排（借鉴 OpenSky 首次设置：先试麦克风 → 选 AI → 打开电脑需要允许的项 → 练三句；
// 设置页里“Access”逐项显示谁被允许）。落到安卓：按“用户最先能感到价值”的顺序逐个申请，缺一项只降级对应功能。
//
// 顺序：① 通知（前台服务通知必须可见）② 麦克风（语音）③ 忽略电池优化 + ColorOS 后台（息屏唤醒/长任务）
//       ④ 悬浮窗（虚拟屏胶囊）⑤ 无障碍（看屏幕/操控）⑥ 使用情况访问（前台 App 判定兜底）
// 每项：状态（已允许/未允许/系统不支持）+ 缺失时降级说明 + 一键去设置。

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings
import androidx.core.content.ContextCompat

enum class PermKey(val title: String, val why: String, val degrade: String) {
    NOTIFY("通知", "显示语音待机和任务进度", "看不到后台进度，前台服务可能被系统降级"),
    MIC("麦克风", "小欧小欧唤醒与语音对话", "只能打字，语音入口隐藏"),
    BATTERY("后台运行", "息屏唤醒、长任务不中断", "息屏后可能被暂停，任务回前台时续跑"),
    OVERLAY("悬浮窗", "操控手机时显示小胶囊", "不显示胶囊，进度只在 App 内过程卡"),
    A11Y("无障碍", "读屏幕控件、代你点按输入", "不能操控手机，只能对话/云浏览器/插件"),
    USAGE("使用情况访问", "判断你是否切到了别的 App", "无障碍开着时不需要；都没开则胶囊不会自动隐藏"),
}

enum class PermState { GRANTED, DENIED, UNSUPPORTED }

object PermissionPlan {
    val ORDER = listOf(PermKey.NOTIFY, PermKey.MIC, PermKey.BATTERY, PermKey.OVERLAY, PermKey.A11Y, PermKey.USAGE)

    fun state(ctx: Context, k: PermKey, a11yEnabled: Boolean, usageGranted: Boolean): PermState = when (k) {
        PermKey.NOTIFY -> if (Build.VERSION.SDK_INT < 33) PermState.GRANTED else granted(ctx, Manifest.permission.POST_NOTIFICATIONS)
        PermKey.MIC -> granted(ctx, Manifest.permission.RECORD_AUDIO)
        PermKey.BATTERY -> if (com.omegabot.next.voice.VoiceKeepAlive.isIgnoringBatteryOptimizations(ctx)) PermState.GRANTED else PermState.DENIED
        PermKey.OVERLAY -> if (Settings.canDrawOverlays(ctx)) PermState.GRANTED else PermState.DENIED
        PermKey.A11Y -> if (a11yEnabled) PermState.GRANTED else PermState.DENIED
        PermKey.USAGE -> if (usageGranted) PermState.GRANTED else PermState.DENIED
    }

    /** 下一个该申请的（按顺序第一个未允许的；无障碍、使用情况不在首次引导强推，由功能触发时再申请）。 */
    fun next(states: Map<PermKey, PermState>, firstRun: Boolean): PermKey? =
        ORDER.filter { !firstRun || it != PermKey.A11Y && it != PermKey.USAGE }.firstOrNull { states[it] == PermState.DENIED }

    private fun granted(ctx: Context, p: String) =
        if (ContextCompat.checkSelfPermission(ctx, p) == PackageManager.PERMISSION_GRANTED) PermState.GRANTED else PermState.DENIED
}
