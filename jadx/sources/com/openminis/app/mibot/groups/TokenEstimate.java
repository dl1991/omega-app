package com.openminis.app.mibot.groups;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroupOrchestrator.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/mibot/groups/TokenEstimate;", "", "<init>", "()V", "of", "", "text", "", "messages", "", "Lcom/openminis/app/mibot/groups/GroupMessage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TokenEstimate {
    public static final int $stable = 0;
    public static final TokenEstimate INSTANCE = new TokenEstimate();

    private TokenEstimate() {
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0052  */
    public final int of(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int cjk = 0;
        int other = 0;
        int length = text.length();
        for (int i = 0; i < length; i++) {
            char c = text.charAt(i);
            if (11904 <= c && c < 40960) {
                cjk++;
            } else if (44032 <= c && c < 55216) {
                cjk++;
            } else if (63744 <= c && c < 64256) {
                cjk++;
            } else if (65280 <= c && c < 65520) {
                cjk++;
            } else {
                other++;
            }
        }
        return ((other + 3) / 4) + cjk;
    }

    public final int of(List<GroupMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        int iOf = 0;
        for (GroupMessage it : messages) {
            iOf += INSTANCE.of(it.getText()) + 4;
        }
        return iOf;
    }
}
