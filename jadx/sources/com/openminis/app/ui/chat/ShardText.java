package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectionDocumentOrder.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/chat/ShardText;", "", "id", "Lcom/openminis/app/ui/chat/TextShardId;", "plainText", "", "rawMarkdown", "y", "Lkotlin/Function0;", "", "<init>", "(Lcom/openminis/app/ui/chat/TextShardId;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getId", "()Lcom/openminis/app/ui/chat/TextShardId;", "getPlainText", "()Ljava/lang/String;", "getRawMarkdown", "getY", "()Lkotlin/jvm/functions/Function0;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShardText {
    public static final int $stable = 0;
    private final TextShardId id;
    private final String plainText;
    private final String rawMarkdown;
    private final Function0<Float> y;

    public ShardText(TextShardId id, String plainText, String rawMarkdown, Function0<Float> y) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        Intrinsics.checkNotNullParameter(y, "y");
        this.id = id;
        this.plainText = plainText;
        this.rawMarkdown = rawMarkdown;
        this.y = y;
    }

    public final TextShardId getId() {
        return this.id;
    }

    public final String getPlainText() {
        return this.plainText;
    }

    public final String getRawMarkdown() {
        return this.rawMarkdown;
    }

    public final Function0<Float> getY() {
        return this.y;
    }
}
