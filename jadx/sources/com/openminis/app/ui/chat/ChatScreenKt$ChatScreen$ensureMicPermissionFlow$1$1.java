package com.openminis.app.ui.chat;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.mibot.core.tool.LinkPolicy;
import com.openminis.app.R;
import com.openminis.app.offload.OffloadPermissionManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$ensureMicPermissionFlow$1$1", f = "ChatScreen.kt", i = {0, 0, 1, 1, 1}, l = {683, 686, 694}, m = "invokeSuspend", n = {"perm", "hasPerm", "perm", "hasPerm", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
final class ChatScreenKt$ChatScreen$ensureMicPermissionFlow$1$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ Context $context;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$ensureMicPermissionFlow$1$1(Context context, Continuation<? super ChatScreenKt$ChatScreen$ensureMicPermissionFlow$1$1> continuation) {
        super(1, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$ensureMicPermissionFlow$1$1(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((ChatScreenKt$ChatScreen$ensureMicPermissionFlow$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0085  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:25:0x00af  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:32:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x010b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0114  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String perm;
        Function0<Boolean> function0;
        Object $result;
        OffloadPermissionManager.AndroidPermissionResult result;
        String perm2;
        Object objPollForPermissionGrant$default;
        OffloadPermissionManager.AndroidPermissionResult result2;
        Object $result2;
        Object objRequestSettingsGate;
        Object $result3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                final String perm3 = "android.permission.RECORD_AUDIO";
                final Context context = this.$context;
                Function0<Boolean> function1 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$ensureMicPermissionFlow$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(ChatScreenKt$ChatScreen$ensureMicPermissionFlow$1$1.invokeSuspend$lambda$0(context, perm3));
                    }
                };
                if (function1.invoke().booleanValue()) {
                    return Boxing.boxBoolean(true);
                }
                this.L$0 = "android.permission.RECORD_AUDIO";
                this.L$1 = function1;
                this.label = 1;
                Object objRequestAndroidPermission = OffloadPermissionManager.INSTANCE.requestAndroidPermission(CollectionsKt.listOf("android.permission.RECORD_AUDIO"), this);
                if (objRequestAndroidPermission == coroutine_suspended) {
                    return coroutine_suspended;
                }
                perm = "android.permission.RECORD_AUDIO";
                function0 = function1;
                $result = objRequestAndroidPermission;
                result = (OffloadPermissionManager.AndroidPermissionResult) $result;
                if (result == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    this.L$0 = perm;
                    this.L$1 = function0;
                    this.L$2 = result;
                    this.label = 2;
                    objPollForPermissionGrant$default = OffloadPermissionManager.pollForPermissionGrant$default(OffloadPermissionManager.INSTANCE, function0, 0L, 0L, this, 6, null);
                    if (objPollForPermissionGrant$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    perm2 = perm;
                    result2 = result;
                    $result2 = objPollForPermissionGrant$default;
                    if (((Boolean) $result2).booleanValue()) {
                        result = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                    } else {
                        result = result2;
                    }
                } else {
                    perm2 = perm;
                }
                if (result == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    OffloadPermissionManager offloadPermissionManager = OffloadPermissionManager.INSTANCE;
                    String string = this.$context.getString(R.string.mic_permission_title);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = this.$context.getString(R.string.mic_permission_message);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = this.$context.getString(R.string.mic_permission_open_settings);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String string4 = this.$context.getString(R.string.mic_permission_cancel);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    objRequestSettingsGate = offloadPermissionManager.requestSettingsGate(new OffloadPermissionManager.SettingsGateRequest(perm2, string, string2, LinkPolicy.APP_DETAILS, true, string3, string4), function0, this);
                    if (objRequestSettingsGate == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result3 = objRequestSettingsGate;
                    result = (OffloadPermissionManager.AndroidPermissionResult) $result3;
                }
                return Boxing.boxBoolean(result == OffloadPermissionManager.AndroidPermissionResult.GRANTED);
            case 1:
                $result = obj;
                Function0<Boolean> function2 = (Function0) this.L$1;
                String perm4 = (String) this.L$0;
                ResultKt.throwOnFailure($result);
                function0 = function2;
                perm = perm4;
                result = (OffloadPermissionManager.AndroidPermissionResult) $result;
                if (result == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    this.L$0 = perm;
                    this.L$1 = function0;
                    this.L$2 = result;
                    this.label = 2;
                    objPollForPermissionGrant$default = OffloadPermissionManager.pollForPermissionGrant$default(OffloadPermissionManager.INSTANCE, function0, 0L, 0L, this, 6, null);
                    if (objPollForPermissionGrant$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    perm2 = perm;
                    result2 = result;
                    $result2 = objPollForPermissionGrant$default;
                    if (((Boolean) $result2).booleanValue()) {
                        result = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                    } else {
                        result = result2;
                    }
                } else {
                    perm2 = perm;
                }
                if (result == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    OffloadPermissionManager offloadPermissionManager2 = OffloadPermissionManager.INSTANCE;
                    String string5 = this.$context.getString(R.string.mic_permission_title);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    String string6 = this.$context.getString(R.string.mic_permission_message);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    String string7 = this.$context.getString(R.string.mic_permission_open_settings);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    String string8 = this.$context.getString(R.string.mic_permission_cancel);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    objRequestSettingsGate = offloadPermissionManager2.requestSettingsGate(new OffloadPermissionManager.SettingsGateRequest(perm2, string5, string6, LinkPolicy.APP_DETAILS, true, string7, string8), function0, this);
                    if (objRequestSettingsGate == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result3 = objRequestSettingsGate;
                    result = (OffloadPermissionManager.AndroidPermissionResult) $result3;
                }
                return Boxing.boxBoolean(result == OffloadPermissionManager.AndroidPermissionResult.GRANTED);
            case 2:
                $result2 = obj;
                OffloadPermissionManager.AndroidPermissionResult result3 = (OffloadPermissionManager.AndroidPermissionResult) this.L$2;
                Function0<Boolean> function3 = (Function0) this.L$1;
                perm2 = (String) this.L$0;
                ResultKt.throwOnFailure($result2);
                function0 = function3;
                result2 = result3;
                if (((Boolean) $result2).booleanValue()) {
                    result = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                } else {
                    result = result2;
                }
                if (result == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    OffloadPermissionManager offloadPermissionManager3 = OffloadPermissionManager.INSTANCE;
                    String string9 = this.$context.getString(R.string.mic_permission_title);
                    Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                    String string10 = this.$context.getString(R.string.mic_permission_message);
                    Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                    String string11 = this.$context.getString(R.string.mic_permission_open_settings);
                    Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                    String string12 = this.$context.getString(R.string.mic_permission_cancel);
                    Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    objRequestSettingsGate = offloadPermissionManager3.requestSettingsGate(new OffloadPermissionManager.SettingsGateRequest(perm2, string9, string10, LinkPolicy.APP_DETAILS, true, string11, string12), function0, this);
                    if (objRequestSettingsGate == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result3 = objRequestSettingsGate;
                    result = (OffloadPermissionManager.AndroidPermissionResult) $result3;
                }
                return Boxing.boxBoolean(result == OffloadPermissionManager.AndroidPermissionResult.GRANTED);
            case 3:
                $result3 = obj;
                ResultKt.throwOnFailure($result3);
                result = (OffloadPermissionManager.AndroidPermissionResult) $result3;
                return Boxing.boxBoolean(result == OffloadPermissionManager.AndroidPermissionResult.GRANTED);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(Context $context, String $perm) {
        return ContextCompat.checkSelfPermission($context, $perm) == 0;
    }
}
