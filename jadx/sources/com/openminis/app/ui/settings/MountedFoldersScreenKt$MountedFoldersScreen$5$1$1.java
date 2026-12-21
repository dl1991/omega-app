package com.openminis.app.ui.settings;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import com.openminis.app.R;
import com.openminis.app.data.MountedFoldersStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MountedFoldersScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$5$1$1", f = "MountedFoldersScreen.kt", i = {}, l = {312}, m = "invokeSuspend", n = {}, s = {})
final class MountedFoldersScreenKt$MountedFoldersScreen$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $addError$delegate;
    final /* synthetic */ boolean $allowWrite;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $name;
    final /* synthetic */ MutableState<Uri> $pendingPickedUri$delegate;
    final /* synthetic */ Uri $pickedUri;
    final /* synthetic */ MountedFoldersStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MountedFoldersScreenKt$MountedFoldersScreen$5$1$1(MountedFoldersStore mountedFoldersStore, Uri uri, String str, boolean z, Context context, MutableState<String> mutableState, MutableState<Uri> mutableState2, Continuation<? super MountedFoldersScreenKt$MountedFoldersScreen$5$1$1> continuation) {
        super(2, continuation);
        this.$store = mountedFoldersStore;
        this.$pickedUri = uri;
        this.$name = str;
        this.$allowWrite = z;
        this.$context = context;
        this.$addError$delegate = mutableState;
        this.$pendingPickedUri$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MountedFoldersScreenKt$MountedFoldersScreen$5$1$1(this.$store, this.$pickedUri, this.$name, this.$allowWrite, this.$context, this.$addError$delegate, this.$pendingPickedUri$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MountedFoldersScreenKt$MountedFoldersScreen$5$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objAdd = this.$store.add(this.$pickedUri, this.$name, this.$allowWrite, this);
                if (objAdd == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objAdd;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MountedFoldersStore.Entry added = (MountedFoldersStore.Entry) $result;
        if (added == null) {
            this.$addError$delegate.setValue(this.$context.getString(R.string.mount_add_failed));
        }
        this.$pendingPickedUri$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
