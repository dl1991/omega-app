package com.openminis.app.ui.chat;

import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/ShardSubIndexAllocator;", "", "<init>", "()V", "counter", "", HelperHandoff.KEY_NEXT, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShardSubIndexAllocator {
    public static final int $stable = 8;
    private int counter;

    public final int next() {
        int i = this.counter;
        this.counter = i + 1;
        return i;
    }
}
