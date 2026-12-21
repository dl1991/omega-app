package com.openminis.app.ui.settings.backup;

import com.openminis.app.backup.remote.RcloneBrowser;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$createFolder$1$newPath$1", f = "RcloneDestinationsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RcloneDestinationsViewModel$createFolder$1$newPath$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ RcloneDestinationsViewModel.BrowseState $b;
    final /* synthetic */ String $name;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RcloneDestinationsViewModel$createFolder$1$newPath$1(RcloneDestinationsViewModel.BrowseState browseState, String str, Continuation<? super RcloneDestinationsViewModel$createFolder$1$newPath$1> continuation) {
        super(2, continuation);
        this.$b = browseState;
        this.$name = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RcloneDestinationsViewModel$createFolder$1$newPath$1(this.$b, this.$name, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((RcloneDestinationsViewModel$createFolder$1$newPath$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return RcloneBrowser.INSTANCE.createFolder(this.$b.getRemote(), this.$b.getPath(), this.$name);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
