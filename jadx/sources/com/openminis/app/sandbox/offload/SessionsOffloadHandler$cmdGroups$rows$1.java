package com.openminis.app.sandbox.offload;

import com.openminis.app.data.db.FolderEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SessionsOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00020\u0001*\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Triple;", "Lcom/openminis/app/data/db/FolderEntity;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdGroups$rows$1", f = "SessionsOffloadHandler.kt", i = {1, 1, 2, 2, 2}, l = {438, 439, 439}, m = "invokeSuspend", n = {"destination$iv$iv", "f", "destination$iv$iv", "f", "destination$iv$iv"}, s = {"L$1", "L$3", "L$1", "L$3", "L$4"})
final class SessionsOffloadHandler$cmdGroups$rows$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Triple<? extends FolderEntity, ? extends Integer, ? extends Long>>>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ SessionsOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionsOffloadHandler$cmdGroups$rows$1(SessionsOffloadHandler sessionsOffloadHandler, Continuation<? super SessionsOffloadHandler$cmdGroups$rows$1> continuation) {
        super(2, continuation);
        this.this$0 = sessionsOffloadHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionsOffloadHandler$cmdGroups$rows$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Triple<? extends FolderEntity, ? extends Integer, ? extends Long>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Triple<FolderEntity, Integer, Long>>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Triple<FolderEntity, Integer, Long>>> continuation) {
        return ((SessionsOffloadHandler$cmdGroups$rows$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0117  */
    /* JADX WARN: Code duplicated, block: B:25:0x0141 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0142  */
    /* JADX WARN: Code duplicated, block: B:29:0x0150  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0142 -> B:27:0x014c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdGroups$rows$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
