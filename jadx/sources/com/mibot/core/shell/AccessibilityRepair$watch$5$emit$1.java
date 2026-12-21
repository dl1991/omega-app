package com.mibot.core.shell;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AccessibilityRepair.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.shell.AccessibilityRepair$watch$5", f = "AccessibilityRepair.kt", i = {0, 1}, l = {95, 98}, m = "emit", n = {"this", "this"}, s = {"L$0", "L$0"})
final class AccessibilityRepair$watch$5$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AccessibilityRepair.AnonymousClass5<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AccessibilityRepair$watch$5$emit$1(AccessibilityRepair.AnonymousClass5<? super T> anonymousClass5, Continuation<? super AccessibilityRepair$watch$5$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass5;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((AccessibilityRepair.WatchInputs) null, (Continuation<? super Unit>) this);
    }
}
