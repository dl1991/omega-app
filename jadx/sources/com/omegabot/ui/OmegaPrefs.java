package com.omegabot.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import com.mibot.core.cap.phone.PhoneGroupKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: OmegaSkins.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u000bJ\u001b\u0010\u0015\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00162\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/omegabot/ui/OmegaPrefs;", "", "<init>", "()V", "FILE", "", "_skin", "com/omegabot/ui/OmegaPrefs$_skin$1", "Lcom/omegabot/ui/OmegaPrefs$_skin$1;", "skin", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/omegabot/ui/OmegaSkin;", "getSkin", "()Lkotlinx/coroutines/flow/StateFlow;", "loaded", "", "init", "", "ctx", "Landroid/content/Context;", "setSkin", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "reduceMotion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaPrefs {
    private static final String FILE = "omega_ui";
    private static volatile boolean loaded;
    public static final OmegaPrefs INSTANCE = new OmegaPrefs();
    private static final OmegaPrefs$_skin$1 _skin = new OmegaPrefs$_skin$1();
    private static final StateFlow<OmegaSkin> skin = FlowKt.asStateFlow(_skin.getFlow());
    public static final int $stable = 8;

    private OmegaPrefs() {
    }

    public final StateFlow<OmegaSkin> getSkin() {
        return skin;
    }

    public final void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (loaded) {
            return;
        }
        loaded = true;
        SharedPreferences prefs = p(ctx);
        String next = "openbot";
        if (!prefs.getBoolean("skin_migrated_105", false)) {
            String cur = prefs.getString("skin", null);
            if (cur != null && !Intrinsics.areEqual(cur, "aurora") && !Intrinsics.areEqual(cur, "mono")) {
                next = cur;
            }
            prefs.edit().putBoolean("skin_migrated_102", true).putBoolean("skin_migrated_105", true).putString("skin", next).apply();
            _skin.setValue(OmegaSkins.INSTANCE.byId(next));
            return;
        }
        _skin.setValue(OmegaSkins.INSTANCE.byId(prefs.getString("skin", "openbot")));
    }

    public final void setSkin(Context ctx, OmegaSkin skin2) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(skin2, "skin");
        p(ctx).edit().putString("skin", skin2.getId()).putBoolean("skin_migrated_105", true).apply();
        _skin.setValue(skin2);
    }

    public final SharedPreferences p(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getApplicationContext().getSharedPreferences("omega_ui", 0);
    }

    public final boolean reduceMotion(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaPrefs omegaPrefs = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(Settings.Global.getFloat(ctx.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }
}
