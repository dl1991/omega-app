package com.openminis.app.ui.settings;

import androidx.compose.runtime.MutableState;
import com.openminis.app.config.audit.ConfigAuditEntry;
import com.openminis.app.config.audit.ConfigAuditLog;
import java.util.List;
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

/* JADX INFO: compiled from: ConfigAuditScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.ConfigAuditScreenKt$ConfigAuditScreen$2$1", f = "ConfigAuditScreen.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
final class ConfigAuditScreenKt$ConfigAuditScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<ConfigAuditEntry>> $entries$delegate;
    final /* synthetic */ ConfigAuditLog $log;
    final /* synthetic */ MutableState<ConfigAuditLog.Usage> $usage$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConfigAuditScreenKt$ConfigAuditScreen$2$1(ConfigAuditLog configAuditLog, MutableState<List<ConfigAuditEntry>> mutableState, MutableState<ConfigAuditLog.Usage> mutableState2, Continuation<? super ConfigAuditScreenKt$ConfigAuditScreen$2$1> continuation) {
        super(2, continuation);
        this.$log = configAuditLog;
        this.$entries$delegate = mutableState;
        this.$usage$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConfigAuditScreenKt$ConfigAuditScreen$2$1(this.$log, this.$entries$delegate, this.$usage$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ConfigAuditScreenKt$ConfigAuditScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ConfigAuditScreenKt$ConfigAuditScreen$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigAuditScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.ConfigAuditScreenKt$ConfigAuditScreen$2$1$1", f = "ConfigAuditScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<List<ConfigAuditEntry>> $entries$delegate;
        final /* synthetic */ ConfigAuditLog $log;
        final /* synthetic */ MutableState<ConfigAuditLog.Usage> $usage$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ConfigAuditLog configAuditLog, MutableState<List<ConfigAuditEntry>> mutableState, MutableState<ConfigAuditLog.Usage> mutableState2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$log = configAuditLog;
            this.$entries$delegate = mutableState;
            this.$usage$delegate = mutableState2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$log, this.$entries$delegate, this.$usage$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    List recent = ConfigAuditLog.recent$default(this.$log, 200, null, 2, null);
                    ConfigAuditLog.Usage u = this.$log.usage();
                    this.$entries$delegate.setValue(recent);
                    this.$usage$delegate.setValue(u);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$log, this.$entries$delegate, this.$usage$delegate, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
