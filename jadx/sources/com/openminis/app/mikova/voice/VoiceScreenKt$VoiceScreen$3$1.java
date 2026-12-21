package com.openminis.app.mikova.voice;

import android.os.Handler;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceScreen.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$3$1", f = "VoiceScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class VoiceScreenKt$VoiceScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ VoiceEngine $engine;
    final /* synthetic */ MutableState<String> $live$delegate;
    final /* synthetic */ Handler $main;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ MutableState<String> $transcript$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceScreenKt$VoiceScreen$3$1(VoiceEngine voiceEngine, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, Handler handler, Continuation<? super VoiceScreenKt$VoiceScreen$3$1> continuation) {
        super(2, continuation);
        this.$engine = voiceEngine;
        this.$live$delegate = mutableState;
        this.$status$delegate = mutableState2;
        this.$transcript$delegate = mutableState3;
        this.$main = handler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceScreenKt$VoiceScreen$3$1(this.$engine, this.$live$delegate, this.$status$delegate, this.$transcript$delegate, this.$main, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VoiceScreenKt$VoiceScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                VoiceEngine voiceEngine = this.$engine;
                SherpaVoiceEngine sherpaVoiceEngine = voiceEngine instanceof SherpaVoiceEngine ? (SherpaVoiceEngine) voiceEngine : null;
                if (sherpaVoiceEngine != null) {
                    final MutableState<String> mutableState = this.$live$delegate;
                    final MutableState<String> mutableState2 = this.$status$delegate;
                    final MutableState<String> mutableState3 = this.$transcript$delegate;
                    final Handler handler = this.$main;
                    sherpaVoiceEngine.onFinalSink(new Function1() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$3$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VoiceScreenKt$VoiceScreen$3$1.invokeSuspend$lambda$1(mutableState, mutableState2, mutableState3, handler, (String) obj2);
                        }
                    });
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(final MutableState $live$delegate, final MutableState $status$delegate, final MutableState $transcript$delegate, Handler $main, final String text) {
        VoiceScreenKt.VoiceScreen$onMain($main, new Function0() { // from class: com.openminis.app.mikova.voice.VoiceScreenKt$VoiceScreen$3$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceScreenKt$VoiceScreen$3$1.invokeSuspend$lambda$1$lambda$0(text, $live$delegate, $status$delegate, $transcript$delegate);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1$lambda$0(String $text, MutableState $live$delegate, MutableState $status$delegate, MutableState $transcript$delegate) {
        VoiceScreenKt.VoiceScreen$finalize($live$delegate, $status$delegate, $transcript$delegate, $text);
        return Unit.INSTANCE;
    }
}
