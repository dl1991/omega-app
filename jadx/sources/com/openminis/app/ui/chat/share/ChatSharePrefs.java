package com.openminis.app.ui.chat.share;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareSelectionScreen.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0012¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatSharePrefs;", "", "<init>", "()V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "hideTools", "", "setHideTools", "", "value", "hideThinking", "setHideThinking", "format", "Lcom/openminis/app/ui/chat/share/ChatExportOptions$Format;", "setFormat", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSharePrefs {
    public static final int $stable = 0;
    public static final ChatSharePrefs INSTANCE = new ChatSharePrefs();

    private ChatSharePrefs() {
    }

    private final SharedPreferences prefs(Context context) {
        return context.getSharedPreferences("chat_share", 0);
    }

    public final boolean hideTools(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("hideTools", false);
    }

    public final void setHideTools(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("hideTools", value).apply();
    }

    public final boolean hideThinking(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("hideThinking", false);
    }

    public final void setHideThinking(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("hideThinking", value).apply();
    }

    public final ChatExportOptions.Format format(Context context) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            ChatSharePrefs $this$format_u24lambda_u240 = this;
            String string = $this$format_u24lambda_u240.prefs(context).getString("format", null);
            if (string == null) {
                string = "IMAGE";
            }
            objM13175constructorimpl = Result.m13175constructorimpl(ChatExportOptions.Format.valueOf(string));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        ChatExportOptions.Format format = ChatExportOptions.Format.IMAGE;
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = format;
        }
        return (ChatExportOptions.Format) objM13175constructorimpl;
    }

    public final void setFormat(Context context, ChatExportOptions.Format value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(value, "value");
        prefs(context).edit().putString("format", value.name()).apply();
    }
}
