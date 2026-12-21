package com.openminis.app.browser;

import android.util.Log;
import android.webkit.CookieManager;
import androidx.browser.trusted.sharing.ShareTarget;
import com.google.common.net.HttpHeaders;
import com.openminis.app.network.NetworkScope;
import com.openminis.app.network.NetworkUrlRequest;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: BrowserTabPool.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$startUrlDownload$job$1", f = "BrowserTabPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BrowserTabPool$startUrlDownload$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $contentLength;
    final /* synthetic */ File $dest;
    final /* synthetic */ long $id;
    final /* synthetic */ String $url;
    final /* synthetic */ String $userAgent;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BrowserTabPool this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserTabPool$startUrlDownload$job$1(String str, long j, BrowserTabPool browserTabPool, long j2, File file, String str2, Continuation<? super BrowserTabPool$startUrlDownload$job$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$contentLength = j;
        this.this$0 = browserTabPool;
        this.$id = j2;
        this.$dest = file;
        this.$userAgent = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BrowserTabPool$startUrlDownload$job$1 browserTabPool$startUrlDownload$job$1 = new BrowserTabPool$startUrlDownload$job$1(this.$url, this.$contentLength, this.this$0, this.$id, this.$dest, this.$userAgent, continuation);
        browserTabPool$startUrlDownload$job$1.L$0 = obj;
        return browserTabPool$startUrlDownload$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BrowserTabPool$startUrlDownload$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable t;
        String message;
        Function1<String, Unit> onDownloadEvent;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        Throwable th3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Object $result = obj;
                CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                try {
                    String it = this.$userAgent;
                    String str = this.$url;
                    Map $this$invokeSuspend_u24lambda_u243 = MapsKt.createMapBuilder();
                    if (it != null) {
                        try {
                            if (!(it.length() > 0)) {
                                it = null;
                            }
                            if (it != null) {
                            }
                        } catch (CancellationException e) {
                            Log.i("BrowserTabPool", "download cancelled: " + this.$dest.getName());
                            File file = this.$dest;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                Result.m13175constructorimpl(Boxing.boxBoolean(file.delete()));
                                break;
                            } catch (Throwable th4) {
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th4));
                            }
                            BrowserTabPool.settleDownload$default(this.this$0, this.$id, BrowserTabPool.DownloadState.FAILED, "Cancelled", null, 8, null);
                            return Unit.INSTANCE;
                        } catch (Throwable th5) {
                            th = th5;
                            t = th;
                            Log.w("BrowserTabPool", "download failed: " + this.$dest.getName() + " — " + t.getMessage());
                            File file2 = this.$dest;
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                Result.m13175constructorimpl(Boxing.boxBoolean(file2.delete()));
                                break;
                            } catch (Throwable th6) {
                                Result.Companion companion4 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th6));
                            }
                            BrowserTabPool browserTabPool = this.this$0;
                            long j = this.$id;
                            BrowserTabPool.DownloadState downloadState = BrowserTabPool.DownloadState.FAILED;
                            message = t.getMessage();
                            if (message == null) {
                                message = "error";
                            }
                            BrowserTabPool.settleDownload$default(browserTabPool, j, downloadState, message, null, 8, null);
                            onDownloadEvent = this.this$0.getOnDownloadEvent();
                            if (onDownloadEvent != null) {
                                BrowserTabPool.Companion companion5 = BrowserTabPool.INSTANCE;
                                String name = this.$dest.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                onDownloadEvent.invoke("Download failed: " + BrowserTabPool.Companion.middleTruncated$default(companion5, name, 0, 0, 6, null) + " — " + t.getMessage());
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    String it2 = CookieManager.getInstance().getCookie(str);
                    if (it2 != null) {
                        $this$invokeSuspend_u24lambda_u243.put(HttpHeaders.COOKIE, it2);
                    }
                    NetworkUrlRequest.Response conn = NetworkUrlRequest.INSTANCE.open(NetworkScope.BROWSER.getTag(), this.$url, (24 & 4) != 0 ? ShareTarget.METHOD_GET : null, (24 & 8) != 0 ? MapsKt.emptyMap() : MapsKt.build($this$invokeSuspend_u24lambda_u243), (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : Boxing.boxInt(PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD), (24 & 64) != 0 ? null : Boxing.boxInt(30000));
                    try {
                        long total = this.$contentLength > 0 ? this.$contentLength : conn.getContentLength();
                        InputStream inputStreamBody = conn.body();
                        File file3 = this.$dest;
                        BrowserTabPool browserTabPool2 = this.this$0;
                        long j2 = this.$id;
                        try {
                            try {
                                InputStream input = inputStreamBody;
                                FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                try {
                                    FileOutputStream out = fileOutputStream2;
                                    byte[] buf = new byte[65536];
                                    long copied = 0;
                                    while (true) {
                                        CoroutineScopeKt.ensureActive($this$launch);
                                        int n = input.read(buf);
                                        if (n < 0) {
                                            fileOutputStream = fileOutputStream2;
                                            Unit unit = Unit.INSTANCE;
                                            CloseableKt.closeFinally(fileOutputStream, null);
                                            Unit unit2 = Unit.INSTANCE;
                                            CloseableKt.closeFinally(inputStreamBody, null);
                                            conn.close();
                                            this.this$0.finishDownload(this.$id, this.$dest);
                                            return Unit.INSTANCE;
                                        }
                                        Object $result2 = $result;
                                        try {
                                            out.write(buf, 0, n);
                                            CoroutineScope $this$launch2 = $this$launch;
                                            long copied2 = copied + ((long) n);
                                            InputStream input2 = input;
                                            try {
                                                String name2 = file3.getName();
                                                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                                FileOutputStream out2 = out;
                                                long j3 = j2;
                                                File file4 = file3;
                                                fileOutputStream = fileOutputStream2;
                                                try {
                                                    browserTabPool2.updateDownloadProgress(j2, name2, copied2, total);
                                                    copied = copied2;
                                                    fileOutputStream2 = fileOutputStream;
                                                    $this$launch = $this$launch2;
                                                    $result = $result2;
                                                    input = input2;
                                                    out = out2;
                                                    j2 = j3;
                                                    file3 = file4;
                                                } catch (Throwable th7) {
                                                    th3 = th7;
                                                }
                                            } catch (Throwable th8) {
                                                th3 = th8;
                                                fileOutputStream = fileOutputStream2;
                                            }
                                        } catch (Throwable th9) {
                                            fileOutputStream = fileOutputStream2;
                                            th2 = th9;
                                        }
                                        th3 = th7;
                                        th2 = th3;
                                        try {
                                            throw th2;
                                        } catch (Throwable th10) {
                                            CloseableKt.closeFinally(fileOutputStream, th2);
                                            throw th10;
                                        }
                                    }
                                } catch (Throwable th11) {
                                    fileOutputStream = fileOutputStream2;
                                    th2 = th11;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                try {
                                    throw th;
                                } catch (Throwable th13) {
                                    CloseableKt.closeFinally(inputStreamBody, th);
                                    throw th13;
                                }
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            throw th;
                        }
                    } catch (CancellationException e2) {
                        Log.i("BrowserTabPool", "download cancelled: " + this.$dest.getName());
                        File file5 = this.$dest;
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m13175constructorimpl(Boxing.boxBoolean(file5.delete()));
                        BrowserTabPool.settleDownload$default(this.this$0, this.$id, BrowserTabPool.DownloadState.FAILED, "Cancelled", null, 8, null);
                    } catch (Throwable th15) {
                        th = th15;
                        t = th;
                        Log.w("BrowserTabPool", "download failed: " + this.$dest.getName() + " — " + t.getMessage());
                        File file6 = this.$dest;
                        Result.Companion companion7 = Result.INSTANCE;
                        Result.m13175constructorimpl(Boxing.boxBoolean(file6.delete()));
                        BrowserTabPool browserTabPool3 = this.this$0;
                        long j4 = this.$id;
                        BrowserTabPool.DownloadState downloadState2 = BrowserTabPool.DownloadState.FAILED;
                        message = t.getMessage();
                        if (message == null) {
                            message = "error";
                        }
                        BrowserTabPool.settleDownload$default(browserTabPool3, j4, downloadState2, message, null, 8, null);
                        onDownloadEvent = this.this$0.getOnDownloadEvent();
                        if (onDownloadEvent != null) {
                            BrowserTabPool.Companion companion8 = BrowserTabPool.INSTANCE;
                            String name3 = this.$dest.getName();
                            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                            onDownloadEvent.invoke("Download failed: " + BrowserTabPool.Companion.middleTruncated$default(companion8, name3, 0, 0, 6, null) + " — " + t.getMessage());
                        }
                    }
                    break;
                } catch (CancellationException e3) {
                } catch (Throwable th16) {
                    th = th16;
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
