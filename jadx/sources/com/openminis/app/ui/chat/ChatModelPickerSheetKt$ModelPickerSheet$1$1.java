package com.openminis.app.ui.chat;

import androidx.compose.runtime.MonotonicFrameClockKt;
import com.openminis.app.logging.AppLogger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatModelPickerSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$1$1", f = "ChatModelPickerSheet.kt", i = {}, l = {310}, m = "invokeSuspend", n = {}, s = {})
final class ChatModelPickerSheetKt$ModelPickerSheet$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $openTime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatModelPickerSheetKt$ModelPickerSheet$1$1(long j, Continuation<? super ChatModelPickerSheetKt$ModelPickerSheet$1$1> continuation) {
        super(2, continuation);
        this.$openTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatModelPickerSheetKt$ModelPickerSheet$1$1(this.$openTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatModelPickerSheetKt$ModelPickerSheet$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AppLogger.INSTANCE.info("ModelPicker", "[ModelPicker] open triggered");
                final long j = this.$openTime;
                this.label = 1;
                if (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.openminis.app.ui.chat.ChatModelPickerSheetKt$ModelPickerSheet$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatModelPickerSheetKt$ModelPickerSheet$1$1.invokeSuspend$lambda$0(j, ((Long) obj).longValue());
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(long $openTime, long frameTime) {
        double ms = (frameTime - $openTime) / 1000000.0d;
        AppLogger appLogger = AppLogger.INSTANCE;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(ms)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        appLogger.info("ModelPicker", "[ModelPicker] first frame rendered: " + str + "ms (total since trigger)");
        return Unit.INSTANCE;
    }
}
