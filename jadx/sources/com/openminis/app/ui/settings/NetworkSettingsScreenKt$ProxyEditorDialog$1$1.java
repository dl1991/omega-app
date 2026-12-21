package com.openminis.app.ui.settings;

import androidx.compose.runtime.MutableState;
import com.openminis.app.network.ProxyServer;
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

/* JADX INFO: compiled from: NetworkSettingsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.NetworkSettingsScreenKt$ProxyEditorDialog$1$1", f = "NetworkSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class NetworkSettingsScreenKt$ProxyEditorDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $kind$delegate;
    final /* synthetic */ MutableState<String> $portText$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NetworkSettingsScreenKt$ProxyEditorDialog$1$1(MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super NetworkSettingsScreenKt$ProxyEditorDialog$1$1> continuation) {
        super(2, continuation);
        this.$portText$delegate = mutableState;
        this.$kind$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkSettingsScreenKt$ProxyEditorDialog$1$1(this.$portText$delegate, this.$kind$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NetworkSettingsScreenKt$ProxyEditorDialog$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (CollectionsKt.listOf((Object[]) new String[]{"", "1080", "8080", "443"}).contains(NetworkSettingsScreenKt.ProxyEditorDialog$lambda$120(this.$portText$delegate))) {
                    NetworkSettingsScreenKt.ProxyEditorDialog$lambda$121(this.$portText$delegate, String.valueOf(ProxyServer.INSTANCE.defaultPort(NetworkSettingsScreenKt.ProxyEditorDialog$lambda$114(this.$kind$delegate))));
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
