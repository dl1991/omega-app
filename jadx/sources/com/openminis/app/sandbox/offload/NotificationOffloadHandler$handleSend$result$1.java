package com.openminis.app.sandbox.offload;

import androidx.core.content.ContextCompat;
import com.mibot.core.tool.LinkPolicy;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.OffloadPermissionManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NotificationOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.NotificationOffloadHandler$handleSend$result$1", f = "NotificationOffloadHandler.kt", i = {1}, l = {118, 127, 135}, m = "invokeSuspend", n = {"r"}, s = {"L$0"})
final class NotificationOffloadHandler$handleSend$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ NotificationOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationOffloadHandler$handleSend$result$1(NotificationOffloadHandler notificationOffloadHandler, Continuation<? super NotificationOffloadHandler$handleSend$result$1> continuation) {
        super(2, continuation);
        this.this$0 = notificationOffloadHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationOffloadHandler$handleSend$result$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult> continuation) {
        return ((NotificationOffloadHandler$handleSend$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0065  */
    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0081  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        OffloadPermissionManager.AndroidPermissionResult r;
        Function0 hasNotifPerm;
        Object objPollForPermissionGrant$default;
        OffloadPermissionManager.AndroidPermissionResult r2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRequestAndroidPermission = OffloadPermissionManager.INSTANCE.requestAndroidPermission(CollectionsKt.listOf("android.permission.POST_NOTIFICATIONS"), this);
                if (objRequestAndroidPermission == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objRequestAndroidPermission;
                r = (OffloadPermissionManager.AndroidPermissionResult) $result;
                final NotificationOffloadHandler notificationOffloadHandler = this.this$0;
                hasNotifPerm = new Function0() { // from class: com.openminis.app.sandbox.offload.NotificationOffloadHandler$handleSend$result$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(NotificationOffloadHandler$handleSend$result$1.invokeSuspend$lambda$0(notificationOffloadHandler));
                    }
                };
                if (r == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    this.L$0 = r;
                    this.label = 2;
                    objPollForPermissionGrant$default = OffloadPermissionManager.pollForPermissionGrant$default(OffloadPermissionManager.INSTANCE, hasNotifPerm, 0L, 0L, this, 6, null);
                    if (objPollForPermissionGrant$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r;
                    $result = objPollForPermissionGrant$default;
                    if (((Boolean) $result).booleanValue()) {
                        AppLogger.INSTANCE.info("NotificationOffload", "Notification permission granted during post-DENY poll");
                        r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                    } else {
                        r = r2;
                    }
                }
                if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    return r;
                }
                OffloadPermissionManager offloadPermissionManager = OffloadPermissionManager.INSTANCE;
                OffloadPermissionManager.SettingsGateRequest settingsGateRequest = new OffloadPermissionManager.SettingsGateRequest("android.permission.POST_NOTIFICATIONS", "Notifications are off", "Omega needs notification permission to send notifications. Open Settings to allow it.", LinkPolicy.APP_DETAILS, true, "Open Settings", null, 64, null);
                final NotificationOffloadHandler notificationOffloadHandler2 = this.this$0;
                this.L$0 = null;
                this.label = 3;
                $result = offloadPermissionManager.requestSettingsGate(settingsGateRequest, new Function0() { // from class: com.openminis.app.sandbox.offload.NotificationOffloadHandler$handleSend$result$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(NotificationOffloadHandler$handleSend$result$1.invokeSuspend$lambda$1(notificationOffloadHandler2));
                    }
                }, this);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (OffloadPermissionManager.AndroidPermissionResult) $result;
            case 1:
                ResultKt.throwOnFailure($result);
                r = (OffloadPermissionManager.AndroidPermissionResult) $result;
                final NotificationOffloadHandler notificationOffloadHandler3 = this.this$0;
                hasNotifPerm = new Function0() { // from class: com.openminis.app.sandbox.offload.NotificationOffloadHandler$handleSend$result$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(NotificationOffloadHandler$handleSend$result$1.invokeSuspend$lambda$0(notificationOffloadHandler3));
                    }
                };
                if (r == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    this.L$0 = r;
                    this.label = 2;
                    objPollForPermissionGrant$default = OffloadPermissionManager.pollForPermissionGrant$default(OffloadPermissionManager.INSTANCE, hasNotifPerm, 0L, 0L, this, 6, null);
                    if (objPollForPermissionGrant$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r;
                    $result = objPollForPermissionGrant$default;
                    if (((Boolean) $result).booleanValue()) {
                        AppLogger.INSTANCE.info("NotificationOffload", "Notification permission granted during post-DENY poll");
                        r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                    } else {
                        r = r2;
                    }
                }
                if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    return r;
                }
                OffloadPermissionManager offloadPermissionManager2 = OffloadPermissionManager.INSTANCE;
                OffloadPermissionManager.SettingsGateRequest settingsGateRequest2 = new OffloadPermissionManager.SettingsGateRequest("android.permission.POST_NOTIFICATIONS", "Notifications are off", "Omega needs notification permission to send notifications. Open Settings to allow it.", LinkPolicy.APP_DETAILS, true, "Open Settings", null, 64, null);
                final NotificationOffloadHandler notificationOffloadHandler4 = this.this$0;
                this.L$0 = null;
                this.label = 3;
                $result = offloadPermissionManager2.requestSettingsGate(settingsGateRequest2, new Function0() { // from class: com.openminis.app.sandbox.offload.NotificationOffloadHandler$handleSend$result$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(NotificationOffloadHandler$handleSend$result$1.invokeSuspend$lambda$1(notificationOffloadHandler4));
                    }
                }, this);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (OffloadPermissionManager.AndroidPermissionResult) $result;
            case 2:
                OffloadPermissionManager.AndroidPermissionResult r3 = (OffloadPermissionManager.AndroidPermissionResult) this.L$0;
                ResultKt.throwOnFailure($result);
                r2 = r3;
                if (((Boolean) $result).booleanValue()) {
                    AppLogger.INSTANCE.info("NotificationOffload", "Notification permission granted during post-DENY poll");
                    r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                } else {
                    r = r2;
                }
                if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    return r;
                }
                OffloadPermissionManager offloadPermissionManager3 = OffloadPermissionManager.INSTANCE;
                OffloadPermissionManager.SettingsGateRequest settingsGateRequest3 = new OffloadPermissionManager.SettingsGateRequest("android.permission.POST_NOTIFICATIONS", "Notifications are off", "Omega needs notification permission to send notifications. Open Settings to allow it.", LinkPolicy.APP_DETAILS, true, "Open Settings", null, 64, null);
                final NotificationOffloadHandler notificationOffloadHandler5 = this.this$0;
                this.L$0 = null;
                this.label = 3;
                $result = offloadPermissionManager3.requestSettingsGate(settingsGateRequest3, new Function0() { // from class: com.openminis.app.sandbox.offload.NotificationOffloadHandler$handleSend$result$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(NotificationOffloadHandler$handleSend$result$1.invokeSuspend$lambda$1(notificationOffloadHandler5));
                    }
                }, this);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (OffloadPermissionManager.AndroidPermissionResult) $result;
            case 3:
                ResultKt.throwOnFailure($result);
                return (OffloadPermissionManager.AndroidPermissionResult) $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(NotificationOffloadHandler this$0) {
        return ContextCompat.checkSelfPermission(this$0.context, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$1(NotificationOffloadHandler this$0) {
        return ContextCompat.checkSelfPermission(this$0.context, "android.permission.POST_NOTIFICATIONS") == 0;
    }
}
