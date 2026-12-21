package com.mibot.cap.sandbox;

import com.mibot.core.cap.phone.AppAfterTask;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BridgeProtocol.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/cap/sandbox/BridgeReply;", "", "json", "", AppAfterTask.CLOSE, "", "<init>", "(Ljava/lang/String;Z)V", "getJson", "()Ljava/lang/String;", "getClose", "()Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BridgeReply {
    public static final int $stable = 0;
    private final boolean close;
    private final String json;

    public BridgeReply(String json, boolean close) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.json = json;
        this.close = close;
    }

    public /* synthetic */ BridgeReply(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }

    public final boolean getClose() {
        return this.close;
    }

    public final String getJson() {
        return this.json;
    }
}
