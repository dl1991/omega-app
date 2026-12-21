package com.openminis.app.config;

import androidx.core.view.PointerIconCompat;
import com.openminis.app.config.audit.ConfigAuditEntry;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigBridge.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.config.ConfigBridge$auditRevert$res$1", f = "ConfigBridge.kt", i = {}, l = {PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW}, m = "invokeSuspend", n = {}, s = {})
final class ConfigBridge$auditRevert$res$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
    final /* synthetic */ String $actorRaw;
    final /* synthetic */ ConfigAuditEntry $entry;
    final /* synthetic */ JSONArray $items;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ boolean $skipConfirmation;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConfigBridge$auditRevert$res$1(JSONArray jSONArray, ConfigAuditEntry configAuditEntry, String str, String str2, boolean z, Continuation<? super ConfigBridge$auditRevert$res$1> continuation) {
        super(2, continuation);
        this.$items = jSONArray;
        this.$entry = configAuditEntry;
        this.$actorRaw = str;
        this.$sessionId = str2;
        this.$skipConfirmation = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConfigBridge$auditRevert$res$1(this.$items, this.$entry, this.$actorRaw, this.$sessionId, this.$skipConfirmation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
        return ((ConfigBridge$auditRevert$res$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ConfigBridge configBridge = ConfigBridge.INSTANCE;
                JSONArray jSONArray = this.$items;
                String strTake = StringsKt.take(this.$entry.getId(), 8);
                this.label = 1;
                Object objPerformWriteBatch = configBridge.performWriteBatch(jSONArray, "omega-config audit revert " + strTake, this.$actorRaw, this.$sessionId, this.$skipConfirmation, this);
                if (objPerformWriteBatch == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objPerformWriteBatch;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
