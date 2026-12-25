package com.omega.ext.nav;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.omega.ext.hub.HubActivity;
import com.omega.ext.ui.Ui;

import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/**
 * 没有底部任务栏之后的导航：
 *  - 原版对话首页（route omega_home / sessions）左上角放一个「主」圆钮 → 打开「我的」（HubActivity）
 *  - 在原版「任务/设备/我的」页（omega_home 的 1..3 号页）左上角显示「‹ 对话」→ 回对话
 *  - 「我的」里的入口通过这里跳原版路由（Magpie、主动、权限、记忆、自检…）
 * NavHostController 来自挂点 H4，全部用反射调用（ext 不编译依赖 androidx.navigation）。
 */
public final class NavBridge {
    private static WeakReference<Object> nav = new WeakReference<>(null);
    private static volatile String route = "";
    private static volatile int omegaTab = 0;
    private static WeakReference<View> button = new WeakReference<>(null);
    private static final Handler H = new Handler(Looper.getMainLooper());
    private static boolean listening;

    private NavBridge() {}

    public static void attach(Object navController) throws Exception {
        if (navController == null || nav.get() == navController) return;
        nav = new WeakReference<>(navController);
        Class<?> lc = Class.forName("androidx.navigation.NavController$OnDestinationChangedListener", false,
                navController.getClass().getClassLoader());
        Object listener = Proxy.newProxyInstance(lc.getClassLoader(), new Class[]{lc}, new InvocationHandler() {
            @Override public Object invoke(Object p, Method m, Object[] args) {
                if ("onDestinationChanged".equals(m.getName()) && args != null && args.length >= 2) {
                    try {
                        Object dest = args[1];
                        Object r = dest.getClass().getMethod("getRoute").invoke(dest);
                        route = r == null ? "" : r.toString();
                    } catch (Throwable ignored) { route = ""; }
                    H.post(NavBridge::refresh);
                }
                if ("hashCode".equals(m.getName())) return System.identityHashCode(p);
                if ("equals".equals(m.getName())) return p == args[0];
                return null;
            }
        });
        navController.getClass().getMethod("addOnDestinationChangedListener", lc).invoke(navController, listener);
        listening = true;
    }

    public static boolean isChatHome() {
        return ("omega_home".equals(route) && omegaTab == 0) || "sessions".equals(route);
    }

    public static boolean isOmegaSubTab() {
        return "omega_home".equals(route) && omegaTab != 0;
    }

    /** 跳原版的 omega 四个页（0 对话 1 任务 2 设备 3 我的）。 */
    public static boolean openOmegaTab(int tab) {
        Object n = nav.get();
        if (n == null) return false;
        try {
            Class<?> nk = Class.forName("com.omegabot.ui.OmegaNavKt", false, n.getClass().getClassLoader());
            Class<?> nc = Class.forName("androidx.navigation.NavHostController", false, n.getClass().getClassLoader());
            nk.getMethod("navigateToOmegaTab", nc, int.class).invoke(null, n, tab);
            omegaTab = tab;
            H.post(NavBridge::refresh);
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    /** 跳原版任意路由（如 omega_magpie / omega_proactive / omega_perms_hub / omega_legacy_memory）。 */
    public static boolean openRoute(String r) {
        Object n = nav.get();
        if (n == null) return false;
        try {
            n.getClass().getMethod("navigate", String.class, Class.forName("androidx.navigation.NavOptions"),
                    Class.forName("androidx.navigation.Navigator$Extras")).invoke(n, r, null, null);
            return true;
        } catch (Throwable t) {
            try {
                // 部分版本只有 navigate(String) 的 Kotlin 默认参数桥
                Class<?> nk = Class.forName("androidx.navigation.NavController");
                nk.getMethod("navigate$default", nk, String.class, Class.forName("androidx.navigation.NavOptions"),
                        Class.forName("androidx.navigation.Navigator$Extras"), int.class, Object.class)
                        .invoke(null, n, r, null, null, 6, null);
                return true;
            } catch (Throwable t2) {
                return false;
            }
        }
    }

    public static boolean ready() { return listening && nav.get() != null; }

    public static void onHostResumed(Activity a) {
        if (!a.getClass().getName().startsWith("com.openminis.app.MainActivity")) return;
        ensureButton(a);
        refresh();
    }

    public static void onHostPaused(Activity a) {}

    private static void ensureButton(final Activity a) {
        View old = button.get();
        if (old != null && old.getContext() == a) return;
        ViewGroup content = a.findViewById(android.R.id.content);
        if (content == null) return;
        TextView b = Ui.text(a, "主", 14, Ui.INK, true);
        b.setGravity(Gravity.CENTER);
        b.setBackground(Ui.round(0xFF2A2638, Ui.dp(a, 999), Ui.LINE, 1));
        b.setElevation(Ui.dp(a, 4));
        b.setContentDescription("我的");
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(Ui.dp(a, 36), Ui.dp(a, 36), Gravity.TOP | Gravity.START);
        lp.leftMargin = Ui.dp(a, 14);
        lp.topMargin = statusBar(a) + Ui.dp(a, 10);
        b.setOnClickListener(v -> {
            if (isOmegaSubTab()) openOmegaTab(0);
            else a.startActivity(new Intent(a, HubActivity.class));
        });
        content.addView(b, lp);
        button = new WeakReference<>(b);
    }

    private static int statusBar(Activity a) {
        int id = a.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return id > 0 ? a.getResources().getDimensionPixelSize(id) : Ui.dp(a, 24);
    }

    static void refresh() {
        View v = button.get();
        if (!(v instanceof TextView)) return;
        TextView b = (TextView) v;
        if (isOmegaSubTab()) {
            b.setText("‹");
            b.setContentDescription("回到对话");
            b.setVisibility(View.VISIBLE);
        } else if (isChatHome() || route.isEmpty()) {
            b.setText("主");
            b.setContentDescription("我的");
            b.setVisibility(View.VISIBLE);
        } else {
            b.setVisibility(View.GONE);
        }
        b.setTextColor(Color.WHITE);
    }
}
