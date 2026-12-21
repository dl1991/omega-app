package com.openminis.app.ui.settings;

import androidx.compose.runtime.MutableState;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.config.audit.ConfigAuditEntry;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigAuditScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.ConfigAuditScreenKt$ConfigAuditScreen$4$2$1$1$1", f = "ConfigAuditScreen.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
final class ConfigAuditScreenKt$ConfigAuditScreen$4$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $failedTitle;
    final /* synthetic */ MutableState<RevertMessage> $revertResult$delegate;
    final /* synthetic */ String $successBody;
    final /* synthetic */ String $successTitle;
    final /* synthetic */ ConfigAuditEntry $target;
    final /* synthetic */ String $unknownErr;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConfigAuditScreenKt$ConfigAuditScreen$4$2$1$1$1(String str, String str2, String str3, String str4, ConfigAuditEntry configAuditEntry, MutableState<RevertMessage> mutableState, Continuation<? super ConfigAuditScreenKt$ConfigAuditScreen$4$2$1$1$1> continuation) {
        super(2, continuation);
        this.$successTitle = str;
        this.$successBody = str2;
        this.$failedTitle = str3;
        this.$unknownErr = str4;
        this.$target = configAuditEntry;
        this.$revertResult$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConfigAuditScreenKt$ConfigAuditScreen$4$2$1$1$1(this.$successTitle, this.$successBody, this.$failedTitle, this.$unknownErr, this.$target, this.$revertResult$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ConfigAuditScreenKt$ConfigAuditScreen$4$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        RevertMessage revertMessage;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new ConfigAuditScreenKt$ConfigAuditScreen$4$2$1$1$1$res$1(this.$target, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JSONObject res = (JSONObject) $result;
        MutableState<RevertMessage> mutableState = this.$revertResult$delegate;
        if (res.optBoolean("ok", false)) {
            revertMessage = new RevertMessage(this.$successTitle, this.$successBody);
        } else {
            String str = this.$failedTitle;
            String strOptString = res.optString(HelperHandoff.KEY_REASON, this.$unknownErr);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            revertMessage = new RevertMessage(str, strOptString);
        }
        mutableState.setValue(revertMessage);
        return Unit.INSTANCE;
    }
}
