package com.openminis.app.ui.chat;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.core.content.FileProvider;
import androidx.webkit.ProxyConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderTable$2$1$actions$2$1", f = "StreamingMarkdownText.kt", i = {}, l = {3677, 3679}, m = "invokeSuspend", n = {}, s = {})
final class StreamingMarkdownTextKt$RenderTable$2$1$actions$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ GraphicsLayer $tableGraphicsLayer;
    final /* synthetic */ String $tableImageCopiedToast;
    final /* synthetic */ String $tableImageCopyFailedToast;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamingMarkdownTextKt$RenderTable$2$1$actions$2$1(GraphicsLayer graphicsLayer, Context context, String str, String str2, Continuation<? super StreamingMarkdownTextKt$RenderTable$2$1$actions$2$1> continuation) {
        super(2, continuation);
        this.$tableGraphicsLayer = graphicsLayer;
        this.$context = context;
        this.$tableImageCopyFailedToast = str;
        this.$tableImageCopiedToast = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreamingMarkdownTextKt$RenderTable$2$1$actions$2$1(this.$tableGraphicsLayer, this.$context, this.$tableImageCopyFailedToast, this.$tableImageCopiedToast, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StreamingMarkdownTextKt$RenderTable$2$1$actions$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Bitmap androidBitmap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object imageBitmap = this.$tableGraphicsLayer.toImageBitmap(this);
                    if (imageBitmap == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = imageBitmap;
                    try {
                        ImageBitmap imageBitmap2 = (ImageBitmap) $result;
                        androidBitmap = AndroidImageBitmap_androidKt.asAndroidBitmap(imageBitmap2);
                        this.label = 2;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, androidBitmap, this.$tableImageCopiedToast, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    } catch (Exception e) {
                        Toast.makeText(this.$context, this.$tableImageCopyFailedToast, 0).show();
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    ImageBitmap imageBitmap3 = (ImageBitmap) $result;
                    androidBitmap = AndroidImageBitmap_androidKt.asAndroidBitmap(imageBitmap3);
                    this.label = 2;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, androidBitmap, this.$tableImageCopiedToast, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e2) {
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderTable$2$1$actions$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderTable$2$1$actions$2$1$1", f = "StreamingMarkdownText.kt", i = {}, l = {3696}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $androidBitmap;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $tableImageCopiedToast;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Bitmap bitmap, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$androidBitmap = bitmap;
            this.$tableImageCopiedToast = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$androidBitmap, this.$tableImageCopiedToast, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws XmlPullParserException, IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    File $this$invokeSuspend_u24lambda_u240 = new File(this.$context.getCacheDir(), "share");
                    $this$invokeSuspend_u24lambda_u240.mkdirs();
                    File outFile = new File($this$invokeSuspend_u24lambda_u240, "table_" + System.currentTimeMillis() + ".png");
                    FileOutputStream fileOutputStream = new FileOutputStream(outFile);
                    try {
                        FileOutputStream it = fileOutputStream;
                        this.$androidBitmap.compress(Bitmap.CompressFormat.PNG, 100, it);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        Uri uri = FileProvider.getUriForFile(this.$context, this.$context.getPackageName() + ".fileprovider", outFile);
                        this.$context.grantUriPermission(ProxyConfig.MATCH_ALL_SCHEMES, uri, 1);
                        ClipData clip = ClipData.newUri(this.$context.getContentResolver(), "table-image", uri);
                        this.label = 1;
                        if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(this.$context, clip, this.$tableImageCopiedToast, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderTable$2$1$actions$2$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: StreamingMarkdownText.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderTable$2$1$actions$2$1$1$2", f = "StreamingMarkdownText.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ClipData $clip;
            final /* synthetic */ Context $context;
            final /* synthetic */ String $tableImageCopiedToast;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Context context, ClipData clipData, String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$clip = clipData;
                this.$tableImageCopiedToast = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$context, this.$clip, this.$tableImageCopiedToast, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Object systemService = this.$context.getSystemService("clipboard");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                        ClipboardManager cm = (ClipboardManager) systemService;
                        cm.setPrimaryClip(this.$clip);
                        Toast.makeText(this.$context, this.$tableImageCopiedToast, 0).show();
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }
}
