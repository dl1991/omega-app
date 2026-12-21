package com.openminis.app.mibot.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.mibot.mail.MailKeepAlive;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Capabilities.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000b¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/mibot/settings/Automation;", "", "<init>", "()V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "isMax", "", "isChosen", "set", "", "max", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Automation {
    public static final int $stable = 0;
    public static final Automation INSTANCE = new Automation();

    private Automation() {
    }

    private final SharedPreferences prefs(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences("mibot_automation", 0);
    }

    public final boolean isMax(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return Intrinsics.areEqual(prefs(ctx).getString("level", "max"), "max");
    }

    public final boolean isChosen(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return prefs(ctx).contains("level");
    }

    public final void set(Context ctx, boolean max) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        prefs(ctx).edit().putString("level", max ? "max" : MainScreenWatch.KEY_STANDARD).apply();
        MailKeepAlive.configure$default(MailKeepAlive.INSTANCE, ctx, false, 0, 6, null);
    }
}
