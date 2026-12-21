package com.openminis.app.ui.chat.share;

import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.cap.phone.AppAfterTask;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: ChatShareZoomViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dR\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatSharePdfPages;", "", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "fd", "Landroid/os/ParcelFileDescriptor;", "kotlin.jvm.PlatformType", "Landroid/os/ParcelFileDescriptor;", "renderer", "Landroid/graphics/pdf/PdfRenderer;", "lock", "Lkotlinx/coroutines/sync/Mutex;", AppsAfterTask.KEY_CLOSED, "", "pages", "", "Lcom/openminis/app/ui/chat/share/ChatShareViewerPage;", "getPages", "()Ljava/util/List;", "render", "Landroid/graphics/Bitmap;", "index", "", "targetWidthPx", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSharePdfPages {

    @Deprecated
    public static final float MAX_PAGE_PIXELS = 1.2E7f;
    private boolean closed;
    private final ParcelFileDescriptor fd;
    private final Mutex lock;
    private final List<ChatShareViewerPage> pages;
    private final PdfRenderer renderer;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatSharePdfPages$close$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatShareZoomViewer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatSharePdfPages", f = "ChatShareZoomViewer.kt", i = {0, 0}, l = {339}, m = AppAfterTask.CLOSE, n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatSharePdfPages.this.close(this);
        }
    }

    public ChatSharePdfPages(File file) throws Exception {
        Intrinsics.checkNotNullParameter(file, "file");
        this.fd = ParcelFileDescriptor.open(file, 268435456);
        this.renderer = new PdfRenderer(this.fd);
        this.lock = MutexKt.Mutex$default(false, 1, null);
        Iterable $this$map$iv = RangesKt.until(0, this.renderer.getPageCount());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            PdfRenderer.Page pageOpenPage = this.renderer.openPage(item$iv$iv);
            try {
                PdfRenderer.Page it2 = pageOpenPage;
                Iterator<Integer> it3 = it;
                ChatShareViewerPage chatShareViewerPage = new ChatShareViewerPage(it2.getWidth(), it2.getHeight());
                AutoCloseableKt.closeFinally(pageOpenPage, null);
                destination$iv$iv.add(chatShareViewerPage);
                it = it3;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(pageOpenPage, th);
                    throw th2;
                }
            }
        }
        this.pages = (List) destination$iv$iv;
    }

    public final List<ChatShareViewerPage> getPages() {
        return this.pages;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatSharePdfPages$render$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatShareZoomViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatSharePdfPages$render$2", f = "ChatShareZoomViewer.kt", i = {0, 0}, l = {339}, m = "invokeSuspend", n = {"$this$withContext", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ int $index;
        final /* synthetic */ int $targetWidthPx;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$index = i;
            this.$targetWidthPx = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = ChatSharePdfPages.this.new AnonymousClass2(this.$index, this.$targetWidthPx, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Mutex $this$withLock_u24default$iv;
            ChatSharePdfPages chatSharePdfPages;
            int i;
            int i2;
            Object owner$iv;
            Object objM13175constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                    $this$withLock_u24default$iv = ChatSharePdfPages.this.lock;
                    chatSharePdfPages = ChatSharePdfPages.this;
                    i = this.$index;
                    i2 = this.$targetWidthPx;
                    owner$iv = null;
                    this.L$0 = $this$withContext;
                    this.L$1 = $this$withLock_u24default$iv;
                    this.L$2 = chatSharePdfPages;
                    this.I$0 = i;
                    this.I$1 = i2;
                    this.label = 1;
                    if ($this$withLock_u24default$iv.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    i2 = this.I$1;
                    i = this.I$0;
                    chatSharePdfPages = (ChatSharePdfPages) this.L$2;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) this.L$1;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                Object obj = null;
                if (!chatSharePdfPages.closed) {
                    boolean z = false;
                    if (i >= 0 && i < chatSharePdfPages.getPages().size()) {
                        z = true;
                    }
                    if (z) {
                        ChatShareViewerPage page = chatSharePdfPages.getPages().get(i);
                        int maxWidth = (int) Math.sqrt((page.getWidthDp() * 1.2E7f) / page.getHeightDp());
                        int w = RangesKt.coerceAtLeast(Math.min(i2, maxWidth), 1);
                        int h = RangesKt.coerceAtLeast(MathKt.roundToInt((w * page.getHeightDp()) / page.getWidthDp()), 1);
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Bitmap bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
                            bitmap.eraseColor(-1);
                            PdfRenderer.Page pageOpenPage = chatSharePdfPages.renderer.openPage(i);
                            try {
                                PdfRenderer.Page it = pageOpenPage;
                                it.render(bitmap, null, null, 1);
                                Unit unit = Unit.INSTANCE;
                                AutoCloseableKt.closeFinally(pageOpenPage, null);
                                objM13175constructorimpl = Result.m13175constructorimpl(bitmap);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AutoCloseableKt.closeFinally(pageOpenPage, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                        }
                        if (!Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            obj = objM13175constructorimpl;
                        }
                        obj = (Bitmap) obj;
                    }
                }
                $this$withLock_u24default$iv.unlock(owner$iv);
                return obj;
            } catch (Throwable th4) {
                $this$withLock_u24default$iv.unlock(owner$iv);
                throw th4;
            }
        }
    }

    public final Object render(int index, int targetWidthPx, Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(index, targetWidthPx, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object close(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        ChatSharePdfPages chatSharePdfPages;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                chatSharePdfPages = this;
                $this$withLock_u24default$iv = chatSharePdfPages.lock;
                owner$iv = null;
                anonymousClass1.L$0 = chatSharePdfPages;
                anonymousClass1.L$1 = $this$withLock_u24default$iv;
                anonymousClass1.label = 1;
                if ($this$withLock_u24default$iv.lock(null, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) anonymousClass1.L$1;
                chatSharePdfPages = (ChatSharePdfPages) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            if (!chatSharePdfPages.closed) {
                chatSharePdfPages.closed = true;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ChatSharePdfPages $this$close_u24lambda_u244_u24lambda_u242 = chatSharePdfPages;
                    $this$close_u24lambda_u244_u24lambda_u242.renderer.close();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    ChatSharePdfPages $this$close_u24lambda_u244_u24lambda_u243 = chatSharePdfPages;
                    $this$close_u24lambda_u244_u24lambda_u243.fd.close();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
            }
            Unit unit = Unit.INSTANCE;
            $this$withLock_u24default$iv.unlock(owner$iv);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            $this$withLock_u24default$iv.unlock(owner$iv);
            throw th3;
        }
    }

    /* JADX INFO: compiled from: ChatShareZoomViewer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatSharePdfPages$Companion;", "", "<init>", "()V", "MAX_PAGE_PIXELS", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
