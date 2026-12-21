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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: OmegaLibraryPages.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaLibraryPagesKt$OmegaPersonaScreen$1$1", f = "OmegaLibraryPages.kt", i = {}, l = {TarConstants.LF_OFFSET}, m = "invokeSuspend", n = {}, s = {})
final class OmegaLibraryPagesKt$OmegaPersonaScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<SoulFile> $baseline$delegate;
    final /* synthetic */ MutableState<String> $body$delegate;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<String> $icon$delegate;
    final /* synthetic */ MutableState<String> $lang$delegate;
    final /* synthetic */ MutableState<String> $name$delegate;
    final /* synthetic */ MutableState<String> $preservedEmoji$delegate;
    final /* synthetic */ MutableState<Boolean> $restoredDraft$delegate;
    final /* synthetic */ MutableState<String> $style$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaLibraryPagesKt$OmegaPersonaScreen$1$1(Context context, MutableState<SoulFile> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableState<Boolean> mutableState8, Continuation<? super OmegaLibraryPagesKt$OmegaPersonaScreen$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$baseline$delegate = mutableState;
        this.$name$delegate = mutableState2;
        this.$style$delegate = mutableState3;
        this.$lang$delegate = mutableState4;
        this.$body$delegate = mutableState5;
        this.$icon$delegate = mutableState6;
        this.$preservedEmoji$delegate = mutableState7;
        this.$restoredDraft$delegate = mutableState8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaLibraryPagesKt$OmegaPersonaScreen$1$1(this.$ctx, this.$baseline$delegate, this.$name$delegate, this.$style$delegate, this.$lang$delegate, this.$body$delegate, this.$icon$delegate, this.$preservedEmoji$delegate, this.$restoredDraft$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaLibraryPagesKt$OmegaPersonaScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new OmegaLibraryPagesKt$OmegaPersonaScreen$1$1$f$1(this.$ctx, null), this);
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
        SoulFile f = (SoulFile) $result;
        this.$baseline$delegate.setValue(f);
        OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$10(this.$name$delegate, f.getMetadata().getName());
        OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$13(this.$style$delegate, f.getMetadata().getStyle());
        OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$16(this.$lang$delegate, f.getMetadata().getLang());
        OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$19(this.$body$delegate, f.getBody());
        this.$icon$delegate.setValue(f.getMetadata().getIcon());
        this.$preservedEmoji$delegate.setValue(f.getMetadata().getEmoji());
        SharedPreferences p = this.$ctx.getSharedPreferences("omega_soul_draft", 0);
        String draft = p.getString(ChatSearchUnits.BODY, null);
        if (draft != null && !Intrinsics.areEqual(draft, f.getBody())) {
            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$19(this.$body$delegate, draft);
            String it = p.getString(HintConstants.AUTOFILL_HINT_NAME, null);
            if (it != null) {
                OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$10(this.$name$delegate, it);
            }
            String it2 = p.getString("style", null);
            if (it2 != null) {
                OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$13(this.$style$delegate, it2);
            }
            String it3 = p.getString("lang", null);
            if (it3 != null) {
                OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$16(this.$lang$delegate, it3);
            }
            OmegaLibraryPagesKt.OmegaPersonaScreen$lambda$40(this.$restoredDraft$delegate, true);
        }
        return Unit.INSTANCE;
    }
}
