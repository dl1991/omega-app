package com.openminis.app.ui.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceScreenContext.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/VoiceScreenItemsHolder;", "", "<init>", "()V", "items", "", "Lcom/openminis/app/ui/chat/FlatChatItem;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceScreenItemsHolder {
    public static final int $stable = 8;
    private volatile List<? extends FlatChatItem> items = CollectionsKt.emptyList();

    public final List<FlatChatItem> getItems() {
        return this.items;
    }

    public final void setItems(List<? extends FlatChatItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }
}
