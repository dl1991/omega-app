package com.openminis.app.browser;

import android.util.Log;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BrowserTabPool.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$saveBlobDownload$job$1", f = "BrowserTabPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BrowserTabPool$saveBlobDownload$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ byte[] $data;
    final /* synthetic */ File $dest;
    final /* synthetic */ long $id;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BrowserTabPool this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserTabPool$saveBlobDownload$job$1(File file, byte[] bArr, BrowserTabPool browserTabPool, long j, Continuation<? super BrowserTabPool$saveBlobDownload$job$1> continuation) {
        super(2, continuation);
        this.$dest = file;
        this.$data = bArr;
        this.this$0 = browserTabPool;
        this.$id = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BrowserTabPool$saveBlobDownload$job$1 browserTabPool$saveBlobDownload$job$1 = new BrowserTabPool$saveBlobDownload$job$1(this.$dest, this.$data, this.this$0, this.$id, continuation);
        browserTabPool$saveBlobDownload$job$1.L$0 = obj;
        return browserTabPool$saveBlobDownload$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BrowserTabPool$saveBlobDownload$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                try {
                    FilesKt.writeBytes(this.$dest, this.$data);
                    this.this$0.finishDownload(this.$id, this.$dest);
                    break;
                } catch (CancellationException e) {
                    File file = this.$dest;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Result.m13175constructorimpl(Boxing.boxBoolean(file.delete()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    BrowserTabPool.settleDownload$default(this.this$0, this.$id, BrowserTabPool.DownloadState.FAILED, "Cancelled", null, 8, null);
                    break;
                } catch (Throwable t) {
                    Log.w("BrowserTabPool", "blob download save failed: " + t.getMessage());
                    File file2 = this.$dest;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m13175constructorimpl(Boxing.boxBoolean(file2.delete()));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    BrowserTabPool browserTabPool = this.this$0;
                    long j = this.$id;
                    BrowserTabPool.DownloadState downloadState = BrowserTabPool.DownloadState.FAILED;
                    String message = t.getMessage();
                    if (message == null) {
                        message = "error";
                    }
                    BrowserTabPool.settleDownload$default(browserTabPool, j, downloadState, message, null, 8, null);
                    Function1<String, Unit> onDownloadEvent = this.this$0.getOnDownloadEvent();
                    if (onDownloadEvent != null) {
                        BrowserTabPool.Companion companion5 = BrowserTabPool.INSTANCE;
                        String name = this.$dest.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        onDownloadEvent.invoke("Download failed: " + BrowserTabPool.Companion.middleTruncated$default(companion5, name, 0, 0, 6, null) + " — " + t.getMessage());
                    }
                    break;
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
