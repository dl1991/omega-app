package com.omega.ext;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;

import com.omega.ext.agents.WorkModes;
import com.omega.ext.avatar.AvatarInstaller;
import com.omega.ext.nav.NavBridge;
import com.omega.ext.proactive.ProactiveScheduler;

import java.lang.ref.WeakReference;

/**
 * omega 扩展总入口。全部挂点（smali hook）只调用这个类的静态方法，见 docs/HOOKS.md。
 * 每个挂点都包了 try/catch：扩展出错时原版行为不受影响（fail-open 到原版）。
 */
public final class OmegaExt {
    public static final String TAG = "OmegaExt";
    private static volatile Application app;
    private static volatile boolean hideTabBar = true;
    private static WeakReference<Activity> top = new WeakReference<>(null);

    private OmegaExt() {}

    /** H1：MinisApp.onCreate() 末尾调用。 */
    public static void init(Application a) {
        try {
            if (app != null) return;
            app = a;
            SharedPreferences p = prefs(a);
            hideTabBar = p.getBoolean("hide_tab_bar", true);
            a.registerActivityLifecycleCallbacks(new Lifecycle());
            AvatarInstaller.installAsync(a);
            ProactiveScheduler.ensureScheduled(a);
            Log.i(TAG, "init ok, hideTabBar=" + hideTabBar);
        } catch (Throwable t) {
            Log.e(TAG, "init failed (原版照常运行)", t);
        }
    }

    public static Context ctx() { return app; }

    public static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences("omega_ext", Context.MODE_PRIVATE);
    }

    /** H2：GlassTabBarKt.OmegaGlassBar 开头调用；true = 不画底部任务栏。 */
    public static boolean hideTabBar() {
        return hideTabBar;
    }

    /** H3：GlassTabBarKt.getGlassTabBarHeight 返回前调用；隐藏任务栏时内容不再留底部空白。 */
    public static float tabBarHeight(float original) {
        return hideTabBar ? 0f : original;
    }

    /** H4：GlassNavigationKt.GlassDrawerHost 开头调用，拿到 NavHostController（用反射，不编译依赖 androidx）。 */
    public static void attachNav(Object navController) {
        try {
            NavBridge.attach(navController);
        } catch (Throwable t) {
            Log.w(TAG, "attachNav", t);
        }
    }

    /**
     * H5：ChatViewModel 构造 HelperConfig 时代替 SubAgentDefinition.getInstructions()。
     * 返回 原角色设定 + 当前工作模式提示词。参数用 Object，反射取 id / instructions，避免编译期依赖宿主类。
     */
    public static String instructionsFor(Object subAgentDef) {
        String base = "";
        String id = null;
        try {
            base = String.valueOf(subAgentDef.getClass().getMethod("getInstructions").invoke(subAgentDef));
            id = String.valueOf(subAgentDef.getClass().getMethod("getId").invoke(subAgentDef));
        } catch (Throwable t) {
            Log.w(TAG, "instructionsFor reflect", t);
            return base;
        }
        try {
            if (app == null) return base;
            return WorkModes.get(app).compose(id, base);
        } catch (Throwable t) {
            Log.w(TAG, "instructionsFor", t);
            return base;
        }
    }

    public static Activity topActivity() { return top.get(); }

    static final class Lifecycle implements Application.ActivityLifecycleCallbacks {
        @Override public void onActivityCreated(Activity a, Bundle b) {}
        @Override public void onActivityStarted(Activity a) {}
        @Override public void onActivityResumed(Activity a) {
            top = new WeakReference<>(a);
            NavBridge.onHostResumed(a);
        }
        @Override public void onActivityPaused(Activity a) { NavBridge.onHostPaused(a); }
        @Override public void onActivityStopped(Activity a) {}
        @Override public void onActivitySaveInstanceState(Activity a, Bundle b) {}
        @Override public void onActivityDestroyed(Activity a) {}
    }
}
