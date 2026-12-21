package com.openminis.app.ui.chat.share;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.os.Build;
import com.mibot.core.cap.phone.AppAfterTask;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ChatShareZoomViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \"2\u00020\u0001:\u0001\"B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ \u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001fJ\u0006\u0010 \u001a\u00020!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006#"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareImageStrips;", "", "file", "Ljava/io/File;", "widthPx", "", "heightPx", "scale", "", "<init>", "(Ljava/io/File;IIF)V", "getWidthPx", "()I", "getHeightPx", "getScale", "()F", "decoder", "Landroid/graphics/BitmapRegionDecoder;", "getDecoder", "()Landroid/graphics/BitmapRegionDecoder;", "decoder$delegate", "Lkotlin/Lazy;", "pages", "", "Lcom/openminis/app/ui/chat/share/ChatShareViewerPage;", "getPages", "()Ljava/util/List;", "render", "Landroid/graphics/Bitmap;", "index", "targetWidthPx", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatShareImageStrips {

    @Deprecated
    public static final int STRIP = 1024;

    /* JADX INFO: renamed from: decoder$delegate, reason: from kotlin metadata */
    private final Lazy decoder;
    private final File file;
    private final int heightPx;
    private final List<ChatShareViewerPage> pages;
    private final float scale;
    private final int widthPx;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public ChatShareImageStrips(File file, int widthPx, int heightPx, float scale) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.widthPx = widthPx;
        this.heightPx = heightPx;
        this.scale = scale;
        this.decoder = LazyKt.lazy(new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareImageStrips$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatShareImageStrips.decoder_delegate$lambda$1(this.f$0);
            }
        });
        ChatShareImageStrips $this$pages_u24lambda_u242 = this;
        List out = new ArrayList();
        int y = 0;
        while (y < $this$pages_u24lambda_u242.heightPx) {
            int h = Math.min(1024, $this$pages_u24lambda_u242.heightPx - y);
            out.add(new ChatShareViewerPage($this$pages_u24lambda_u242.widthPx / $this$pages_u24lambda_u242.scale, h / $this$pages_u24lambda_u242.scale));
            y += h;
        }
        this.pages = out;
    }

    public final int getHeightPx() {
        return this.heightPx;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int getWidthPx() {
        return this.widthPx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BitmapRegionDecoder getDecoder() {
        return (BitmapRegionDecoder) this.decoder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BitmapRegionDecoder decoder_delegate$lambda$1(ChatShareImageStrips this$0) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(Build.VERSION.SDK_INT >= 31 ? BitmapRegionDecoder.newInstance(this$0.file.getAbsolutePath()) : BitmapRegionDecoder.newInstance(this$0.file.getAbsolutePath(), false));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        return (BitmapRegionDecoder) objM13175constructorimpl;
    }

    public final List<ChatShareViewerPage> getPages() {
        return this.pages;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatShareImageStrips$render$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatShareZoomViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareImageStrips$render$2", f = "ChatShareZoomViewer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ int $index;
        final /* synthetic */ int $targetWidthPx;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$index = i;
            this.$targetWidthPx = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = ChatShareImageStrips.this.new AnonymousClass2(this.$index, this.$targetWidthPx, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    BitmapRegionDecoder d = ChatShareImageStrips.this.getDecoder();
                    if (d == null) {
                        return null;
                    }
                    int top = this.$index * 1024;
                    Rect rect = new Rect(0, top, ChatShareImageStrips.this.getWidthPx(), Math.min(ChatShareImageStrips.this.getHeightPx(), top + 1024));
                    int sample = 1;
                    while (ChatShareImageStrips.this.getWidthPx() / (sample * 2) >= this.$targetWidthPx) {
                        sample *= 2;
                    }
                    BitmapFactory.Options $this$invokeSuspend_u24lambda_u240 = new BitmapFactory.Options();
                    $this$invokeSuspend_u24lambda_u240.inSampleSize = sample;
                    $this$invokeSuspend_u24lambda_u240.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(d.decodeRegion(rect, $this$invokeSuspend_u24lambda_u240));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        return null;
                    }
                    return objM13175constructorimpl;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object render(int index, int targetWidthPx, Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(index, targetWidthPx, null), continuation);
    }

    public final void close() {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            ChatShareImageStrips $this$close_u24lambda_u243 = this;
            BitmapRegionDecoder decoder = $this$close_u24lambda_u243.getDecoder();
            if (decoder != null) {
                decoder.recycle();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: ChatShareZoomViewer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareImageStrips$Companion;", "", "<init>", "()V", "STRIP", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
