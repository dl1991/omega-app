package com.openminis.app.mibot.settings;

import android.content.Context;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BackgroundThemeScreen.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mibot/settings/MibotPhotoImport$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.settings.BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1$r$1", f = "BackgroundThemeScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1$r$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MibotPhotoImport.Result>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1$r$1(Context context, Uri uri, Continuation<? super BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1$r$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1$r$1(this.$ctx, this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MibotPhotoImport.Result> continuation) {
        return ((BackgroundThemeScreenKt$BackgroundThemeScreen$importUri$1$r$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return MibotPhotoImport.INSTANCE.m10011import(this.$ctx, this.$uri);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
