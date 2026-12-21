package com.openminis.app.ui.settings;

import com.openminis.app.config.ConfigBridge;
import com.openminis.app.config.audit.ConfigAuditEntry;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigAuditDetailScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$5$1$1$1$res$1", f = "ConfigAuditDetailScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$5$1$1$1$res$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
    final /* synthetic */ ConfigAuditEntry $e;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$5$1$1$1$res$1(ConfigAuditEntry configAuditEntry, Continuation<? super ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$5$1$1$1$res$1> continuation) {
        super(2, continuation);
        this.$e = configAuditEntry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$5$1$1$1$res$1(this.$e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
        return ((ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$5$1$1$1$res$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return ConfigBridge.INSTANCE.auditRevert(this.$e.getId(), "user-revert", null, true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
