package com.omegabot.ui;

import android.content.Context;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: OmegaAppearance.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$5$1$7$1$onTap$1$1$1", f = "OmegaAppearance.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
final class OmegaAppearanceKt$OmegaAppearancePage$5$1$7$1$onTap$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ OmegaUiFont $f;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaAppearanceKt$OmegaAppearancePage$5$1$7$1$onTap$1$1$1(Context context, OmegaUiFont omegaUiFont, Continuation<? super OmegaAppearanceKt$OmegaAppearancePage$5$1$7$1$onTap$1$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$f = omegaUiFont;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaAppearanceKt$OmegaAppearancePage$5$1$7$1$onTap$1$1$1(this.$ctx, this.$f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaAppearanceKt$OmegaAppearancePage$5$1$7$1$onTap$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objDownload = OmegaFonts.INSTANCE.download(this.$ctx, this.$f, this);
                if (objDownload == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objDownload;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String err = (String) $result;
        if (err == null) {
            OmegaToast.INSTANCE.show("已切换为 " + this.$f.getTitle(), OmegaToastData.Tone.OK);
        } else {
            OmegaToast.INSTANCE.show(this.$f.getTitle() + StringUtils.SPACE + err, OmegaToastData.Tone.BAD);
        }
        return Unit.INSTANCE;
    }
}
