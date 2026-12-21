package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: UserAskTile.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTileTitle;", "", "<init>", "(Ljava/lang/String;I)V", "NEEDS_ANSWER", "NEEDS_APPROVAL", "HIGH_RISK", "QUESTION_FOR_YOU", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UserAskTileTitle {
    NEEDS_ANSWER,
    NEEDS_APPROVAL,
    HIGH_RISK,
    QUESTION_FOR_YOU;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<UserAskTileTitle> getEntries() {
        return $ENTRIES;
    }
}
