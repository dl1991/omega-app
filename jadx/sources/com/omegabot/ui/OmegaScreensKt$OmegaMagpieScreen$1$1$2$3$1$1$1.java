package com.omegabot.ui;

import androidx.compose.runtime.MutableState;
import com.omegabot.core.Magpie;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: OmegaScreens.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaScreensKt$OmegaMagpieScreen$1$1$2$3$1$1$1", f = "OmegaScreens.kt", i = {}, l = {StatusLine.HTTP_TEMP_REDIRECT, StatusLine.HTTP_TEMP_REDIRECT}, m = "invokeSuspend", n = {}, s = {})
final class OmegaScreensKt$OmegaMagpieScreen$1$1$2$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<Magpie.Hello> $hello$delegate;
    final /* synthetic */ MutableState<String> $key$delegate;
    final /* synthetic */ MutableState<List<String>> $models$delegate;
    final /* synthetic */ MutableState<String> $url$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaScreensKt$OmegaMagpieScreen$1$1$2$3$1$1$1(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Magpie.Hello> mutableState3, MutableState<List<String>> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super OmegaScreensKt$OmegaMagpieScreen$1$1$2$3$1$1$1> continuation) {
        super(2, continuation);
        this.$url$delegate = mutableState;
        this.$key$delegate = mutableState2;
        this.$hello$delegate = mutableState3;
        this.$models$delegate = mutableState4;
        this.$busy$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaScreensKt$OmegaMagpieScreen$1$1$2$3$1$1$1(this.$url$delegate, this.$key$delegate, this.$hello$delegate, this.$models$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaScreensKt$OmegaMagpieScreen$1$1$2$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
    /* JADX WARN: Code duplicated, block: B:21:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0082  */
    /* JADX WARN: Code duplicated, block: B:24:0x008a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        MutableState<Magpie.Hello> mutableState;
        MutableState<List<String>> mutableState2;
        Magpie.Hello helloOmegaMagpieScreen$lambda$48;
        List listEmptyList;
        Object objModels;
        MutableState<List<String>> mutableState3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                MutableState<Magpie.Hello> mutableState4 = this.$hello$delegate;
                this.L$0 = mutableState4;
                this.label = 1;
                Object objHello = Magpie.INSTANCE.hello(OmegaScreensKt.OmegaMagpieScreen$lambda$42(this.$url$delegate), OmegaScreensKt.OmegaMagpieScreen$lambda$45(this.$key$delegate), this);
                if (objHello == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objHello;
                mutableState = mutableState4;
                mutableState.setValue((Magpie.Hello) $result);
                mutableState2 = this.$models$delegate;
                helloOmegaMagpieScreen$lambda$48 = OmegaScreensKt.OmegaMagpieScreen$lambda$48(this.$hello$delegate);
                if (helloOmegaMagpieScreen$lambda$48 == null && helloOmegaMagpieScreen$lambda$48.getOk()) {
                    this.L$0 = mutableState2;
                    this.label = 2;
                    objModels = Magpie.INSTANCE.models(OmegaScreensKt.OmegaMagpieScreen$lambda$42(this.$url$delegate), OmegaScreensKt.OmegaMagpieScreen$lambda$45(this.$key$delegate), this);
                    if (objModels == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState3 = mutableState2;
                    $result = objModels;
                    MutableState<List<String>> mutableState5 = mutableState3;
                    listEmptyList = (List) $result;
                    mutableState2 = mutableState5;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                mutableState2.setValue(listEmptyList);
                OmegaScreensKt.OmegaMagpieScreen$lambda$55(this.$busy$delegate, false);
                return Unit.INSTANCE;
            case 1:
                MutableState<Magpie.Hello> mutableState6 = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                mutableState = mutableState6;
                mutableState.setValue((Magpie.Hello) $result);
                mutableState2 = this.$models$delegate;
                helloOmegaMagpieScreen$lambda$48 = OmegaScreensKt.OmegaMagpieScreen$lambda$48(this.$hello$delegate);
                if (helloOmegaMagpieScreen$lambda$48 == null && helloOmegaMagpieScreen$lambda$48.getOk()) {
                    this.L$0 = mutableState2;
                    this.label = 2;
                    objModels = Magpie.INSTANCE.models(OmegaScreensKt.OmegaMagpieScreen$lambda$42(this.$url$delegate), OmegaScreensKt.OmegaMagpieScreen$lambda$45(this.$key$delegate), this);
                    if (objModels == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState3 = mutableState2;
                    $result = objModels;
                    MutableState<List<String>> mutableState7 = mutableState3;
                    listEmptyList = (List) $result;
                    mutableState2 = mutableState7;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                mutableState2.setValue(listEmptyList);
                OmegaScreensKt.OmegaMagpieScreen$lambda$55(this.$busy$delegate, false);
                return Unit.INSTANCE;
            case 2:
                mutableState3 = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                MutableState<List<String>> mutableState8 = mutableState3;
                listEmptyList = (List) $result;
                mutableState2 = mutableState8;
                mutableState2.setValue(listEmptyList);
                OmegaScreensKt.OmegaMagpieScreen$lambda$55(this.$busy$delegate, false);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
