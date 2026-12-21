package com.openminis.app.ui.settings;

import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.session.SessionStorage;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StorageManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.StorageManagementScreenKt$SessionStorageDetailScreen$3$1", f = "StorageManagementScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StorageManagementScreenKt$SessionStorageDetailScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ChatDao $chatDao;
    final /* synthetic */ MutableLongState $mediaSize$delegate;
    final /* synthetic */ MutableState<List<String>> $memberIds$delegate;
    final /* synthetic */ MutableLongState $minisSize$delegate;
    final /* synthetic */ Function3<String, Long, Long, Unit> $onMeasured;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<ChatSessionEntity> $session$delegate;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ SessionStorage $storage;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    StorageManagementScreenKt$SessionStorageDetailScreen$3$1(CoroutineScope coroutineScope, Function3<? super String, ? super Long, ? super Long, Unit> function3, String str, ChatDao chatDao, SessionStorage sessionStorage, MutableState<ChatSessionEntity> mutableState, MutableState<List<String>> mutableState2, MutableLongState mutableLongState, MutableLongState mutableLongState2, Continuation<? super StorageManagementScreenKt$SessionStorageDetailScreen$3$1> continuation) {
        super(2, continuation);
        this.$scope = coroutineScope;
        this.$onMeasured = function3;
        this.$sessionId = str;
        this.$chatDao = chatDao;
        this.$storage = sessionStorage;
        this.$session$delegate = mutableState;
        this.$memberIds$delegate = mutableState2;
        this.$minisSize$delegate = mutableLongState;
        this.$mediaSize$delegate = mutableLongState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StorageManagementScreenKt$SessionStorageDetailScreen$3$1(this.$scope, this.$onMeasured, this.$sessionId, this.$chatDao, this.$storage, this.$session$delegate, this.$memberIds$delegate, this.$minisSize$delegate, this.$mediaSize$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StorageManagementScreenKt$SessionStorageDetailScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                StorageManagementScreenKt.SessionStorageDetailScreen$reload(this.$scope, this.$onMeasured, this.$sessionId, this.$chatDao, this.$storage, this.$session$delegate, this.$memberIds$delegate, this.$minisSize$delegate, this.$mediaSize$delegate);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
