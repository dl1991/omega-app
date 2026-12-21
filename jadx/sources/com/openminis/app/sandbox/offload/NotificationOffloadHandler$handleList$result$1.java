package com.openminis.app.sandbox.offload;

import com.openminis.app.offload.MinisNotificationListenerService;
import com.openminis.app.offload.OffloadPermissionManager;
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

/* JADX INFO: compiled from: NotificationOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.NotificationOffloadHandler$handleList$result$1", f = "NotificationOffloadHandler.kt", i = {}, l = {453}, m = "invokeSuspend", n = {}, s = {})
final class NotificationOffloadHandler$handleList$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult>, Object> {
    int label;
    final /* synthetic */ NotificationOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationOffloadHandler$handleList$result$1(NotificationOffloadHandler notificationOffloadHandler, Continuation<? super NotificationOffloadHandler$handleList$result$1> continuation) {
        super(2, continuation);
        this.this$0 = notificationOffloadHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationOffloadHandler$handleList$result$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult> continuation) {
        return ((NotificationOffloadHandler$handleList$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                OffloadPermissionManager offloadPermissionManager = OffloadPermissionManager.INSTANCE;
                OffloadPermissionManager.SettingsGateRequest settingsGateRequest = new OffloadPermissionManager.SettingsGateRequest("notification_access", "Notification access needed", "Omega needs Notification access to read the status-bar notifications. Open Settings and enable \"Omega\" under Notification access.", MinisNotificationListenerService.SETTINGS_ACTION, false, "Open Settings", null, 64, null);
                final NotificationOffloadHandler notificationOffloadHandler = this.this$0;
                this.label = 1;
                Object objRequestSettingsGate = offloadPermissionManager.requestSettingsGate(settingsGateRequest, new Function0() { // from class: com.openminis.app.sandbox.offload.NotificationOffloadHandler$handleList$result$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(NotificationOffloadHandler$handleList$result$1.invokeSuspend$lambda$0(notificationOffloadHandler));
                    }
                }, this);
                if (objRequestSettingsGate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objRequestSettingsGate;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(NotificationOffloadHandler this$0) {
        return MinisNotificationListenerService.INSTANCE.isEnabled(this$0.context);
    }
}
