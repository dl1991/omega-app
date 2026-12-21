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
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ChatMiscViews.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatMiscViewsKt$BorderedMarkdownTable$2$7$4$1$1", f = "ChatMiscViews.kt", i = {}, l = {485, 487}, m = "invokeSuspend", n = {}, s = {})
final class ChatMiscViewsKt$BorderedMarkdownTable$2$7$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $copyImageFailedToast;
    final /* synthetic */ GraphicsLayer $graphicsLayer;
    final /* synthetic */ String $imageCopiedToast;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatMiscViewsKt$BorderedMarkdownTable$2$7$4$1$1(GraphicsLayer graphicsLayer, Context context, String str, String str2, Continuation<? super ChatMiscViewsKt$BorderedMarkdownTable$2$7$4$1$1> continuation) {
        super(2, continuation);
        this.$graphicsLayer = graphicsLayer;
        this.$context = context;
        this.$copyImageFailedToast = str;
        this.$imageCopiedToast = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatMiscViewsKt$BorderedMarkdownTable$2$7$4$1$1(this.$graphicsLayer, this.$context, this.$copyImageFailedToast, this.$imageCopiedToast, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatMiscViewsKt$BorderedMarkdownTable$2$7$4$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                    Object imageBitmap = this.$graphicsLayer.toImageBitmap(this);
                    if (imageBitmap == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = imageBitmap;
                    try {
                        ImageBitmap imageBitmap2 = (ImageBitmap) $result;
                        androidBitmap = AndroidImageBitmap_androidKt.asAndroidBitmap(imageBitmap2);
                        this.label = 2;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, androidBitmap, this.$imageCopiedToast, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    } catch (Exception e) {
                        Toast.makeText(this.$context, this.$copyImageFailedToast, 0).show();
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    ImageBitmap imageBitmap3 = (ImageBitmap) $result;
                    androidBitmap = AndroidImageBitmap_androidKt.asAndroidBitmap(imageBitmap3);
                    this.label = 2;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, androidBitmap, this.$imageCopiedToast, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatMiscViewsKt$BorderedMarkdownTable$2$7$4$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatMiscViews.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatMiscViewsKt$BorderedMarkdownTable$2$7$4$1$1$1", f = "ChatMiscViews.kt", i = {}, l = {TarConstants.XSTAR_MAGIC_OFFSET}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $androidBitmap;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $imageCopiedToast;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Bitmap bitmap, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$androidBitmap = bitmap;
            this.$imageCopiedToast = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$androidBitmap, this.$imageCopiedToast, continuation);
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
                        if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(this.$context, clip, this.$imageCopiedToast, null), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatMiscViewsKt$BorderedMarkdownTable$2$7$4$1$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: ChatMiscViews.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.chat.ChatMiscViewsKt$BorderedMarkdownTable$2$7$4$1$1$1$2", f = "ChatMiscViews.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ClipData $clip;
            final /* synthetic */ Context $context;
            final /* synthetic */ String $imageCopiedToast;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Context context, ClipData clipData, String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$clip = clipData;
                this.$imageCopiedToast = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$context, this.$clip, this.$imageCopiedToast, continuation);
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
                        Toast.makeText(this.$context, this.$imageCopiedToast, 0).show();
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }
}
