package com.openminis.app.sandbox;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FreshProcessShell.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.FreshProcessShell$execute$2$monitor$1", f = "FreshProcessShell.kt", i = {0, 1, 1}, l = {164, 175}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "seenAt"}, s = {"L$0", "L$0", "J$0"})
final class FreshProcessShell$execute$2$monitor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AtomicBoolean $closedOnStatus;
    final /* synthetic */ AtomicLong $lastReadAt;
    final /* synthetic */ Process $process;
    final /* synthetic */ AtomicBoolean $readEof;
    final /* synthetic */ File $statusFile;
    long J$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FreshProcessShell this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FreshProcessShell$execute$2$monitor$1(File file, AtomicBoolean atomicBoolean, AtomicLong atomicLong, AtomicBoolean atomicBoolean2, FreshProcessShell freshProcessShell, Process process, Continuation<? super FreshProcessShell$execute$2$monitor$1> continuation) {
        super(2, continuation);
        this.$statusFile = file;
        this.$readEof = atomicBoolean;
        this.$lastReadAt = atomicLong;
        this.$closedOnStatus = atomicBoolean2;
        this.this$0 = freshProcessShell;
        this.$process = process;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FreshProcessShell$execute$2$monitor$1 freshProcessShell$execute$2$monitor$1 = new FreshProcessShell$execute$2$monitor$1(this.$statusFile, this.$readEof, this.$lastReadAt, this.$closedOnStatus, this.this$0, this.$process, continuation);
        freshProcessShell$execute$2$monitor$1.L$0 = obj;
        return freshProcessShell$execute$2$monitor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FreshProcessShell$execute$2$monitor$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:33:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00e0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [com.openminis.app.sandbox.FreshProcessShell$execute$2$monitor$1] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00e0 -> B:35:0x00e1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.sandbox.FreshProcessShell$execute$2$monitor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
