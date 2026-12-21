package com.openminis.app.sandbox.offload;

import androidx.core.location.LocationRequestCompat;
import com.mibot.core.tool.LinkPolicy;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.OffloadPermissionManager;
import java.util.List;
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

/* JADX INFO: compiled from: CalendarOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.CalendarOffloadHandler$ensurePermission$result$1", f = "CalendarOffloadHandler.kt", i = {1}, l = {96, 98, LocationRequestCompat.QUALITY_LOW_POWER}, m = "invokeSuspend", n = {"r"}, s = {"L$0"})
final class CalendarOffloadHandler$ensurePermission$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult>, Object> {
    final /* synthetic */ String $humanLabel;
    final /* synthetic */ List<String> $permissions;
    final /* synthetic */ Function0<Boolean> $satisfied;
    final /* synthetic */ String $settingsId;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CalendarOffloadHandler$ensurePermission$result$1(List<String> list, Function0<Boolean> function0, String str, String str2, Continuation<? super CalendarOffloadHandler$ensurePermission$result$1> continuation) {
        super(2, continuation);
        this.$permissions = list;
        this.$satisfied = function0;
        this.$humanLabel = str;
        this.$settingsId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CalendarOffloadHandler$ensurePermission$result$1(this.$permissions, this.$satisfied, this.$humanLabel, this.$settingsId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult> continuation) {
        return ((CalendarOffloadHandler$ensurePermission$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x008c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        OffloadPermissionManager.AndroidPermissionResult r;
        Object objPollForPermissionGrant$default;
        OffloadPermissionManager.AndroidPermissionResult r2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRequestAndroidPermission = OffloadPermissionManager.INSTANCE.requestAndroidPermission(this.$permissions, this);
                if (objRequestAndroidPermission == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objRequestAndroidPermission;
                r = (OffloadPermissionManager.AndroidPermissionResult) $result;
                if (r == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    this.L$0 = r;
                    this.label = 2;
                    objPollForPermissionGrant$default = OffloadPermissionManager.pollForPermissionGrant$default(OffloadPermissionManager.INSTANCE, this.$satisfied, 0L, 0L, this, 6, null);
                    if (objPollForPermissionGrant$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r;
                    $result = objPollForPermissionGrant$default;
                    if (((Boolean) $result).booleanValue()) {
                        AppLogger.INSTANCE.info("CalendarOffload", "Calendar " + this.$humanLabel + " permission granted during post-DENY poll");
                        r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                    } else {
                        r = r2;
                    }
                }
                if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    return r;
                }
                OffloadPermissionManager offloadPermissionManager = OffloadPermissionManager.INSTANCE;
                OffloadPermissionManager.SettingsGateRequest settingsGateRequest = new OffloadPermissionManager.SettingsGateRequest(this.$settingsId, "Calendar permission needed", "Omega needs " + this.$humanLabel + " permission to " + this.$humanLabel + " your calendar. Open Settings to allow it.", LinkPolicy.APP_DETAILS, true, "Open Settings", null, 64, null);
                final Function0<Boolean> function0 = this.$satisfied;
                this.L$0 = null;
                this.label = 3;
                $result = offloadPermissionManager.requestSettingsGate(settingsGateRequest, new Function0() { // from class: com.openminis.app.sandbox.offload.CalendarOffloadHandler$ensurePermission$result$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(CalendarOffloadHandler$ensurePermission$result$1.invokeSuspend$lambda$0(function0));
                    }
                }, this);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (OffloadPermissionManager.AndroidPermissionResult) $result;
            case 1:
                ResultKt.throwOnFailure($result);
                r = (OffloadPermissionManager.AndroidPermissionResult) $result;
                if (r == OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    this.L$0 = r;
                    this.label = 2;
                    objPollForPermissionGrant$default = OffloadPermissionManager.pollForPermissionGrant$default(OffloadPermissionManager.INSTANCE, this.$satisfied, 0L, 0L, this, 6, null);
                    if (objPollForPermissionGrant$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r;
                    $result = objPollForPermissionGrant$default;
                    if (((Boolean) $result).booleanValue()) {
                        AppLogger.INSTANCE.info("CalendarOffload", "Calendar " + this.$humanLabel + " permission granted during post-DENY poll");
                        r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                    } else {
                        r = r2;
                    }
                }
                if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    return r;
                }
                OffloadPermissionManager offloadPermissionManager2 = OffloadPermissionManager.INSTANCE;
                OffloadPermissionManager.SettingsGateRequest settingsGateRequest2 = new OffloadPermissionManager.SettingsGateRequest(this.$settingsId, "Calendar permission needed", "Omega needs " + this.$humanLabel + " permission to " + this.$humanLabel + " your calendar. Open Settings to allow it.", LinkPolicy.APP_DETAILS, true, "Open Settings", null, 64, null);
                final Function0 function1 = this.$satisfied;
                this.L$0 = null;
                this.label = 3;
                $result = offloadPermissionManager2.requestSettingsGate(settingsGateRequest2, new Function0() { // from class: com.openminis.app.sandbox.offload.CalendarOffloadHandler$ensurePermission$result$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(CalendarOffloadHandler$ensurePermission$result$1.invokeSuspend$lambda$0(function1));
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
                    AppLogger.INSTANCE.info("CalendarOffload", "Calendar " + this.$humanLabel + " permission granted during post-DENY poll");
                    r = OffloadPermissionManager.AndroidPermissionResult.GRANTED;
                } else {
                    r = r2;
                }
                if (r != OffloadPermissionManager.AndroidPermissionResult.DENIED) {
                    return r;
                }
                OffloadPermissionManager offloadPermissionManager3 = OffloadPermissionManager.INSTANCE;
                OffloadPermissionManager.SettingsGateRequest settingsGateRequest3 = new OffloadPermissionManager.SettingsGateRequest(this.$settingsId, "Calendar permission needed", "Omega needs " + this.$humanLabel + " permission to " + this.$humanLabel + " your calendar. Open Settings to allow it.", LinkPolicy.APP_DETAILS, true, "Open Settings", null, 64, null);
                final Function0 function2 = this.$satisfied;
                this.L$0 = null;
                this.label = 3;
                $result = offloadPermissionManager3.requestSettingsGate(settingsGateRequest3, new Function0() { // from class: com.openminis.app.sandbox.offload.CalendarOffloadHandler$ensurePermission$result$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(CalendarOffloadHandler$ensurePermission$result$1.invokeSuspend$lambda$0(function2));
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
    public static final boolean invokeSuspend$lambda$0(Function0 $satisfied) {
        return ((Boolean) $satisfied.invoke()).booleanValue();
    }
}
