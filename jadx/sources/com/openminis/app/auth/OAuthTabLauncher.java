package com.openminis.app.auth;

import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsIntent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OAuthTabLauncher.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/auth/OAuthTabLauncher;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "newTask", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthTabLauncher {
    public static final int $stable = 0;
    public static final OAuthTabLauncher INSTANCE = new OAuthTabLauncher();

    private OAuthTabLauncher() {
    }

    public static /* synthetic */ void launch$default(OAuthTabLauncher oAuthTabLauncher, Context context, Uri uri, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        oAuthTabLauncher.launch(context, uri, z);
    }

    public final void launch(Context context, Uri uri, boolean newTask) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        CustomTabsIntent tabs = new CustomTabsIntent.Builder().setShowTitle(true).build();
        Intrinsics.checkNotNullExpressionValue(tabs, "build(...)");
        if (newTask) {
            tabs.intent.addFlags(268435456);
        }
        tabs.launchUrl(context, uri);
    }
}
