package com.openminis.app.ui.settings;

import androidx.compose.runtime.MutableState;
import com.openminis.app.config.audit.ConfigAuditEntry;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ConfigAuditDetailScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$2$1", f = "ConfigAuditDetailScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<ConfigAuditEntry> $entry$delegate;
    final /* synthetic */ MutableState<Boolean> $loaded$delegate;
    final /* synthetic */ Function0<Unit> $onBack;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$2$1(Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<ConfigAuditEntry> mutableState2, Continuation<? super ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$2$1> continuation) {
        super(2, continuation);
        this.$onBack = function0;
        this.$loaded$delegate = mutableState;
        this.$entry$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$2$1(this.$onBack, this.$loaded$delegate, this.$entry$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (ConfigAuditDetailScreenKt.ConfigAuditDetailScreen$lambda$6(this.$loaded$delegate) && ConfigAuditDetailScreenKt.ConfigAuditDetailScreen$lambda$3(this.$entry$delegate) == null) {
                    this.$onBack.invoke();
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
