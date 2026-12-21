package com.openminis.app.mikova.voice;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceSettingsScreen.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mikova.voice.VoiceSettingsScreenKt$VoiceSettingsScreen$2$2$1$1$3$2$1$1", f = "VoiceSettingsScreen.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
final class VoiceSettingsScreenKt$VoiceSettingsScreen$2$2$1$1$3$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ VoiceModelInfo $info;
    final /* synthetic */ MutableState<Set<String>> $installedIds$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceSettingsScreenKt$VoiceSettingsScreen$2$2$1$1$3$2$1$1(Context context, VoiceModelInfo voiceModelInfo, MutableState<Set<String>> mutableState, Continuation<? super VoiceSettingsScreenKt$VoiceSettingsScreen$2$2$1$1$3$2$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$info = voiceModelInfo;
        this.$installedIds$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceSettingsScreenKt$VoiceSettingsScreen$2$2$1$1$3$2$1$1(this.$ctx, this.$info, this.$installedIds$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VoiceSettingsScreenKt$VoiceSettingsScreen$2$2$1$1$3$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (VoiceModelManager.INSTANCE.download(this.$ctx, this.$info, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        VoiceSettingsScreenKt.VoiceSettingsScreen$refreshInstalled(this.$ctx, this.$installedIds$delegate);
        return Unit.INSTANCE;
    }
}
