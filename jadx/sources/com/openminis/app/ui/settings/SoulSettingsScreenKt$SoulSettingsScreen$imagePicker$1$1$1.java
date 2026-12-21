package com.openminis.app.ui.settings;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import com.openminis.app.agent.SoulIcon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SoulSettingsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1", f = "SoulSettingsScreen.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
final class SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $icon$delegate;
    final /* synthetic */ MutableState<String> $iconError$delegate;
    final /* synthetic */ String $iconTooLargeMsg;
    final /* synthetic */ String $iconUnreadableMsg;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX INFO: compiled from: SoulSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SoulIcon.Rejection.values().length];
            try {
                iArr[SoulIcon.Rejection.TOO_LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SoulIcon.Rejection.UNREADABLE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1(String str, String str2, Context context, Uri uri, MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1> continuation) {
        super(2, continuation);
        this.$iconTooLargeMsg = str;
        this.$iconUnreadableMsg = str2;
        this.$context = context;
        this.$uri = uri;
        this.$icon$delegate = mutableState;
        this.$iconError$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1(this.$iconTooLargeMsg, this.$iconUnreadableMsg, this.$context, this.$uri, this.$icon$delegate, this.$iconError$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new SoulSettingsScreenKt$SoulSettingsScreen$imagePicker$1$1$1$result$1(this.$context, this.$uri, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        SoulIcon.EncodeResult result = (SoulIcon.EncodeResult) $result;
        if (result instanceof SoulIcon.EncodeResult.Success) {
            SoulSettingsScreenKt.SoulSettingsScreen$lambda$26(this.$icon$delegate, ((SoulIcon.EncodeResult.Success) result).getDataUri());
        } else {
            if (!(result instanceof SoulIcon.EncodeResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            MutableState<String> mutableState = this.$iconError$delegate;
            switch (WhenMappings.$EnumSwitchMapping$0[((SoulIcon.EncodeResult.Failure) result).getReason().ordinal()]) {
                case 1:
                    str = this.$iconTooLargeMsg;
                    break;
                case 2:
                    str = this.$iconUnreadableMsg;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            mutableState.setValue(str);
        }
        return Unit.INSTANCE;
    }
}
