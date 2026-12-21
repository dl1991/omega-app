package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SubAgentRunDetail.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/SubAgentTextPreview;", "", "<init>", "()V", "COLLAPSED_LINES", "", "isLong", "", "text", "", "lines", "characters", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubAgentTextPreview {
    public static final int $stable = 0;
    public static final int COLLAPSED_LINES = 4;
    public static final SubAgentTextPreview INSTANCE = new SubAgentTextPreview();

    private SubAgentTextPreview() {
    }

    public static /* synthetic */ boolean isLong$default(SubAgentTextPreview subAgentTextPreview, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 4;
        }
        if ((i3 & 4) != 0) {
            i2 = 220;
        }
        return subAgentTextPreview.isLong(str, i, i2);
    }

    public final boolean isLong(String text, int lines, int characters) {
        Intrinsics.checkNotNullParameter(text, "text");
        return text.length() > characters || StringsKt.lines(text).size() > lines;
    }
}
