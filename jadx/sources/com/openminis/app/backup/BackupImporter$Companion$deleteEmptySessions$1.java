package com.openminis.app.backup;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: BackupImporter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.backup.BackupImporter$Companion", f = "BackupImporter.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {1128, 1130}, m = "deleteEmptySessions$app_githubDebug", n = {"this", "messageCount", "delete", "deleted", "id", "this", "messageCount", "delete", "deleted", "id"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$0", "L$1", "L$2", "L$3", "L$5"})
final class BackupImporter$Companion$deleteEmptySessions$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BackupImporter.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupImporter$Companion$deleteEmptySessions$1(BackupImporter.Companion companion, Continuation<? super BackupImporter$Companion$deleteEmptySessions$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteEmptySessions$app_githubDebug(null, null, null, this);
    }
}
