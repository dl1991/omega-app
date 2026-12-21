package com.mibot.core.shell;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: AccessibilityRepair.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.shell.AccessibilityRepair$Companion", f = "AccessibilityRepair.kt", i = {0, 0, 0, 0}, l = {TarConstants.PREFIXLEN, 157}, m = "awaitService", n = {NotificationCompat.CATEGORY_SERVICE, "phase", "baseMs", "capMs"}, s = {"L$0", "L$1", "J$0", "J$1"})
final class AccessibilityRepair$Companion$awaitService$1<T> extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AccessibilityRepair.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccessibilityRepair$Companion$awaitService$1(AccessibilityRepair.Companion companion, Continuation<? super AccessibilityRepair$Companion$awaitService$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.awaitService(null, null, 0L, 0L, this);
    }
}
