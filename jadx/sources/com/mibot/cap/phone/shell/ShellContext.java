package com.mibot.cap.phone.shell;

import android.app.Application;
import android.app.Instrumentation;
import android.content.AttributionSource;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellContext.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\r"}, d2 = {"Lcom/mibot/cap/phone/shell/ShellContext;", "Landroid/content/ContextWrapper;", "base", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getPackageName", "", "getOpPackageName", "getAttributionSource", "Landroid/content/AttributionSource;", "getApplicationContext", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellContext extends ContextWrapper {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String SHELL_PACKAGE = "com.android.shell";
    public static final int SHELL_UID = 2000;

    public /* synthetic */ ShellContext(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private ShellContext(Context base) {
        super(base);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String getPackageName() {
        return SHELL_PACKAGE;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String getOpPackageName() {
        return SHELL_PACKAGE;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AttributionSource getAttributionSource() {
        AttributionSource attributionSourceBuild = new AttributionSource.Builder(2000).setPackageName(SHELL_PACKAGE).build();
        Intrinsics.checkNotNullExpressionValue(attributionSourceBuild, "build(...)");
        return attributionSourceBuild;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return this;
    }

    /* JADX INFO: compiled from: ShellContext.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0007J\u0014\u0010\n\u001a\u00020\u00012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mibot/cap/phone/shell/ShellContext$Companion;", "", "<init>", "()V", "SHELL_PACKAGE", "", "SHELL_UID", "", "create", "Landroid/content/Context;", "newActivityThread", MainScreenWatch.KEY_AT, "Ljava/lang/Class;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Context create() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, ClassNotFoundException, InvocationTargetException {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object thread = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            if (thread == null) {
                Intrinsics.checkNotNull(cls);
                thread = newActivityThread(cls);
            }
            Object objInvoke = cls.getDeclaredMethod("getSystemContext", new Class[0]).invoke(thread, new Object[0]);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.content.Context");
            Context system = (Context) objInvoke;
            ShellContext ctx = new ShellContext(system, defaultConstructorMarker);
            Field $this$create_u24lambda_u240 = cls.getDeclaredField("mInitialApplication");
            $this$create_u24lambda_u240.setAccessible(true);
            if ($this$create_u24lambda_u240.get(thread) == null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Companion companion2 = this;
                    Application app = Instrumentation.newApplication(Application.class, ctx);
                    Field $this$create_u24lambda_u242_u24lambda_u241 = cls.getDeclaredField("mInitialApplication");
                    $this$create_u24lambda_u242_u24lambda_u241.setAccessible(true);
                    $this$create_u24lambda_u242_u24lambda_u241.set(thread, app);
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
            return ctx;
        }

        private final Object newActivityThread(Class<?> at) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, InvocationTargetException {
            Constructor<?> declaredConstructor = at.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object thread = declaredConstructor.newInstance(new Object[0]);
            Field $this$newActivityThread_u24lambda_u244 = at.getDeclaredField("sCurrentActivityThread");
            $this$newActivityThread_u24lambda_u244.setAccessible(true);
            $this$newActivityThread_u24lambda_u244.set(null, thread);
            Field $this$newActivityThread_u24lambda_u245 = at.getDeclaredField("mSystemThread");
            $this$newActivityThread_u24lambda_u245.setAccessible(true);
            $this$newActivityThread_u24lambda_u245.setBoolean(thread, true);
            if (Build.VERSION.SDK_INT >= 31) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Companion companion2 = this;
                    Constructor<?> declaredConstructor2 = Class.forName("android.app.ConfigurationController").getDeclaredConstructor(Class.forName("android.app.ActivityThreadInternal"));
                    declaredConstructor2.setAccessible(true);
                    Object controller = declaredConstructor2.newInstance(thread);
                    Field $this$newActivityThread_u24lambda_u248_u24lambda_u247 = at.getDeclaredField("mConfigurationController");
                    $this$newActivityThread_u24lambda_u248_u24lambda_u247.setAccessible(true);
                    $this$newActivityThread_u24lambda_u248_u24lambda_u247.set(thread, controller);
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
            try {
                Result.Companion companion4 = Result.INSTANCE;
                Companion companion5 = this;
                Class<?> cls = Class.forName("android.app.ActivityThread$AppBindData");
                Constructor<?> declaredConstructor3 = cls.getDeclaredConstructor(new Class[0]);
                declaredConstructor3.setAccessible(true);
                Object data = declaredConstructor3.newInstance(new Object[0]);
                Field $this$newActivityThread_u24lambda_u2413_u24lambda_u2410 = cls.getDeclaredField("appInfo");
                $this$newActivityThread_u24lambda_u2413_u24lambda_u2410.setAccessible(true);
                ApplicationInfo $this$newActivityThread_u24lambda_u2413_u24lambda_u2411 = new ApplicationInfo();
                $this$newActivityThread_u24lambda_u2413_u24lambda_u2411.packageName = ShellContext.SHELL_PACKAGE;
                Unit unit = Unit.INSTANCE;
                $this$newActivityThread_u24lambda_u2413_u24lambda_u2410.set(data, $this$newActivityThread_u24lambda_u2413_u24lambda_u2411);
                Field $this$newActivityThread_u24lambda_u2413_u24lambda_u2412 = at.getDeclaredField("mBoundApplication");
                $this$newActivityThread_u24lambda_u2413_u24lambda_u2412.setAccessible(true);
                $this$newActivityThread_u24lambda_u2413_u24lambda_u2412.set(thread, data);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            Intrinsics.checkNotNull(thread);
            return thread;
        }
    }
}
