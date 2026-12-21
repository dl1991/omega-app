package com.openminis.app.ui.chat.share;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatSharePreviewControls.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareToastMessage;", "", "text", "", "info", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getInfo", "()Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatShareToastMessage {
    public static final int $stable = 0;
    private final boolean info;
    private final String text;

    public ChatShareToastMessage(String text, boolean info) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.info = info;
    }

    public /* synthetic */ ChatShareToastMessage(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }

    public final boolean getInfo() {
        return this.info;
    }

    public final String getText() {
        return this.text;
    }
}
