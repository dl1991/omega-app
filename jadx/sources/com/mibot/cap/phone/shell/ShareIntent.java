package com.mibot.cap.phone.shell;

import android.content.Intent;
import com.mibot.cap.phone.setup.RootControl;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShareIntent.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J.\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mibot/cap/phone/shell/ShareIntent;", "", "<init>", "()V", "TYPE", "", "of", "Landroid/content/Intent;", "packageName", "text", "amArgs", "", "displayId", "", "component", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareIntent {
    public static final int $stable = 0;
    public static final ShareIntent INSTANCE = new ShareIntent();
    public static final String TYPE = "text/plain";

    private ShareIntent() {
    }

    public final Intent of(String packageName, String text) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(text, "text");
        Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", text).setPackage(packageName).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        return intentAddFlags;
    }

    public final List<String> amArgs(int displayId, String packageName, String text, String component) {
        List listListOf;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(text, "text");
        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"am", RootControl.KEY_START, "--display", String.valueOf(displayId), "-a", "android.intent.action.SEND", "-t", "text/plain", "--es", "android.intent.extra.TEXT", text});
        if (component == null || (listListOf = CollectionsKt.listOf((Object[]) new String[]{"-n", component})) == null) {
            listListOf = CollectionsKt.listOf((Object[]) new String[]{"-p", packageName});
        }
        return CollectionsKt.plus((Collection) listListOf2, (Iterable) listListOf);
    }
}
