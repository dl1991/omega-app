package com.openminis.app.ui.components;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.speech.SystemTtsVoiceCatalog;
import com.openminis.app.speech.VoiceOutputState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UnifiedModelPickerSheet.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.components.UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$1$1", f = "UnifiedModelPickerSheet.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
final class UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PickerModalityFilter $modalityFilter;
    final /* synthetic */ Context $pickerContext;
    final /* synthetic */ MutableState<List<SystemTtsVoiceCatalog.SystemVoice>> $systemVoices$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$1$1(PickerModalityFilter pickerModalityFilter, Context context, MutableState<List<SystemTtsVoiceCatalog.SystemVoice>> mutableState, Continuation<? super UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$1$1> continuation) {
        super(2, continuation);
        this.$modalityFilter = pickerModalityFilter;
        this.$pickerContext = context;
        this.$systemVoices$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$1$1(this.$modalityFilter, this.$pickerContext, this.$systemVoices$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UnifiedModelPickerSheetKt$UnifiedModelPickerSheet$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        MutableState<List<SystemTtsVoiceCatalog.SystemVoice>> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$modalityFilter == PickerModalityFilter.AUDIO_OUTPUT) {
                    VoiceOutputState.INSTANCE.init(this.$pickerContext);
                    mutableState = this.$systemVoices$delegate;
                    this.L$0 = mutableState;
                    this.label = 1;
                    Object objVoices = SystemTtsVoiceCatalog.INSTANCE.voices(this.$pickerContext, this);
                    if (objVoices == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objVoices;
                    mutableState.setValue((List) $result);
                }
                return Unit.INSTANCE;
            case 1:
                MutableState<List<SystemTtsVoiceCatalog.SystemVoice>> mutableState2 = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                mutableState = mutableState2;
                mutableState.setValue((List) $result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
