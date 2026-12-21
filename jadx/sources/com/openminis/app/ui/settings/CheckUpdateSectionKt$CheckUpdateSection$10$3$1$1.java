package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.R;
import com.openminis.app.data.PendingUpdateStore;
import com.openminis.app.data.UpdateChecker;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CheckUpdateSection.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$10$3$1$1", f = "CheckUpdateSection.kt", i = {}, l = {311}, m = "invokeSuspend", n = {}, s = {})
final class CheckUpdateSectionKt$CheckUpdateSection$10$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $awaitingInstallPerm$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $downloadError$delegate;
    final /* synthetic */ MutableState<Float> $downloadProgress$delegate;
    final /* synthetic */ UpdateChecker.CheckResult.UpdateAvailable $u;
    final /* synthetic */ MutableState<UpdateChecker.CheckResult.UpdateAvailable> $update$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckUpdateSectionKt$CheckUpdateSection$10$3$1$1(Context context, UpdateChecker.CheckResult.UpdateAvailable updateAvailable, MutableState<Float> mutableState, MutableState<String> mutableState2, MutableState<UpdateChecker.CheckResult.UpdateAvailable> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super CheckUpdateSectionKt$CheckUpdateSection$10$3$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$u = updateAvailable;
        this.$downloadProgress$delegate = mutableState;
        this.$downloadError$delegate = mutableState2;
        this.$update$delegate = mutableState3;
        this.$awaitingInstallPerm$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckUpdateSectionKt$CheckUpdateSection$10$3$1$1(this.$context, this.$u, this.$downloadProgress$delegate, this.$downloadError$delegate, this.$update$delegate, this.$awaitingInstallPerm$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CheckUpdateSectionKt$CheckUpdateSection$10$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                UpdateChecker updateChecker = UpdateChecker.INSTANCE;
                Context context = this.$context;
                String apkUrl = this.$u.getApkUrl();
                String versionName = this.$u.getVersionName();
                Integer versionCode = this.$u.getVersionCode();
                String sha256 = this.$u.getSha256();
                final MutableState<Float> mutableState = this.$downloadProgress$delegate;
                this.label = 1;
                Object objDownload = updateChecker.download(context, apkUrl, versionName, versionCode, sha256, new Function1() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$10$3$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CheckUpdateSectionKt$CheckUpdateSection$10$3$1$1.invokeSuspend$lambda$0(mutableState, ((Float) obj).floatValue());
                    }
                }, this);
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
        UpdateChecker.DownloadResult result = (UpdateChecker.DownloadResult) $result;
        if (!(result instanceof UpdateChecker.DownloadResult.Success)) {
            if (!(result instanceof UpdateChecker.DownloadResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            this.$downloadProgress$delegate.setValue(null);
            this.$downloadError$delegate.setValue(((UpdateChecker.DownloadResult.Error) result).getMessage());
        } else {
            this.$downloadProgress$delegate.setValue(null);
            if (UpdateChecker.INSTANCE.archiveRefusal(this.$context, ((UpdateChecker.DownloadResult.Success) result).getFile()) == null) {
                if (!UpdateChecker.INSTANCE.canInstall(this.$context)) {
                    CheckUpdateSectionKt.CheckUpdateSection$lambda$31(this.$awaitingInstallPerm$delegate, true);
                } else {
                    boolean ok = UpdateChecker.INSTANCE.installApk(this.$context, ((UpdateChecker.DownloadResult.Success) result).getFile());
                    if (ok) {
                        this.$update$delegate.setValue(null);
                    } else {
                        this.$downloadError$delegate.setValue(this.$context.getString(R.string.check_update_install_launch_failed));
                    }
                }
            } else {
                this.$downloadError$delegate.setValue(this.$context.getString(R.string.check_update_package_invalid));
                ((UpdateChecker.DownloadResult.Success) result).getFile().delete();
                PendingUpdateStore.INSTANCE.clearPending(this.$context);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(MutableState $downloadProgress$delegate, float p) {
        $downloadProgress$delegate.setValue(Float.valueOf(p));
        return Unit.INSTANCE;
    }
}
