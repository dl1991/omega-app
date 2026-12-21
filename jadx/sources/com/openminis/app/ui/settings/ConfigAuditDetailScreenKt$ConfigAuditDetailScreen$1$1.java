package com.openminis.app.ui.settings;

import androidx.compose.runtime.MutableState;
import com.openminis.app.config.audit.ConfigAuditEntry;
import com.openminis.app.config.audit.ConfigAuditLog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ConfigAuditDetailScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$1$1", f = "ConfigAuditDetailScreen.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
final class ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<ConfigAuditEntry> $entry$delegate;
    final /* synthetic */ String $entryId;
    final /* synthetic */ MutableState<Boolean> $loaded$delegate;
    final /* synthetic */ ConfigAuditLog $log;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$1$1(ConfigAuditLog configAuditLog, String str, MutableState<ConfigAuditEntry> mutableState, MutableState<Boolean> mutableState2, Continuation<? super ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$1$1> continuation) {
        super(2, continuation);
        this.$log = configAuditLog;
        this.$entryId = str;
        this.$entry$delegate = mutableState;
        this.$loaded$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$1$1(this.$log, this.$entryId, this.$entry$delegate, this.$loaded$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigAuditDetailScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/config/audit/ConfigAuditEntry;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$1$1$1", f = "ConfigAuditDetailScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ConfigAuditEntry>, Object> {
        final /* synthetic */ String $entryId;
        final /* synthetic */ ConfigAuditLog $log;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ConfigAuditLog configAuditLog, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$log = configAuditLog;
            this.$entryId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$log, this.$entryId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ConfigAuditEntry> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return this.$log.get(this.$entryId);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        MutableState<ConfigAuditEntry> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mutableState = this.$entry$delegate;
                this.L$0 = mutableState;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$log, this.$entryId, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                break;
            case 1:
                MutableState<ConfigAuditEntry> mutableState2 = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                mutableState = mutableState2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState.setValue((ConfigAuditEntry) $result);
        ConfigAuditDetailScreenKt.ConfigAuditDetailScreen$lambda$7(this.$loaded$delegate, true);
        return Unit.INSTANCE;
    }
}
