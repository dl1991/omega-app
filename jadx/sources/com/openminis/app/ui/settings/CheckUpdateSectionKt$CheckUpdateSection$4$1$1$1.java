package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.R;
import com.openminis.app.data.UpdateChecker;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CheckUpdateSection.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$4$1$1$1", f = "CheckUpdateSection.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
final class CheckUpdateSectionKt$CheckUpdateSection$4$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $checking$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $showReleasesLink$delegate;
    final /* synthetic */ MutableState<String> $statusMessage$delegate;
    final /* synthetic */ MutableState<UpdateChecker.CheckResult.UpdateAvailable> $update$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckUpdateSectionKt$CheckUpdateSection$4$1$1$1(Context context, MutableState<UpdateChecker.CheckResult.UpdateAvailable> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super CheckUpdateSectionKt$CheckUpdateSection$4$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$update$delegate = mutableState;
        this.$statusMessage$delegate = mutableState2;
        this.$showReleasesLink$delegate = mutableState3;
        this.$checking$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckUpdateSectionKt$CheckUpdateSection$4$1$1$1(this.$context, this.$update$delegate, this.$statusMessage$delegate, this.$showReleasesLink$delegate, this.$checking$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CheckUpdateSectionKt$CheckUpdateSection$4$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objCheck$default = UpdateChecker.check$default(UpdateChecker.INSTANCE, this.$context, null, this, 2, null);
                if (objCheck$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objCheck$default;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        UpdateChecker.CheckResult r = (UpdateChecker.CheckResult) $result;
        if (!(r instanceof UpdateChecker.CheckResult.UpdateAvailable)) {
            if (Intrinsics.areEqual(r, UpdateChecker.CheckResult.UpToDate.INSTANCE)) {
                CheckUpdateSectionKt.CheckUpdateSection$lambda$16(this.$statusMessage$delegate, this.$context.getString(R.string.check_update_up_to_date));
            } else if (Intrinsics.areEqual(r, UpdateChecker.CheckResult.NoReleaseAvailable.INSTANCE)) {
                CheckUpdateSectionKt.CheckUpdateSection$lambda$16(this.$statusMessage$delegate, this.$context.getString(R.string.check_update_no_release));
            } else if (r instanceof UpdateChecker.CheckResult.NoApkAsset) {
                CheckUpdateSectionKt.CheckUpdateSection$lambda$16(this.$statusMessage$delegate, this.$context.getString(R.string.check_update_no_apk_asset, ((UpdateChecker.CheckResult.NoApkAsset) r).getTagName()));
            } else if (Intrinsics.areEqual(r, UpdateChecker.CheckResult.Forbidden.INSTANCE)) {
                CheckUpdateSectionKt.CheckUpdateSection$lambda$16(this.$statusMessage$delegate, this.$context.getString(R.string.update_error_forbidden_with_link));
                CheckUpdateSectionKt.CheckUpdateSection$lambda$19(this.$showReleasesLink$delegate, true);
            } else if (Intrinsics.areEqual(r, UpdateChecker.CheckResult.NetworkUnreachable.INSTANCE)) {
                CheckUpdateSectionKt.CheckUpdateSection$lambda$16(this.$statusMessage$delegate, this.$context.getString(R.string.update_error_network_unreachable));
            } else if (r instanceof UpdateChecker.CheckResult.Error) {
                CheckUpdateSectionKt.CheckUpdateSection$lambda$16(this.$statusMessage$delegate, this.$context.getString(R.string.check_update_error, ((UpdateChecker.CheckResult.Error) r).getMessage()));
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            this.$update$delegate.setValue((UpdateChecker.CheckResult.UpdateAvailable) r);
            CheckUpdateSectionKt.CheckUpdateSection$lambda$16(this.$statusMessage$delegate, null);
        }
        CheckUpdateSectionKt.CheckUpdateSection$lambda$13(this.$checking$delegate, false);
        return Unit.INSTANCE;
    }
}
