package com.omegabot.ui;

import android.content.Context;
import android.content.SharedPreferences;
import com.openminis.app.MinisApp;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.offload.ShizukuManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaSetupScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b¨\u0006\u000f"}, d2 = {"Lcom/omegabot/ui/OmegaOnboarding;", "", "<init>", "()V", "p", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "done", "", "markDone", "", "shouldShow", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaOnboarding {
    public static final int $stable = 0;
    public static final OmegaOnboarding INSTANCE = new OmegaOnboarding();

    private OmegaOnboarding() {
    }

    private final SharedPreferences p(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences("omega_ui", 0);
    }

    public final boolean done(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return p(ctx).getBoolean("onboarded", false);
    }

    public final void markDone(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        p(ctx).edit().putBoolean("onboarded", true).apply();
    }

    public final boolean shouldShow(Context ctx) {
        Object obj;
        Object obj2;
        List instances;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Object obj3 = false;
        if (done(ctx)) {
            return false;
        }
        MinisApp applicationContext = ctx.getApplicationContext();
        MinisApp app = applicationContext instanceof MinisApp ? applicationContext : null;
        if (app == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            OmegaOnboarding omegaOnboarding = this;
            ProviderRepository providerRepositoryOrNull = app.getProviderRepositoryOrNull();
            obj = Result.constructor-impl(Boolean.valueOf((providerRepositoryOrNull == null || (instances = providerRepositoryOrNull.getInstances()) == null || !(instances.isEmpty() ^ true)) ? false : true));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = obj3;
        }
        boolean hasProvider = ((Boolean) obj).booleanValue();
        boolean zA11yEnabled = PhoneControlStatus.INSTANCE.a11yEnabled(ctx);
        try {
            Result.Companion companion3 = Result.Companion;
            OmegaOnboarding omegaOnboarding2 = this;
            obj2 = Result.constructor-impl(Boolean.valueOf(ShizukuManager.INSTANCE.isReady()));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        PhoneControlStatus st = new PhoneControlStatus(zA11yEnabled, ((Boolean) (Result.isFailure-impl(obj2) ? false : obj2)).booleanValue(), false, PhoneControlStatus.INSTANCE.agentAllowed());
        return (hasProvider && st.getReady()) ? false : true;
    }
}
