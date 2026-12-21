package com.omegabot.ui;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.MutableState;
import com.openminis.app.agent.SoulFile;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: OmegaLibraryPages.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$3$1", f = "OmegaLibraryPages.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
final class OmegaLibraryPagesKt$OmegaPersonaScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<SoulFile> $baseline$delegate;
    final /* synthetic */ MutableState<String> $body$delegate;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ boolean $dirty;
    final /* synthetic */ MutableState<String> $lang$delegate;
    final /* synthetic */ MutableState<String> $name$delegate;
    final /* synthetic */ MutableState<String> $style$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaLibraryPagesKt$OmegaPersonaScreen$3$1(Context context, boolean z, MutableState<SoulFile> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, Continuation<? super OmegaLibraryPagesKt$OmegaPersonaScreen$3$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$dirty = z;
        this.$baseline$delegate = mutableState;
        this.$name$delegate = mutableState2;
        this.$style$delegate = mutableState3;
        this.$lang$delegate = mutableState4;
        this.$body$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaLibraryPagesKt$OmegaPersonaScreen$3$1(this.$ctx, this.$dirty, this.$baseline$delegate, this.$name$delegate, this.$style$delegate, this.$lang$delegate, this.$body$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaLibraryPagesKt$OmegaPersonaScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$6(this.$baseline$delegate) == null) {
                    return Unit.INSTANCE;
                }
                this.label = 1;
                if (DelayKt.delay(600L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        SharedPreferences.Editor p = this.$ctx.getSharedPreferences("omega_soul_draft", 0).edit();
        (this.$dirty ? p.putString(HintConstants.AUTOFILL_HINT_NAME, OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$9(this.$name$delegate)).putString("style", OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$12(this.$style$delegate)).putString("lang", OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$15(this.$lang$delegate)).putString(ChatSearchUnits.BODY, OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$18(this.$body$delegate)) : p.clear()).apply();
        return Unit.INSTANCE;
    }
}
