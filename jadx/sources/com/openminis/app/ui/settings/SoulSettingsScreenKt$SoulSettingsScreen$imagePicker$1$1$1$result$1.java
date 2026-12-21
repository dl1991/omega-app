package com.openminis.app.ui.settings;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.openminis.app.agent.SoulIcon;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SoulSettingsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/agent/SoulIcon$EncodeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1$result$1", f = "SoulSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SoulIcon.EncodeResult>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $uri;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1$result$1(Context context, Uri uri, Continuation<? super SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1$result$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1$result$1 soulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1$result$1 = new SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1$result$1(this.$context, this.$uri, continuation);
        soulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1$result$1.L$0 = obj;
        return soulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SoulIcon.EncodeResult> continuation) {
        return ((SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM13175constructorimpl;
        Bitmap bitmapDecodeStream;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Context context = this.$context;
                Uri uri = this.$uri;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        InputStream inputStream = inputStreamOpenInputStream;
                        try {
                            InputStream it = inputStream;
                            bitmapDecodeStream = BitmapFactory.decodeStream(it);
                            CloseableKt.closeFinally(inputStream, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(inputStream, th);
                                throw th2;
                            }
                        }
                    } else {
                        bitmapDecodeStream = null;
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl(bitmapDecodeStream);
                } catch (Throwable th3) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
                Bitmap bmp = (Bitmap) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                if (bmp == null) {
                    return new SoulIcon.EncodeResult.Failure(SoulIcon.Rejection.UNREADABLE);
                }
                return SoulIcon.INSTANCE.encode(bmp);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
